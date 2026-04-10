package com.xiaomi.idm.exception;

import com.xiaomi.idm.constant.ResponseCode;

/* JADX INFO: loaded from: classes4.dex */
public class EventException extends RmiException {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public EventException(int i10) {
        this(i10, ResponseCode.EventCode.fromCode(i10).getMsg());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public EventException(ResponseCode.EventCode eventCode) {
        this(eventCode.getCode());
    }

    public EventException(int i10, String str) {
        super(i10, str);
    }
}
