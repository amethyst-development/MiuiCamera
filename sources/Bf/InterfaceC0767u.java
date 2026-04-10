package Bf;

import Bf.InterfaceC0749b;
import ag.C1199f;
import java.util.List;
import rg.AbstractC3250C;
import rg.i0;
import rg.m0;

/* JADX INFO: renamed from: Bf.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public interface InterfaceC0767u extends InterfaceC0749b {

    /* JADX INFO: renamed from: Bf.u$a */
    public interface a<D extends InterfaceC0767u> {
        a<D> a(r rVar);

        a b(InterfaceC0751d interfaceC0751d);

        D build();

        a<D> c(i0 i0Var);

        a<D> d();

        a<D> e(A a10);

        a<D> f(Cf.h hVar);

        a<D> g(AbstractC3250C abstractC3250C);

        a h(InterfaceC0752e interfaceC0752e);

        a<D> i();

        a j();

        a<D> k(List<d0> list);

        a<D> l(P p10);

        a<D> m();

        a n();

        a o();

        a<D> p(C1199f c1199f);

        a<D> q(InterfaceC0749b.a aVar);

        a<D> r();
    }

    boolean O();

    a<? extends InterfaceC0767u> P();

    @Override // Bf.InterfaceC0749b, Bf.InterfaceC0748a, Bf.InterfaceC0758k
    InterfaceC0767u a();

    InterfaceC0767u b(m0 m0Var);

    boolean isInfix();

    boolean isInline();

    boolean isOperator();

    boolean isSuspend();

    boolean s();

    InterfaceC0767u t0();

    boolean y0();
}
