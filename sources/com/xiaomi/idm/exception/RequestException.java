package com.xiaomi.idm.exception;

import com.xiaomi.idm.constant.ResponseCode;

/* JADX INFO: loaded from: classes4.dex */
public class RequestException extends RmiException {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public RequestException(int i10) {
        this(i10, ResponseCode.RequestCode.getResponseMsg(i10));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public RequestException(ResponseCode.RequestCode requestCode) {
        this(requestCode.getCode());
    }

    public RequestException(int i10, String str) {
        super(i10, str);
    }
}
