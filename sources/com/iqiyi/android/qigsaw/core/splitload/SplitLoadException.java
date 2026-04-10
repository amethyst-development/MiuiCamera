package com.iqiyi.android.qigsaw.core.splitload;

import A.C0542c0;

/* JADX INFO: loaded from: classes3.dex */
final class SplitLoadException extends Exception {
    private final int errorCode;

    public SplitLoadException(int i10, Throwable th2) {
        super(C0542c0.i(32, "Split Load Error: ", i10), th2);
        this.errorCode = i10;
    }

    public int getErrorCode() {
        return this.errorCode;
    }
}
