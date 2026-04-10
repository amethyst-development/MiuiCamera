package org.w3c.dom.events;

/* JADX INFO: loaded from: classes8.dex */
public class EventException extends RuntimeException {
    public static final short UNSPECIFIED_EVENT_TYPE_ERR = 0;
    public short code;

    public EventException(short s9, String str) {
        super(str);
        this.code = s9;
    }
}
