package com.xiaomi.idm.exception;

import com.xiaomi.idm.constant.ResponseCode;

/* JADX INFO: loaded from: classes4.dex */
public class PropertyException extends RmiException {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public PropertyException(int i10) {
        super(i10, ResponseCode.PropertyStatusCode.fromCode(i10).getMsg());
    }

    public PropertyException(ResponseCode.PropertyStatusCode propertyStatusCode) {
        super(propertyStatusCode.getCode(), propertyStatusCode.getMsg());
    }

    public PropertyException(int i10, String str) {
        super(i10, str);
    }
}
