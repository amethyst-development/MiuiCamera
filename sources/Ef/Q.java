package Ef;

import Bf.InterfaceC0758k;
import ag.C1199f;
import ag.C1201h;
import lg.InterfaceC2922f;

/* JADX INFO: loaded from: classes6.dex */
public final class Q extends AbstractC0801d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InterfaceC0758k f2312c;
    public final g9.h d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Q(InterfaceC0758k interfaceC0758k, g9.h hVar, Cf.h hVar2) {
        this(interfaceC0758k, hVar, hVar2, C1201h.d);
        if (interfaceC0758k == null) {
            G(0);
            throw null;
        }
        if (hVar2 != null) {
        } else {
            G(2);
            throw null;
        }
    }

    public static /* synthetic */ void G(int i10) {
        String str = (i10 == 7 || i10 == 8) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 7 || i10 == 8) ? 2 : 3];
        switch (i10) {
            case 1:
            case 4:
                objArr[0] = "value";
                break;
            case 2:
            case 5:
                objArr[0] = "annotations";
                break;
            case 3:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 6:
                objArr[0] = "name";
                break;
            case 7:
            case 8:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ReceiverParameterDescriptorImpl";
                break;
            case 9:
                objArr[0] = "newOwner";
                break;
            case 10:
                objArr[0] = "outType";
                break;
        }
        if (i10 == 7) {
            objArr[1] = "getValue";
        } else if (i10 != 8) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ReceiverParameterDescriptorImpl";
        } else {
            objArr[1] = "getContainingDeclaration";
        }
        switch (i10) {
            case 7:
            case 8:
                break;
            case 9:
                objArr[2] = "copy";
                break;
            case 10:
                objArr[2] = "setOutType";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 7 && i10 != 8) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // Bf.InterfaceC0758k
    public final InterfaceC0758k d() {
        InterfaceC0758k interfaceC0758k = this.f2312c;
        if (interfaceC0758k != null) {
            return interfaceC0758k;
        }
        G(8);
        throw null;
    }

    @Override // Bf.P
    public final InterfaceC2922f getValue() {
        g9.h hVar = this.d;
        if (hVar != null) {
            return hVar;
        }
        G(7);
        throw null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q(InterfaceC0758k interfaceC0758k, g9.h hVar, Cf.h hVar2, C1199f c1199f) {
        super(hVar2, c1199f);
        if (interfaceC0758k == null) {
            G(3);
            throw null;
        }
        if (hVar2 == null) {
            G(5);
            throw null;
        }
        if (c1199f != null) {
            this.f2312c = interfaceC0758k;
            this.d = hVar;
            return;
        }
        G(6);
        throw null;
    }
}
