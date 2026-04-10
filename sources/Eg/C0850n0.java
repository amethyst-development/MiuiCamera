package Eg;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: renamed from: Eg.n0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C0850n0 extends t0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f2474f = AtomicIntegerFieldUpdater.newUpdater(C0850n0.class, "_invoked$volatile");
    private volatile /* synthetic */ int _invoked$volatile = 0;
    public final s0 e;

    public C0850n0(s0 s0Var) {
        this.e = s0Var;
    }

    @Override // Eg.t0
    public final boolean h() {
        return true;
    }

    @Override // Eg.t0
    public final void i(Throwable th2) {
        if (f2474f.compareAndSet(this, 0, 1)) {
            this.e.invoke(th2);
        }
    }
}
