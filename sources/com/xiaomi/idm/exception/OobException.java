package com.xiaomi.idm.exception;

import com.xiaomi.idm.constant.ResponseCode;

/* JADX INFO: loaded from: classes4.dex */
public class OobException extends IDMException {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public OobException(int i10, String str) {
        super(i10, str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public OobException(ResponseCode.OobCode oobCode) {
        super(oobCode.code, oobCode.msg);
    }
}
