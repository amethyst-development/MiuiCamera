package Ef;

import Bf.InterfaceC0758k;
import Bf.InterfaceC0759l;
import Bf.InterfaceC0761n;
import ag.C1199f;

/* JADX INFO: renamed from: Ef.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC0814q extends AbstractC0813p implements InterfaceC0759l {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InterfaceC0758k f2364c;
    public final Bf.U d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC0814q(InterfaceC0758k interfaceC0758k, Cf.h hVar, C1199f c1199f, Bf.U u10) {
        super(hVar, c1199f);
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
        if (u10 == null) {
            G(3);
            throw null;
        }
        this.f2364c = interfaceC0758k;
        this.d = u10;
    }

    public static /* synthetic */ void G(int i10) {
        String str = (i10 == 4 || i10 == 5 || i10 == 6) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 4 || i10 == 5 || i10 == 6) ? 2 : 3];
        switch (i10) {
            case 1:
                objArr[0] = "annotations";
                break;
            case 2:
                objArr[0] = "name";
                break;
            case 3:
                objArr[0] = "source";
                break;
            case 4:
            case 5:
            case 6:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorNonRootImpl";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        if (i10 == 4) {
            objArr[1] = "getOriginal";
        } else if (i10 == 5) {
            objArr[1] = "getContainingDeclaration";
        } else if (i10 != 6) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorNonRootImpl";
        } else {
            objArr[1] = "getSource";
        }
        if (i10 != 4 && i10 != 5 && i10 != 6) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i10 != 4 && i10 != 5 && i10 != 6) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public InterfaceC0758k d() {
        InterfaceC0758k interfaceC0758k = this.f2364c;
        if (interfaceC0758k != null) {
            return interfaceC0758k;
        }
        G(5);
        throw null;
    }

    public Bf.U getSource() {
        Bf.U u10 = this.d;
        if (u10 != null) {
            return u10;
        }
        G(6);
        throw null;
    }

    /* JADX DEBUG: Method merged with bridge method: a()LBf/k; */
    @Override // Ef.AbstractC0813p, Bf.InterfaceC0758k
    /* JADX INFO: renamed from: z0, reason: merged with bridge method [inline-methods] */
    public InterfaceC0761n a() {
        return this;
    }
}
