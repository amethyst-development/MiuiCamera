package Ef;

import Bf.InterfaceC0755h;
import Bf.InterfaceC0758k;
import Bf.InterfaceC0760m;
import Bf.InterfaceC0761n;
import Bf.U;
import Bf.X;
import ag.C1199f;
import hg.C2718b;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import rg.AbstractC3250C;
import rg.AbstractC3261h;
import tg.C3393i;
import tg.EnumC3392h;

/* JADX INFO: renamed from: Ef.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC0808k extends AbstractC0814q implements Bf.Z {
    public final int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f2349f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f2350g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final qg.i<rg.a0> f2351h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final qg.i<rg.J> f2352i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final qg.l f2353j;

    /* JADX INFO: renamed from: Ef.k$a */
    public class a extends AbstractC3261h {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final X.a f2354c;
        public final /* synthetic */ AbstractC0808k d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC0808k abstractC0808k, qg.l lVar, X.a aVar) {
            super(lVar);
            if (lVar == null) {
                o(0);
                throw null;
            }
            this.d = abstractC0808k;
            this.f2354c = aVar;
        }

        public static /* synthetic */ void o(int i10) {
            String str = (i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4 || i10 == 5 || i10 == 8) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[(i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4 || i10 == 5 || i10 == 8) ? 2 : 3];
            switch (i10) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 8:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor$TypeParameterTypeConstructor";
                    break;
                case 6:
                    objArr[0] = "type";
                    break;
                case 7:
                    objArr[0] = "supertypes";
                    break;
                case 9:
                    objArr[0] = "classifier";
                    break;
                default:
                    objArr[0] = "storageManager";
                    break;
            }
            if (i10 == 1) {
                objArr[1] = "computeSupertypes";
            } else if (i10 == 2) {
                objArr[1] = "getParameters";
            } else if (i10 == 3) {
                objArr[1] = "getDeclarationDescriptor";
            } else if (i10 == 4) {
                objArr[1] = "getBuiltIns";
            } else if (i10 == 5) {
                objArr[1] = "getSupertypeLoopChecker";
            } else if (i10 != 8) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor$TypeParameterTypeConstructor";
            } else {
                objArr[1] = "processSupertypesWithoutCycles";
            }
            switch (i10) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 8:
                    break;
                case 6:
                    objArr[2] = "reportSupertypeLoopError";
                    break;
                case 7:
                    objArr[2] = "processSupertypesWithoutCycles";
                    break;
                case 9:
                    objArr[2] = "isSameClassifier";
                    break;
                default:
                    objArr[2] = "<init>";
                    break;
            }
            String str2 = String.format(str, objArr);
            if (i10 != 1 && i10 != 2 && i10 != 3 && i10 != 4 && i10 != 5 && i10 != 8) {
                throw new IllegalArgumentException(str2);
            }
            throw new IllegalStateException(str2);
        }

        @Override // rg.a0
        public final InterfaceC0755h c() {
            AbstractC0808k abstractC0808k = this.d;
            if (abstractC0808k != null) {
                return abstractC0808k;
            }
            o(3);
            throw null;
        }

        @Override // rg.a0
        public final boolean d() {
            return true;
        }

        @Override // rg.AbstractC3267n
        public final boolean e(InterfaceC0755h interfaceC0755h) {
            if (interfaceC0755h instanceof Bf.Z) {
                AbstractC0808k a10 = this.d;
                kotlin.jvm.internal.l.f(a10, "a");
                if (dg.g.f21525a.b(a10, (Bf.Z) interfaceC0755h, true, dg.f.f21524a)) {
                    return true;
                }
            }
            return false;
        }

        @Override // rg.AbstractC3261h
        public final Collection<AbstractC3250C> f() {
            List<AbstractC3250C> listD0 = this.d.D0();
            if (listD0 != null) {
                return listD0;
            }
            o(1);
            throw null;
        }

        @Override // rg.a0
        public final List<Bf.Z> getParameters() {
            List<Bf.Z> listEmptyList = Collections.emptyList();
            if (listEmptyList != null) {
                return listEmptyList;
            }
            o(2);
            throw null;
        }

        @Override // rg.AbstractC3261h
        public final AbstractC3250C h() {
            return C3393i.c(EnumC3392h.CYCLIC_UPPER_BOUNDS, new String[0]);
        }

        @Override // rg.a0
        public final yf.j j() {
            yf.j jVarE = C2718b.e(this.d);
            if (jVarE != null) {
                return jVarE;
            }
            o(4);
            throw null;
        }

        @Override // rg.AbstractC3261h
        public final Bf.X k() {
            X.a aVar = this.f2354c;
            if (aVar != null) {
                return aVar;
            }
            o(5);
            throw null;
        }

        @Override // rg.AbstractC3261h
        public final List<AbstractC3250C> m(List<AbstractC3250C> list) {
            List<AbstractC3250C> listB0 = this.d.B0(list);
            if (listB0 != null) {
                return listB0;
            }
            o(8);
            throw null;
        }

        @Override // rg.AbstractC3261h
        public final void n(AbstractC3250C abstractC3250C) {
            if (abstractC3250C != null) {
                this.d.C0(abstractC3250C);
            } else {
                o(6);
                throw null;
            }
        }

        public final String toString() {
            return this.d.getName().f10869a;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AbstractC0808k(qg.l lVar, InterfaceC0758k interfaceC0758k, Cf.h hVar, C1199f c1199f, int i10, boolean z4, int i11, X.a aVar) {
        U.a aVar2 = Bf.U.f1202v;
        if (lVar == null) {
            G(0);
            throw null;
        }
        if (interfaceC0758k == null) {
            G(1);
            throw null;
        }
        if (hVar == null) {
            G(2);
            throw null;
        }
        if (c1199f == null) {
            G(3);
            throw null;
        }
        if (i10 == 0) {
            G(4);
            throw null;
        }
        if (aVar == null) {
            G(6);
            throw null;
        }
        super(interfaceC0758k, hVar, c1199f, aVar2);
        this.e = i10;
        this.f2349f = z4;
        this.f2350g = i11;
        this.f2351h = lVar.e(new C0805h(this, lVar, aVar));
        this.f2352i = lVar.e(new C0807j(this, c1199f));
        this.f2353j = lVar;
    }

    public static /* synthetic */ void G(int i10) {
        String str;
        int i11;
        switch (i10) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 12:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i10) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
                i11 = 2;
                break;
            case 12:
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
                objArr[0] = "containingDeclaration";
                break;
            case 2:
                objArr[0] = "annotations";
                break;
            case 3:
                objArr[0] = "name";
                break;
            case 4:
                objArr[0] = "variance";
                break;
            case 5:
                objArr[0] = "source";
                break;
            case 6:
                objArr[0] = "supertypeLoopChecker";
                break;
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor";
                break;
            case 12:
                objArr[0] = "bounds";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        switch (i10) {
            case 7:
                objArr[1] = "getVariance";
                break;
            case 8:
                objArr[1] = "getUpperBounds";
                break;
            case 9:
                objArr[1] = "getTypeConstructor";
                break;
            case 10:
                objArr[1] = "getDefaultType";
                break;
            case 11:
                objArr[1] = "getOriginal";
                break;
            case 12:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor";
                break;
            case 13:
                objArr[1] = "processBoundsWithoutCycles";
                break;
            case 14:
                objArr[1] = "getStorageManager";
                break;
        }
        switch (i10) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
                break;
            case 12:
                objArr[2] = "processBoundsWithoutCycles";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i10) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
                throw new IllegalStateException(str2);
            case 12:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    public List<AbstractC3250C> B0(List<AbstractC3250C> list) {
        return list;
    }

    public abstract void C0(AbstractC3250C abstractC3250C);

    public abstract List<AbstractC3250C> D0();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // Ef.AbstractC0814q, Ef.AbstractC0813p, Bf.InterfaceC0758k
    public final InterfaceC0755h a() {
        return this;
    }

    @Override // Bf.Z
    public final qg.l a0() {
        qg.l lVar = this.f2353j;
        if (lVar != null) {
            return lVar;
        }
        G(14);
        throw null;
    }

    @Override // Bf.Z
    public final int getIndex() {
        return this.f2350g;
    }

    @Override // Bf.Z
    public final List<AbstractC3250C> getUpperBounds() {
        List<AbstractC3250C> listG = ((a) i()).g();
        if (listG != null) {
            return listG;
        }
        G(8);
        throw null;
    }

    @Override // Bf.Z, Bf.InterfaceC0755h
    public final rg.a0 i() {
        rg.a0 a0VarInvoke = this.f2351h.invoke();
        if (a0VarInvoke != null) {
            return a0VarInvoke;
        }
        G(9);
        throw null;
    }

    @Override // Bf.InterfaceC0755h
    public final rg.J m() {
        rg.J jInvoke = this.f2352i.invoke();
        if (jInvoke != null) {
            return jInvoke;
        }
        G(10);
        throw null;
    }

    @Override // Bf.InterfaceC0758k
    public final <R, D> R n0(InterfaceC0760m<R, D> interfaceC0760m, D d) {
        return (R) interfaceC0760m.c(this, d);
    }

    @Override // Bf.Z
    public final boolean p() {
        return this.f2349f;
    }

    @Override // Bf.Z
    public final int r() {
        int i10 = this.e;
        if (i10 != 0) {
            return i10;
        }
        G(7);
        throw null;
    }

    @Override // Bf.Z
    public final boolean z() {
        return false;
    }

    @Override // Ef.AbstractC0814q
    /* JADX INFO: renamed from: z0 */
    public final InterfaceC0761n a() {
        return this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // Ef.AbstractC0814q, Ef.AbstractC0813p, Bf.InterfaceC0758k
    public final InterfaceC0758k a() {
        return this;
    }

    @Override // Ef.AbstractC0814q, Ef.AbstractC0813p, Bf.InterfaceC0758k
    public final Bf.Z a() {
        return this;
    }
}
