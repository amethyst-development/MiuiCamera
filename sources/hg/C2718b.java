package hg;

import Bf.B;
import Bf.E;
import Bf.InterfaceC0749b;
import Bf.InterfaceC0752e;
import Bf.InterfaceC0755h;
import Bf.InterfaceC0756i;
import Bf.InterfaceC0758k;
import Bf.InterfaceC0759l;
import Bf.L;
import Bf.M;
import Bf.d0;
import ag.C1195b;
import ag.C1196c;
import ag.C1197d;
import ag.C1199f;
import dg.i;
import java.util.List;
import kotlin.jvm.internal.C;
import kotlin.jvm.internal.D;
import kotlin.jvm.internal.j;
import lf.l;
import sf.InterfaceC3334f;
import sg.g;

/* JADX INFO: renamed from: hg.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C2718b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f22506a = 0;

    /* JADX INFO: renamed from: hg.b$a */
    public /* synthetic */ class a extends j implements l<d0, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f22507a = new a(1);

        @Override // kotlin.jvm.internal.AbstractC2856d, sf.InterfaceC3331c
        public final String getName() {
            return "declaresDefaultValue";
        }

        @Override // kotlin.jvm.internal.AbstractC2856d
        public final InterfaceC3334f getOwner() {
            return D.f23411a.b(d0.class);
        }

        @Override // kotlin.jvm.internal.AbstractC2856d
        public final String getSignature() {
            return "declaresDefaultValue()Z";
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.l
        public final Boolean invoke(d0 d0Var) {
            d0 p02 = d0Var;
            kotlin.jvm.internal.l.f(p02, "p0");
            return Boolean.valueOf(p02.M());
        }
    }

    static {
        C1199f.f("value");
    }

    public static final boolean a(d0 d0Var) {
        kotlin.jvm.internal.l.f(d0Var, "<this>");
        Boolean boolD = Ag.b.d(Bg.l.q(d0Var), C2717a.f22505a, a.f22507a);
        kotlin.jvm.internal.l.e(boolD, "ifAny(\n        listOf(th…eclaresDefaultValue\n    )");
        return boolD.booleanValue();
    }

    public static InterfaceC0749b b(InterfaceC0749b interfaceC0749b, l predicate) {
        kotlin.jvm.internal.l.f(interfaceC0749b, "<this>");
        kotlin.jvm.internal.l.f(predicate, "predicate");
        C c6 = new C();
        List listQ = Bg.l.q(interfaceC0749b);
        G0.a aVar = new G0.a();
        aVar.f2973a = false;
        return (InterfaceC0749b) Ag.b.b(listQ, aVar, new C2719c(c6, predicate));
    }

    public static final C1196c c(InterfaceC0759l interfaceC0759l) {
        kotlin.jvm.internal.l.f(interfaceC0759l, "<this>");
        C1197d c1197dH = h(interfaceC0759l);
        if (!c1197dH.d()) {
            c1197dH = null;
        }
        if (c1197dH != null) {
            return c1197dH.g();
        }
        return null;
    }

    public static final InterfaceC0752e d(Cf.c cVar) {
        kotlin.jvm.internal.l.f(cVar, "<this>");
        InterfaceC0755h interfaceC0755hC = cVar.getType().D0().c();
        if (interfaceC0755hC instanceof InterfaceC0752e) {
            return (InterfaceC0752e) interfaceC0755hC;
        }
        return null;
    }

    public static final yf.j e(InterfaceC0758k interfaceC0758k) {
        kotlin.jvm.internal.l.f(interfaceC0758k, "<this>");
        return j(interfaceC0758k).j();
    }

    public static final C1195b f(InterfaceC0755h interfaceC0755h) {
        InterfaceC0758k interfaceC0758kD;
        C1195b c1195bF;
        if (interfaceC0755h == null || (interfaceC0758kD = interfaceC0755h.d()) == null) {
            return null;
        }
        if (interfaceC0758kD instanceof E) {
            return new C1195b(((E) interfaceC0758kD).c(), interfaceC0755h.getName());
        }
        if (!(interfaceC0758kD instanceof InterfaceC0756i) || (c1195bF = f((InterfaceC0755h) interfaceC0758kD)) == null) {
            return null;
        }
        return c1195bF.d(interfaceC0755h.getName());
    }

    public static final C1196c g(InterfaceC0758k interfaceC0758k) {
        kotlin.jvm.internal.l.f(interfaceC0758k, "<this>");
        C1196c c1196cH = i.h(interfaceC0758k);
        if (c1196cH == null) {
            c1196cH = i.g(interfaceC0758k.d()).b(interfaceC0758k.getName()).g();
        }
        if (c1196cH != null) {
            return c1196cH;
        }
        i.a(4);
        throw null;
    }

    public static final C1197d h(InterfaceC0758k interfaceC0758k) {
        kotlin.jvm.internal.l.f(interfaceC0758k, "<this>");
        C1197d c1197dG = i.g(interfaceC0758k);
        kotlin.jvm.internal.l.e(c1197dG, "getFqName(this)");
        return c1197dG;
    }

    public static final g.a i(B b) {
        kotlin.jvm.internal.l.f(b, "<this>");
        return g.a.f28358a;
    }

    public static final B j(InterfaceC0758k interfaceC0758k) {
        kotlin.jvm.internal.l.f(interfaceC0758k, "<this>");
        B bD = i.d(interfaceC0758k);
        kotlin.jvm.internal.l.e(bD, "getContainingModule(this)");
        return bD;
    }

    public static final InterfaceC0749b k(InterfaceC0749b interfaceC0749b) {
        kotlin.jvm.internal.l.f(interfaceC0749b, "<this>");
        if (!(interfaceC0749b instanceof L)) {
            return interfaceC0749b;
        }
        M correspondingProperty = ((L) interfaceC0749b).d0();
        kotlin.jvm.internal.l.e(correspondingProperty, "correspondingProperty");
        return correspondingProperty;
    }
}
