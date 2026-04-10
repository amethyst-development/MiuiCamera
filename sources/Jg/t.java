package Jg;

import Eg.AbstractC0823a;
import af.InterfaceC1188e;
import af.InterfaceC1191h;
import cf.InterfaceC1447d;

/* JADX INFO: loaded from: classes6.dex */
public class t<T> extends AbstractC0823a<T> implements InterfaceC1447d {
    public final InterfaceC1188e<T> d;

    public t(InterfaceC1188e interfaceC1188e, InterfaceC1191h interfaceC1191h) {
        super(interfaceC1191h, true);
        this.d = interfaceC1188e;
    }

    @Override // Eg.u0
    public void B(Object obj) {
        g.a(Ae.b.m(this.d), E2.x.s(obj));
    }

    @Override // Eg.u0
    public void C(Object obj) {
        this.d.resumeWith(E2.x.s(obj));
    }

    @Override // Eg.u0
    public final boolean T() {
        return true;
    }

    @Override // cf.InterfaceC1447d
    public final InterfaceC1447d getCallerFrame() {
        InterfaceC1188e<T> interfaceC1188e = this.d;
        if (interfaceC1188e instanceof InterfaceC1447d) {
            return (InterfaceC1447d) interfaceC1188e;
        }
        return null;
    }
}
