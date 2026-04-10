package com.xiaomi.idm.exception;

import A.P;
import com.xiaomi.idm.constant.ResponseCode;

/* JADX INFO: loaded from: classes4.dex */
public class IDMException extends Exception {
    private final int code;

    public IDMException(int i10, String str) {
        super(P.e(i10, "code = ", ", msg = ", str));
        this.code = i10;
    }

    public static IDMException asIDMException(Exception exc) {
        return new IDMException(-1, exc.getMessage());
    }

    public static IDMException create(ResponseCode responseCode) {
        return new IDMException(responseCode.getCode(), responseCode.getMsg());
    }

    public int getCode() {
        return this.code;
    }
}
