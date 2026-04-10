package Pf;

import A3.C0671c2;
import A3.s2;
import Bf.InterfaceC0752e;
import Bf.InterfaceC0755h;
import Bf.Z;
import Bg.e;
import Cf.h;
import Eg.V;
import Hf.E;
import Nf.k;
import Rf.A;
import Rf.i;
import Rf.j;
import Rf.w;
import Rf.x;
import Xe.B;
import Xe.u;
import Xe.z;
import ag.C1195b;
import ag.C1196c;
import ag.C1197d;
import ag.C1199f;
import hg.C2718b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.l;
import rg.AbstractC3250C;
import rg.C3251D;
import rg.C3253F;
import rg.J;
import rg.Y;
import rg.a0;
import rg.d0;
import rg.f0;
import rg.g0;
import rg.h0;
import rg.n0;
import rg.o0;
import rg.q0;
import sf.InterfaceC3339k;
import tg.C3393i;
import tg.EnumC3392h;
import yf.m;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Nf.g f7942a;
    public final k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0671c2 f7943c;
    public final d0 d;

    public d(Nf.g c6, k typeParameterResolver) {
        l.f(c6, "c");
        l.f(typeParameterResolver, "typeParameterResolver");
        this.f7942a = c6;
        this.b = typeParameterResolver;
        C0671c2 c0671c2 = new C0671c2();
        this.f7943c = c0671c2;
        this.d = new d0(c0671c2);
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:165:0x0225 */
    /* JADX DEBUG: Type inference failed for r1v29. Raw type applied. Possible types: java.util.Iterator<T>, java.util.Iterator */
    /* JADX DEBUG: Type inference failed for r4v1. Raw type applied. Possible types: java.util.Iterator<T>, java.util.Iterator */
    /* JADX DEBUG: Type inference failed for r4v3. Raw type applied. Possible types: T */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:56:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01b0  */
    /* JADX WARN: Type inference failed for: r11v10, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r11v11, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r11v12, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r12v11, types: [We.f, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final J a(j jVar, a aVar, J j10) {
        Y yW;
        int i10;
        J j11;
        a0 a0VarI;
        boolean z4;
        ?? S02;
        Iterator it;
        List<Z> list;
        g0 h0Var;
        Object next;
        Iterator it2;
        f0 f0VarF;
        InterfaceC0752e interfaceC0752eB;
        int iR;
        a0 a0VarI2;
        a aVar2 = aVar;
        Nf.g c6 = this.f7942a;
        if (j10 == null || (yW = j10.C0()) == null) {
            yW = Bg.l.w(new Nf.e(c6, jVar, false));
        }
        Y y10 = yW;
        i iVarF = jVar.f();
        n0 n0Var = n0.f28027a;
        b bVar = b.f7939c;
        if (iVarF == null) {
            b(jVar);
            throw null;
        }
        boolean z7 = iVarF instanceof Rf.g;
        n0 n0Var2 = aVar2.f7935a;
        b bVar2 = aVar2.b;
        boolean z10 = aVar2.d;
        if (z7) {
            Rf.g gVar = (Rf.g) iVarF;
            C1196c c1196cC = gVar.c();
            if (z10 && c1196cC.equals(e.f7944a)) {
                yf.l lVar = c6.f5867a.f5852p;
                lVar.getClass();
                InterfaceC3339k<Object> property = yf.l.e[0];
                lVar.f30442c.getClass();
                l.f(property, "property");
                C1199f c1199fF = C1199f.f(Hg.g.d(property.getName()));
                InterfaceC0755h interfaceC0755hE = ((kg.i) lVar.b.getValue()).e(c1199fF, Jf.b.b);
                interfaceC0752eB = interfaceC0755hE instanceof InterfaceC0752e ? (InterfaceC0752e) interfaceC0755hE : null;
                if (interfaceC0752eB == null) {
                    interfaceC0752eB = lVar.f30441a.a(new C1195b(m.f30447h, c1199fF), Bg.l.q(1));
                }
            } else {
                interfaceC0752eB = Af.d.b(c1196cC, c6.f5867a.f5851o.d);
                if (interfaceC0752eB == null) {
                    interfaceC0752eB = null;
                } else {
                    String str = Af.c.f923a;
                    C1197d c1197dG = dg.i.g(interfaceC0752eB);
                    HashMap<C1197d, C1196c> map = Af.c.f930k;
                    if (map.containsKey(c1197dG)) {
                        if (bVar2 == bVar || n0Var2 == n0Var) {
                            i10 = 3;
                        } else {
                            w wVar = (w) u.d0(jVar.j());
                            A a10 = wVar instanceof A ? (A) wVar : null;
                            if (a10 != null && a10.s() != null && !a10.A()) {
                                C1197d c1197dG2 = dg.i.g(interfaceC0752eB);
                                String str2 = Af.c.f923a;
                                C1196c c1196c = map.get(c1197dG2);
                                if (c1196c == null) {
                                    throw new IllegalArgumentException("Given class " + interfaceC0752eB + " is not a read-only collection");
                                }
                                List<Z> parameters = C2718b.e(interfaceC0752eB).i(c1196c).i().getParameters();
                                l.e(parameters, "JavaToKotlinClassMapper.…ypeConstructor.parameters");
                                Z z11 = (Z) u.d0(parameters);
                                if (z11 != null && (iR = z11.r()) != 0) {
                                    i10 = 3;
                                    if (iR != 3) {
                                    }
                                }
                                if (interfaceC0752eB == null) {
                                    interfaceC0752eB = c6.f5867a.f5847k.h(gVar);
                                }
                                if (interfaceC0752eB != null || (a0VarI2 = interfaceC0752eB.i()) == null) {
                                    b(jVar);
                                    throw null;
                                }
                                a0VarI = a0VarI2;
                                j11 = null;
                            }
                        }
                        interfaceC0752eB = Af.d.a(interfaceC0752eB);
                        if (interfaceC0752eB == null) {
                        }
                        if (interfaceC0752eB != null) {
                        }
                        b(jVar);
                        throw null;
                    }
                }
            }
            i10 = 3;
            if (interfaceC0752eB == null) {
            }
            if (interfaceC0752eB != null) {
            }
            b(jVar);
            throw null;
        }
        i10 = 3;
        j11 = null;
        if (!(iVarF instanceof x)) {
            throw new IllegalStateException("Unknown classifier kind: " + iVarF);
        }
        Z zA = this.b.a((x) iVarF);
        a0VarI = zA != null ? zA.i() : null;
        if (a0VarI == null) {
            return j11;
        }
        boolean z12 = bVar2 == bVar ? false : (z10 || n0Var2 == n0Var) ? false : true;
        if (l.a(j10 != null ? j10.D0() : null, a0VarI) && !jVar.t() && z12) {
            return j10.H0(true);
        }
        if (jVar.t()) {
            z4 = true;
        } else {
            if (jVar.j().isEmpty()) {
                List<Z> parameters2 = a0VarI.getParameters();
                l.e(parameters2, "constructor.parameters");
                if (!parameters2.isEmpty()) {
                }
            }
            z4 = false;
        }
        List<Z> parameters3 = a0VarI.getParameters();
        l.e(parameters3, "constructor.parameters");
        if (z4) {
            List<Z> list2 = parameters3;
            S02 = new ArrayList(Xe.m.y(list2, 10));
            Iterator it3 = list2.iterator();
            while (it3.hasNext()) {
                Z z13 = (Z) it3.next();
                if (s2.l(z13, null, aVar2.e)) {
                    f0VarF = o0.l(z13, aVar2);
                    it2 = it3;
                } else {
                    it2 = it3;
                    f0VarF = this.f7943c.f(z13, a.a(aVar, null, jVar.t(), null, null, 59), this.d, new C3253F(c6.f5867a.f5840a, new c(this, z13, aVar, a0VarI, jVar)));
                }
                S02.add(f0VarF);
                aVar2 = aVar;
                it3 = it2;
            }
        } else if (parameters3.size() == jVar.j().size()) {
            Xe.A aX0 = u.x0(jVar.j());
            ArrayList arrayList = new ArrayList(Xe.m.y(aX0, 10));
            Iterator it4 = aX0.iterator();
            while (true) {
                B b = (B) it4;
                if (!b.f10149a.hasNext()) {
                    S02 = u.s0(arrayList);
                    break;
                }
                z zVar = (z) b.next();
                w wVar2 = (w) zVar.b;
                parameters3.size();
                Z parameter = parameters3.get(zVar.f10171a);
                n0 n0Var3 = n0.b;
                a aVarO = V.o(n0Var3, false, false, null, 7);
                l.e(parameter, "parameter");
                if (wVar2 instanceof A) {
                    A a11 = (A) wVar2;
                    E eS = a11.s();
                    int i11 = a11.A() ? i10 : 2;
                    if (eS == null || !(parameter.r() == 1 || i11 == parameter.r())) {
                        it = it4;
                        list = parameters3;
                        h0Var = o0.l(parameter, aVarO);
                    } else {
                        l.f(c6, "c");
                        if (a11.s() == null) {
                            throw new IllegalArgumentException("Nullability annotations on unbounded wildcards aren't supported");
                        }
                        Iterator<Cf.c> it5 = new Nf.e(c6, a11, false).iterator();
                        while (true) {
                            e.a aVar3 = (e.a) it5;
                            if (!aVar3.hasNext()) {
                                it = it4;
                                list = parameters3;
                                next = null;
                                break;
                            }
                            next = aVar3.next();
                            Cf.c cVar = (Cf.c) next;
                            C1196c[] c1196cArr = Kf.u.b;
                            it = it4;
                            int length = c1196cArr.length;
                            list = parameters3;
                            int i12 = 0;
                            while (i12 < length) {
                                int i13 = length;
                                Iterator<Cf.c> it6 = it5;
                                if (l.a(cVar.c(), c1196cArr[i12])) {
                                    break;
                                }
                                i12++;
                                length = i13;
                                it5 = it6;
                            }
                            it4 = it;
                            parameters3 = list;
                        }
                        Cf.c cVar2 = (Cf.c) next;
                        AbstractC3250C abstractC3250CD = d(eS, V.o(n0Var3, false, false, null, 7));
                        if (cVar2 != null) {
                            ArrayList arrayListF0 = u.f0(abstractC3250CD.getAnnotations(), cVar2);
                            abstractC3250CD = s2.r(abstractC3250CD, arrayListF0.isEmpty() ? h.a.f1738a : new Cf.i(arrayListF0));
                        }
                        h0Var = s2.f(abstractC3250CD, i11, parameter);
                    }
                } else {
                    it = it4;
                    list = parameters3;
                    h0Var = new h0(1, d(wVar2, aVarO));
                }
                arrayList.add(h0Var);
                it4 = it;
                parameters3 = list;
                i10 = 3;
            }
        } else {
            List<Z> list3 = parameters3;
            ArrayList arrayList2 = new ArrayList(Xe.m.y(list3, 10));
            for (Z z14 : list3) {
                EnumC3392h enumC3392h = EnumC3392h.MISSED_TYPE_ARGUMENT_FOR_TYPE_PARAMETER;
                String strB = z14.getName().b();
                l.e(strB, "p.name.asString()");
                arrayList2.add(new h0(1, C3393i.c(enumC3392h, strB)));
            }
            S02 = u.s0(arrayList2);
        }
        return C3251D.e(y10, a0VarI, S02, z12, null);
    }

    public final a0 b(j jVar) {
        jVar.n();
        throw null;
    }

    public final q0 c(Rf.f arrayType, a aVar, boolean z4) {
        l.f(arrayType, "arrayType");
        w wVarX = arrayType.x();
        Rf.u uVar = wVarX instanceof Rf.u ? (Rf.u) wVarX : null;
        yf.k type = uVar != null ? uVar.getType() : null;
        Nf.g gVar = this.f7942a;
        Nf.e eVar = new Nf.e(gVar, arrayType, true);
        Nf.c cVar = gVar.f5867a;
        boolean z7 = aVar.d;
        if (type == null) {
            AbstractC3250C abstractC3250CD = d(wVarX, V.o(n0.b, z7, false, null, 6));
            if (z7) {
                return cVar.f5851o.d.g(z4 ? 3 : 1, abstractC3250CD, eVar);
            }
            return C3251D.c(cVar.f5851o.d.g(1, abstractC3250CD, eVar), cVar.f5851o.d.g(3, abstractC3250CD, eVar).H0(true));
        }
        J jQ = cVar.f5851o.d.q(type);
        AbstractC3250C abstractC3250CR = s2.r(jQ, new Cf.k(jQ.getAnnotations(), eVar));
        l.d(abstractC3250CR, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        J j10 = (J) abstractC3250CR;
        return z7 ? j10 : C3251D.c(j10, j10.H0(true));
    }

    public final AbstractC3250C d(w wVar, a aVar) {
        J jA;
        boolean z4 = wVar instanceof Rf.u;
        Nf.g gVar = this.f7942a;
        if (z4) {
            yf.k type = ((Rf.u) wVar).getType();
            return type != null ? gVar.f5867a.f5851o.d.s(type) : gVar.f5867a.f5851o.d.w();
        }
        boolean z7 = false;
        if (!(wVar instanceof j)) {
            if (wVar instanceof Rf.f) {
                return c((Rf.f) wVar, aVar, false);
            }
            if (wVar instanceof A) {
                E eS = ((A) wVar).s();
                return eS != null ? d(eS, aVar) : gVar.f5867a.f5851o.d.m();
            }
            if (wVar == null) {
                return gVar.f5867a.f5851o.d.m();
            }
            throw new UnsupportedOperationException("Unsupported type: " + wVar);
        }
        j jVar = (j) wVar;
        if (!aVar.d) {
            if (aVar.f7935a != n0.f28027a) {
                z7 = true;
            }
        }
        boolean zT = jVar.t();
        EnumC3392h enumC3392h = EnumC3392h.UNRESOLVED_JAVA_CLASS;
        if (!zT && !z7) {
            J jA2 = a(jVar, aVar, null);
            return jA2 != null ? jA2 : C3393i.c(enumC3392h, jVar.m());
        }
        J jA3 = a(jVar, a.a(aVar, b.f7939c, false, null, null, 61), null);
        if (jA3 != null && (jA = a(jVar, a.a(aVar, b.b, false, null, null, 61), jA3)) != null) {
            return zT ? new h(jA3, jA) : C3251D.c(jA3, jA);
        }
        return C3393i.c(enumC3392h, jVar.m());
    }
}
