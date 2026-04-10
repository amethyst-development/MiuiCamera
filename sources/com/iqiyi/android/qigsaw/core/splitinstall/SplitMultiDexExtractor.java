package com.iqiyi.android.qigsaw.core.splitinstall;

import A.M;
import A.N2;
import A.P;
import A.W;
import android.content.Context;
import android.content.SharedPreferences;
import com.iqiyi.android.qigsaw.core.common.SplitConstants;
import com.iqiyi.android.qigsaw.core.common.SplitLog;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileFilter;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.CRC32;
import java.util.zip.ZipEntry;
import java.util.zip.ZipException;
import java.util.zip.ZipFile;
import java.util.zip.ZipOutputStream;

/* JADX INFO: loaded from: classes3.dex */
final class SplitMultiDexExtractor implements Closeable {
    private static final String DEX_PREFIX = "classes";
    private static final String EXTRACTED_NAME_EXT = ".classes";
    private static final String KEY_CRC = "crc";
    private static final String KEY_DEX_CRC = "dex.crc.";
    private static final String KEY_DEX_NUMBER = "dex.number";
    private static final String KEY_DEX_TIME = "dex.time.";
    private static final String KEY_TIME_STAMP = "timestamp";
    private static final String LOCK_FILENAME = "SplitMultiDex.lock";
    private static final long NO_VALUE = -1;
    private static final String PREFS_FILE = "split.multidex.version";
    private static final String TAG = "Split:MultiDexExtractor";
    private final FileLock cacheLock;
    private final File dexDir;
    private final FileChannel lockChannel;
    private final RandomAccessFile lockRaf;
    private final File sourceApk;
    private final long sourceCrc;

    public static class CentralDirectory {
        long offset;
        long size;
    }

    public static class ExtractedDex extends File {
        long crc;

        public ExtractedDex(File file, String str) {
            super(file, str);
            this.crc = 1L;
        }
    }

    public static final class ZipCrcUtil {
        private static long computeCrcOfCentralDir(RandomAccessFile randomAccessFile, CentralDirectory centralDirectory) throws IOException {
            CRC32 crc32 = new CRC32();
            long j10 = centralDirectory.size;
            randomAccessFile.seek(centralDirectory.offset);
            int iMin = (int) Math.min(16384L, j10);
            byte[] bArr = new byte[16384];
            while (true) {
                int i10 = randomAccessFile.read(bArr, 0, iMin);
                if (i10 == -1) {
                    break;
                }
                crc32.update(bArr, 0, i10);
                j10 -= (long) i10;
                if (j10 == 0) {
                    break;
                }
                iMin = (int) Math.min(16384L, j10);
            }
            return crc32.getValue();
        }

        private static CentralDirectory findCentralDirectory(RandomAccessFile randomAccessFile) throws IOException {
            long length = randomAccessFile.length();
            long j10 = length - 22;
            if (j10 < 0) {
                throw new ZipException("File too short to be a zip file: " + randomAccessFile.length());
            }
            long j11 = length - 65558;
            long j12 = j11 >= 0 ? j11 : 0L;
            int iReverseBytes = Integer.reverseBytes(101010256);
            do {
                randomAccessFile.seek(j10);
                if (randomAccessFile.readInt() == iReverseBytes) {
                    randomAccessFile.skipBytes(2);
                    randomAccessFile.skipBytes(2);
                    randomAccessFile.skipBytes(2);
                    randomAccessFile.skipBytes(2);
                    CentralDirectory centralDirectory = new CentralDirectory();
                    centralDirectory.size = ((long) Integer.reverseBytes(randomAccessFile.readInt())) & 4294967295L;
                    centralDirectory.offset = ((long) Integer.reverseBytes(randomAccessFile.readInt())) & 4294967295L;
                    return centralDirectory;
                }
                j10--;
            } while (j10 >= j12);
            throw new ZipException("End Of Central Directory signature not found");
        }

        public static long getZipCrc(File file) throws IOException {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
            try {
                return computeCrcOfCentralDir(randomAccessFile, findCentralDirectory(randomAccessFile));
            } finally {
                randomAccessFile.close();
            }
        }
    }

