package org.apache.poi.hssf.eventusermodel;

/* JADX INFO: loaded from: classes7.dex */
public class HSSFUserException extends Exception {
    private Throwable reason;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public HSSFUserException() {
    }

    public Throwable getReason() {
        return this.reason;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public HSSFUserException(String str) {
        super(str);
    }

    public HSSFUserException(Throwable th2) {
        this.reason = th2;
    }

    public HSSFUserException(String str, Throwable th2) {
        super(str);
        this.reason = th2;
    }
}
