package org.apache.poi.hpsf;

/* JADX INFO: loaded from: classes7.dex */
public class HPSFException extends Exception {
    private Throwable reason;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public HPSFException() {
    }

    public Throwable getReason() {
        return this.reason;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public HPSFException(String str) {
        super(str);
    }

    public HPSFException(Throwable th2) {
        this.reason = th2;
    }

    public HPSFException(String str, Throwable th2) {
        super(str);
        this.reason = th2;
    }
}
