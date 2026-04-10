package Ef;

import Bf.InterfaceC0752e;
import Bf.InterfaceC0758k;
import Cf.h;
import ag.C1201h;
import lg.C2920d;
import lg.InterfaceC2922f;

/* JADX INFO: renamed from: Ef.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C0821y extends AbstractC0801d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InterfaceC0752e f2422c;
    public final C2920d d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0821y(InterfaceC0752e interfaceC0752e) {
        super(h.a.f1738a, C1201h.d);
        if (interfaceC0752e == null) {
            G(0);
            throw null;
        }
        this.f2422c = interfaceC0752e;
        this.d = new C2920d(interfaceC0752e);
    }

    public static /* synthetic */ void G(int i10) {
        String str = (i10 == 1 || i10 == 2) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 1 || i10 == 2) ? 2 : 3];
        if (i10 == 1 || i10 == 2) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/LazyClassReceiverParameterDescriptor";
        } else if (i10 != 3) {
            objArr[0] = "descriptor";
        } else {
            objArr[0] = "newOwner";
        }
        if (i10 == 1) {
            objArr[1] = "getValue";
        } else if (i10 != 2) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/LazyClassReceiverParameterDescriptor";
        } else {
            objArr[1] = "getContainingDeclaration";
        }
        if (i10 != 1 && i10 != 2) {
            if (i10 != 3) {
                objArr[2] = "<init>";
            } else {
                objArr[2] = "copy";
            }
        }
        String str2 = String.format(str, objArr);
        if (i10 != 1 && i10 != 2) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // Bf.InterfaceC0758k
    public final InterfaceC0758k d() {
        InterfaceC0752e interfaceC0752e = this.f2422c;
        if (interfaceC0752e != null) {
            return interfaceC0752e;
        }
        G(2);
        throw null;
    }

    @Override // Bf.P
    public final InterfaceC2922f getValue() {
        C2920d c2920d = this.d;
        if (c2920d != null) {
            return c2920d;
        }
        G(1);
        throw null;
    }

    @Override // Ef.AbstractC0813p
    public final String toString() {
        return "class " + this.f2422c.getName() + "::this";
    }
}
