package com.iqiyi.android.qigsaw.core.splitinstall;

import A.Q;
import Mf.f;
import android.system.ErrnoException;
import android.system.Os;
import com.iqiyi.android.qigsaw.core.common.FileUtil;
import com.iqiyi.android.qigsaw.core.common.SplitConstants;
import com.iqiyi.android.qigsaw.core.common.SplitLog;
import com.iqiyi.android.qigsaw.core.splitrequest.splitinfo.SplitInfo;
import com.iqiyi.android.qigsaw.core.splitrequest.splitinfo.SplitPathManager;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: classes3.dex */
final class SplitLibExtractor implements Closeable {
    private static final String LOCK_FILENAME = "SplitLib.lock";
    private static final String TAG = "Split:LibExtractor";
    private final FileLock cacheLock;
    private final File libDir;
    private final FileChannel lockChannel;
    private final RandomAccessFile lockRaf;
    private final File sourceApk;

    public SplitLibExtractor(File file, File file2) throws IOException {
        this.sourceApk = file;
        this.libDir = file2;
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
                FileUtil.closeQuietly(this.lockChannel);
                throw e;
            }
        } catch (IOException | Error | RuntimeException e2) {
            FileUtil.closeQuietly(this.lockRaf);
            throw e2;
        }
    }

    private SplitInfo.LibInfo.Lib findLib(String str, List<SplitInfo.LibInfo.Lib> list) {
        for (SplitInfo.LibInfo.Lib lib : list) {
            if (lib.getName().equals(str)) {
                return lib;
            }
        }
        return null;
    }

    private List<File> loadExistingExtractions(List<SplitInfo.LibInfo.Lib> list) throws IOException {
        SplitLog.i(TAG, "loading existing lib files", new Object[0]);
        File[] fileArrListFiles = this.libDir.listFiles();
        if (fileArrListFiles == null || fileArrListFiles.length <= 0) {
            throw new IOException("Missing extracted lib file '" + this.libDir.getPath() + "'");
        }
        ArrayList arrayList = new ArrayList(fileArrListFiles.length);
        for (SplitInfo.LibInfo.Lib lib : list) {
            boolean z4 = false;
            for (File file : fileArrListFiles) {
                if (lib.getName().equals(file.getName())) {
                    if (!lib.getMd5().equals(FileUtil.getMD5(file))) {
                        throw new IOException("Invalid extracted lib : file md5 is unmatched!");
                    }
                    arrayList.add(file);
                    z4 = true;
                }
            }
            if (!z4) {
                throw new IOException(Q.e("Invalid extracted lib: file ", lib.getName(), " is not existing!"));
            }
        }
        SplitLog.i(TAG, "Existing lib files loaded", new Object[0]);
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x0166 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private List<File> performExtractions(SplitInfo splitInfo) throws Throwable {
        String str;
        String str2;
        Enumeration<? extends ZipEntry> enumeration;
        InputStream inputStream;
        SplitLibExtractor splitLibExtractor = this;
        ZipFile zipFile = new ZipFile(splitLibExtractor.sourceApk);
        String str3 = "lib/";
        String strE = Q.e("lib/", splitInfo.getLibInfo().getAbi(), "/");
        Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
        ArrayList arrayList = new ArrayList();
        while (enumerationEntries.hasMoreElements()) {
            ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
            String name = zipEntryNextElement.getName();
            if (name.charAt(0) >= 'l' && name.charAt(0) <= 'l' && name.startsWith(str3)) {
                if (!name.endsWith(SplitConstants.DOT_SO)) {
                    splitLibExtractor = this;
                } else if (name.startsWith(strE)) {
                    String strSubstring = name.substring(name.lastIndexOf(47) + 1);
                    SplitInfo.LibInfo.Lib libFindLib = splitLibExtractor.findLib(strSubstring, splitInfo.getLibInfo().getLibs());
                    if (libFindLib == null) {
                        throw new IOException(Q.e("Failed to find ", strSubstring, " in split-info"));
                    }
                    File file = new File(splitLibExtractor.libDir, strSubstring);
                    if (file.exists()) {
                        if (libFindLib.getMd5().equals(FileUtil.getMD5(file))) {
                            arrayList.add(file);
                        } else {
                            FileUtil.deleteFileSafely(file);
                            if (file.exists()) {
                                SplitLog.w(TAG, "Failed to delete corrupted lib file '" + file.getPath() + "'", new Object[0]);
                            }
                        }
                    }
                    SplitLog.i(TAG, f.e(file, new StringBuilder("Extraction is needed for lib: ")), new Object[0]);
                    File fileCreateTempFile = File.createTempFile("tmp-" + strSubstring, "", SplitPathManager.require().getSplitTmpDir());
                    int i10 = 0;
                    boolean z4 = false;
                    while (i10 < 3 && !z4) {
                        int i11 = i10 + 1;
                        try {
                            FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
                            str = str3;
                            try {
                                inputStream = zipFile.getInputStream(zipEntryNextElement);
                                try {
                                    byte[] bArr = new byte[8192];
                                    str2 = strE;
                                    while (true) {
                                        try {
                                            int i12 = inputStream.read(bArr);
                                            enumeration = enumerationEntries;
                                            if (i12 == -1) {
                                                break;
                                            }
                                            try {
                                                fileOutputStream.write(bArr, 0, i12);
                                                enumerationEntries = enumeration;
                                            } catch (Throwable th2) {
                                                th = th2;
                                                Throwable th3 = th;
                                                if (inputStream != null) {
                                                    try {
                                                        inputStream.close();
                                                    } catch (Throwable th4) {
                                                        th3.addSuppressed(th4);
                                                    }
                                                }
                                                throw th3;
                                            }
                                        } catch (Throwable th5) {
                                            th = th5;
                                            enumeration = enumerationEntries;
                                            Throwable th32 = th;
                                            if (inputStream != null) {
                                            }
                                            throw th32;
                                        }
                                    }
                                    fileOutputStream.flush();
                                    Os.fsync(fileOutputStream.getFD());
                                    if (fileCreateTempFile.renameTo(file)) {
                                        z4 = true;
                                    } else {
                                        SplitLog.w(TAG, "Failed to rename \"" + fileCreateTempFile.getAbsolutePath() + "\" to \"" + file.getAbsolutePath() + "\"", new Object[0]);
                                    }
                                } catch (Throwable th6) {
                                    th = th6;
                                    str2 = strE;
                                }
                            } catch (Throwable th7) {
                                th = th7;
                                str2 = strE;
                                enumeration = enumerationEntries;
                            }
                            try {
                                inputStream.close();
                                try {
                                    fileOutputStream.close();
                                } catch (ErrnoException | IOException unused) {
                                    SplitLog.w(TAG, "Failed to extract so :" + strSubstring + ", attempts times : " + i11, new Object[0]);
                                }
                            } catch (Throwable th8) {
                                th = th8;
                                Throwable th9 = th;
                                try {
                                    fileOutputStream.close();
                                } catch (Throwable th10) {
                                    th9.addSuppressed(th10);
                                }
                                throw th9;
                            }
                        } catch (ErrnoException | IOException unused2) {
                            str = str3;
                            str2 = strE;
                            enumeration = enumerationEntries;
                        }
                        StringBuilder sb2 = new StringBuilder("Extraction ");
                        sb2.append(z4 ? "succeeded" : "failed");
                        sb2.append(" '");
                        sb2.append(file.getAbsolutePath());
                        sb2.append("': length ");
                        sb2.append(file.length());
                        SplitLog.i(TAG, sb2.toString(), new Object[0]);
                        String md5 = FileUtil.getMD5(file);
                        if (!libFindLib.getMd5().equals(md5)) {
                            SplitLog.w(TAG, "Failed to check %s md5, excepted %s but %s", strSubstring, libFindLib.getMd5(), md5);
                            z4 = false;
                        }
                        if (z4) {
                            arrayList.add(file);
                        } else {
                            FileUtil.deleteFileSafely(file);
                            if (file.exists()) {
                                SplitLog.w(TAG, "Failed to delete extracted lib that has been corrupted'" + file.getPath() + "'", new Object[0]);
                            }
                        }
                        i10 = i11;
                        str3 = str;
                        strE = str2;
                        enumerationEntries = enumeration;
                    }
                    String str4 = str3;
                    String str5 = strE;
                    Enumeration<? extends ZipEntry> enumeration2 = enumerationEntries;
                    FileUtil.deleteFileSafely(fileCreateTempFile);
                    if (!z4) {
                        throw new IOException("Could not create lib file " + file.getAbsolutePath() + ")");
                    }
                    splitLibExtractor = this;
                    str3 = str4;
                    strE = str5;
                    enumerationEntries = enumeration2;
                } else {
                    continue;
                }
            }
        }
        FileUtil.closeQuietly(zipFile);
        return arrayList;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.lockChannel.close();
        this.lockRaf.close();
        this.cacheLock.release();
    }

    public List<File> load(SplitInfo splitInfo, boolean z4) throws Throwable {
        List<File> listPerformExtractions;
        if (!this.cacheLock.isValid()) {
            throw new IllegalStateException("SplitLibExtractor was closed");
        }
        if (z4) {
            listPerformExtractions = performExtractions(splitInfo);
        } else {
            try {
                listPerformExtractions = loadExistingExtractions(splitInfo.getLibInfo().getLibs());
            } catch (IOException unused) {
                SplitLog.w(TAG, "Failed to reload existing extracted lib files, falling back to fresh extraction", new Object[0]);
                listPerformExtractions = this.performExtractions(splitInfo);
            }
        }
        SplitLog.i(TAG, "load found " + listPerformExtractions.size() + " lib files", new Object[0]);
        return listPerformExtractions;
    }
}
