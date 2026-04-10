package Eg;

import com.xiaomi.onetrack.api.be;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes6.dex */
public abstract class t0 extends Jg.l implements Z, InterfaceC0846l0 {
    public u0 d;

    @Override // Eg.Z
    public final void dispose() {
        u0 u0VarG = g();
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = u0.f2481a;
            Object obj = atomicReferenceFieldUpdater.get(u0VarG);
            if (obj instanceof t0) {
                if (obj != this) {
                    return;
                }
                C0828c0 c0828c0 = v0.f2491g;
                while (!atomicReferenceFieldUpdater.compareAndSet(u0VarG, obj, c0828c0)) {
                    if (atomicReferenceFieldUpdater.get(u0VarG) != obj) {
                        break;
                    }
                }
                return;
            }
            if (!(obj instanceof InterfaceC0846l0) || ((InterfaceC0846l0) obj).getList() == null) {
                return;
            }
            while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = Jg.l.f4111a;
                Object obj2 = atomicReferenceFieldUpdater2.get(this);
                if (obj2 instanceof Jg.r) {
                    Jg.l lVar = ((Jg.r) obj2).f4122a;
                    return;
                }
                if (obj2 == this) {
                    return;
                }
                kotlin.jvm.internal.l.d(obj2, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
                Jg.l lVar2 = (Jg.l) obj2;
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3 = Jg.l.f4112c;
                Jg.r rVar = (Jg.r) atomicReferenceFieldUpdater3.get(lVar2);
                if (rVar == null) {
                    rVar = new Jg.r(lVar2);
                    atomicReferenceFieldUpdater3.set(lVar2, rVar);
                }
                while (!atomicReferenceFieldUpdater2.compareAndSet(this, obj2, rVar)) {
                    if (atomicReferenceFieldUpdater2.get(this) != obj2) {
                        break;
                    }
                }
                lVar2.c();
                return;
            }
        }
    }

    public final u0 g() {
        u0 u0Var = this.d;
        if (u0Var != null) {
            return u0Var;
        }
        kotlin.jvm.internal.l.n(be.e);
        throw null;
    }

    @Override // Eg.InterfaceC0846l0
    public final w0 getList() {
        return null;
    }

    public p0 getParent() {
        return g();
    }

    public abstract boolean h();

    public abstract void i(Throwable th2);

    @Override // Eg.InterfaceC0846l0
    public final boolean isActive() {
        return true;
    }

    @Override // Jg.l
    public final String toString() {
        return getClass().getSimpleName() + '@' + J.c(this) + "[job@" + J.c(g()) + ']';
    }
}
