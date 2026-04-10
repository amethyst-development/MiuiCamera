package Eg;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes6.dex */
public final class q0 extends CancellationException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final transient u0 f2476a;

    public q0(String str, Throwable th2, u0 u0Var) {
        super(str);
        this.f2476a = u0Var;
        if (th2 != null) {
            initCause(th2);
        }
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof q0) {
                q0 q0Var = (q0) obj;
                if (!kotlin.jvm.internal.l.a(q0Var.getMessage(), getMessage()) || !kotlin.jvm.internal.l.a(q0Var.f2476a, this.f2476a) || !kotlin.jvm.internal.l.a(q0Var.getCause(), getCause())) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public final int hashCode() {
        String message = getMessage();
        kotlin.jvm.internal.l.c(message);
        int iHashCode = (this.f2476a.hashCode() + (message.hashCode() * 31)) * 31;
        Throwable cause = getCause();
        return iHashCode + (cause != null ? cause.hashCode() : 0);
    }

    @Override // java.lang.Throwable
    public final String toString() {
        return super.toString() + "; job=" + this.f2476a;
    }
}
