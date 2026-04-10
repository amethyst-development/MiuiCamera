package Ig;

import Hg.InterfaceC0883f;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends CancellationException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final transient InterfaceC0883f f3761a;

    public a(InterfaceC0883f interfaceC0883f) {
        super("Flow was aborted, no more elements needed");
        this.f3761a = interfaceC0883f;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
