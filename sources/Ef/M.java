package Ef;

import Bf.AbstractC0763p;
import Bf.InterfaceC0748a;
import Bf.InterfaceC0749b;
import Bf.InterfaceC0752e;
import Bf.InterfaceC0759l;
import Bf.InterfaceC0767u;
import ag.C1199f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import rg.m0;

/* JADX INFO: loaded from: classes6.dex */
public abstract class M extends AbstractC0814q implements Bf.L {
    public boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f2275f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Bf.A f2276g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Bf.M f2277h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f2278i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final InterfaceC0749b.a f2279j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Bf.r f2280k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public InterfaceC0767u f2281l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M(Bf.A a10, Bf.r rVar, Bf.M m4, Cf.h hVar, C1199f c1199f, boolean z4, boolean z7, boolean z10, InterfaceC0749b.a aVar, Bf.U u10) {
        super(m4.d(), hVar, c1199f, u10);
        if (a10 == null) {
            G(0);
            throw null;
        }
        if (rVar == null) {
            G(1);
            throw null;
        }
        if (hVar == null) {
            G(3);
            throw null;
        }
        if (u10 == null) {
            G(5);
            throw null;
        }
        this.f2281l = null;
        this.f2276g = a10;
        this.f2280k = rVar;
        this.f2277h = m4;
        this.e = z4;
        this.f2275f = z7;
        this.f2278i = z10;
        this.f2279j = aVar;
    }

