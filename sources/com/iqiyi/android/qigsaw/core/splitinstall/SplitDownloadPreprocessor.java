package com.iqiyi.android.qigsaw.core.splitinstall;

import A.C0644w3;
import A.N;
import A.Q;
import android.content.Context;
import android.text.TextUtils;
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

/* JADX INFO: loaded from: classes3.dex */
final class SplitDownloadPreprocessor implements Closeable {
    private static final String LOCK_FILENAME = "SplitCopier.lock";
    private static final int MAX_RETRY_ATTEMPTS = 3;
    private static final String TAG = "SplitDownloadPreprocessor";
    private final FileLock cacheLock;
    private final FileChannel lockChannel;
    private final RandomAccessFile lockRaf;
    private final File splitApk;
    private final File splitDir;

    public SplitDownloadPreprocessor(File file, File file2) throws IOException {
        this.splitApk = file2;
        this.splitDir = file;
        File file3 = new File(file, LOCK_FILENAME);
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

    private boolean checkSplitMD5(SplitInfo splitInfo) throws Throwable {
        String md5 = FileUtil.getMD5(this.splitApk);
        return TextUtils.isEmpty(md5) ? splitInfo.getSize() == this.splitApk.length() : splitInfo.getMd5().equals(md5);
    }

    private void copyBuiltInSplit(Context context, SplitInfo splitInfo) throws IOException {
        String str = splitInfo.getSplitName() + SplitConstants.DOT_ZIP;
        File fileCreateTempFile = File.createTempFile("tmp-" + splitInfo.getSplitName(), SplitConstants.DOT_APK, SplitPathManager.require().getSplitTmpDir());
        boolean z4 = false;
        int i10 = 0;
        while (!z4 && i10 < 3) {
            i10++;
            try {
                InputStream inputStreamOpen = context.getAssets().open(str);
                fileCreateTempFile.setReadOnly();
                FileUtil.copyFile(inputStreamOpen, new FileOutputStream(fileCreateTempFile));
                if (fileCreateTempFile.renameTo(this.splitApk)) {
                    z4 = true;
                } else {
                    SplitLog.w(TAG, "Failed to rename \"" + fileCreateTempFile.getAbsolutePath() + "\" to \"" + this.splitApk.getAbsolutePath() + "\"", new Object[0]);
                }
            } catch (IOException unused) {
                SplitLog.w(TAG, C0644w3.i("Failed to copy built-in split apk, attempts times : ", i10), new Object[0]);
            }
            StringBuilder sb2 = new StringBuilder("Copy built-in split ");
            sb2.append(z4 ? "succeeded" : "failed");
            sb2.append(" '");
            sb2.append(this.splitApk.getAbsolutePath());
            sb2.append("': length ");
            sb2.append(this.splitApk.length());
            SplitLog.i(TAG, sb2.toString(), new Object[0]);
            if (!z4) {
                FileUtil.deleteFileSafely(this.splitApk);
                if (this.splitApk.exists()) {
                    SplitLog.w(TAG, "Failed to delete copied split apk which has been corrupted'" + this.splitApk.getPath() + "'", new Object[0]);
                }
            }
        }
        FileUtil.deleteFileSafely(fileCreateTempFile);
        if (!z4) {
            throw new IOException(N.g("Failed to copy built-in file ", str, " to path ", this.splitApk.getPath()));
        }
    }

    private void deleteCorruptedOrObsoletedSplitApk() {
        FileUtil.deleteDir(this.splitDir);
        if (this.splitDir.exists()) {
            SplitLog.w(TAG, "Failed to delete corrupted split files", new Object[0]);
        }
    }

    private boolean verifySplitApk(Context context, SplitInfo splitInfo, boolean z4) throws Throwable {
        boolean zCheckSplitMD5;
        if (!FileUtil.isLegalFile(this.splitApk)) {
            return false;
        }
        if (!z4 || (zCheckSplitMD5 = SignatureValidator.validateSplit(context, this.splitApk))) {
            zCheckSplitMD5 = checkSplitMD5(splitInfo);
        }
        if (!zCheckSplitMD5) {
            SplitLog.w(TAG, "Oops! Failed to check split %s signature and md5", splitInfo.getSplitName());
            deleteCorruptedOrObsoletedSplitApk();
        }
        return zCheckSplitMD5;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.lockChannel.close();
        this.lockRaf.close();
        this.cacheLock.release();
    }

    public void load(Context context, SplitInfo splitInfo, boolean z4) throws Throwable {
        if (!this.cacheLock.isValid()) {
            throw new IllegalStateException("FileCheckerAndCopier was closed");
        }
        String splitName = splitInfo.getSplitName();
        if (!splitInfo.isBuiltIn()) {
            if (!this.splitApk.exists()) {
                SplitLog.v(TAG, " split %s is not downloaded", splitName);
                return;
            } else {
                SplitLog.v(TAG, "split %s is downloaded", splitName);
                verifySplitApk(context, splitInfo, z4);
                return;
            }
        }
        boolean zStartsWith = splitInfo.getUrl().startsWith(SplitConstants.URL_ASSETS);
        if (!this.splitApk.exists()) {
            SplitLog.v(TAG, "Built-in split %s is not existing, copy it from asset to [%s]", splitName, this.splitApk.getAbsolutePath());
            if (zStartsWith) {
                copyBuiltInSplit(context, splitInfo);
            }
            if (!verifySplitApk(context, splitInfo, z4)) {
                throw new IOException(Q.e("Failed to check built-in split ", splitName, ", it may be corrupted"));
            }
            return;
        }
        SplitLog.v(TAG, "Built-in split %s is existing", this.splitApk.getAbsolutePath());
        if (verifySplitApk(context, splitInfo, z4)) {
            return;
        }
        if (zStartsWith) {
            copyBuiltInSplit(context, splitInfo);
        }
        if (!verifySplitApk(context, splitInfo, z4)) {
            throw new IOException(Q.e("Failed to check built-in split ", this.splitApk.getAbsolutePath(), ", it may be corrupted"));
        }
    }
}
