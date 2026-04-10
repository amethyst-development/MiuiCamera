package com.iqiyi.android.qigsaw.core.common;

import Mf.f;
import android.util.Log;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileLock;

/* JADX INFO: loaded from: classes3.dex */
class FileLockHelper implements Closeable {
    private static final int LOCK_WAIT_EACH_TIME = 10;
    private static final String TAG = "Split.FileLockHelper";
    private final FileLock fileLock;
    private final FileOutputStream outputStream;

    private FileLockHelper(File file) throws IOException {
        this.outputStream = new FileOutputStream(file);
        file.setReadOnly();
        int i10 = 0;
        FileLock fileLockLock = null;
        Exception e = null;
        while (i10 < 3) {
            i10++;
            try {
                fileLockLock = this.outputStream.getChannel().lock();
                if (fileLockLock != null) {
                    break;
                }
            } catch (Exception e2) {
                e = e2;
                Log.e(TAG, "getInfoLock Thread failed time:10");
            }
            try {
                Thread.sleep(10L);
            } catch (Exception e4) {
                Log.e(TAG, "getInfoLock Thread sleep exception", e4);
            }
        }
        if (fileLockLock == null) {
            throw new IOException(f.e(file, new StringBuilder("Tinker Exception:FileLockHelper lock file failed: ")), e);
        }
        this.fileLock = fileLockLock;
    }

    public static FileLockHelper getFileLock(File file) throws IOException {
        return new FileLockHelper(file);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            FileLock fileLock = this.fileLock;
            if (fileLock != null) {
                fileLock.release();
            }
        } finally {
            FileOutputStream fileOutputStream = this.outputStream;
            if (fileOutputStream != null) {
                fileOutputStream.close();
            }
        }
    }
}
