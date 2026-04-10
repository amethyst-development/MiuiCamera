package Ef;

import Bf.C0764q;
import Bf.EnumC0753f;
import Bf.InterfaceC0751d;
import Bf.InterfaceC0752e;
import Bf.U;
import Cf.h;
import ag.C1199f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import kg.i;
import qg.c;
import rg.C3266m;

/* JADX INFO: loaded from: classes6.dex */
public final class J extends AbstractC0810m {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final EnumC0753f f2265g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Bf.A f2266h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public C0764q.h f2267i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public C3266m f2268j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ArrayList f2269k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f2270l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final c.a f2271m;

    /* JADX WARN: Illegal instructions before constructor call */
    public J(r rVar, C1199f c1199f, c.a aVar) {
        EnumC0753f enumC0753f = EnumC0753f.b;
        U.a aVar2 = Bf.U.f1202v;
        if (c1199f == null) {
            z0(2);
            throw null;
        }
        if (aVar == null) {
            z0(4);
            throw null;
        }
        super(aVar, rVar, c1199f, aVar2);
        this.f2270l = new ArrayList();
        this.f2271m = aVar;
        this.f2265g = enumC0753f;
    }

    public static /* synthetic */ void z0(int i10) {
        String str;
        int i11;
        switch (i10) {
            case 5:
            case 7:
            case 8:
            case 10:
            case 11:
            case 13:
            case 15:
            case 17:
            case 18:
            case 19:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 6:
            case 9:
            case 12:
            case 14:
            case 16:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i10) {
            case 5:
            case 7:
            case 8:
            case 10:
            case 11:
            case 13:
            case 15:
            case 17:
            case 18:
            case 19:
                i11 = 2;
                break;
            case 6:
            case 9:
            case 12:
            case 14:
            case 16:
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
                objArr[0] = "kind";
                break;
            case 2:
                objArr[0] = "name";
                break;
            case 3:
                objArr[0] = "source";
                break;
            case 4:
                objArr[0] = "storageManager";
                break;
            case 5:
            case 7:
            case 8:
            case 10:
            case 11:
            case 13:
            case 15:
            case 17:
            case 18:
            case 19:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/MutableClassDescriptor";
                break;
            case 6:
                objArr[0] = "modality";
                break;
            case 9:
                objArr[0] = "visibility";
                break;
            case 12:
                objArr[0] = "supertype";
                break;
            case 14:
                objArr[0] = "typeParameters";
                break;
            case 16:
                objArr[0] = "kotlinTypeRefiner";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i10) {
            case 5:
                objArr[1] = "getAnnotations";
                break;
            case 6:
            case 9:
            case 12:
            case 14:
            case 16:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/MutableClassDescriptor";
                break;
            case 7:
                objArr[1] = "getModality";
                break;
            case 8:
                objArr[1] = "getKind";
                break;
            case 10:
                objArr[1] = "getVisibility";
                break;
            case 11:
                objArr[1] = "getTypeConstructor";
                break;
            case 13:
                objArr[1] = "getConstructors";
                break;
            case 15:
                objArr[1] = "getDeclaredTypeParameters";
                break;
            case 17:
                objArr[1] = "getUnsubstitutedMemberScope";
                break;
            case 18:
                objArr[1] = "getStaticScope";
                break;
            case 19:
                objArr[1] = "getSealedSubclasses";
                break;
        }
        switch (i10) {
            case 5:
            case 7:
            case 8:
            case 10:
            case 11:
            case 13:
            case 15:
            case 17:
            case 18:
            case 19:
                break;
            case 6:
                objArr[2] = "setModality";
                break;
            case 9:
                objArr[2] = "setVisibility";
                break;
            case 12:
                objArr[2] = "addSupertype";
                break;
            case 14:
                objArr[2] = "setTypeParameterDescriptors";
                break;
            case 16:
                objArr[2] = "getUnsubstitutedMemberScope";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i10) {
            case 5:
            case 7:
            case 8:
            case 10:
            case 11:
            case 13:
            case 15:
            case 17:
            case 18:
            case 19:
                throw new IllegalStateException(str2);
            case 6:
            case 9:
            case 12:
            case 14:
            case 16:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @Override // Bf.InterfaceC0752e
    public final boolean A0() {
        return false;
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
        Bf.A a10 = this.f2266h;
        if (a10 != null) {
            return a10;
        }
        z0(7);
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
    public final Collection getConstructors() {
        Set setEmptySet = Collections.emptySet();
        if (setEmptySet != null) {
            return setEmptySet;
        }
        z0(13);
        throw null;
    }

    @Override // Bf.InterfaceC0752e
    public final EnumC0753f getKind() {
        EnumC0753f enumC0753f = this.f2265g;
        if (enumC0753f != null) {
            return enumC0753f;
        }
        z0(8);
        throw null;
    }

    @Override // Bf.InterfaceC0752e, Bf.InterfaceC0762o, Bf.InterfaceC0772z
    public final Bf.r getVisibility() {
        C0764q.h hVar = this.f2267i;
        if (hVar != null) {
            return hVar;
        }
        z0(10);
        throw null;
    }

    @Override // Bf.InterfaceC0755h
    public final rg.a0 i() {
        C3266m c3266m = this.f2268j;
        if (c3266m != null) {
            return c3266m;
        }
        z0(11);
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
            z0(16);
            throw null;
        }
        i.b bVar = i.b.b;
        if (bVar != null) {
            return bVar;
        }
        z0(17);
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
        ArrayList arrayList = this.f2269k;
        if (arrayList != null) {
            return arrayList;
        }
        z0(15);
        throw null;
    }

    @Override // Bf.InterfaceC0752e
    public final kg.i o0() {
        i.b bVar = i.b.b;
        if (bVar != null) {
            return bVar;
        }
        z0(18);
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

    public final String toString() {
        return AbstractC0813p.k0(this);
    }

    @Override // Bf.InterfaceC0752e
    public final InterfaceC0751d u() {
        return null;
    }
}