    public SplitMultiDexExtractor(File file, File file2) throws IOException {
        SplitLog.i(TAG, "SplitMultiDexExtractor(" + file.getPath() + ", " + file2.getPath() + ")", new Object[0]);
        this.sourceApk = file;
        this.dexDir = file2;
        this.sourceCrc = getZipCrc(file);
        File file3 = new File(file2, LOCK_FILENAME);
        RandomAccessFile randomAccessFile = new RandomAccessFile(file3, "rw");
        this.lockRaf = randomAccessFile;
        try {
            FileChannel channel = randomAccessFile.getChannel();
            this.lockChannel = channel;
            try {
                SplitLog.i(TAG, "Blocking on lock " + file3.getPath(), new Object[0]);
                this.cacheLock = channel.lock();
                SplitLog.i(TAG, file3.getPath() + " locked", new Object[0]);
            } catch (IOException | Error | RuntimeException e) {
                closeQuietly(this.lockChannel);
                throw e;
            }
        } catch (IOException | Error | RuntimeException e2) {
            closeQuietly(this.lockRaf);
            throw e2;
        }
    }

    private void clearDexDir() {
        File[] fileArrListFiles = this.dexDir.listFiles(new FileFilter() { // from class: com.iqiyi.android.qigsaw.core.splitinstall.SplitMultiDexExtractor.1
            @Override // java.io.FileFilter
            public boolean accept(File file) {
                return !file.getName().equals(SplitMultiDexExtractor.LOCK_FILENAME);
            }
        });
        if (fileArrListFiles == null) {
            SplitLog.w(TAG, "Failed to list secondary dex dir content (" + this.dexDir.getPath() + ").", new Object[0]);
            return;
        }
        for (File file : fileArrListFiles) {
            SplitLog.i(TAG, "Trying to delete old file " + file.getPath() + " of size " + file.length(), new Object[0]);
            if (file.delete()) {
                SplitLog.i(TAG, "Deleted old file " + file.getPath(), new Object[0]);
            } else {
                SplitLog.w(TAG, "Failed to delete old file " + file.getPath(), new Object[0]);
            }
        }
    }

    private static void closeQuietly(Closeable closeable) {
        try {
            closeable.close();
        } catch (IOException e) {
            SplitLog.w(TAG, "Failed to close resource", e);
        }
    }

    private static void extract(ZipFile zipFile, ZipEntry zipEntry, File file, String str) throws IOException {
        InputStream inputStream = zipFile.getInputStream(zipEntry);
        File fileCreateTempFile = File.createTempFile(N2.g("tmp-", str), SplitConstants.DOT_ZIP, file.getParentFile());
        SplitLog.i(TAG, "Extracting " + fileCreateTempFile.getPath(), new Object[0]);
        try {
            fileCreateTempFile.setReadOnly();
            ZipOutputStream zipOutputStream = new ZipOutputStream(new BufferedOutputStream(new FileOutputStream(fileCreateTempFile)));
            try {
                ZipEntry zipEntry2 = new ZipEntry("classes.dex");
                zipEntry2.setTime(zipEntry.getTime());
                zipOutputStream.putNextEntry(zipEntry2);
                byte[] bArr = new byte[16384];
                while (true) {
                    int i10 = inputStream.read(bArr);
                    if (i10 == -1) {
                        break;
                    } else {
                        zipOutputStream.write(bArr, 0, i10);
                    }
                }
                zipOutputStream.closeEntry();
                closeQuietly(zipOutputStream);
                if (!fileCreateTempFile.setReadOnly()) {
                    throw new IOException("Failed to mark readonly \"" + fileCreateTempFile.getAbsolutePath() + "\" (tmp of \"" + file.getAbsolutePath() + "\")");
                }
                SplitLog.i(TAG, "Renaming to " + file.getPath(), new Object[0]);
                if (fileCreateTempFile.renameTo(file)) {
                    closeQuietly(inputStream);
                    fileCreateTempFile.delete();
                    return;
                }
                throw new IOException("Failed to rename \"" + fileCreateTempFile.getAbsolutePath() + "\" to \"" + file.getAbsolutePath() + "\"");
            } catch (Throwable th2) {
                closeQuietly(zipOutputStream);
                throw th2;
            }
        } catch (Throwable th3) {
            closeQuietly(inputStream);
            fileCreateTempFile.delete();
            throw th3;
        }
    }

