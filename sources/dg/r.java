package dg;

import Bf.Z;
import eg.C2272a;
import eg.InterfaceC2273b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.D;
import rg.AbstractC3275w;
import rg.C3251D;
import rg.C3270q;
import rg.C3274v;
import rg.J;
import rg.a0;
import rg.f0;
import rg.h0;
import rg.q0;
import sg.C3355c;
import sg.InterfaceC3354b;
import sg.d;
import sg.e;
import sg.g;
import tg.C3393i;
import tg.EnumC3392h;
import ug.C3426a;
import ug.EnumC3427b;
import ug.InterfaceC3428c;
import ug.InterfaceC3429d;
import ug.InterfaceC3430e;

/* JADX INFO: loaded from: classes6.dex */
public final class r implements InterfaceC3354b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f21540a;
    public final d.a b;

    public r(HashMap map, d.a equalityAxioms, g.a kotlinTypeRefiner, e.a kotlinTypePreparator) {
        kotlin.jvm.internal.l.f(equalityAxioms, "equalityAxioms");
        kotlin.jvm.internal.l.f(kotlinTypeRefiner, "kotlinTypeRefiner");
        kotlin.jvm.internal.l.f(kotlinTypePreparator, "kotlinTypePreparator");
        this.f21540a = map;
        this.b = equalityAxioms;
    }

    @Override // ug.m
    public final int A(ug.k kVar) {
        return InterfaceC3354b.a.Q(kVar);
    }

    @Override // ug.m
    public final boolean B(ug.h hVar) {
        kotlin.jvm.internal.l.f(hVar, "<this>");
        return InterfaceC3354b.a.F(z(hVar)) && !InterfaceC3354b.a.G(hVar);
    }

    @Override // ug.m
    public final int C(ug.j jVar) {
        return InterfaceC3354b.a.r(jVar);
    }

    @Override // ug.m
    public final boolean D(ug.h hVar) {
        kotlin.jvm.internal.l.f(hVar, "<this>");
        J jH = InterfaceC3354b.a.h(hVar);
        return (jH != null ? InterfaceC3354b.a.d(this, jH) : null) != null;
    }

    @Override // ug.m
    public final int E(ug.i iVar) {
        kotlin.jvm.internal.l.f(iVar, "<this>");
        if (iVar instanceof ug.h) {
            return InterfaceC3354b.a.b((ug.g) iVar);
        }
        if (iVar instanceof C3426a) {
            return ((C3426a) iVar).size();
        }
        throw new IllegalStateException(("unknown type argument list type: " + iVar + ", " + D.f23411a.b(iVar.getClass())).toString());
    }

    @Override // ug.n
    public final boolean F(ug.h hVar, ug.h hVar2) {
        return InterfaceC3354b.a.v(hVar, hVar2);
    }

    @Override // ug.m
    public final boolean G(ug.j jVar) {
        return InterfaceC3354b.a.J(jVar);
    }

    @Override // ug.m
    public final boolean H(ug.h hVar) {
        kotlin.jvm.internal.l.f(hVar, "<this>");
        return InterfaceC3354b.a.x(InterfaceC3354b.a.V(hVar));
    }

    @Override // ug.m
    public final boolean I(ug.k kVar) {
        return InterfaceC3354b.a.w(kVar);
    }

    @Override // ug.m
    public final void J(ug.h hVar, ug.k kVar) {
    }

    @Override // ug.m
    public final ug.g K(ug.g gVar) {
        return InterfaceC3354b.a.Z(this, gVar);
    }

    @Override // ug.m
    public final boolean L(ug.h hVar) {
        return InterfaceC3354b.a.L(hVar);
    }

    @Override // ug.m
    public final int M(ug.g gVar) {
        return InterfaceC3354b.a.b(gVar);
    }

    @Override // ug.m
    public final ug.l N(ug.k kVar, int i10) {
        return InterfaceC3354b.a.n(kVar, i10);
    }

    @Override // ug.m
    public final boolean O(ug.g gVar) {
        kotlin.jvm.internal.l.f(gVar, "<this>");
        return InterfaceC3354b.a.E(p(gVar)) != InterfaceC3354b.a.E(U(gVar));
    }

    @Override // ug.m
    public final ug.h P(ug.h hVar) {
        J jP;
        kotlin.jvm.internal.l.f(hVar, "<this>");
        C3270q c3270qE = InterfaceC3354b.a.e(hVar);
        return (c3270qE == null || (jP = InterfaceC3354b.a.P(c3270qE)) == null) ? hVar : jP;
    }

    @Override // ug.m
    public final ug.j Q(ug.i iVar, int i10) {
        kotlin.jvm.internal.l.f(iVar, "<this>");
        if (iVar instanceof ug.h) {
            return InterfaceC3354b.a.m((ug.g) iVar, i10);
        }
        if (iVar instanceof C3426a) {
            ug.j jVar = ((C3426a) iVar).get(i10);
            kotlin.jvm.internal.l.e(jVar, "get(index)");
            return jVar;
        }
        throw new IllegalStateException(("unknown type argument list type: " + iVar + ", " + D.f23411a.b(iVar.getClass())).toString());
    }

    @Override // ug.m
    public final J R(ug.h hVar) {
        return InterfaceC3354b.a.j(hVar);
    }

    @Override // ug.m
    public final q0 S(ug.g gVar) {
        return InterfaceC3354b.a.O(gVar);
    }

    @Override // ug.m
    public final Z T(ug.o oVar) {
        return InterfaceC3354b.a.p(oVar);
    }

    @Override // ug.m
    public final J U(ug.g gVar) {
        J jX;
        kotlin.jvm.internal.l.f(gVar, "<this>");
        AbstractC3275w abstractC3275wG = InterfaceC3354b.a.g(gVar);
        if (abstractC3275wG != null && (jX = InterfaceC3354b.a.X(abstractC3275wG)) != null) {
            return jX;
        }
        J jH = InterfaceC3354b.a.h(gVar);
        kotlin.jvm.internal.l.c(jH);
        return jH;
    }

    @Override // ug.m
    public final boolean V(ug.h hVar) {
        kotlin.jvm.internal.l.f(hVar, "<this>");
        return InterfaceC3354b.a.C(InterfaceC3354b.a.V(hVar));
    }

    @Override // ug.m
    public final EnumC3427b W(InterfaceC3428c interfaceC3428c) {
        return InterfaceC3354b.a.k(interfaceC3428c);
    }

    @Override // ug.m
    public final a0 X(ug.h hVar) {
        return InterfaceC3354b.a.V(hVar);
    }

    @Override // ug.m
    public final f0 Y(InterfaceC2273b interfaceC2273b) {
        return InterfaceC3354b.a.S(interfaceC2273b);
    }

    @Override // sg.InterfaceC3354b
    public final q0 Z(ug.h hVar, ug.h hVar2) {
        return InterfaceC3354b.a.l(this, hVar, hVar2);
    }

    @Override // ug.m
    public final sg.j a(InterfaceC3428c interfaceC3428c) {
        return InterfaceC3354b.a.W(interfaceC3428c);
    }

    @Override // ug.m
    public final J a0(InterfaceC3430e interfaceC3430e) {
        return InterfaceC3354b.a.M(interfaceC3430e);
    }

    @Override // ug.m
    public final boolean b(ug.l lVar, ug.k kVar) {
        return InterfaceC3354b.a.u(lVar, kVar);
    }

    @Override // ug.m
    public final Set b0(ug.h hVar) {
        return InterfaceC3354b.a.R(this, hVar);
    }

    @Override // ug.m
    public final J c(InterfaceC3429d interfaceC3429d) {
        return InterfaceC3354b.a.P(interfaceC3429d);
    }

    @Override // ug.m
    public final boolean c0(InterfaceC3428c receiver) {
        kotlin.jvm.internal.l.f(receiver, "$receiver");
        return receiver instanceof C2272a;
    }

    @Override // ug.m
    public final C3355c d(ug.h hVar) {
        return InterfaceC3354b.a.T(this, hVar);
    }

    @Override // ug.m
    public final q0 d0(ug.j jVar) {
        return InterfaceC3354b.a.o(jVar);
    }

    @Override // ug.m
    public final h0 e(ug.g gVar) {
        return InterfaceC3354b.a.i(gVar);
    }

    @Override // ug.m
    public final ug.j e0(ug.h hVar, int i10) {
        kotlin.jvm.internal.l.f(hVar, "<this>");
        if (i10 < 0 || i10 >= InterfaceC3354b.a.b(hVar)) {
            return null;
        }
        return InterfaceC3354b.a.m(hVar, i10);
    }

    @Override // ug.m
    public final q0 f(ArrayList arrayList) {
        J j10;
        int size = arrayList.size();
        if (size == 0) {
            throw new IllegalStateException("Expected some types");
        }
        if (size == 1) {
            return (q0) Xe.u.j0(arrayList);
        }
        ArrayList arrayList2 = new ArrayList(Xe.m.y(arrayList, 10));
        Iterator it = arrayList.iterator();
        boolean z4 = false;
        boolean z7 = false;
        while (it.hasNext()) {
            q0 q0Var = (q0) it.next();
            z4 = z4 || Eg.J.f(q0Var);
            if (q0Var instanceof J) {
                j10 = (J) q0Var;
            } else {
                if (!(q0Var instanceof AbstractC3275w)) {
                    throw new We.h();
                }
                if (C3274v.a(q0Var)) {
                    return q0Var;
                }
                j10 = ((AbstractC3275w) q0Var).b;
                z7 = true;
            }
            arrayList2.add(j10);
        }
        if (z4) {
            return C3393i.c(EnumC3392h.INTERSECTION_OF_ERROR_TYPES, arrayList.toString());
        }
        if (!z7) {
            return sg.q.f28371a.b(arrayList2);
        }
        ArrayList arrayList3 = new ArrayList(Xe.m.y(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList3.add(Ae.b.s((q0) it2.next()));
        }
        sg.q qVar = sg.q.f28371a;
        return C3251D.c(qVar.b(arrayList2), qVar.b(arrayList3));
    }

    @Override // ug.m
    public final boolean f0(ug.k kVar) {
        return InterfaceC3354b.a.x(kVar);
    }

    @Override // ug.m
    public final boolean g(ug.g receiver) {
        kotlin.jvm.internal.l.f(receiver, "$receiver");
        return receiver instanceof Sf.j;
    }

    @Override // ug.m
    public final C3270q g0(ug.h hVar) {
        return InterfaceC3354b.a.e(hVar);
    }

    @Override // ug.m
    public final J h(ug.g gVar) {
        return InterfaceC3354b.a.h(gVar);
    }

    @Override // ug.m
    public final boolean h0(ug.k kVar) {
        return InterfaceC3354b.a.z(kVar);
    }

    @Override // ug.m
    public final ug.i i(ug.h hVar) {
        return InterfaceC3354b.a.c(hVar);
    }

    @Override // ug.m
    public final boolean i0(ug.k kVar) {
        return InterfaceC3354b.a.D(kVar);
    }

    @Override // ug.m
    public final boolean j(ug.k c12, ug.k c22) {
        kotlin.jvm.internal.l.f(c12, "c1");
        kotlin.jvm.internal.l.f(c22, "c2");
        if (!(c12 instanceof a0)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (!(c22 instanceof a0)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (!InterfaceC3354b.a.a(c12, c22)) {
            a0 a0Var = (a0) c12;
            a0 a0Var2 = (a0) c22;
            if (!this.b.a(a0Var, a0Var2)) {
                HashMap map = this.f21540a;
                if (map != null) {
                    a0 a0Var3 = (a0) map.get(a0Var);
                    a0 a0Var4 = (a0) map.get(a0Var2);
                    if ((a0Var3 == null || !a0Var3.equals(a0Var2)) && (a0Var4 == null || !a0Var4.equals(a0Var))) {
                    }
                }
                return false;
            }
        }
        return true;
    }

    @Override // ug.m
    public final boolean j0(ug.k kVar) {
        return InterfaceC3354b.a.F(kVar);
    }

    @Override // ug.m
    public final boolean k(ug.h hVar) {
        return InterfaceC3354b.a.E(hVar);
    }

    @Override // ug.m
    public final boolean k0(InterfaceC3428c interfaceC3428c) {
        return InterfaceC3354b.a.I(interfaceC3428c);
    }

    @Override // ug.m
    public final boolean l(ug.k kVar) {
        return InterfaceC3354b.a.C(kVar);
    }

    @Override // ug.m
    public final q0 l0(InterfaceC3428c interfaceC3428c) {
        return InterfaceC3354b.a.N(interfaceC3428c);
    }

    @Override // ug.m
    public final boolean m(ug.g gVar) {
        kotlin.jvm.internal.l.f(gVar, "<this>");
        J jH = InterfaceC3354b.a.h(gVar);
        return (jH != null ? InterfaceC3354b.a.e(jH) : null) != null;
    }

    @Override // ug.m
    public final boolean n(ug.h hVar) {
        return InterfaceC3354b.a.K(hVar);
    }

    @Override // ug.m
    public final J o(InterfaceC3430e interfaceC3430e) {
        return InterfaceC3354b.a.X(interfaceC3430e);
    }

    @Override // ug.m
    public final J p(ug.g gVar) {
        J jM;
        kotlin.jvm.internal.l.f(gVar, "<this>");
        AbstractC3275w abstractC3275wG = InterfaceC3354b.a.g(gVar);
        if (abstractC3275wG != null && (jM = InterfaceC3354b.a.M(abstractC3275wG)) != null) {
            return jM;
        }
        J jH = InterfaceC3354b.a.h(gVar);
        kotlin.jvm.internal.l.c(jH);
        return jH;
    }

    @Override // ug.m
    public final int q(ug.l lVar) {
        return InterfaceC3354b.a.s(lVar);
    }

    @Override // ug.m
    public final InterfaceC3428c r(ug.h hVar) {
        return InterfaceC3354b.a.d(this, hVar);
    }

    @Override // ug.m
    public final boolean s(ug.g gVar) {
        kotlin.jvm.internal.l.f(gVar, "<this>");
        AbstractC3275w abstractC3275wG = InterfaceC3354b.a.g(gVar);
        return (abstractC3275wG != null ? InterfaceC3354b.a.f(abstractC3275wG) : null) != null;
    }

    @Override // ug.m
    public final J t(ug.h hVar, boolean z4) {
        return InterfaceC3354b.a.Y(hVar, z4);
    }

    @Override // ug.m
    public final boolean u(ug.k kVar) {
        return InterfaceC3354b.a.y(kVar);
    }

    @Override // ug.m
    public final ug.j v(ug.g gVar, int i10) {
        return InterfaceC3354b.a.m(gVar, i10);
    }

    @Override // ug.m
    public final Collection<ug.g> w(ug.k kVar) {
        return InterfaceC3354b.a.U(kVar);
    }

    @Override // ug.m
    public final boolean x(ug.h hVar) {
        return InterfaceC3354b.a.A(hVar);
    }

    @Override // ug.m
    public final AbstractC3275w y(ug.g gVar) {
        return InterfaceC3354b.a.g(gVar);
    }

    @Override // ug.m
    public final a0 z(ug.g gVar) {
        kotlin.jvm.internal.l.f(gVar, "<this>");
        J jH = InterfaceC3354b.a.h(gVar);
        if (jH == null) {
            jH = p(gVar);
        }
        return InterfaceC3354b.a.V(jH);
    }
}
