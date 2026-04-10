package com.google.gson;

/* JADX INFO: loaded from: classes3.dex */
public final class JsonIOException extends JsonParseException {
    private static final long serialVersionUID = 1;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public JsonIOException(String str) {
        super(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public JsonIOException(String str, Throwable th2) {
        super(str, th2);
    }

    public JsonIOException(Throwable th2) {
        super(th2);
    }
}
