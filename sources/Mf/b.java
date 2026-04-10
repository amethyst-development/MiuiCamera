package Mf;

import Bf.InterfaceC0748a;
import Bf.InterfaceC0749b;
import Bf.InterfaceC0752e;
import Bf.InterfaceC0758k;
import Bf.InterfaceC0767u;
import Bf.U;
import Cf.h;
import Ef.AbstractC0820x;
import Ef.C0809l;
import Jg.i;
import We.j;
import Xe.w;
import ag.C1199f;
import java.util.ArrayList;
import rg.AbstractC3250C;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends C0809l implements a {

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public Boolean f5560d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public Boolean f5561e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(InterfaceC0752e interfaceC0752e, b bVar, Cf.h hVar, boolean z4, InterfaceC0749b.a aVar, U u10) {
        super(interfaceC0752e, bVar, hVar, z4, aVar, u10);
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
        this.f5560d0 = null;
        this.f5561e0 = null;
    }

    public static /* synthetic */ void G(int i10) {
        String str = (i10 == 11 || i10 == 18) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 11 || i10 == 18) ? 2 : 3];
        switch (i10) {
            case 1:
            case 5:
            case 9:
            case 15:
                objArr[0] = "annotations";
                break;
            case 2:
            case 8:
            case 13:
                objArr[0] = "kind";
                break;
            case 3:
            case 6:
            case 10:
                objArr[0] = "source";
                break;
            case 4:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 7:
            case 12:
                objArr[0] = "newOwner";
                break;
            case 11:
            case 18:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaClassConstructorDescriptor";
                break;
            case 14:
                objArr[0] = "sourceElement";
                break;
            case 16:
                objArr[0] = "enhancedValueParameterTypes";
                break;
            case 17:
                objArr[0] = "enhancedReturnType";
                break;
        }
        if (i10 == 11) {
            objArr[1] = "createSubstitutedCopy";
        } else if (i10 != 18) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaClassConstructorDescriptor";
        } else {
            objArr[1] = "enhance";
        }
        switch (i10) {
            case 4:
            case 5:
            case 6:
                objArr[2] = "createJavaConstructor";
                break;
            case 7:
            case 8:
            case 9:
            case 10:
                objArr[2] = "createSubstitutedCopy";
                break;
            case 11:
            case 18:
                break;
            case 12:
            case 13:
            case 14:
            case 15:
                objArr[2] = "createDescriptor";
                break;
            case 16:
            case 17:
                objArr[2] = "enhance";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 11 && i10 != 18) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public static b P0(InterfaceC0752e interfaceC0752e, Cf.h hVar, boolean z4, Qf.a aVar) {
        if (interfaceC0752e == null) {
            G(4);
            throw null;
        }
        if (aVar != null) {
            return new b(interfaceC0752e, null, hVar, z4, InterfaceC0749b.a.f1208a, aVar);
        }
        G(6);
        throw null;
    }

    @Override // Ef.C0809l, Ef.AbstractC0820x
    public final /* bridge */ /* synthetic */ AbstractC0820x C0(InterfaceC0749b.a aVar, InterfaceC0758k interfaceC0758k, InterfaceC0767u interfaceC0767u, U u10, Cf.h hVar, C1199f c1199f) {
        return Q0(interfaceC0758k, interfaceC0767u, aVar, hVar, u10);
    }

    @Override // Ef.AbstractC0820x
    public final void I0(boolean z4) {
        this.f5560d0 = Boolean.valueOf(z4);
    }

    @Override // Mf.a
    public final a J(AbstractC3250C abstractC3250C, ArrayList arrayList, AbstractC3250C abstractC3250C2, j jVar) {
        b bVarQ0 = Q0(d(), null, getKind(), getAnnotations(), getSource());
        bVarQ0.F0(abstractC3250C == null ? null : dg.h.h(bVarQ0, abstractC3250C, h.a.f1738a), this.f2386j, w.f10168a, getTypeParameters(), i.j(arrayList, e(), bVarQ0), abstractC3250C2, f(), getVisibility());
        if (jVar != null) {
            bVarQ0.H0((InterfaceC0748a.InterfaceC0012a) jVar.f9910a, jVar.b);
        }
        return bVarQ0;
    }

    @Override // Ef.AbstractC0820x
    public final void J0(boolean z4) {
        this.f5561e0 = Boolean.valueOf(z4);
    }

    @Override // Ef.C0809l
    /* JADX INFO: renamed from: L0 */
    public final /* bridge */ /* synthetic */ C0809l C0(InterfaceC0749b.a aVar, InterfaceC0758k interfaceC0758k, InterfaceC0767u interfaceC0767u, U u10, Cf.h hVar, C1199f c1199f) {
        return Q0(interfaceC0758k, interfaceC0767u, aVar, hVar, u10);
    }

    public final b Q0(InterfaceC0758k interfaceC0758k, InterfaceC0767u interfaceC0767u, InterfaceC0749b.a aVar, Cf.h hVar, U u10) {
        if (interfaceC0758k == null) {
            G(7);
            throw null;
        }
        if (aVar == null) {
            G(8);
            throw null;
        }
        if (hVar == null) {
            G(9);
            throw null;
        }
        if (u10 == null) {
            G(10);
            throw null;
        }
        if (aVar != InterfaceC0749b.a.f1208a && aVar != InterfaceC0749b.a.d) {
            throw new IllegalStateException("Attempt at creating a constructor that is not a declaration: \ncopy from: " + this + "\nnewOwner: " + interfaceC0758k + "\nkind: " + aVar);
        }
        b bVar = new b((InterfaceC0752e) interfaceC0758k, (b) interfaceC0767u, hVar, this.f2355c0, aVar, u10);
        Boolean bool = this.f5560d0;
        bool.getClass();
        bVar.f5560d0 = bool;
        Boolean bool2 = this.f5561e0;
        bool2.getClass();
        bVar.f5561e0 = bool2;
        return bVar;
    }

    @Override // Ef.AbstractC0820x, Bf.InterfaceC0748a
    public final boolean j0() {
        return this.f5561e0.booleanValue();
    }
}
