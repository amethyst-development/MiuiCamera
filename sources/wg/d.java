package wg;

import A3.s2;
import Bf.Z;
import E2.x;
import We.h;
import We.j;
import Xe.m;
import Xe.u;
import eg.InterfaceC2273b;
import hg.C2718b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.l;
import rg.AbstractC3250C;
import rg.C3251D;
import rg.J;
import rg.a0;
import rg.f0;
import rg.h0;
import rg.k0;
import rg.m0;
import rg.o0;
import t.i;

/* JADX INFO: loaded from: classes6.dex */
public final class d {
    public static final C3604a<AbstractC3250C> a(AbstractC3250C type) {
        e eVar;
        l.f(type, "type");
        if (Ae.b.n(type)) {
            C3604a<AbstractC3250C> c3604aA = a(Ae.b.q(type));
            C3604a<AbstractC3250C> c3604aA2 = a(Ae.b.s(type));
            return new C3604a<>(x.k(C3251D.c(Ae.b.q(c3604aA.f29943a), Ae.b.s(c3604aA2.f29943a)), type), x.k(C3251D.c(Ae.b.q(c3604aA.b), Ae.b.s(c3604aA2.b)), type));
        }
        a0 a0VarD0 = type.D0();
        boolean z4 = true;
        if (type.D0() instanceof InterfaceC2273b) {
            l.d(a0VarD0, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.calls.inference.CapturedTypeConstructor");
            f0 f0VarB = ((InterfaceC2273b) a0VarD0).b();
            AbstractC3250C type2 = f0VarB.getType();
            l.e(type2, "typeProjection.type");
            AbstractC3250C abstractC3250CI = o0.i(type2, type.E0());
            int iA = i.a(f0VarB.b());
            if (iA == 1) {
                J jO = s2.i(type).o();
                l.e(jO, "type.builtIns.nullableAnyType");
                return new C3604a<>(abstractC3250CI, jO);
            }
            if (iA == 2) {
                return new C3604a<>(o0.i(s2.i(type).n(), type.E0()), abstractC3250CI);
            }
            throw new AssertionError("Only nontrivial projections should have been captured, not: " + f0VarB);
        }
        if (type.B0().isEmpty() || type.B0().size() != a0VarD0.getParameters().size()) {
            return new C3604a<>(type, type);
        }
        ArrayList<e> arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        List<f0> listB0 = type.B0();
        List<Z> parameters = a0VarD0.getParameters();
        l.e(parameters, "typeConstructor.parameters");
        for (j jVar : u.y0(listB0, parameters)) {
            f0 f0Var = (f0) jVar.f9910a;
            Z typeParameter = (Z) jVar.b;
            l.e(typeParameter, "typeParameter");
            int iR = typeParameter.r();
            if (iR == 0) {
                m0.a(35);
                throw null;
            }
            if (f0Var == null) {
                m0.a(36);
                throw null;
            }
            m0 m0Var = m0.b;
            int iA2 = i.a(f0Var.a() ? 3 : m0.b(iR, f0Var.b()));
            if (iA2 == 0) {
                AbstractC3250C type3 = f0Var.getType();
                l.e(type3, "type");
                AbstractC3250C type4 = f0Var.getType();
                l.e(type4, "type");
                eVar = new e(typeParameter, type3, type4);
            } else if (iA2 == 1) {
                AbstractC3250C type5 = f0Var.getType();
                l.e(type5, "type");
                J jO2 = C2718b.e(typeParameter).o();
                l.e(jO2, "typeParameter.builtIns.nullableAnyType");
                eVar = new e(typeParameter, type5, jO2);
            } else {
                if (iA2 != 2) {
                    throw new h();
                }
                J jN = C2718b.e(typeParameter).n();
                AbstractC3250C type6 = f0Var.getType();
                l.e(type6, "type");
                eVar = new e(typeParameter, jN, type6);
            }
            if (f0Var.a()) {
                arrayList.add(eVar);
                arrayList2.add(eVar);
            } else {
                C3604a<AbstractC3250C> c3604aA3 = a(eVar.b);
                AbstractC3250C abstractC3250C = c3604aA3.f29943a;
                AbstractC3250C abstractC3250C2 = c3604aA3.b;
                C3604a<AbstractC3250C> c3604aA4 = a(eVar.f29946c);
                AbstractC3250C abstractC3250C3 = c3604aA4.f29943a;
                AbstractC3250C abstractC3250C4 = c3604aA4.b;
                Z z7 = eVar.f29945a;
                e eVar2 = new e(z7, abstractC3250C2, abstractC3250C3);
                e eVar3 = new e(z7, abstractC3250C, abstractC3250C4);
                arrayList.add(eVar2);
                arrayList2.add(eVar3);
            }
        }
        if (arrayList.isEmpty()) {
            z4 = false;
        } else {
            for (e eVar4 : arrayList) {
                eVar4.getClass();
                if (!sg.d.f28356a.d(eVar4.b, eVar4.f29946c)) {
                    break;
                }
            }
            z4 = false;
        }
        return new C3604a<>(z4 ? s2.i(type).n() : b(type, arrayList), b(type, arrayList2));
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final AbstractC3250C b(AbstractC3250C abstractC3250C, ArrayList arrayList) {
        h0 h0Var;
        abstractC3250C.B0().size();
        arrayList.size();
        ArrayList arrayList2 = new ArrayList(m.y(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            e eVar = (e) it.next();
            eVar.getClass();
            sg.l lVar = sg.d.f28356a;
            AbstractC3250C abstractC3250C2 = eVar.b;
            AbstractC3250C abstractC3250C3 = eVar.f29946c;
            lVar.d(abstractC3250C2, abstractC3250C3);
            if (!l.a(abstractC3250C2, abstractC3250C3)) {
                Z z4 = eVar.f29945a;
                if (z4.r() == 2) {
                    h0Var = new h0(abstractC3250C2);
                } else {
                    if (yf.j.E(abstractC3250C2) && z4.r() != 2) {
                        h0Var = new h0(3 != z4.r() ? 3 : 1, abstractC3250C3);
                    } else {
                        if (abstractC3250C3 == null) {
                            yf.j.a(140);
                            throw null;
                        }
                        if (yf.j.x(abstractC3250C3) && abstractC3250C3.E0()) {
                            h0Var = new h0(2 == z4.r() ? 1 : 2, abstractC3250C2);
                        } else {
                            h0Var = new h0(3 != z4.r() ? 3 : 1, abstractC3250C3);
                        }
                    }
                }
            }
            arrayList2.add(h0Var);
        }
        return k0.c(abstractC3250C, arrayList2, null, 6);
    }
}