    public static /* synthetic */ void G(int i10) {
        String str;
        int i11;
        switch (i10) {
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 7:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i10) {
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                i11 = 2;
                break;
            case 7:
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
                objArr[0] = "visibility";
                break;
            case 2:
                objArr[0] = "correspondingProperty";
                break;
            case 3:
                objArr[0] = "annotations";
                break;
            case 4:
                objArr[0] = "name";
                break;
            case 5:
                objArr[0] = "source";
                break;
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyAccessorDescriptorImpl";
                break;
            case 7:
                objArr[0] = "substitutor";
                break;
            case 16:
                objArr[0] = "overriddenDescriptors";
                break;
            default:
                objArr[0] = "modality";
                break;
        }
        switch (i10) {
            case 6:
                objArr[1] = "getKind";
                break;
            case 7:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyAccessorDescriptorImpl";
                break;
            case 8:
                objArr[1] = "substitute";
                break;
            case 9:
                objArr[1] = "getTypeParameters";
                break;
            case 10:
                objArr[1] = "getModality";
                break;
            case 11:
                objArr[1] = "getVisibility";
                break;
            case 12:
                objArr[1] = "getCorrespondingVariable";
                break;
            case 13:
                objArr[1] = "getCorrespondingProperty";
                break;
            case 14:
                objArr[1] = "getContextReceiverParameters";
                break;
            case 15:
                objArr[1] = "getOverriddenDescriptors";
                break;
        }
        switch (i10) {
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                break;
            case 7:
                objArr[2] = "substitute";
                break;
            case 16:
                objArr[2] = "setOverriddenDescriptors";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i10) {
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                throw new IllegalStateException(str2);
            case 7:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    /* JADX DEBUG: Method merged with bridge method: a()LBf/a; */
    /* JADX DEBUG: Method merged with bridge method: a()LBf/b; */
    /* JADX DEBUG: Method merged with bridge method: a()LBf/k; */
    /* JADX DEBUG: Method merged with bridge method: a()LBf/u; */
    /* JADX DEBUG: Method merged with bridge method: z0()LBf/n; */
    @Override // Ef.AbstractC0814q
    /* JADX INFO: renamed from: B0 */
    public abstract Bf.L a();

    public final ArrayList C0(boolean z4) {
        ArrayList arrayList = new ArrayList(0);
        Iterator<? extends InterfaceC0749b> it = d0().k().iterator();
        while (it.hasNext()) {
            Bf.M m4 = (Bf.M) it.next();
            InterfaceC0749b getter = z4 ? m4.getGetter() : m4.getSetter();
            if (getter != null) {
                arrayList.add(getter);
            }
        }
        return arrayList;
    }

    @Override // Bf.InterfaceC0749b
    public final InterfaceC0749b I(InterfaceC0752e interfaceC0752e, Bf.A a10, AbstractC0763p abstractC0763p) {
        throw new UnsupportedOperationException("Accessors must be copied by the corresponding property");
    }

    @Override // Bf.InterfaceC0749b
    public final void N(Collection<? extends InterfaceC0749b> collection) {
        if (collection != null) {
            return;
        }
        G(16);
        throw null;
    }

    @Override // Bf.InterfaceC0767u
    public final boolean O() {
        return false;
    }

    @Override // Bf.InterfaceC0748a
    public final <V> V R(InterfaceC0748a.InterfaceC0012a<V> interfaceC0012a) {
        return null;
    }

    @Override // Bf.InterfaceC0748a
    public final Bf.P Z() {
        return d0().Z();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // Bf.InterfaceC0767u, Bf.W
    public final InterfaceC0767u b(m0 m0Var) {
        if (m0Var != null) {
            return this;
        }
        G(7);
        throw null;
    }

    @Override // Bf.InterfaceC0748a
    public final Bf.P b0() {
        return d0().b0();
    }

    @Override // Bf.L
    public final Bf.M d0() {
        Bf.M m4 = this.f2277h;
        if (m4 != null) {
            return m4;
        }
        G(13);
        throw null;
    }

    @Override // Bf.InterfaceC0772z
    public final boolean e0() {
        return false;
    }

    @Override // Bf.InterfaceC0772z
    public final Bf.A f() {
        Bf.A a10 = this.f2276g;
        if (a10 != null) {
            return a10;
        }
        G(10);
        throw null;
    }

    @Override // Bf.InterfaceC0749b
    public final InterfaceC0749b.a getKind() {
        InterfaceC0749b.a aVar = this.f2279j;
        if (aVar != null) {
            return aVar;
        }
        G(6);
        throw null;
    }

    @Override // Bf.InterfaceC0748a
    public final List<Bf.Z> getTypeParameters() {
        List<Bf.Z> listEmptyList = Collections.emptyList();
        if (listEmptyList != null) {
            return listEmptyList;
        }
        G(9);
        throw null;
    }

    @Override // Bf.InterfaceC0762o, Bf.InterfaceC0772z
    public final Bf.r getVisibility() {
        Bf.r rVar = this.f2280k;
        if (rVar != null) {
            return rVar;
        }
        G(11);
        throw null;
    }

    @Override // Bf.InterfaceC0772z
    public final boolean isExternal() {
        return this.f2275f;
    }

    @Override // Bf.InterfaceC0767u
    public final boolean isInfix() {
        return false;
    }

    @Override // Bf.InterfaceC0767u
    public final boolean isInline() {
        return this.f2278i;
    }

    @Override // Bf.InterfaceC0767u
    public final boolean isOperator() {
        return false;
    }

    @Override // Bf.InterfaceC0767u
    public final boolean isSuspend() {
        return false;
    }

    @Override // Bf.InterfaceC0748a
    public final boolean j0() {
        return false;
    }

    @Override // Bf.InterfaceC0772z
    public final boolean m0() {
        return false;
    }

    @Override // Bf.InterfaceC0767u
    public final boolean s() {
        return false;
    }

    @Override // Bf.InterfaceC0767u
    public final InterfaceC0767u t0() {
        return this.f2281l;
    }

    @Override // Bf.InterfaceC0748a
    public final List<Bf.P> w0() {
        List<Bf.P> listW0 = d0().w0();
        if (listW0 != null) {
            return listW0;
        }
        G(14);
        throw null;
    }

    @Override // Bf.InterfaceC0767u
    public final boolean y0() {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // Bf.W
    public final /* bridge */ /* synthetic */ InterfaceC0759l b(m0 m0Var) {
        b(m0Var);
        return this;
    }
}
