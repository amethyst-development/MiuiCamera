package com.iqiyi.android.qigsaw.core.splitreport;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes3.dex */
public final class SplitInstallError extends SplitBriefInfo {
    public static final int APK_FILE_ILLEGAL = -11;
    public static final int CLASSLOADER_CREATE_FAILED = -17;
    public static final int DEX_EXTRACT_FAILED = -14;
    public static final int DEX_OAT_FAILED = -18;
    public static final int LIB_EXTRACT_FAILED = -15;
    public static final int MARK_CREATE_FAILED = -16;
    public static final int MD5_ERROR = -13;
    public static final int SIGNATURE_MISMATCH = -12;
    public final Throwable cause;
    public final int errorCode;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public SplitInstallError(SplitBriefInfo splitBriefInfo, int i10, Throwable th2) {
        super(splitBriefInfo.splitName, splitBriefInfo.version, splitBriefInfo.builtIn);
        this.errorCode = i10;
        this.cause = th2;
    }

    @Override // com.iqiyi.android.qigsaw.core.splitreport.SplitBriefInfo
    @NonNull
    public String toString() {
        return "{\"splitName\":\"" + this.splitName + "\",\"version\":\"" + this.version + "\",\"builtIn\":" + this.builtIn + "\",errorCode\":" + this.errorCode + "\",errorMsg\":\"" + this.cause.getMessage() + "\"}";
    }
}
