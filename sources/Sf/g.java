package Sf;

import A3.s2;
import Bf.InterfaceC0752e;
import Bf.InterfaceC0755h;
import Bf.Z;
import Sf.x;
import ag.C1196c;
import ag.C1197d;
import hg.C2718b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import rg.AbstractC3250C;
import rg.AbstractC3275w;
import rg.C3251D;
import rg.I;
import rg.J;
import rg.Y;
import rg.a0;
import rg.f0;
import rg.g0;
import rg.o0;
import rg.q0;

/* JADX INFO: loaded from: classes6.dex */
public final class g {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final q0 f8429a;
        public final int b;

        public a(q0 q0Var, int i10) {
            this.f8429a = q0Var;
            this.b = i10;
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final J f8430a;
        public final int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f8431c;

        public b(J j10, int i10, boolean z4) {
            this.f8430a = j10;
            this.b = i10;
            this.f8431c = z4;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v10, resolved type: rg.J */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00d1  */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v26 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static b a(J j10, Sf.b bVar, int i10, v vVar, boolean z4, boolean z7) {
        InterfaceC0755h interfaceC0755hC;
        InterfaceC0752e interfaceC0752eA;
        Boolean bool;
        a0 a0VarD0;
        a aVar;
        g0 g0VarK;
        Sf.b bVar2 = bVar;
        ?? r42 = 0;
        v vVar2 = v.f8480c;
        boolean z10 = vVar != vVar2;
        boolean z11 = (z7 && z4) ? false : true;
        q0 q0Var = null;
        if ((z10 || !j10.B0().isEmpty()) && (interfaceC0755hC = j10.D0().c()) != null) {
            h hVar = (h) bVar2.invoke(Integer.valueOf(i10));
            f fVar = x.f8482a;
            if (vVar == vVar2 || !(interfaceC0755hC instanceof InterfaceC0752e)) {
                interfaceC0752eA = null;
            } else if (hVar.b == i.f8434a && vVar == v.f8479a) {
                InterfaceC0752e interfaceC0752e = (InterfaceC0752e) interfaceC0755hC;
                String str = Af.c.f923a;
                C1197d c1197dG = dg.i.g(interfaceC0752e);
                HashMap<C1197d, C1196c> map = Af.c.f929j;
                if (map.containsKey(c1197dG)) {
                    C1196c c1196c = map.get(dg.i.g(interfaceC0752e));
                    if (c1196c == null) {
                        throw new IllegalArgumentException("Given class " + interfaceC0752e + " is not a mutable collection");
                    }
                    interfaceC0752eA = C2718b.e(interfaceC0752e).i(c1196c);
                }
            } else if (hVar.b == i.b && vVar == v.b) {
                InterfaceC0752e interfaceC0752e2 = (InterfaceC0752e) interfaceC0755hC;
                String str2 = Af.c.f923a;
                if (Af.c.f930k.containsKey(dg.i.g(interfaceC0752e2))) {
                    interfaceC0752eA = Af.d.a(interfaceC0752e2);
                }
            }
            if (vVar == vVar2) {
                bool = null;
            } else {
                k kVar = hVar.f8432a;
                int i11 = kVar == null ? -1 : x.a.f8483a[kVar.ordinal()];
                if (i11 == 1) {
                    bool = Boolean.TRUE;
                } else if (i11 == 2) {
                    bool = Boolean.FALSE;
                }
            }
            if (interfaceC0752eA == null || (a0VarD0 = interfaceC0752eA.i()) == null) {
                a0VarD0 = j10.D0();
            }
            kotlin.jvm.internal.l.e(a0VarD0, "enhancedClassifier?.typeConstructor ?: constructor");
            int i12 = i10 + 1;
            List<f0> listB0 = j10.B0();
            List<Z> parameters = a0VarD0.getParameters();
            kotlin.jvm.internal.l.e(parameters, "typeConstructor.parameters");
            List<Z> list = parameters;
            Iterator<T> it = listB0.iterator();
            Iterator<T> it2 = list.iterator();
            ArrayList arrayList = new ArrayList(Math.min(Xe.m.y(listB0, 10), Xe.m.y(list, 10)));
            while (it.hasNext() && it2.hasNext()) {
                Object next = it.next();
                Z z12 = (Z) it2.next();
                f0 f0Var = (f0) next;
                if (!z11) {
                    aVar = new a(q0Var, r42);
                } else if (!f0Var.a()) {
                    aVar = b(f0Var.getType().G0(), bVar2, i12, z7);
                } else if (((h) bVar2.invoke(Integer.valueOf(i12))).f8432a == k.f8436a) {
                    q0 q0VarG0 = f0Var.getType().G0();
                    aVar = new a(C3251D.c(Ae.b.q(q0VarG0).H0(r42), Ae.b.s(q0VarG0).H0(true)), 1);
                } else {
                    aVar = new a(null, 1);
                }
                i12 += aVar.b;
                q0 q0Var2 = aVar.f8429a;
                if (q0Var2 != null) {
                    int iB = f0Var.b();
                    androidx.appcompat.widget.a.i(iB, "arg.projectionKind");
                    g0VarK = s2.f(q0Var2, iB, z12);
                } else if (interfaceC0752eA == null || f0Var.a()) {
                    g0VarK = interfaceC0752eA != null ? o0.k(z12) : null;
                } else {
                    AbstractC3250C type = f0Var.getType();
                    kotlin.jvm.internal.l.e(type, "arg.type");
                    int iB2 = f0Var.b();
                    androidx.appcompat.widget.a.i(iB2, "arg.projectionKind");
                    g0VarK = s2.f(type, iB2, z12);
                }
                arrayList.add(g0VarK);
                bVar2 = bVar;
                r42 = 0;
                q0Var = null;
            }
            int i13 = i12 - i10;
            if (interfaceC0752eA == null && bool == null) {
                if (!arrayList.isEmpty()) {
                    Iterator it3 = arrayList.iterator();
                    while (it3.hasNext()) {
                        if (((f0) it3.next()) == null) {
                        }
                    }
                }
                return new b(null, i13, false);
            }
            Cf.h annotations = j10.getAnnotations();
            f fVar2 = x.b;
            if (interfaceC0752eA == null) {
                fVar2 = null;
            }
            f fVar3 = x.f8482a;
            if (bool == null) {
                fVar3 = null;
            }
            ArrayList arrayListF = Xe.k.F(new Cf.h[]{annotations, fVar2, fVar3});
            int size = arrayListF.size();
            if (size == 0) {
                throw new IllegalStateException("At least one Annotations object expected");
            }
            Y yW = Bg.l.w(size != 1 ? new Cf.k((List<? extends Cf.h>) Xe.u.s0(arrayListF)) : (Cf.h) Xe.u.j0(arrayListF));
            List<f0> listB02 = j10.B0();
            Iterator it4 = arrayList.iterator();
            Iterator<T> it5 = listB02.iterator();
            ArrayList arrayList2 = new ArrayList(Math.min(Xe.m.y(arrayList, 10), Xe.m.y(listB02, 10)));
            while (it4.hasNext() && it5.hasNext()) {
                Object next2 = it4.next();
                f0 f0Var2 = (f0) it5.next();
                f0 f0Var3 = (f0) next2;
                if (f0Var3 != null) {
                    f0Var2 = f0Var3;
                }
                arrayList2.add(f0Var2);
            }
            J jE = C3251D.e(yW, a0VarD0, arrayList2, bool != null ? bool.booleanValue() : j10.E0(), null);
            if (hVar.f8433c) {
                jE = new j(jE);
            }
            return new b(jE, i13, bool != null && hVar.d);
        }
        return new b(null, 1, false);
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:31:0x0060 */
    public static a b(q0 q0Var, Sf.b bVar, int i10, boolean z4) {
        q0 q0VarC;
        q0 q0VarW = null;
        if (Eg.J.f(q0Var)) {
            return new a(null, 1);
        }
        if (!(q0Var instanceof AbstractC3275w)) {
            if (!(q0Var instanceof J)) {
                throw new We.h();
            }
            b bVarA = a((J) q0Var, bVar, i10, v.f8480c, false, z4);
            boolean z7 = bVarA.f8431c;
            q0 q0VarW2 = bVarA.f8430a;
            if (z7) {
                q0VarW2 = E2.x.w(q0Var, q0VarW2);
            }
            return new a(q0VarW2, bVarA.b);
        }
        boolean z10 = q0Var instanceof I;
        AbstractC3275w abstractC3275w = (AbstractC3275w) q0Var;
        b bVarA2 = a(abstractC3275w.b, bVar, i10, v.f8479a, z10, z4);
        b bVarA3 = a(abstractC3275w.f28034c, bVar, i10, v.b, z10, z4);
        J j10 = bVarA3.f8430a;
        J j11 = bVarA2.f8430a;
        if (j11 != null || j10 != null) {
            if (bVarA2.f8431c || bVarA3.f8431c) {
                if (j10 != null) {
                    if (j11 == null) {
                        j11 = j10;
                    }
                    q0VarC = C3251D.c(j11, j10);
                } else {
                    kotlin.jvm.internal.l.c(j11);
                    q0VarC = j11;
                }
                q0VarW = E2.x.w(q0Var, q0VarC);
            } else {
                J j12 = abstractC3275w.f28034c;
                J j13 = abstractC3275w.b;
                J j14 = j11;
                if (z10) {
                    J j15 = j11;
                    if (j11 == null) {
                        j15 = j13;
                    }
                    if (j10 == null) {
                        j10 = j12;
                    }
                    q0VarW = new Pf.h(j15, j10);
                } else {
                    if (j11 == null) {
                        j14 = j13;
                    }
                    if (j10 == null) {
                        j10 = j12;
                    }
                    q0VarW = C3251D.c(j14, j10);
                }
            }
        }
        return new a(q0VarW, bVarA2.b);
    }
}
