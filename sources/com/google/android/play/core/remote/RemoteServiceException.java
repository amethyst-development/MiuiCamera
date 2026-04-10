package com.google.android.play.core.remote;

import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes3.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class RemoteServiceException extends RuntimeException {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public RemoteServiceException() {
        super("Failed to bind to the service.");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public RemoteServiceException(String str) {
        super(str);
    }

    public RemoteServiceException(String str, Throwable th2) {
        super(str, th2);
    }
}
