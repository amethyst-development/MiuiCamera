package Eg;

import java.util.concurrent.ScheduledFuture;

/* JADX INFO: loaded from: classes6.dex */
public final class Y implements Z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ScheduledFuture f2442a;

    public Y(ScheduledFuture scheduledFuture) {
        this.f2442a = scheduledFuture;
    }

    @Override // Eg.Z
    public final void dispose() {
        this.f2442a.cancel(false);
    }

    public final String toString() {
        return "DisposableFutureHandle[" + this.f2442a + ']';
    }
}
