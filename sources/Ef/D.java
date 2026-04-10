package Ef;

import Bf.C0768v;
import Bf.EnumC0753f;
import Bf.InterfaceC0751d;
import Bf.InterfaceC0752e;
import Bf.InterfaceC0758k;
import Bf.InterfaceC0759l;
import Bf.InterfaceC0760m;
import ag.C1199f;
import hg.C2718b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import rg.AbstractC3250C;
import rg.C3251D;
import rg.C3264k;
import rg.C3266m;
import rg.Y;
import rg.f0;
import rg.i0;
import rg.m0;
import rg.o0;

/* JADX INFO: loaded from: classes6.dex */
public final class D extends E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final E f2252a;
    public final m0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public m0 f2253c;
    public ArrayList d;
    public ArrayList e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C3266m f2254f;

    public D(E e, m0 m0Var) {
        this.f2252a = e;
        this.b = m0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ void z0(int i10) {
        String str = (i10 == 2 || i10 == 3 || i10 == 5 || i10 == 6 || i10 == 8 || i10 == 10 || i10 == 13 || i10 == 23) ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[(i10 == 2 || i10 == 3 || i10 == 5 || i10 == 6 || i10 == 8 || i10 == 10 || i10 == 13 || i10 == 23) ? 3 : 2];
        if (i10 == 2) {
            objArr[0] = "typeArguments";
        } else if (i10 == 3) {
            objArr[0] = "kotlinTypeRefiner";
        } else if (i10 == 5) {
            objArr[0] = "typeSubstitution";
        } else if (i10 != 6) {
            if (i10 != 8) {
                if (i10 != 10) {
                    if (i10 != 13) {
                        if (i10 != 23) {
                            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/LazySubstitutingClassDescriptor";
                        } else {
                            objArr[0] = "substitutor";
                        }
                    }
                }
            }
        }
        switch (i10) {
            case 2:
            case 3:
            case 5:
            case 6:
            case 8:
            case 10:
            case 13:
            case 23:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/LazySubstitutingClassDescriptor";
                break;
            case 4:
            case 7:
            case 9:
            case 11:
                objArr[1] = "getMemberScope";
                break;
            case 12:
            case 14:
                objArr[1] = "getUnsubstitutedMemberScope";
                break;
            case 15:
                objArr[1] = "getStaticScope";
                break;
            case 16:
                objArr[1] = "getDefaultType";
                break;
            case 17:
                objArr[1] = "getContextReceivers";
                break;
            case 18:
                objArr[1] = "getConstructors";
                break;
            case 19:
                objArr[1] = "getAnnotations";
                break;
            case 20:
                objArr[1] = "getName";
                break;
            case 21:
                objArr[1] = "getOriginal";
                break;
            case 22:
                objArr[1] = "getContainingDeclaration";
                break;
            case 24:
                objArr[1] = "substitute";
                break;
            case 25:
                objArr[1] = "getKind";
                break;
            case 26:
                objArr[1] = "getModality";
                break;
            case 27:
                objArr[1] = "getVisibility";
                break;
            case 28:
                objArr[1] = "getUnsubstitutedInnerClassesScope";
                break;
            case 29:
                objArr[1] = "getSource";
                break;
            case 30:
                objArr[1] = "getDeclaredTypeParameters";
                break;
            case 31:
                objArr[1] = "getSealedSubclasses";
                break;
            default:
                objArr[1] = "getTypeConstructor";
                break;
        }
        if (i10 == 2 || i10 == 3 || i10 == 5 || i10 == 6 || i10 == 8 || i10 == 10) {
            objArr[2] = "getMemberScope";
        } else if (i10 == 13) {
            objArr[2] = "getUnsubstitutedMemberScope";
        } else if (i10 == 23) {
            objArr[2] = "substitute";
        }
        String str2 = String.format(str, objArr);
        if (i10 != 2 && i10 != 3 && i10 != 5 && i10 != 6 && i10 != 8 && i10 != 10 && i10 != 13 && i10 != 23) {
            throw new IllegalStateException(str2);
        }
        throw new IllegalArgumentException(str2);
    }

    @Override // Bf.InterfaceC0752e
    public final boolean A0() {
        return this.f2252a.A0();
    }

    @Override // Bf.InterfaceC0752e
    public final kg.i B() {
        kg.i iVarB = this.f2252a.B();
        if (iVarB != null) {
            return iVarB;
        }
        z0(28);
        throw null;
    }

    public final m0 B0() {
        if (this.f2253c == null) {
            m0 m0Var = this.b;
            if (m0Var.f28023a.e()) {
                this.f2253c = m0Var;
            } else {
                List<Bf.Z> parameters = this.f2252a.i().getParameters();
                this.d = new ArrayList(parameters.size());
                this.f2253c = E2.x.t(parameters, m0Var.g(), this, this.d);
                ArrayList arrayList = this.d;
                kotlin.jvm.internal.l.f(arrayList, "<this>");
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : arrayList) {
                    if (!((Bf.Z) obj).z()) {
                        arrayList2.add(obj);
                    }
                }
                this.e = arrayList2;
            }
        }
        return this.f2253c;
    }

    @Override // Bf.InterfaceC0752e
    public final kg.i C() {
        kg.i iVarK0 = k0(C2718b.i(dg.i.d(this.f2252a)));
        if (iVarK0 != null) {
            return iVarK0;
        }
        z0(12);
        throw null;
    }

    @Override // Ef.E
    public final kg.i G(i0 i0Var, sg.g gVar) {
        if (gVar == null) {
            z0(6);
            throw null;
        }
        kg.i iVarG = this.f2252a.G(i0Var, gVar);
        if (!this.b.f28023a.e()) {
            return new kg.p(iVarG, B0());
        }
        if (iVarG != null) {
            return iVarG;
        }
        z0(7);
        throw null;
    }

    @Override // Bf.InterfaceC0752e
    public final Bf.P S() {
        throw new UnsupportedOperationException();
    }

    @Override // Bf.InterfaceC0752e
    public final Collection<InterfaceC0752e> T() {
        Collection<InterfaceC0752e> collectionT = this.f2252a.T();
        if (collectionT != null) {
            return collectionT;
        }
        z0(31);
        throw null;
    }

    @Override // Bf.InterfaceC0752e
    public final kg.i U(i0 i0Var) {
        return G(i0Var, C2718b.i(dg.i.d(this)));
    }

    @Override // Bf.W
    public final InterfaceC0759l b(m0 m0Var) {
        if (m0Var != null) {
            return m0Var.f28023a.e() ? this : new D(this, m0.f(m0Var.g(), B0().g()));
        }
        z0(23);
        throw null;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: A */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // Bf.InterfaceC0752e
    public final Bf.b0<rg.J> c0() {
        Bf.b0<rg.J> b0VarC0 = this.f2252a.c0();
        if (b0VarC0 == null) {
            return null;
        }
        boolean z4 = b0VarC0 instanceof C0768v;
        m0 m0Var = this.b;
        if (z4) {
            C0768v c0768v = (C0768v) b0VarC0;
            rg.J j10 = (rg.J) c0768v.b;
            if (j10 != null && !m0Var.f28023a.e()) {
                j10 = (rg.J) B0().j(1, j10);
            }
            return new C0768v(c0768v.f1244a, j10);
        }
        if (!(b0VarC0 instanceof Bf.C)) {
            throw new We.h();
        }
        ArrayList<We.j> arrayList = ((Bf.C) b0VarC0).f1184a;
        ArrayList arrayList2 = new ArrayList(Xe.m.y(arrayList, 10));
        for (We.j jVar : arrayList) {
            C1199f c1199f = (C1199f) jVar.f9910a;
            rg.J j11 = (rg.J) ((ug.h) jVar.b);
            if (j11 != null && !m0Var.f28023a.e()) {
                j11 = (rg.J) B0().j(1, j11);
            }
            arrayList2.add(new We.j(c1199f, j11));
        }
        return new Bf.C(arrayList2);
    }

    @Override // Bf.InterfaceC0758k
    public final InterfaceC0758k d() {
        InterfaceC0758k interfaceC0758kD = this.f2252a.d();
        if (interfaceC0758kD != null) {
            return interfaceC0758kD;
        }
        z0(22);
        throw null;
    }

    @Override // Bf.InterfaceC0772z
    public final boolean e0() {
        return this.f2252a.e0();
    }

    @Override // Bf.InterfaceC0752e, Bf.InterfaceC0772z
    public final Bf.A f() {
        Bf.A aF = this.f2252a.f();
        if (aF != null) {
            return aF;
        }
        z0(26);
        throw null;
    }

    @Override // Bf.InterfaceC0752e
    public final List<Bf.P> f0() {
        List<Bf.P> listEmptyList = Collections.emptyList();
        if (listEmptyList != null) {
            return listEmptyList;
        }
        z0(17);
        throw null;
    }

    @Override // Bf.InterfaceC0752e
    public final boolean g0() {
        return this.f2252a.g0();
    }

    @Override // Cf.a
    public final Cf.h getAnnotations() {
        Cf.h annotations = this.f2252a.getAnnotations();
        if (annotations != null) {
            return annotations;
        }
        z0(19);
        throw null;
    }

    @Override // Bf.InterfaceC0752e
    public final Collection<InterfaceC0751d> getConstructors() {
        Collection<InterfaceC0751d> constructors = this.f2252a.getConstructors();
        ArrayList arrayList = new ArrayList(constructors.size());
        for (InterfaceC0751d interfaceC0751d : constructors) {
            arrayList.add(((InterfaceC0751d) interfaceC0751d.P().b(interfaceC0751d.a()).e(interfaceC0751d.f()).a(interfaceC0751d.getVisibility()).q(interfaceC0751d.getKind()).n().build()).b(B0()));
        }
        return arrayList;
    }

    @Override // Bf.InterfaceC0752e
    public final EnumC0753f getKind() {
        EnumC0753f kind = this.f2252a.getKind();
        if (kind != null) {
            return kind;
        }
        z0(25);
        throw null;
    }

    @Override // Bf.InterfaceC0758k
    public final C1199f getName() {
        C1199f name = this.f2252a.getName();
        if (name != null) {
            return name;
        }
        z0(20);
        throw null;
    }

    @Override // Bf.InterfaceC0761n
    public final Bf.U getSource() {
        return Bf.U.f1202v;
    }

    @Override // Bf.InterfaceC0752e, Bf.InterfaceC0762o, Bf.InterfaceC0772z
    public final Bf.r getVisibility() {
        Bf.r visibility = this.f2252a.getVisibility();
        if (visibility != null) {
            return visibility;
        }
        z0(27);
        throw null;
    }

    @Override // Bf.InterfaceC0755h
    public final rg.a0 i() {
        rg.a0 a0VarI = this.f2252a.i();
        if (this.b.f28023a.e()) {
            if (a0VarI != null) {
                return a0VarI;
            }
            z0(0);
            throw null;
        }
        if (this.f2254f == null) {
            m0 m0VarB0 = B0();
            Collection<AbstractC3250C> collectionG = a0VarI.g();
            ArrayList arrayList = new ArrayList(collectionG.size());
            Iterator<AbstractC3250C> it = collectionG.iterator();
            while (it.hasNext()) {
                arrayList.add(m0VarB0.j(1, it.next()));
            }
            this.f2254f = new C3266m(this, this.d, arrayList, qg.c.e);
        }
        C3266m c3266m = this.f2254f;
        if (c3266m != null) {
            return c3266m;
        }
        z0(1);
        throw null;
    }

    @Override // Bf.InterfaceC0752e
    public final boolean i0() {
        return this.f2252a.i0();
    }

    @Override // Bf.InterfaceC0772z
    public final boolean isExternal() {
        return this.f2252a.isExternal();
    }

    @Override // Bf.InterfaceC0752e
    public final boolean isInline() {
        return this.f2252a.isInline();
    }

    @Override // Ef.E
    public final kg.i k0(sg.g gVar) {
        if (gVar == null) {
            z0(13);
            throw null;
        }
        kg.i iVarK0 = this.f2252a.k0(gVar);
        if (!this.b.f28023a.e()) {
            return new kg.p(iVarK0, B0());
        }
        if (iVarK0 != null) {
            return iVarK0;
        }
        z0(14);
        throw null;
    }

    @Override // Bf.InterfaceC0752e
    public final boolean l0() {
        return this.f2252a.l0();
    }

    @Override // Bf.InterfaceC0752e, Bf.InterfaceC0755h
    public final rg.J m() {
        rg.Y yC;
        List<f0> listE = o0.e(i().getParameters());
        Cf.h annotations = getAnnotations();
        if (annotations.isEmpty()) {
            rg.Y.b.getClass();
            yC = rg.Y.f27991c;
        } else {
            Y.a aVar = rg.Y.b;
            List listQ = Bg.l.q(new C3264k(annotations));
            aVar.getClass();
            yC = Y.a.c(listQ);
        }
        return C3251D.f(listE, C(), yC, i(), false);
    }

    @Override // Bf.InterfaceC0772z
    public final boolean m0() {
        return this.f2252a.m0();
    }

    @Override // Bf.InterfaceC0752e, Bf.InterfaceC0756i
    public final List<Bf.Z> n() {
        B0();
        ArrayList arrayList = this.e;
        if (arrayList != null) {
            return arrayList;
        }
        z0(30);
        throw null;
    }

    @Override // Bf.InterfaceC0758k
    public final <R, D> R n0(InterfaceC0760m<R, D> interfaceC0760m, D d) {
        return (R) interfaceC0760m.b(this, d);
    }

    @Override // Bf.InterfaceC0752e
    public final kg.i o0() {
        kg.i iVarO0 = this.f2252a.o0();
        if (iVarO0 != null) {
            return iVarO0;
        }
        z0(15);
        throw null;
    }

    @Override // Bf.InterfaceC0752e
    public final InterfaceC0752e p0() {
        return this.f2252a.p0();
    }

    @Override // Bf.InterfaceC0756i
    public final boolean q() {
        return this.f2252a.q();
    }

    @Override // Bf.InterfaceC0752e
    public final InterfaceC0751d u() {
        return this.f2252a.u();
    }

    /* JADX DEBUG: Method merged with bridge method: a()LBf/h; */
    /* JADX DEBUG: Method merged with bridge method: a()LBf/k; */
    @Override // Ef.E, Bf.InterfaceC0758k
    public final InterfaceC0752e a() {
        InterfaceC0752e interfaceC0752eA = this.f2252a.a();
        if (interfaceC0752eA != null) {
            return interfaceC0752eA;
        }
        z0(21);
        throw null;
    }
}