    private static SharedPreferences getMultiDexPreferences(Context context) {
        return context.getSharedPreferences(PREFS_FILE, 0);
    }

    private static long getTimeStamp(File file) {
        long jLastModified = file.lastModified();
        return jLastModified == 1 ? jLastModified - 1 : jLastModified;
    }

    private static long getZipCrc(File file) throws IOException {
        long zipCrc = ZipCrcUtil.getZipCrc(file);
        return zipCrc == 1 ? zipCrc - 1 : zipCrc;
    }

    private static boolean isModified(Context context, File file, long j10, String str) {
        SharedPreferences multiDexPreferences = getMultiDexPreferences(context);
        if (multiDexPreferences.getLong(str + "timestamp", 1L) == getTimeStamp(file)) {
            if (multiDexPreferences.getLong(str + KEY_CRC, 1L) == j10) {
                return false;
            }
        }
        return true;
    }

    private List<? extends File> loadExistingExtractions(Context context, String str) throws IOException {
        SplitLog.i(TAG, "loading existing secondary dex files", new Object[0]);
        String str2 = this.sourceApk.getName() + EXTRACTED_NAME_EXT;
        SharedPreferences multiDexPreferences = getMultiDexPreferences(context);
        int i10 = multiDexPreferences.getInt(str + KEY_DEX_NUMBER, 1);
        ArrayList arrayList = new ArrayList(i10 + (-1));
        int i11 = 2;
        while (i11 <= i10) {
            ExtractedDex extractedDex = new ExtractedDex(this.dexDir, str2 + i11 + SplitConstants.DOT_ZIP);
            if (!extractedDex.isFile()) {
                throw new IOException("Missing extracted secondary dex file '" + extractedDex.getPath() + "'");
            }
            extractedDex.crc = getZipCrc(extractedDex);
            long j10 = multiDexPreferences.getLong(P.c(i11, str, KEY_DEX_CRC), -1L);
            long j11 = multiDexPreferences.getLong(P.c(i11, str, KEY_DEX_TIME), -1L);
            String str3 = str2;
            long jLastModified = extractedDex.lastModified();
            if (j11 == jLastModified) {
                SharedPreferences sharedPreferences = multiDexPreferences;
                int i12 = i10;
                if (j10 == extractedDex.crc) {
                    arrayList.add(extractedDex);
                    i11++;
                    multiDexPreferences = sharedPreferences;
                    str2 = str3;
                    i10 = i12;
                }
            }
            throw new IOException("Invalid extracted dex: " + extractedDex + " (key \"" + str + "\"), expected modification time: " + j11 + ", modification time: " + jLastModified + ", expected crc: " + j10 + ", file crc: " + extractedDex.crc);
        }
        SplitLog.i(TAG, "Existing secondary dex files loaded", new Object[0]);
        return arrayList;
    }

