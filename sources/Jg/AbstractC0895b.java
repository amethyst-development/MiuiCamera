package Jg;

import Jg.AbstractC0895b;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: Jg.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC0895b<N extends AbstractC0895b<N>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f4096a = AtomicReferenceFieldUpdater.newUpdater(AbstractC0895b.class, Object.class, "_next$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater b = AtomicReferenceFieldUpdater.newUpdater(AbstractC0895b.class, Object.class, "_prev$volatile");
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ Object _prev$volatile;

    public AbstractC0895b(u uVar) {
        this._prev$volatile = uVar;
    }

    public final void b() {
        b.set(this, null);
    }

    public final N c() {
        Object obj = f4096a.get(this);
        if (obj == C0894a.f4095a) {
            return null;
        }
        return (N) obj;
    }

    public abstract boolean d();

    public final void e() {
        AbstractC0895b abstractC0895bC;
        if (c() == null) {
            return;
        }
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = b;
            AbstractC0895b abstractC0895b = (AbstractC0895b) atomicReferenceFieldUpdater.get(this);
            while (abstractC0895b != null && abstractC0895b.d()) {
                abstractC0895b = (AbstractC0895b) atomicReferenceFieldUpdater.get(abstractC0895b);
            }
            AbstractC0895b abstractC0895bC2 = c();
            kotlin.jvm.internal.l.c(abstractC0895bC2);
            while (abstractC0895bC2.d() && (abstractC0895bC = abstractC0895bC2.c()) != null) {
                abstractC0895bC2 = abstractC0895bC;
            }
            while (true) {
                Object obj = atomicReferenceFieldUpdater.get(abstractC0895bC2);
                AbstractC0895b abstractC0895b2 = ((AbstractC0895b) obj) == null ? null : abstractC0895b;
                while (!atomicReferenceFieldUpdater.compareAndSet(abstractC0895bC2, obj, abstractC0895b2)) {
                    if (atomicReferenceFieldUpdater.get(abstractC0895bC2) != obj) {
                        break;
                    }
                }
            }
            if (abstractC0895b != null) {
                f4096a.set(abstractC0895b, abstractC0895bC2);
            }
            if (!abstractC0895bC2.d() || abstractC0895bC2.c() == null) {
                if (abstractC0895b == null || !abstractC0895b.d()) {
                    return;
                }
            }
        }
    }
}
