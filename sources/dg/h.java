package dg;

import Bf.A;
import Bf.C0764q;
import Bf.C0766t;
import Bf.EnumC0753f;
import Bf.InterfaceC0748a;
import Bf.InterfaceC0749b;
import Bf.InterfaceC0752e;
import Bf.InterfaceC0767u;
import Bf.M;
import Bf.U;
import Cf.h;
import Ef.AbstractC0799b;
import Ef.C0809l;
import Ef.N;
import Ef.O;
import Ef.P;
import Ef.Q;
import Ef.S;
import Ef.Z;
import ag.C1199f;
import ag.C1200g;
import hg.C2718b;
import java.util.Collections;
import java.util.List;
import lg.C2918b;
import lg.C2919c;
import rg.AbstractC3250C;
import rg.C3251D;
import rg.Y;
import rg.a0;
import rg.h0;

/* JADX INFO: loaded from: classes6.dex */
public final class h {

    public static class a extends C0809l {
    }

    public static /* synthetic */ void a(int i10) {
        String str = (i10 == 12 || i10 == 23 || i10 == 25) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 12 || i10 == 23 || i10 == 25) ? 2 : 3];
        switch (i10) {
            case 1:
            case 4:
            case 8:
            case 14:
            case 16:
            case 18:
            case 31:
            case 33:
            case 35:
                objArr[0] = "annotations";
                break;
            case 2:
            case 5:
            case 9:
                objArr[0] = "parameterAnnotations";
                break;
            case 3:
            case 7:
            case 13:
            case 15:
            case 17:
            default:
                objArr[0] = "propertyDescriptor";
                break;
            case 6:
            case 11:
            case 19:
                objArr[0] = "sourceElement";
                break;
            case 10:
                objArr[0] = "visibility";
                break;
            case 12:
            case 23:
            case 25:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorFactory";
                break;
            case 20:
                objArr[0] = "containingClass";
                break;
            case 21:
                objArr[0] = "source";
                break;
            case 22:
            case 24:
            case 26:
                objArr[0] = "enumClass";
                break;
            case 27:
            case 28:
            case 29:
                objArr[0] = "descriptor";
                break;
            case 30:
            case 32:
            case 34:
                objArr[0] = "owner";
                break;
        }
        if (i10 == 12) {
            objArr[1] = "createSetter";
        } else if (i10 == 23) {
            objArr[1] = "createEnumValuesMethod";
        } else if (i10 != 25) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorFactory";
        } else {
            objArr[1] = "createEnumValueOfMethod";
        }
        switch (i10) {
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                objArr[2] = "createSetter";
                break;
            case 12:
            case 23:
            case 25:
                break;
            case 13:
            case 14:
                objArr[2] = "createDefaultGetter";
                break;
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                objArr[2] = "createGetter";
                break;
            case 20:
            case 21:
                objArr[2] = "createPrimaryConstructorForObject";
                break;
            case 22:
                objArr[2] = "createEnumValuesMethod";
                break;
            case 24:
                objArr[2] = "createEnumValueOfMethod";
                break;
            case 26:
                objArr[2] = "createEnumEntriesProperty";
                break;
            case 27:
                objArr[2] = "isEnumValuesMethod";
                break;
            case 28:
                objArr[2] = "isEnumValueOfMethod";
                break;
            case 29:
                objArr[2] = "isEnumSpecialMethod";
                break;
            case 30:
            case 31:
                objArr[2] = "createExtensionReceiverParameterForCallable";
                break;
            case 32:
            case 33:
                objArr[2] = "createContextReceiverParameterForCallable";
                break;
            case 34:
            case 35:
                objArr[2] = "createContextReceiverParameterForClass";
                break;
            default:
                objArr[2] = "createDefaultSetter";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 12 && i10 != 23 && i10 != 25) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public static Q b(InterfaceC0748a interfaceC0748a, AbstractC3250C abstractC3250C, C1199f c1199f, Cf.h hVar, int i10) {
        if (hVar == null) {
            a(33);
            throw null;
        }
        if (abstractC3250C == null) {
            return null;
        }
        C2918b c2918b = new C2918b(interfaceC0748a, abstractC3250C, c1199f, null);
        Cg.g gVar = C1200g.f10870a;
        return new Q(interfaceC0748a, c2918b, hVar, C1199f.f("_context_receiver_" + i10));
    }

    public static O c(M m4, Cf.h hVar) {
        return i(m4, hVar, true, m4.getSource());
    }

    public static P d(M m4, Cf.h hVar) {
        h.a.C0016a c0016a = h.a.f1738a;
        U source = m4.getSource();
        if (source != null) {
            return j(m4, hVar, c0016a, true, m4.getVisibility(), source);
        }
        a(6);
        throw null;
    }

    public static N e(AbstractC0799b abstractC0799b) {
        if (abstractC0799b == null) {
            a(26);
            throw null;
        }
        InterfaceC0752e interfaceC0752eA = C0766t.a(i.d(abstractC0799b), ag.i.f10891t);
        if (interfaceC0752eA == null) {
            return null;
        }
        h.a.C0016a c0016a = h.a.f1738a;
        A a10 = A.f1182a;
        C0764q.h hVar = C0764q.e;
        C1199f c1199f = yf.m.b;
        InterfaceC0749b.a aVar = InterfaceC0749b.a.d;
        N nD0 = N.D0(abstractC0799b, a10, hVar, false, c1199f, aVar, abstractC0799b.getSource());
        O o10 = new O(nD0, c0016a, a10, hVar, false, false, false, aVar, null, abstractC0799b.getSource());
        nD0.F0(o10, null, null, null);
        Y.b.getClass();
        Y attributes = Y.f27991c;
        a0 constructor = interfaceC0752eA.i();
        List arguments = Collections.singletonList(new h0(abstractC0799b.m()));
        int i10 = C3251D.f27974a;
        kotlin.jvm.internal.l.f(attributes, "attributes");
        kotlin.jvm.internal.l.f(constructor, "constructor");
        kotlin.jvm.internal.l.f(arguments, "arguments");
        nD0.H0(C3251D.e(attributes, constructor, arguments, false, null), Collections.emptyList(), null, null, Collections.emptyList());
        o10.E0(nD0.getReturnType());
        return nD0;
    }

    public static S f(AbstractC0799b abstractC0799b) {
        if (abstractC0799b == null) {
            a(24);
            throw null;
        }
        h.a.C0016a c0016a = h.a.f1738a;
        S sM0 = S.M0(abstractC0799b, yf.m.f30444c, InterfaceC0749b.a.d, abstractC0799b.getSource());
        return sM0.F0(null, null, Collections.emptyList(), Collections.emptyList(), Collections.singletonList(new Z(sM0, null, 0, c0016a, C1199f.f("value"), C2718b.e(abstractC0799b).u(), false, false, false, null, abstractC0799b.getSource())), abstractC0799b.m(), A.f1182a, C0764q.e);
    }

    public static S g(AbstractC0799b abstractC0799b) {
        if (abstractC0799b != null) {
            return S.M0(abstractC0799b, yf.m.f30443a, InterfaceC0749b.a.d, abstractC0799b.getSource()).F0(null, null, Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), C2718b.e(abstractC0799b).h(abstractC0799b.m()), A.f1182a, C0764q.e);
        }
        a(22);
        throw null;
    }

    public static Q h(InterfaceC0748a interfaceC0748a, AbstractC3250C abstractC3250C, Cf.h hVar) {
        if (abstractC3250C == null) {
            return null;
        }
        return new Q(interfaceC0748a, new C2919c(interfaceC0748a, abstractC3250C, null), hVar);
    }

    public static O i(M m4, Cf.h hVar, boolean z4, U u10) {
        if (hVar == null) {
            a(18);
            throw null;
        }
        if (u10 != null) {
            return new O(m4, hVar, m4.f(), m4.getVisibility(), z4, false, false, InterfaceC0749b.a.f1208a, null, u10);
        }
        a(19);
        throw null;
    }

    public static P j(M m4, Cf.h hVar, Cf.h hVar2, boolean z4, Bf.r rVar, U u10) {
        if (hVar == null) {
            a(8);
            throw null;
        }
        if (hVar2 == null) {
            a(9);
            throw null;
        }
        if (rVar == null) {
            a(10);
            throw null;
        }
        if (u10 == null) {
            a(11);
            throw null;
        }
        P p10 = new P(m4, hVar, m4.f(), rVar, z4, false, false, InterfaceC0749b.a.f1208a, null, u10);
        p10.f2310m = P.D0(p10, m4.getType(), hVar2);
        return p10;
    }

    public static boolean k(InterfaceC0767u interfaceC0767u) {
        return interfaceC0767u.getKind() == InterfaceC0749b.a.d && i.n(interfaceC0767u.d(), EnumC0753f.f1213c);
    }
}
