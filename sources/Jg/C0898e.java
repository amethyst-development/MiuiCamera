package Jg;

import af.InterfaceC1191h;

/* JADX INFO: renamed from: Jg.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C0898e extends RuntimeException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final transient InterfaceC1191h f4099a;

    public C0898e(InterfaceC1191h interfaceC1191h) {
        this.f4099a = interfaceC1191h;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    @Override // java.lang.Throwable
    public final String getLocalizedMessage() {
        return this.f4099a.toString();
    }
}
