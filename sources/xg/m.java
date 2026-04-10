package xg;

import A3.s2;
import Bf.B;
import Bf.C0766t;
import Bf.InterfaceC0752e;
import Bf.Z;
import Bf.d0;
import hg.C2718b;
import java.util.List;
import rg.AbstractC3250C;
import rg.C3251D;
import rg.J;
import rg.P;
import rg.Y;
import rg.o0;
import xg.f;
import yf.l;
import yf.m;

/* JADX INFO: loaded from: classes6.dex */
public final class m implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m f30166a = new m();

    @Override // xg.f
    public final String a(Mf.e eVar) {
        return f.a.a(this, eVar);
    }

    @Override // xg.f
    public final boolean b(Mf.e eVar) {
        J jD;
        d0 secondParameter = eVar.e().get(1);
        l.b bVar = yf.l.d;
        kotlin.jvm.internal.l.e(secondParameter, "secondParameter");
        B bJ = C2718b.j(secondParameter);
        bVar.getClass();
        InterfaceC0752e interfaceC0752eA = C0766t.a(bJ, m.a.f30471Q);
        if (interfaceC0752eA == null) {
            jD = null;
        } else {
            Y.b.getClass();
            Y y10 = Y.f27991c;
            List<Z> parameters = interfaceC0752eA.i().getParameters();
            kotlin.jvm.internal.l.e(parameters, "kPropertyClass.typeConstructor.parameters");
            Object objJ0 = Xe.u.j0(parameters);
            kotlin.jvm.internal.l.e(objJ0, "kPropertyClass.typeConstructor.parameters.single()");
            jD = C3251D.d(y10, interfaceC0752eA, Bg.l.q(new P((Z) objJ0)));
        }
        if (jD == null) {
            return false;
        }
        AbstractC3250C type = secondParameter.getType();
        kotlin.jvm.internal.l.e(type, "secondParameter.type");
        return s2.o(jD, o0.h(type, false));
    }

    @Override // xg.f
    public final String getDescription() {
        return "second parameter must be of type KProperty<*> or its supertype";
    }
}
