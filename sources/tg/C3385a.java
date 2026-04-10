package tg;

import Bf.A;
import Bf.C0764q;
import Bf.EnumC0753f;
import Bf.InterfaceC0749b;
import Bf.InterfaceC0752e;
import Bf.InterfaceC0759l;
import Bf.U;
import Cf.h;
import Ef.C0809l;
import Ef.C0811n;
import Xe.w;
import ag.C1199f;
import java.util.List;
import kotlin.jvm.internal.l;
import rg.i0;
import rg.m0;

/* JADX INFO: renamed from: tg.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3385a extends C0811n {
    /* JADX WARN: Illegal instructions before constructor call */
    public C3385a(C1199f c1199f) {
        C3393i c3393i = C3393i.f28580a;
        C3387c c3387c = C3393i.b;
        A a10 = A.f1183c;
        EnumC0753f enumC0753f = EnumC0753f.f1212a;
        List list = w.f10168a;
        U.a aVar = U.f1202v;
        super(c3387c, c1199f, a10, enumC0753f, list, qg.c.e);
        C0809l c0809l = new C0809l(this, null, h.a.f1738a, true, InterfaceC0749b.a.f1208a, aVar);
        c0809l.N0(list, C0764q.d);
        String str = c0809l.getName().f10869a;
        l.e(str, "errorConstructor.name.toString()");
        C3389e c3389eA = C3393i.a(9, str, "");
        EnumC3392h enumC3392h = EnumC3392h.ERROR_CLASS;
        c0809l.f2383g = new C3390f(C3393i.d(enumC3392h, new String[0]), c3389eA, enumC3392h, list, false, new String[0]);
        C0(c3389eA, Jg.i.z(c0809l), c0809l);
    }

    @Override // Ef.AbstractC0799b
    /* JADX INFO: renamed from: B0 */
    public final InterfaceC0752e b(m0 substitutor) {
        l.f(substitutor, "substitutor");
        return this;
    }

    @Override // Ef.AbstractC0799b, Ef.E
    public final kg.i G(i0 i0Var, sg.g kotlinTypeRefiner) {
        l.f(kotlinTypeRefiner, "kotlinTypeRefiner");
        String str = getName().f10869a;
        l.e(str, "name.toString()");
        return C3393i.a(9, str, i0Var.toString());
    }

    @Override // Ef.AbstractC0799b, Bf.W
    public final InterfaceC0759l b(m0 substitutor) {
        l.f(substitutor, "substitutor");
        return this;
    }

    @Override // Ef.C0811n
    public final String toString() {
        String strB = getName().b();
        l.e(strB, "name.asString()");
        return strB;
    }
}
