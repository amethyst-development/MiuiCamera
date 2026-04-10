package Eg;

import A.C0535a3;
import Eg.u0;
import af.InterfaceC1188e;
import bf.EnumC1371a;

/* JADX INFO: loaded from: classes6.dex */
public final class r<T> extends u0 implements InterfaceC0853q<T> {
    @Override // Eg.InterfaceC0853q
    public final boolean f(Throwable th2) {
        return U(new C0856u(th2, false));
    }

    @Override // Eg.M
    public final Object l(InterfaceC1188e<? super T> interfaceC1188e) {
        Object objB;
        while (true) {
            Object obj = u0.f2481a.get(this);
            if (obj instanceof InterfaceC0846l0) {
                if (d0(obj) >= 0) {
                    u0.a aVar = new u0.a(Ae.b.m(interfaceC1188e), this);
                    aVar.s();
                    aVar.v(new C0824a0(C0535a3.w(this, true, new A0(aVar))));
                    objB = aVar.q();
                    EnumC1371a enumC1371a = EnumC1371a.f11494a;
                    break;
                }
            } else {
                if (obj instanceof C0856u) {
                    throw ((C0856u) obj).f2480a;
                }
                objB = v0.b(obj);
            }
        }
        EnumC1371a enumC1371a2 = EnumC1371a.f11494a;
        return objB;
    }
}
