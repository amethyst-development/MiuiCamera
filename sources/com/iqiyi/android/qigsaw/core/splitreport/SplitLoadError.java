package com.iqiyi.android.qigsaw.core.splitreport;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes3.dex */
public class SplitLoadError extends SplitBriefInfo {
    public static final int ACTIVATE_APPLICATION_FAILED = -24;
    public static final int ACTIVATE_PROVIDERS_FAILED = -25;
    public static final int CREATE_CLASSLOADER_FAILED = -27;
    public static final int INTERRUPTED_ERROR = -26;
    public static final int LOAD_DEX_FAILED = -23;
    public static final int LOAD_LIB_FAILED = -22;
    public static final int LOAD_RES_FAILED = -21;
    public final Throwable cause;
    public final int errorCode;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public SplitLoadError(SplitBriefInfo splitBriefInfo, int i10, Throwable th2) {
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
