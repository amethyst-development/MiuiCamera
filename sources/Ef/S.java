package Ef;

import Bf.AbstractC0763p;
import Bf.InterfaceC0749b;
import Bf.InterfaceC0752e;
import Bf.InterfaceC0758k;
import Bf.InterfaceC0767u;
import Cf.h;
import ag.C1199f;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import rg.AbstractC3250C;
import rg.m0;

/* JADX INFO: loaded from: classes6.dex */
public class S extends AbstractC0820x implements Bf.T {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S(InterfaceC0758k interfaceC0758k, Bf.T t10, Cf.h hVar, C1199f c1199f, InterfaceC0749b.a aVar, Bf.U u10) {
        super(aVar, interfaceC0758k, t10, u10, hVar, c1199f);
        if (interfaceC0758k == null) {
            G(0);
            throw null;
        }
        if (hVar == null) {
            G(1);
            throw null;
        }
        if (c1199f == null) {
            G(2);
            throw null;
        }
        if (aVar == null) {
            G(3);
            throw null;
        }
        if (u10 != null) {
        } else {
            G(4);
            throw null;
        }
    }

    public static /* synthetic */ void G(int i10) {
        String str = (i10 == 13 || i10 == 18 || i10 == 23 || i10 == 24 || i10 == 29 || i10 == 30) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 13 || i10 == 18 || i10 == 23 || i10 == 24 || i10 == 29 || i10 == 30) ? 2 : 3];
        switch (i10) {
            case 1:
            case 6:
            case 27:
                objArr[0] = "annotations";
                break;
            case 2:
            case 7:
                objArr[0] = "name";
                break;
            case 3:
            case 8:
            case 26:
                objArr[0] = "kind";
                break;
            case 4:
            case 9:
            case 28:
                objArr[0] = "source";
                break;
            case 5:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 10:
            case 15:
            case 20:
                objArr[0] = "typeParameters";
                break;
            case 11:
            case 16:
            case 21:
                objArr[0] = "unsubstitutedValueParameters";
                break;
            case 12:
            case 17:
            case 22:
                objArr[0] = "visibility";
                break;
            case 13:
            case 18:
            case 23:
            case 24:
            case 29:
            case 30:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/SimpleFunctionDescriptorImpl";
                break;
            case 14:
            case 19:
                objArr[0] = "contextReceiverParameters";
                break;
            case 25:
                objArr[0] = "newOwner";
                break;
        }
        if (i10 == 13 || i10 == 18 || i10 == 23) {
            objArr[1] = "initialize";
        } else if (i10 == 24) {
            objArr[1] = "getOriginal";
        } else if (i10 == 29) {
            objArr[1] = "copy";
        } else if (i10 != 30) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/SimpleFunctionDescriptorImpl";
        } else {
            objArr[1] = "newCopyBuilder";
        }
        switch (i10) {
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
                objArr[2] = "create";
                break;
            case 10:
            case 11:
            case 12:
            case 14:
            case 15:
            case 16:
            case 17:
            case 19:
            case 20:
            case 21:
            case 22:
                objArr[2] = "initialize";
                break;
            case 13:
            case 18:
            case 23:
            case 24:
            case 29:
            case 30:
                break;
            case 25:
            case 26:
            case 27:
            case 28:
                objArr[2] = "createSubstitutedCopy";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 13 && i10 != 18 && i10 != 23 && i10 != 24 && i10 != 29 && i10 != 30) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public static S M0(InterfaceC0752e interfaceC0752e, C1199f c1199f, InterfaceC0749b.a aVar, Bf.U u10) {
        h.a.C0016a c0016a = h.a.f1738a;
        if (interfaceC0752e == null) {
            G(5);
            throw null;
        }
        if (c1199f == null) {
            G(7);
            throw null;
        }
        if (u10 != null) {
            return new S(interfaceC0752e, null, c0016a, c1199f, aVar, u10);
        }
        G(9);
        throw null;
    }

    @Override // Ef.AbstractC0820x
    public AbstractC0820x C0(InterfaceC0749b.a aVar, InterfaceC0758k interfaceC0758k, InterfaceC0767u interfaceC0767u, Bf.U u10, Cf.h hVar, C1199f c1199f) {
        if (interfaceC0758k == null) {
            G(25);
            throw null;
        }
        if (aVar == null) {
            G(26);
            throw null;
        }
        if (hVar == null) {
            G(27);
            throw null;
        }
        Bf.T t10 = (Bf.T) interfaceC0767u;
        if (c1199f == null) {
            c1199f = getName();
        }
        return new S(interfaceC0758k, t10, hVar, c1199f, aVar, u10);
    }

    /* JADX DEBUG: Method merged with bridge method: B0(LBf/e;LBf/A;LBf/p;)LBf/u; */
    /* JADX DEBUG: Method merged with bridge method: I(LBf/e;LBf/A;LBf/p;)LBf/b; */
    @Override // Ef.AbstractC0820x, Bf.InterfaceC0749b
    /* JADX INFO: renamed from: L0, reason: merged with bridge method [inline-methods] */
    public Bf.T I(InterfaceC0752e interfaceC0752e, Bf.A a10, AbstractC0763p abstractC0763p) {
        return (Bf.T) super.I(interfaceC0752e, a10, abstractC0763p);
    }

    /* JADX DEBUG: Method merged with bridge method: a()LBf/a; */
    /* JADX DEBUG: Method merged with bridge method: a()LBf/b; */
    /* JADX DEBUG: Method merged with bridge method: a()LBf/k; */
    /* JADX DEBUG: Method merged with bridge method: a()LBf/u; */
    /* JADX DEBUG: Method merged with bridge method: z0()LBf/n; */
    @Override // Ef.AbstractC0820x, Ef.AbstractC0814q
    /* JADX INFO: renamed from: N0, reason: merged with bridge method [inline-methods] */
    public final Bf.T a() {
        Bf.T t10 = (Bf.T) super.a();
        if (t10 != null) {
            return t10;
        }
        G(24);
        throw null;
    }

    /* JADX DEBUG: Method merged with bridge method: F0(LEf/Q;LBf/P;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lrg/C;LBf/A;LBf/r;)V */
    @Override // Ef.AbstractC0820x
    /* JADX INFO: renamed from: O0, reason: merged with bridge method [inline-methods] */
    public final S F0(Q q10, Bf.P p10, List list, List list2, List list3, AbstractC3250C abstractC3250C, Bf.A a10, Bf.r rVar) {
        if (list == null) {
            G(14);
            throw null;
        }
        if (list2 == null) {
            G(15);
            throw null;
        }
        if (list3 == null) {
            G(16);
            throw null;
        }
        if (rVar != null) {
            return P0(q10, p10, list, list2, list3, abstractC3250C, a10, rVar, null);
        }
        G(17);
        throw null;
    }

    @Override // Ef.AbstractC0820x, Bf.InterfaceC0767u
    public InterfaceC0767u.a<? extends Bf.T> P() {
        return G0(m0.b);
    }

    public S P0(Q q10, Bf.P p10, List list, List list2, List list3, AbstractC3250C abstractC3250C, Bf.A a10, Bf.r rVar, Map map) {
        if (list == null) {
            G(19);
            throw null;
        }
        if (list2 == null) {
            G(20);
            throw null;
        }
        if (list3 == null) {
            G(21);
            throw null;
        }
        if (rVar == null) {
            G(22);
            throw null;
        }
        super.F0(q10, p10, list, list2, list3, abstractC3250C, a10, rVar);
        if (map != null && !map.isEmpty()) {
            this.f2381b0 = new LinkedHashMap(map);
        }
        return this;
    }
}