    private List<ExtractedDex> performExtractions() throws IOException {
        String str = this.sourceApk.getName() + EXTRACTED_NAME_EXT;
        clearDexDir();
        ArrayList arrayList = new ArrayList();
        ZipFile zipFile = new ZipFile(this.sourceApk);
        try {
            ZipEntry entry = zipFile.getEntry("classes2.dex");
            int i10 = 2;
            while (entry != null) {
                ExtractedDex extractedDex = new ExtractedDex(this.dexDir, str + i10 + SplitConstants.DOT_ZIP);
                arrayList.add(extractedDex);
                SplitLog.i(TAG, "Extraction is needed for file " + extractedDex, new Object[0]);
                int i11 = 0;
                boolean z4 = false;
                while (i11 < 3 && !z4) {
                    i11++;
                    extract(zipFile, entry, extractedDex, str);
                    try {
                        extractedDex.crc = getZipCrc(extractedDex);
                        z4 = true;
                    } catch (IOException e) {
                        SplitLog.w(TAG, "Failed to read crc from " + extractedDex.getAbsolutePath(), e);
                        z4 = false;
                    }
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("Extraction ");
                    sb2.append(z4 ? "succeeded" : "failed");
                    sb2.append(" '");
                    sb2.append(extractedDex.getAbsolutePath());
                    sb2.append("': length ");
                    sb2.append(extractedDex.length());
                    sb2.append(" - crc: ");
                    sb2.append(extractedDex.crc);
                    SplitLog.i(TAG, sb2.toString(), new Object[0]);
                    if (!z4) {
                        extractedDex.delete();
                        if (extractedDex.exists()) {
                            SplitLog.w(TAG, "Failed to delete corrupted secondary dex '" + extractedDex.getPath() + "'", new Object[0]);
                        }
                    }
                }
                if (!z4) {
                    throw new IOException("Could not create zip file " + extractedDex.getAbsolutePath() + " for secondary dex (" + i10 + ")");
                }
                i10++;
                entry = zipFile.getEntry(DEX_PREFIX + i10 + SplitConstants.DOT_DEX);
            }
            return arrayList;
        } finally {
            try {
                zipFile.close();
            } catch (IOException e2) {
                SplitLog.w(TAG, "Failed to close resource", e2);
            }
        }
    }

    private static void putStoredApkInfo(Context context, String str, long j10, long j11, List<ExtractedDex> list) {
        SharedPreferences.Editor editorEdit = getMultiDexPreferences(context).edit();
        editorEdit.putLong(str + "timestamp", j10);
        editorEdit.putLong(W.h(new StringBuilder(), str, KEY_CRC), j11);
        editorEdit.putInt(str + KEY_DEX_NUMBER, list.size() + 1);
        int i10 = 2;
        for (ExtractedDex extractedDex : list) {
            editorEdit.putLong(P.c(i10, str, KEY_DEX_CRC), extractedDex.crc);
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str);
            editorEdit.putLong(M.g(sb2, KEY_DEX_TIME, i10), extractedDex.lastModified());
            i10++;
        }
        editorEdit.apply();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.cacheLock.release();
        this.lockChannel.close();
        this.lockRaf.close();
    }

    public List<? extends File> load(Context context, String str, boolean z4) throws IOException {
        List<ExtractedDex> listPerformExtractions;
        List<? extends File> listLoadExistingExtractions;
        StringBuilder sb2 = new StringBuilder("SplitMultiDexExtractor.load(");
        sb2.append(this.sourceApk.getPath());
        sb2.append(", ");
        sb2.append(z4);
        sb2.append(", ");
        SplitLog.i(TAG, W.h(sb2, str, ")"), new Object[0]);
        if (!this.cacheLock.isValid()) {
            throw new IllegalStateException("SplitMultiDexExtractor was closed");
        }
        if (!z4 && !isModified(context, this.sourceApk, this.sourceCrc, str)) {
            try {
                listLoadExistingExtractions = loadExistingExtractions(context, str);
            } catch (IOException e) {
                SplitLog.w(TAG, "Failed to reload existing extracted secondary dex files, falling back to fresh extraction", e);
                listPerformExtractions = this.performExtractions();
                putStoredApkInfo(context, str, getTimeStamp(this.sourceApk), this.sourceCrc, listPerformExtractions);
                listLoadExistingExtractions = listPerformExtractions;
            }
            SplitLog.i(TAG, "load found " + listLoadExistingExtractions.size() + " secondary dex files", new Object[0]);
            return listLoadExistingExtractions;
        }
        if (z4) {
            SplitLog.i(TAG, "Forced extraction must be performed.", new Object[0]);
        } else {
            SplitLog.i(TAG, "Detected that extraction must be performed.", new Object[0]);
        }
        listPerformExtractions = performExtractions();
        putStoredApkInfo(context, str, getTimeStamp(this.sourceApk), this.sourceCrc, listPerformExtractions);
        listLoadExistingExtractions = listPerformExtractions;
        SplitLog.i(TAG, "load found " + listLoadExistingExtractions.size() + " secondary dex files", new Object[0]);
        return listLoadExistingExtractions;
    }
}
