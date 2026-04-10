package io.reactivex.exceptions;

import io.reactivex.annotations.NonNull;

/* JADX INFO: loaded from: classes6.dex */
public final class OnErrorNotImplementedException extends RuntimeException {
    private static final long serialVersionUID = -6298857009889503852L;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public OnErrorNotImplementedException(String str, @NonNull Throwable th2) {
        super(str, th2 == null ? new NullPointerException() : th2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public OnErrorNotImplementedException(@NonNull Throwable th2) {
        this("The exception was not handled due to missing onError handler in the subscribe() method call. Further reading: https://github.com/ReactiveX/RxJava/wiki/Error-Handling | " + th2, th2);
    }
}
