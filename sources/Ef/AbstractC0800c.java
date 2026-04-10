package Ef;

import Bf.InterfaceC0758k;
import Bf.X;
import ag.C1199f;

/* JADX INFO: renamed from: Ef.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC0800c extends AbstractC0808k {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC0800c(qg.l lVar, InterfaceC0758k interfaceC0758k, Cf.h hVar, C1199f c1199f, int i10, boolean z4, int i11, X.a aVar) {
        super(lVar, interfaceC0758k, hVar, c1199f, i10, z4, i11, aVar);
        if (lVar == null) {
            G(0);
            throw null;
        }
        if (interfaceC0758k == null) {
            G(1);
            throw null;
        }
        if (c1199f == null) {
            G(3);
            throw null;
        }
        if (i10 == 0) {
            G(4);
            throw null;
        }
        if (aVar != null) {
        } else {
            G(6);
            throw null;
        }
    }

    public static /* synthetic */ void G(int i10) {
        Object[] objArr = new Object[3];
        switch (i10) {
            case 1:
                objArr[0] = "containingDeclaration";
                break;
            case 2:
                objArr[0] = "annotations";
                break;
            case 3:
                objArr[0] = "name";
                break;
            case 4:
                objArr[0] = "variance";
                break;
            case 5:
                objArr[0] = "source";
                break;
            case 6:
                objArr[0] = "supertypeLoopChecker";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractLazyTypeParameterDescriptor";
        objArr[2] = "<init>";
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    @Override // Ef.AbstractC0813p
    public final String toString() {
        return (this.f2349f ? "reified " : "") + (r() != 1 ? A.W.m(r()).concat(" ") : "") + getName();
    }
}
