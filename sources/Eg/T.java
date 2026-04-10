package Eg;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: loaded from: classes6.dex */
public final class T<T> extends Jg.t<T> {
    public static final /* synthetic */ AtomicIntegerFieldUpdater e = AtomicIntegerFieldUpdater.newUpdater(T.class, "_decision$volatile");
    private volatile /* synthetic */ int _decision$volatile;

    public T() {
        throw null;
    }

    @Override // Jg.t, Eg.u0
    public final void B(Object obj) {
        C(obj);
    }

    @Override // Jg.t, Eg.u0
    public final void C(Object obj) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        do {
            atomicIntegerFieldUpdater = e;
            int i10 = atomicIntegerFieldUpdater.get(this);
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("Already resumed");
                }
                Jg.g.a(Ae.b.m(this.d), E2.x.s(obj));
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, 0, 2));
    }
}
