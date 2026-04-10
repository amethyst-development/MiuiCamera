package com.google.android.play.core.splitinstall;

import A.C0542c0;

/* JADX INFO: loaded from: classes3.dex */
public class SplitInstallException extends RuntimeException {
    private final int errorCode;

    public SplitInstallException(int i10) {
        super(C0542c0.i(32, "Split Install Error: ", i10));
        this.errorCode = i10;
    }

    public int getErrorCode() {
        return this.errorCode;
    }
}
