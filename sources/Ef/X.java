package Ef;

import Bf.InterfaceC0758k;
import Bf.X;
import Cf.h;
import ag.C1199f;
import hg.C2718b;
import java.util.ArrayList;
import java.util.List;
import rg.AbstractC3250C;

/* JADX INFO: loaded from: classes6.dex */
public final class X extends AbstractC0808k {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList f2321k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f2322l;

    /* JADX WARN: Illegal instructions before constructor call */
    public X(InterfaceC0758k interfaceC0758k, Cf.h hVar, boolean z4, int i10, C1199f c1199f, int i11, qg.l lVar) {
        X.a aVar = X.a.f1204a;
        if (interfaceC0758k == null) {
            G(19);
            throw null;
        }
        if (hVar == null) {
            G(20);
            throw null;
        }
        if (i10 == 0) {
            G(21);
            throw null;
        }
        if (c1199f == null) {
            G(22);
            throw null;
        }
        if (lVar == null) {
            G(25);
            throw null;
        }
        super(lVar, interfaceC0758k, hVar, c1199f, i10, z4, i11, aVar);
        this.f2321k = new ArrayList(1);
        this.f2322l = false;
    }

    public static X E0(InterfaceC0758k interfaceC0758k, Cf.h hVar, boolean z4, int i10, C1199f c1199f, int i11, qg.l lVar) {
        if (interfaceC0758k == null) {
            G(6);
            throw null;
        }
        if (hVar == null) {
            G(7);
            throw null;
        }
        if (i10 == 0) {
            G(8);
            throw null;
        }
        if (c1199f == null) {
            G(9);
            throw null;
        }
        if (lVar == null) {
            G(11);
            throw null;
        }
        if (i10 != 0) {
            return new X(interfaceC0758k, hVar, z4, i10, c1199f, i11, lVar);
        }
        G(14);
        throw null;
    }

    public static X F0(AbstractC0799b abstractC0799b, int i10, C1199f c1199f, int i11, qg.l lVar) {
        h.a.C0016a c0016a = h.a.f1738a;
        if (abstractC0799b == null) {
            G(0);
            throw null;
        }
        if (i10 == 0) {
            G(2);
            throw null;
        }
        if (lVar == null) {
            G(4);
            throw null;
        }
        X xE0 = E0(abstractC0799b, c0016a, false, i10, c1199f, i11, lVar);
        rg.J jM = C2718b.e(abstractC0799b).m();
        if (xE0.f2322l) {
            throw new IllegalStateException("Type parameter descriptor is already initialized: " + xE0.G0());
        }
        if (!Eg.J.f(jM)) {
            xE0.f2321k.add(jM);
        }
        if (!xE0.f2322l) {
            xE0.f2322l = true;
            return xE0;
        }
        throw new IllegalStateException("Type parameter descriptor is already initialized: " + xE0.G0());
    }

    public static /* synthetic */ void G(int i10) {
        String str = (i10 == 5 || i10 == 28) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 5 || i10 == 28) ? 2 : 3];
        switch (i10) {
            case 1:
            case 7:
            case 13:
            case 20:
                objArr[0] = "annotations";
                break;
            case 2:
            case 8:
            case 14:
            case 21:
                objArr[0] = "variance";
                break;
            case 3:
            case 9:
            case 15:
            case 22:
                objArr[0] = "name";
                break;
            case 4:
            case 11:
            case 18:
            case 25:
                objArr[0] = "storageManager";
                break;
            case 5:
            case 28:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeParameterDescriptorImpl";
                break;
            case 6:
            case 12:
            case 19:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 10:
            case 16:
            case 23:
                objArr[0] = "source";
                break;
            case 17:
                objArr[0] = "supertypeLoopsResolver";
                break;
            case 24:
                objArr[0] = "supertypeLoopsChecker";
                break;
            case 26:
                objArr[0] = "bound";
                break;
            case 27:
                objArr[0] = "type";
                break;
        }
        if (i10 == 5) {
            objArr[1] = "createWithDefaultBound";
        } else if (i10 != 28) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeParameterDescriptorImpl";
        } else {
            objArr[1] = "resolveUpperBounds";
        }
        switch (i10) {
            case 5:
            case 28:
                break;
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
                objArr[2] = "createForFurtherModification";
                break;
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
                objArr[2] = "<init>";
                break;
            case 26:
                objArr[2] = "addUpperBound";
                break;
            case 27:
                objArr[2] = "reportSupertypeLoopError";
                break;
            default:
                objArr[2] = "createWithDefaultBound";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 5 && i10 != 28) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // Ef.AbstractC0808k
    public final void C0(AbstractC3250C abstractC3250C) {
        if (abstractC3250C != null) {
            return;
        }
        G(27);
        throw null;
    }

    @Override // Ef.AbstractC0808k
    public final List<AbstractC3250C> D0() {
        if (!this.f2322l) {
            throw new IllegalStateException("Type parameter descriptor is not initialized: " + G0());
        }
        ArrayList arrayList = this.f2321k;
        if (arrayList != null) {
            return arrayList;
        }
        G(28);
        throw null;
    }

    public final String G0() {
        return getName() + " declared in " + dg.i.g(d());
    }
}
