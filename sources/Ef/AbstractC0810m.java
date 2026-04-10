package Ef;

import Bf.InterfaceC0758k;
import ag.C1199f;

/* JADX INFO: renamed from: Ef.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC0810m extends AbstractC0799b {
    public final InterfaceC0758k e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Bf.U f2356f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC0810m(qg.l lVar, InterfaceC0758k interfaceC0758k, C1199f c1199f, Bf.U u10) {
        super(lVar, c1199f);
        if (lVar == null) {
            z0(0);
            throw null;
        }
        if (interfaceC0758k == null) {
            z0(1);
            throw null;
        }
        if (c1199f == null) {
            z0(2);
            throw null;
        }
        if (u10 == null) {
            z0(3);
            throw null;
        }
        this.e = interfaceC0758k;
        this.f2356f = u10;
    }

    public static /* synthetic */ void z0(int i10) {
        String str = (i10 == 4 || i10 == 5) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 4 || i10 == 5) ? 2 : 3];
        if (i10 == 1) {
            objArr[0] = "containingDeclaration";
        } else if (i10 == 2) {
            objArr[0] = "name";
        } else if (i10 == 3) {
            objArr[0] = "source";
        } else if (i10 == 4 || i10 == 5) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorBase";
        } else {
            objArr[0] = "storageManager";
        }
        if (i10 == 4) {
            objArr[1] = "getContainingDeclaration";
        } else if (i10 != 5) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorBase";
        } else {
            objArr[1] = "getSource";
        }
        if (i10 != 4 && i10 != 5) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i10 != 4 && i10 != 5) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // Bf.InterfaceC0758k
    public final InterfaceC0758k d() {
        InterfaceC0758k interfaceC0758k = this.e;
        if (interfaceC0758k != null) {
            return interfaceC0758k;
        }
        z0(4);
        throw null;
    }

    @Override // Bf.InterfaceC0761n
    public final Bf.U getSource() {
        Bf.U u10 = this.f2356f;
        if (u10 != null) {
            return u10;
        }
        z0(5);
        throw null;
    }

    public boolean isExternal() {
        return false;
    }
}
