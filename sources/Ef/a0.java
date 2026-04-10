package Ef;

import Bf.InterfaceC0758k;
import Bf.d0;
import Bf.e0;
import ag.C1199f;
import java.util.Collections;
import java.util.List;
import rg.AbstractC3250C;

/* JADX INFO: loaded from: classes6.dex */
public abstract class a0 extends AbstractC0814q implements e0 {
    public AbstractC3250C e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(InterfaceC0758k interfaceC0758k, Cf.h hVar, C1199f c1199f, AbstractC3250C abstractC3250C, Bf.U u10) {
        super(interfaceC0758k, hVar, c1199f, u10);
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
        this.e = abstractC3250C;
    }

    public static /* synthetic */ void G(int i10) {
        String str;
        int i11;
        switch (i10) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i10) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                i11 = 2;
                break;
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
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
            case 7:
            case 8:
            case 9:
            case 10:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/VariableDescriptorImpl";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i10) {
            case 4:
                objArr[1] = "getType";
                break;
            case 5:
                objArr[1] = "getOriginal";
                break;
            case 6:
                objArr[1] = "getValueParameters";
                break;
            case 7:
                objArr[1] = "getOverriddenDescriptors";
                break;
            case 8:
                objArr[1] = "getTypeParameters";
                break;
            case 9:
                objArr[1] = "getContextReceiverParameters";
                break;
            case 10:
                objArr[1] = "getReturnType";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/VariableDescriptorImpl";
                break;
        }
        switch (i10) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i10) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                throw new IllegalStateException(str2);
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    public Bf.P Z() {
        return null;
    }

    public Bf.P b0() {
        return null;
    }

    @Override // Bf.InterfaceC0748a
    public final List<d0> e() {
        List<d0> listEmptyList = Collections.emptyList();
        if (listEmptyList != null) {
            return listEmptyList;
        }
        G(6);
        throw null;
    }

    public AbstractC3250C getReturnType() {
        AbstractC3250C type = getType();
        if (type != null) {
            return type;
        }
        G(10);
        throw null;
    }

    @Override // Bf.c0
    public final AbstractC3250C getType() {
        AbstractC3250C abstractC3250C = this.e;
        if (abstractC3250C != null) {
            return abstractC3250C;
        }
        G(4);
        throw null;
    }

    public List<Bf.Z> getTypeParameters() {
        List<Bf.Z> listEmptyList = Collections.emptyList();
        if (listEmptyList != null) {
            return listEmptyList;
        }
        G(8);
        throw null;
    }

    @Override // Bf.InterfaceC0748a
    public boolean j0() {
        return false;
    }
}
