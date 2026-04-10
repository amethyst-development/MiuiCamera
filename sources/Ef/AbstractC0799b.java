package Ef;

import Bf.InterfaceC0752e;
import Bf.InterfaceC0755h;
import Bf.InterfaceC0758k;
import Bf.InterfaceC0760m;
import ag.C1199f;
import hg.C2718b;
import java.util.Collections;
import java.util.List;
import lf.InterfaceC2906a;
import rg.i0;
import rg.m0;
import rg.o0;
import tg.C3390f;
import tg.C3393i;
import tg.EnumC3392h;

/* JADX INFO: renamed from: Ef.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC0799b extends E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C1199f f2332a;
    public final qg.i<rg.J> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final qg.i<kg.i> f2333c;
    public final qg.i<Bf.P> d;

    /* JADX INFO: renamed from: Ef.b$a */
    public class a implements InterfaceC2906a<rg.J> {
        public a() {
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public final rg.J invoke() {
            AbstractC0799b abstractC0799b = AbstractC0799b.this;
            kg.i iVarC = abstractC0799b.C();
            C0798a c0798a = new C0798a(this);
            C3390f c3390f = o0.f28029a;
            return C3393i.f(abstractC0799b) ? C3393i.c(EnumC3392h.UNABLE_TO_SUBSTITUTE_TYPE, abstractC0799b.toString()) : o0.m(abstractC0799b.i(), iVarC, c0798a);
        }
    }

    /* JADX INFO: renamed from: Ef.b$b, reason: collision with other inner class name */
    public class C0031b implements InterfaceC2906a<kg.i> {
        public C0031b() {
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public final kg.i invoke() {
            return new kg.g(AbstractC0799b.this.C());
        }
    }

    /* JADX INFO: renamed from: Ef.b$c */
    public class c implements InterfaceC2906a<Bf.P> {
        public c() {
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public final Bf.P invoke() {
            return new C0821y(AbstractC0799b.this);
        }
    }

    public AbstractC0799b(qg.l lVar, C1199f c1199f) {
        if (lVar == null) {
            z0(0);
            throw null;
        }
        if (c1199f == null) {
            z0(1);
            throw null;
        }
        this.f2332a = c1199f;
        this.b = lVar.e(new a());
        this.f2333c = lVar.e(new C0031b());
        this.d = lVar.e(new c());
    }

    public static /* synthetic */ void z0(int i10) {
        String str = (i10 == 2 || i10 == 3 || i10 == 4 || i10 == 5 || i10 == 6 || i10 == 9 || i10 == 12 || i10 == 14 || i10 == 16 || i10 == 17 || i10 == 19 || i10 == 20) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 2 || i10 == 3 || i10 == 4 || i10 == 5 || i10 == 6 || i10 == 9 || i10 == 12 || i10 == 14 || i10 == 16 || i10 == 17 || i10 == 19 || i10 == 20) ? 2 : 3];
        switch (i10) {
            case 1:
                objArr[0] = "name";
                break;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 9:
            case 12:
            case 14:
            case 16:
            case 17:
            case 19:
            case 20:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractClassDescriptor";
                break;
            case 7:
            case 13:
                objArr[0] = "typeArguments";
                break;
            case 8:
            case 11:
                objArr[0] = "kotlinTypeRefiner";
                break;
            case 10:
            case 15:
                objArr[0] = "typeSubstitution";
                break;
            case 18:
                objArr[0] = "substitutor";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        if (i10 == 2) {
            objArr[1] = "getName";
        } else if (i10 == 3) {
            objArr[1] = "getOriginal";
        } else if (i10 == 4) {
            objArr[1] = "getUnsubstitutedInnerClassesScope";
        } else if (i10 == 5) {
            objArr[1] = "getThisAsReceiverParameter";
        } else if (i10 == 6) {
            objArr[1] = "getContextReceivers";
        } else if (i10 == 9 || i10 == 12 || i10 == 14 || i10 == 16) {
            objArr[1] = "getMemberScope";
        } else if (i10 == 17) {
            objArr[1] = "getUnsubstitutedMemberScope";
        } else if (i10 == 19) {
            objArr[1] = "substitute";
        } else if (i10 != 20) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractClassDescriptor";
        } else {
            objArr[1] = "getDefaultType";
        }
        switch (i10) {
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 9:
            case 12:
            case 14:
            case 16:
            case 17:
            case 19:
            case 20:
                break;
            case 7:
            case 8:
            case 10:
            case 11:
            case 13:
            case 15:
                objArr[2] = "getMemberScope";
                break;
            case 18:
                objArr[2] = "substitute";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 2 && i10 != 3 && i10 != 4 && i10 != 5 && i10 != 6 && i10 != 9 && i10 != 12 && i10 != 14 && i10 != 16 && i10 != 17 && i10 != 19 && i10 != 20) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // Bf.InterfaceC0752e
    public kg.i B() {
        kg.i iVarInvoke = this.f2333c.invoke();
        if (iVarInvoke != null) {
            return iVarInvoke;
        }
        z0(4);
        throw null;
    }

    /* JADX DEBUG: Method merged with bridge method: b(Lrg/m0;)LBf/l; */
    @Override // Bf.W
    /* JADX INFO: renamed from: B0, reason: merged with bridge method [inline-methods] */
    public InterfaceC0752e b(m0 m0Var) {
        if (m0Var != null) {
            return m0Var.f28023a.e() ? this : new D(this, m0Var);
        }
        z0(18);
        throw null;
    }

    @Override // Bf.InterfaceC0752e
    public kg.i C() {
        kg.i iVarK0 = k0(C2718b.i(dg.i.d(this)));
        if (iVarK0 != null) {
            return iVarK0;
        }
        z0(17);
        throw null;
    }

    @Override // Ef.E
    public kg.i G(i0 i0Var, sg.g gVar) {
        if (gVar == null) {
            z0(11);
            throw null;
        }
        if (!i0Var.e()) {
            return new kg.p(k0(gVar), m0.e(i0Var));
        }
        kg.i iVarK0 = k0(gVar);
        if (iVarK0 != null) {
            return iVarK0;
        }
        z0(12);
        throw null;
    }

    @Override // Bf.InterfaceC0752e
    public final Bf.P S() {
        Bf.P pInvoke = this.d.invoke();
        if (pInvoke != null) {
            return pInvoke;
        }
        z0(5);
        throw null;
    }

    @Override // Bf.InterfaceC0752e
    public final kg.i U(i0 i0Var) {
        kg.i iVarG = G(i0Var, C2718b.i(dg.i.d(this)));
        if (iVarG != null) {
            return iVarG;
        }
        z0(16);
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // Ef.E, Bf.InterfaceC0752e, Bf.InterfaceC0758k
    public final InterfaceC0755h a() {
        return this;
    }

    @Override // Bf.InterfaceC0752e
    public List<Bf.P> f0() {
        List<Bf.P> listEmptyList = Collections.emptyList();
        if (listEmptyList != null) {
            return listEmptyList;
        }
        z0(6);
        throw null;
    }

    @Override // Bf.InterfaceC0758k
    public final C1199f getName() {
        C1199f c1199f = this.f2332a;
        if (c1199f != null) {
            return c1199f;
        }
        z0(2);
        throw null;
    }

    @Override // Bf.InterfaceC0752e, Bf.InterfaceC0755h
    public final rg.J m() {
        rg.J jInvoke = this.b.invoke();
        if (jInvoke != null) {
            return jInvoke;
        }
        z0(20);
        throw null;
    }

    @Override // Bf.InterfaceC0758k
    public final <R, D> R n0(InterfaceC0760m<R, D> interfaceC0760m, D d) {
        return (R) interfaceC0760m.b(this, d);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // Ef.E, Bf.InterfaceC0758k
    public final InterfaceC0758k a() {
        return this;
    }

    @Override // Ef.E, Bf.InterfaceC0752e, Bf.InterfaceC0758k
    public final InterfaceC0752e a() {
        return this;
    }
}
