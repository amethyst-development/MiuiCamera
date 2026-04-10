package Ef;

import Bf.AbstractC0763p;
import Bf.InterfaceC0749b;
import Bf.InterfaceC0751d;
import Bf.InterfaceC0752e;
import Bf.InterfaceC0757j;
import Bf.InterfaceC0758k;
import Bf.InterfaceC0760m;
import Bf.InterfaceC0767u;
import ag.C1199f;
import ag.C1201h;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import rg.m0;

/* JADX INFO: renamed from: Ef.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public class C0809l extends AbstractC0820x implements InterfaceC0751d {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final boolean f2355c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0809l(InterfaceC0752e interfaceC0752e, InterfaceC0757j interfaceC0757j, Cf.h hVar, boolean z4, InterfaceC0749b.a aVar, Bf.U u10) {
        super(aVar, interfaceC0752e, interfaceC0757j, u10, hVar, C1201h.e);
        if (interfaceC0752e == null) {
            G(0);
            throw null;
        }
        if (hVar == null) {
            G(1);
            throw null;
        }
        if (aVar == null) {
            G(2);
            throw null;
        }
        if (u10 == null) {
            G(3);
            throw null;
        }
        this.f2355c0 = z4;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x000e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ void G(int i10) {
        String str;
        int i11;
        if (i10 != 21 && i10 != 27) {
            switch (i10) {
                case 15:
                case 16:
                case 17:
                case 18:
                case 19:
                    break;
                default:
                    str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i10 != 21 && i10 != 27) {
            switch (i10) {
                case 15:
                case 16:
                case 17:
                case 18:
                case 19:
                    i11 = 2;
                    break;
                default:
                    i11 = 3;
                    break;
            }
        } else {
            i11 = 2;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
            case 5:
            case 8:
            case 25:
                objArr[0] = "annotations";
                break;
            case 2:
            case 24:
                objArr[0] = "kind";
                break;
            case 3:
            case 6:
            case 9:
            case 26:
                objArr[0] = "source";
                break;
            case 4:
            case 7:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 10:
            case 13:
                objArr[0] = "unsubstitutedValueParameters";
                break;
            case 11:
            case 14:
                objArr[0] = "visibility";
                break;
            case 12:
                objArr[0] = "typeParameterDescriptors";
                break;
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 21:
            case 27:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassConstructorDescriptorImpl";
                break;
            case 20:
                objArr[0] = "originalSubstitutor";
                break;
            case 22:
                objArr[0] = "overriddenDescriptors";
                break;
            case 23:
                objArr[0] = "newOwner";
                break;
        }
        if (i10 == 21) {
            objArr[1] = "getOverriddenDescriptors";
        } else if (i10 != 27) {
            switch (i10) {
                case 15:
                case 16:
                    objArr[1] = "calculateContextReceiverParameters";
                    break;
                case 17:
                    objArr[1] = "getContainingDeclaration";
                    break;
                case 18:
                    objArr[1] = "getConstructedClass";
                    break;
                case 19:
                    objArr[1] = "getOriginal";
                    break;
                default:
                    objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassConstructorDescriptorImpl";
                    break;
            }
        } else {
            objArr[1] = "copy";
        }
        switch (i10) {
            case 4:
            case 5:
            case 6:
                objArr[2] = "create";
                break;
            case 7:
            case 8:
            case 9:
                objArr[2] = "createSynthesized";
                break;
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
                objArr[2] = "initialize";
                break;
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 21:
            case 27:
                break;
            case 20:
                objArr[2] = "substitute";
                break;
            case 22:
                objArr[2] = "setOverriddenDescriptors";
                break;
            case 23:
            case 24:
            case 25:
            case 26:
                objArr[2] = "createSubstitutedCopy";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 21 && i10 != 27) {
            switch (i10) {
                case 15:
                case 16:
                case 17:
                case 18:
                case 19:
                    break;
                default:
                    throw new IllegalArgumentException(str2);
            }
        }
        throw new IllegalStateException(str2);
    }

    @Override // Ef.AbstractC0820x
    /* JADX INFO: renamed from: B0 */
    public final InterfaceC0767u I(InterfaceC0752e interfaceC0752e, Bf.A a10, AbstractC0763p abstractC0763p) {
        return (InterfaceC0751d) super.I(interfaceC0752e, a10, abstractC0763p);
    }

    @Override // Bf.InterfaceC0757j
    public final InterfaceC0752e E() {
        InterfaceC0752e interfaceC0752eD = d();
        if (interfaceC0752eD != null) {
            return interfaceC0752eD;
        }
        G(18);
        throw null;
    }

    @Override // Ef.AbstractC0820x, Bf.InterfaceC0749b
    public final InterfaceC0749b I(InterfaceC0752e interfaceC0752e, Bf.A a10, AbstractC0763p abstractC0763p) {
        return (InterfaceC0751d) super.I(interfaceC0752e, a10, abstractC0763p);
    }

    /* JADX DEBUG: Method merged with bridge method: C0(LBf/b$a;LBf/k;LBf/u;LBf/U;LCf/h;Lag/f;)LEf/x; */
    @Override // Ef.AbstractC0820x
    /* JADX INFO: renamed from: L0, reason: merged with bridge method [inline-methods] */
    public C0809l C0(InterfaceC0749b.a aVar, InterfaceC0758k interfaceC0758k, InterfaceC0767u interfaceC0767u, Bf.U u10, Cf.h hVar, C1199f c1199f) {
        if (interfaceC0758k == null) {
            G(23);
            throw null;
        }
        if (aVar == null) {
            G(24);
            throw null;
        }
        if (hVar == null) {
            G(25);
            throw null;
        }
        InterfaceC0749b.a aVar2 = InterfaceC0749b.a.f1208a;
        if (aVar == aVar2 || aVar == InterfaceC0749b.a.d) {
            return new C0809l((InterfaceC0752e) interfaceC0758k, this, hVar, this.f2355c0, aVar2, u10);
        }
        throw new IllegalStateException("Attempt at creating a constructor that is not a declaration: \ncopy from: " + this + "\nnewOwner: " + interfaceC0758k + "\nkind: " + aVar);
    }

    /* JADX DEBUG: Method merged with bridge method: d()LBf/i; */
    /* JADX DEBUG: Method merged with bridge method: d()LBf/k; */
    @Override // Ef.AbstractC0814q, Bf.InterfaceC0758k
    /* JADX INFO: renamed from: M0, reason: merged with bridge method [inline-methods] */
    public final InterfaceC0752e d() {
        InterfaceC0752e interfaceC0752e = (InterfaceC0752e) super.d();
        if (interfaceC0752e != null) {
            return interfaceC0752e;
        }
        G(17);
        throw null;
    }

    @Override // Ef.AbstractC0820x, Bf.InterfaceC0749b
    public final void N(Collection<? extends InterfaceC0749b> collection) {
        if (collection != null) {
            return;
        }
        G(22);
        throw null;
    }

    public final void N0(List list, Bf.r rVar) {
        if (list == null) {
            G(13);
            throw null;
        }
        if (rVar != null) {
            O0(list, rVar, d().n());
        } else {
            G(14);
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void O0(List list, Bf.r rVar, List list2) {
        Bf.P pS;
        List<Bf.P> listEmptyList;
        if (list == null) {
            G(10);
            throw null;
        }
        if (rVar == null) {
            G(11);
            throw null;
        }
        if (list2 == null) {
            G(12);
            throw null;
        }
        InterfaceC0752e interfaceC0752eD = d();
        if (interfaceC0752eD.q()) {
            InterfaceC0758k interfaceC0758kD = interfaceC0752eD.d();
            pS = interfaceC0758kD instanceof InterfaceC0752e ? ((InterfaceC0752e) interfaceC0758kD).S() : null;
        }
        InterfaceC0752e interfaceC0752eD2 = d();
        if (interfaceC0752eD2.f0().isEmpty()) {
            listEmptyList = Collections.emptyList();
            if (listEmptyList == null) {
                G(16);
                throw null;
            }
        } else {
            listEmptyList = interfaceC0752eD2.f0();
            if (listEmptyList == null) {
                G(15);
                throw null;
            }
        }
        F0(null, pS, listEmptyList, list2, list, null, Bf.A.f1182a, rVar);
    }

    @Override // Bf.InterfaceC0757j
    public final boolean h0() {
        return this.f2355c0;
    }

    @Override // Ef.AbstractC0820x, Bf.InterfaceC0749b, Bf.InterfaceC0748a
    public final Collection<? extends InterfaceC0767u> k() {
        Set setEmptySet = Collections.emptySet();
        if (setEmptySet != null) {
            return setEmptySet;
        }
        G(21);
        throw null;
    }

    @Override // Ef.AbstractC0820x, Bf.InterfaceC0758k
    public final <R, D> R n0(InterfaceC0760m<R, D> interfaceC0760m, D d) {
        return (R) interfaceC0760m.l(this, d);
    }

    /* JADX DEBUG: Method merged with bridge method: b(Lrg/m0;)LBf/j; */
    /* JADX DEBUG: Method merged with bridge method: b(Lrg/m0;)LBf/l; */
    /* JADX DEBUG: Method merged with bridge method: b(Lrg/m0;)LBf/u; */
    @Override // Ef.AbstractC0820x, Bf.InterfaceC0767u, Bf.W
    public final InterfaceC0751d b(m0 m0Var) {
        if (m0Var != null) {
            return (InterfaceC0751d) super.b(m0Var);
        }
        G(20);
        throw null;
    }

    /* JADX DEBUG: Method merged with bridge method: a()LBf/a; */
    /* JADX DEBUG: Method merged with bridge method: a()LBf/b; */
    /* JADX DEBUG: Method merged with bridge method: a()LBf/k; */
    /* JADX DEBUG: Method merged with bridge method: a()LBf/u; */
    /* JADX DEBUG: Method merged with bridge method: z0()LBf/n; */
    @Override // Ef.AbstractC0820x, Ef.AbstractC0814q
    public final InterfaceC0751d a() {
        InterfaceC0751d interfaceC0751d = (InterfaceC0751d) super.a();
        if (interfaceC0751d != null) {
            return interfaceC0751d;
        }
        G(19);
        throw null;
    }
}
