package Ef;

import Bf.C0764q;
import Bf.InterfaceC0748a;
import Bf.InterfaceC0752e;
import Bf.InterfaceC0758k;
import Bf.InterfaceC0760m;
import Bf.d0;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import lg.C2925i;
import rg.AbstractC3250C;
import rg.m0;

/* JADX INFO: renamed from: Ef.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC0801d extends AbstractC0813p implements Bf.P {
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
            case 11:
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
            case 11:
                i11 = 2;
                break;
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 2:
                objArr[0] = "name";
                break;
            case 3:
                objArr[0] = "substitutor";
                break;
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractReceiverParameterDescriptor";
                break;
            default:
                objArr[0] = "annotations";
                break;
        }
        switch (i10) {
            case 4:
                objArr[1] = "getContextReceiverParameters";
                break;
            case 5:
                objArr[1] = "getTypeParameters";
                break;
            case 6:
                objArr[1] = "getType";
                break;
            case 7:
                objArr[1] = "getValueParameters";
                break;
            case 8:
                objArr[1] = "getOverriddenDescriptors";
                break;
            case 9:
                objArr[1] = "getVisibility";
                break;
            case 10:
                objArr[1] = "getOriginal";
                break;
            case 11:
                objArr[1] = "getSource";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractReceiverParameterDescriptor";
                break;
        }
        switch (i10) {
            case 3:
                objArr[2] = "substitute";
                break;
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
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
            case 11:
                throw new IllegalStateException(str2);
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @Override // Bf.InterfaceC0748a
    public final Bf.P Z() {
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // Ef.AbstractC0813p, Bf.InterfaceC0758k
    public final InterfaceC0748a a() {
        return this;
    }

    @Override // Bf.InterfaceC0748a
    public final Bf.P b0() {
        return null;
    }

    @Override // Bf.InterfaceC0748a
    public final List<d0> e() {
        List<d0> listEmptyList = Collections.emptyList();
        if (listEmptyList != null) {
            return listEmptyList;
        }
        G(7);
        throw null;
    }

    @Override // Bf.InterfaceC0748a
    public final AbstractC3250C getReturnType() {
        return getType();
    }

    @Override // Bf.InterfaceC0761n
    public final Bf.U getSource() {
        return Bf.U.f1202v;
    }

    @Override // Bf.c0
    public final AbstractC3250C getType() {
        AbstractC3250C type = getValue().getType();
        if (type != null) {
            return type;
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
        G(5);
        throw null;
    }

    @Override // Bf.InterfaceC0762o, Bf.InterfaceC0772z
    public final Bf.r getVisibility() {
        C0764q.i iVar = C0764q.f1230f;
        if (iVar != null) {
            return iVar;
        }
        G(9);
        throw null;
    }

    @Override // Bf.InterfaceC0748a
    public final boolean j0() {
        return false;
    }

    @Override // Bf.InterfaceC0748a
    public final Collection<? extends InterfaceC0748a> k() {
        Set setEmptySet = Collections.emptySet();
        if (setEmptySet != null) {
            return setEmptySet;
        }
        G(8);
        throw null;
    }

    @Override // Bf.InterfaceC0758k
    public final <R, D> R n0(InterfaceC0760m<R, D> interfaceC0760m, D d) {
        return (R) interfaceC0760m.i(this, d);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // Ef.AbstractC0813p, Bf.InterfaceC0758k
    public final InterfaceC0758k a() {
        return this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: b(Lrg/m0;)LBf/l; */
    @Override // Bf.W
    public final AbstractC0801d b(m0 m0Var) {
        if (m0Var == null) {
            G(3);
            throw null;
        }
        if (m0Var.f28023a.e()) {
            return this;
        }
        AbstractC3250C abstractC3250CJ = d() instanceof InterfaceC0752e ? m0Var.j(3, getType()) : m0Var.j(1, getType());
        if (abstractC3250CJ == null) {
            return null;
        }
        return abstractC3250CJ == getType() ? this : new Q(d(), new C2925i(abstractC3250CJ, null), getAnnotations());
    }
}
