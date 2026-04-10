package Eg;

import java.util.concurrent.ScheduledFuture;

/* JADX INFO: renamed from: Eg.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C0835g implements InterfaceC0837h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ScheduledFuture f2461a;

    public C0835g(ScheduledFuture scheduledFuture) {
        this.f2461a = scheduledFuture;
    }

    @Override // Eg.InterfaceC0837h
    public final void a(Throwable th2) {
        this.f2461a.cancel(false);
    }

    public final String toString() {
        return "CancelFutureOnCancel[" + this.f2461a + ']';
    }
}
