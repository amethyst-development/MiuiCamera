package org.apache.poi.hpsf;

/* JADX INFO: loaded from: classes7.dex */
public class HPSFRuntimeException extends RuntimeException {
    private static final long serialVersionUID = -7804271670232727159L;
    private Throwable reason;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public HPSFRuntimeException() {
    }

    public Throwable getReason() {
        return this.reason;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public HPSFRuntimeException(String str) {
        super(str);
    }

    public HPSFRuntimeException(Throwable th2) {
        this.reason = th2;
    }

    public HPSFRuntimeException(String str, Throwable th2) {
        super(str);
        this.reason = th2;
    }
}
