package com.iqiyi.android.qigsaw.core.splitrequest.splitinfo;

import com.iqiyi.android.qigsaw.core.common.FileUtil;
import com.iqiyi.android.qigsaw.core.common.SplitLog;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.Properties;

/* JADX INFO: loaded from: classes3.dex */
final class SplitInfoVersionDataStorageImpl implements SplitInfoVersionDataStorage {
    private static final String NEW_VERSION = "newVersion";
    private static final String OLD_VERSION = "oldVersion";
    private static final String TAG = "SplitInfoVersionStorageImpl";
    private static final String VERSION_DATA_LOCK_NAME = "version.lock";
    private static final String VERSION_DATA_NAME = "version.info";
    private final FileLock cacheLock;
    private final FileChannel lockChannel;
    private final RandomAccessFile lockRaf;
    private final File versionDataFile;

    public SplitInfoVersionDataStorageImpl(File file) throws IOException {
        this.versionDataFile = new File(file, VERSION_DATA_NAME);
        File file2 = new File(file, VERSION_DATA_LOCK_NAME);
        RandomAccessFile randomAccessFile = new RandomAccessFile(file2, "rw");
        this.lockRaf = randomAccessFile;
        try {
            FileChannel channel = randomAccessFile.getChannel();
            this.lockChannel = channel;
            try {
                SplitLog.i(TAG, "Blocking on lock " + file2.getPath(), new Object[0]);
                this.cacheLock = channel.lock();
                SplitLog.i(TAG, file2.getPath() + " locked", new Object[0]);
            } catch (IOException | Error | RuntimeException e) {
                FileUtil.closeQuietly(this.lockChannel);
                throw e;
            }
        } catch (IOException | Error | RuntimeException e2) {
            FileUtil.closeQuietly(this.lockRaf);
            throw e2;
        }
    }

    private static SplitInfoVersionData readVersionDataProperties(File file) throws Throwable {
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2 = null;
        int i10 = 0;
        boolean z4 = false;
        String property = null;
        String property2 = null;
        while (i10 < 3 && !z4) {
            i10++;
            Properties properties = new Properties();
            try {
                fileInputStream = new FileInputStream(file);
                try {
                    try {
                        properties.load(fileInputStream);
                        property = properties.getProperty(OLD_VERSION);
                        property2 = properties.getProperty(NEW_VERSION);
                    } catch (Throwable th2) {
                        th = th2;
                        fileInputStream2 = fileInputStream;
                        FileUtil.closeQuietly(fileInputStream2);
                        throw th;
                    }
                } catch (IOException e) {
                    e = e;
                    SplitLog.w(TAG, "read property failed, e:" + e, new Object[0]);
                }
            } catch (IOException e2) {
                e = e2;
                fileInputStream = null;
            } catch (Throwable th3) {
                th = th3;
            }
            FileUtil.closeQuietly(fileInputStream);
            if (property != null && property2 != null) {
                z4 = true;
            }
        }
        if (z4) {
            return new SplitInfoVersionData(property, property2);
        }
        return null;
    }

    private boolean updateVersionDataProperties(File file, SplitInfoVersionData splitInfoVersionData) throws Throwable {
        FileOutputStream fileOutputStream;
        if (file == null || splitInfoVersionData == null) {
            return false;
        }
        SplitLog.i(TAG, "updateVersionDataProperties file path:" + file.getAbsolutePath() + " , oldVer:" + splitInfoVersionData.oldVersion + ", newVer:" + splitInfoVersionData.newVersion, new Object[0]);
        File parentFile = file.getParentFile();
        if (!parentFile.exists()) {
            parentFile.mkdirs();
        }
        int i10 = 0;
        boolean z4 = false;
        while (i10 < 3 && !z4) {
            i10++;
            Properties properties = new Properties();
            properties.put(OLD_VERSION, splitInfoVersionData.oldVersion);
            properties.put(NEW_VERSION, splitInfoVersionData.newVersion);
            FileOutputStream fileOutputStream2 = null;
            try {
                try {
                    file.setReadOnly();
                    fileOutputStream = new FileOutputStream(file, false);
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Exception e) {
                e = e;
            }
            try {
                properties.store(fileOutputStream, "from old version:" + splitInfoVersionData.oldVersion + " to new version:" + splitInfoVersionData.newVersion);
                FileUtil.closeQuietly(fileOutputStream);
            } catch (Exception e2) {
                e = e2;
                fileOutputStream2 = fileOutputStream;
                SplitLog.w(TAG, "write property failed, e:" + e, new Object[0]);
                FileUtil.closeQuietly(fileOutputStream2);
            } catch (Throwable th3) {
                th = th3;
                fileOutputStream2 = fileOutputStream;
                FileUtil.closeQuietly(fileOutputStream2);
                throw th;
            }
            SplitInfoVersionData versionDataProperties = readVersionDataProperties(file);
            z4 = versionDataProperties != null && versionDataProperties.oldVersion.equals(splitInfoVersionData.oldVersion) && versionDataProperties.newVersion.equals(splitInfoVersionData.newVersion);
            if (!z4) {
                file.delete();
            }
        }
        return z4;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.lockChannel.close();
        this.lockRaf.close();
        this.cacheLock.release();
    }

    @Override // com.iqiyi.android.qigsaw.core.splitrequest.splitinfo.SplitInfoVersionDataStorage
    public SplitInfoVersionData readVersionData() {
        if (!this.cacheLock.isValid()) {
            throw new IllegalStateException("SplitInfoVersionDataStorage was closed");
        }
        if (this.versionDataFile.exists()) {
            return readVersionDataProperties(this.versionDataFile);
        }
        return null;
    }

    @Override // com.iqiyi.android.qigsaw.core.splitrequest.splitinfo.SplitInfoVersionDataStorage
    public boolean updateVersionData(SplitInfoVersionData splitInfoVersionData) {
        if (this.cacheLock.isValid()) {
            return updateVersionDataProperties(this.versionDataFile, splitInfoVersionData);
        }
        throw new IllegalStateException("SplitInfoVersionDataStorage was closed");
    }
}
