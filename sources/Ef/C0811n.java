package Ef;

import Bf.C0764q;
import Bf.EnumC0753f;
import Bf.InterfaceC0751d;
import Bf.InterfaceC0752e;
import Bf.InterfaceC0758k;
import Bf.U;
import Cf.h;
import ag.C1199f;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import kg.i;
import rg.C3266m;

/* JADX INFO: renamed from: Ef.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public class C0811n extends AbstractC0810m {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Bf.A f2357g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final EnumC0753f f2358h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C3266m f2359i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public kg.i f2360j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Set<InterfaceC0751d> f2361k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public C0809l f2362l;

    /* JADX WARN: Illegal instructions before constructor call */
    public C0811n(InterfaceC0758k interfaceC0758k, C1199f c1199f, Bf.A a10, EnumC0753f enumC0753f, Collection collection, qg.c cVar) {
        U.a aVar = Bf.U.f1202v;
        if (interfaceC0758k == null) {
            z0(0);
            throw null;
        }
        if (c1199f == null) {
            z0(1);
            throw null;
        }
        if (cVar == null) {
            z0(6);
            throw null;
        }
        super(cVar, interfaceC0758k, c1199f, aVar);
        this.f2357g = a10;
        this.f2358h = enumC0753f;
        this.f2359i = new C3266m(this, Collections.emptyList(), collection, cVar);
    }

    public static /* synthetic */ void z0(int i10) {
        String str;
        int i11;
        switch (i10) {
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 12:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i10) {
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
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
                objArr[0] = "name";
                break;
            case 2:
                objArr[0] = "modality";
                break;
            case 3:
                objArr[0] = "kind";
                break;
            case 4:
                objArr[0] = "supertypes";
                break;
            case 5:
                objArr[0] = "source";
                break;
            case 6:
                objArr[0] = "storageManager";
                break;
            case 7:
                objArr[0] = "unsubstitutedMemberScope";
                break;
            case 8:
                objArr[0] = "constructors";
                break;
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorImpl";
                break;
            case 12:
                objArr[0] = "kotlinTypeRefiner";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i10) {
            case 9:
                objArr[1] = "getAnnotations";
                break;
            case 10:
                objArr[1] = "getTypeConstructor";
                break;
            case 11:
                objArr[1] = "getConstructors";
                break;
            case 12:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorImpl";
                break;
            case 13:
                objArr[1] = "getUnsubstitutedMemberScope";
                break;
            case 14:
                objArr[1] = "getStaticScope";
                break;
            case 15:
                objArr[1] = "getKind";
                break;
            case 16:
                objArr[1] = "getModality";
                break;
            case 17:
                objArr[1] = "getVisibility";
                break;
            case 18:
                objArr[1] = "getDeclaredTypeParameters";
                break;
            case 19:
                objArr[1] = "getSealedSubclasses";
                break;
        }
        switch (i10) {
            case 7:
            case 8:
                objArr[2] = "initialize";
                break;
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                break;
            case 12:
                objArr[2] = "getUnsubstitutedMemberScope";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i10) {
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                throw new IllegalStateException(str2);
            case 12:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @Override // Bf.InterfaceC0752e
    public final boolean A0() {
        return false;
    }

    public final void C0(kg.i iVar, Set set, C0809l c0809l) {
        if (iVar == null) {
            z0(7);
            throw null;
        }
        this.f2360j = iVar;
        this.f2361k = set;
        this.f2362l = c0809l;
    }

    @Override // Bf.InterfaceC0752e
    public final Collection<InterfaceC0752e> T() {
        List listEmptyList = Collections.emptyList();
        if (listEmptyList != null) {
            return listEmptyList;
        }
        z0(19);
        throw null;
    }

    @Override // Bf.InterfaceC0752e
    public final Bf.b0<rg.J> c0() {
        return null;
    }

    @Override // Bf.InterfaceC0772z
    public final boolean e0() {
        return false;
    }

    @Override // Bf.InterfaceC0752e, Bf.InterfaceC0772z
    public final Bf.A f() {
        Bf.A a10 = this.f2357g;
        if (a10 != null) {
            return a10;
        }
        z0(16);
        throw null;
    }

    @Override // Bf.InterfaceC0752e
    public final boolean g0() {
        return false;
    }

    @Override // Cf.a
    public final Cf.h getAnnotations() {
        return h.a.f1738a;
    }

    @Override // Bf.InterfaceC0752e
    public final Collection<InterfaceC0751d> getConstructors() {
        Set<InterfaceC0751d> set = this.f2361k;
        if (set != null) {
            return set;
        }
        z0(11);
        throw null;
    }

    @Override // Bf.InterfaceC0752e
    public final EnumC0753f getKind() {
        EnumC0753f enumC0753f = this.f2358h;
        if (enumC0753f != null) {
            return enumC0753f;
        }
        z0(15);
        throw null;
    }

    @Override // Bf.InterfaceC0752e, Bf.InterfaceC0762o, Bf.InterfaceC0772z
    public final Bf.r getVisibility() {
        C0764q.h hVar = C0764q.e;
        if (hVar != null) {
            return hVar;
        }
        z0(17);
        throw null;
    }

    @Override // Bf.InterfaceC0755h
    public final rg.a0 i() {
        C3266m c3266m = this.f2359i;
        if (c3266m != null) {
            return c3266m;
        }
        z0(10);
        throw null;
    }

    @Override // Bf.InterfaceC0752e
    public final boolean i0() {
        return false;
    }

    @Override // Bf.InterfaceC0752e
    public final boolean isInline() {
        return false;
    }

    @Override // Ef.E
    public final kg.i k0(sg.g gVar) {
        if (gVar == null) {
            z0(12);
            throw null;
        }
        kg.i iVar = this.f2360j;
        if (iVar != null) {
            return iVar;
        }
        z0(13);
        throw null;
    }

    @Override // Bf.InterfaceC0752e
    public final boolean l0() {
        return false;
    }

    @Override // Bf.InterfaceC0772z
    public final boolean m0() {
        return false;
    }

    @Override // Bf.InterfaceC0752e, Bf.InterfaceC0756i
    public final List<Bf.Z> n() {
        List<Bf.Z> listEmptyList = Collections.emptyList();
        if (listEmptyList != null) {
            return listEmptyList;
        }
        z0(18);
        throw null;
    }

    @Override // Bf.InterfaceC0752e
    public final kg.i o0() {
        i.b bVar = i.b.b;
        if (bVar != null) {
            return bVar;
        }
        z0(14);
        throw null;
    }

    @Override // Bf.InterfaceC0752e
    public final InterfaceC0752e p0() {
        return null;
    }

    @Override // Bf.InterfaceC0756i
    public final boolean q() {
        return false;
    }

    public String toString() {
        return "class " + getName();
    }

    @Override // Bf.InterfaceC0752e
    public final InterfaceC0751d u() {
        return this.f2362l;
    }
}
