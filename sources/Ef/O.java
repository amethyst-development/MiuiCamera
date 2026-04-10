package Ef;

import Bf.InterfaceC0749b;
import Bf.InterfaceC0760m;
import Bf.d0;
import ag.C1199f;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import rg.AbstractC3250C;

/* JADX INFO: loaded from: classes6.dex */
public final class O extends M implements Bf.N {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public AbstractC3250C f2308m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Bf.N f2309n;

    /* JADX DEBUG: Multi-variable search result rejected for r1v10, resolved type: Ef.O */
    /* JADX DEBUG: Multi-variable search result rejected for r1v11, resolved type: Ef.O */
    /* JADX DEBUG: Multi-variable search result rejected for r1v9, resolved type: Ef.O */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public O(Bf.M m4, Cf.h hVar, Bf.A a10, Bf.r rVar, boolean z4, boolean z7, boolean z10, InterfaceC0749b.a aVar, Bf.N n5, Bf.U u10) {
        Bf.N n10;
        O o10;
        super(a10, rVar, m4, hVar, C1199f.i("<get-" + m4.getName() + ">"), z4, z7, z10, aVar, u10);
        if (hVar == null) {
            G(1);
            throw null;
        }
        if (a10 == null) {
            G(2);
            throw null;
        }
        if (rVar == null) {
            G(3);
            throw null;
        }
        if (aVar == null) {
            G(4);
            throw null;
        }
        if (u10 == null) {
            G(5);
            throw null;
        }
        if (n5 != null) {
            o10 = this;
            n10 = n5;
        } else {
            n10 = this;
            o10 = n10;
        }
        o10.f2309n = n10;
    }

    public static /* synthetic */ void G(int i10) {
        String str = (i10 == 6 || i10 == 7 || i10 == 8) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 6 || i10 == 7 || i10 == 8) ? 2 : 3];
        switch (i10) {
            case 1:
                objArr[0] = "annotations";
                break;
            case 2:
                objArr[0] = "modality";
                break;
            case 3:
                objArr[0] = "visibility";
                break;
            case 4:
                objArr[0] = "kind";
                break;
            case 5:
                objArr[0] = "source";
                break;
            case 6:
            case 7:
            case 8:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyGetterDescriptorImpl";
                break;
            default:
                objArr[0] = "correspondingProperty";
                break;
        }
        if (i10 == 6) {
            objArr[1] = "getOverriddenDescriptors";
        } else if (i10 == 7) {
            objArr[1] = "getValueParameters";
        } else if (i10 != 8) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyGetterDescriptorImpl";
        } else {
            objArr[1] = "getOriginal";
        }
        if (i10 != 6 && i10 != 7 && i10 != 8) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i10 != 6 && i10 != 7 && i10 != 8) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    /* JADX DEBUG: Method merged with bridge method: B0()LBf/L; */
    /* JADX DEBUG: Method merged with bridge method: a()LBf/a; */
    /* JADX DEBUG: Method merged with bridge method: a()LBf/b; */
    /* JADX DEBUG: Method merged with bridge method: a()LBf/k; */
    /* JADX DEBUG: Method merged with bridge method: a()LBf/u; */
    /* JADX DEBUG: Method merged with bridge method: z0()LBf/n; */
    @Override // Ef.M, Ef.AbstractC0814q
    /* JADX INFO: renamed from: D0, reason: merged with bridge method [inline-methods] */
    public final Bf.N a() {
        Bf.N n5 = this.f2309n;
        if (n5 != null) {
            return n5;
        }
        G(8);
        throw null;
    }

    public final void E0(AbstractC3250C abstractC3250C) {
        if (abstractC3250C == null) {
            abstractC3250C = d0().getType();
        }
        this.f2308m = abstractC3250C;
    }

    @Override // Bf.InterfaceC0748a
    public final List<d0> e() {
        List<d0> listEmptyList = Collections.emptyList();
        if (listEmptyList != null) {
            return listEmptyList;
        }
        G(7);
        throw null;
    }

    @Override // Bf.InterfaceC0748a
    public final AbstractC3250C getReturnType() {
        return this.f2308m;
    }

    @Override // Bf.InterfaceC0749b, Bf.InterfaceC0748a
    public final Collection<? extends Bf.N> k() {
        return C0(true);
    }

    @Override // Bf.InterfaceC0758k
    public final <R, D> R n0(InterfaceC0760m<R, D> interfaceC0760m, D d) {
        return (R) interfaceC0760m.k(this, d);
    }
}
