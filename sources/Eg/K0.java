package Eg;

import af.InterfaceC1188e;
import af.InterfaceC1189f;
import af.InterfaceC1191h;

/* JADX INFO: loaded from: classes6.dex */
public final class K0<T> extends Jg.t<T> {
    public final ThreadLocal<We.j<InterfaceC1191h, Object>> e;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    public K0(InterfaceC1188e interfaceC1188e, InterfaceC1191h interfaceC1191h) {
        L0 l02 = L0.f2436a;
        super(interfaceC1188e, interfaceC1191h.get(l02) == null ? interfaceC1191h.plus(l02) : interfaceC1191h);
        this.e = new ThreadLocal<>();
        if (interfaceC1188e.getContext().get(InterfaceC1189f.a.f10856a) instanceof C) {
            return;
        }
        Object objC = Jg.A.c(interfaceC1191h, null);
        Jg.A.a(interfaceC1191h, objC);
        l0(interfaceC1191h, objC);
    }

    @Override // Jg.t, Eg.u0
    public final void C(Object obj) {
        if (this.threadLocalIsSet) {
            We.j<InterfaceC1191h, Object> jVar = this.e.get();
            if (jVar != null) {
                Jg.A.a(jVar.f9910a, jVar.b);
            }
            this.e.remove();
        }
        Object objS = E2.x.s(obj);
        InterfaceC1188e<T> interfaceC1188e = this.d;
        InterfaceC1191h context = interfaceC1188e.getContext();
        Object objC = Jg.A.c(context, null);
        K0<?> k0C = objC != Jg.A.f4087a ? A.c(interfaceC1188e, context, objC) : null;
        try {
            this.d.resumeWith(objS);
            We.s sVar = We.s.f9920a;
        } finally {
            if (k0C == null || k0C.k0()) {
                Jg.A.a(context, objC);
            }
        }
    }

    public final boolean k0() {
        boolean z4 = this.threadLocalIsSet && this.e.get() == null;
        this.e.remove();
        return !z4;
    }

    public final void l0(InterfaceC1191h interfaceC1191h, Object obj) {
        this.threadLocalIsSet = true;
        this.e.set(new We.j<>(interfaceC1191h, obj));
    }
}
