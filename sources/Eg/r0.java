package Eg;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes6.dex */
public class r0 extends u0 implements InterfaceC0854s {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f2477c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(p0 p0Var) {
        super(true);
        boolean z4 = true;
        R(p0Var);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = u0.b;
        InterfaceC0851o interfaceC0851o = (InterfaceC0851o) atomicReferenceFieldUpdater.get(this);
        C0852p c0852p = interfaceC0851o instanceof C0852p ? (C0852p) interfaceC0851o : null;
        if (c0852p == null) {
            z4 = false;
            break;
        }
        u0 u0VarG = c0852p.g();
        while (!u0VarG.M()) {
            InterfaceC0851o interfaceC0851o2 = (InterfaceC0851o) atomicReferenceFieldUpdater.get(u0VarG);
            C0852p c0852p2 = interfaceC0851o2 instanceof C0852p ? (C0852p) interfaceC0851o2 : null;
            if (c0852p2 == null) {
                z4 = false;
                break;
            }
            u0VarG = c0852p2.g();
        }
        this.f2477c = z4;
    }

    @Override // Eg.u0
    public final boolean M() {
        return this.f2477c;
    }

    @Override // Eg.u0
    public final boolean N() {
        return true;
    }
}
