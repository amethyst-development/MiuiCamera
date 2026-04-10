package com.iqiyi.android.qigsaw.core.splitinstall;

import A.C0542c0;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.iqiyi.android.qigsaw.core.splitrequest.splitinfo.SplitInfo;
import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
abstract class SplitInstaller {

    public static final class InstallException extends Exception {
        private final int errorCode;

        public InstallException(int i10, Throwable th2) {
            super(C0542c0.i(32, "Split Install Error: ", i10), th2);
            this.errorCode = i10;
        }

        public int getErrorCode() {
            return this.errorCode;
        }
    }

    public static class InstallResult {
        final List<String> addedDexPaths;
        final File apkFile;
        final boolean firstInstalled;
        final String splitName;

        public InstallResult(@NonNull String str, @NonNull File file, @Nullable List<String> list, boolean z4) {
            this.splitName = str;
            this.apkFile = file;
            this.addedDexPaths = list;
            this.firstInstalled = z4;
        }
    }

    public abstract void checkSplitMD5(File file, String str) throws InstallException;

    public abstract boolean createInstalledMark(File file) throws InstallException;

    public abstract boolean createInstalledMarkLock(File file, File file2) throws InstallException;

    public abstract void extractLib(SplitInfo splitInfo, File file) throws InstallException;

    public abstract List<String> extractMultiDex(SplitInfo splitInfo, File file) throws InstallException;

    public abstract InstallResult install(boolean z4, SplitInfo splitInfo) throws InstallException;

    public abstract void verifySignature(File file) throws InstallException;
}
