package Ef;

import Bf.InterfaceC0749b;
import Bf.InterfaceC0760m;
import Bf.d0;
import ag.C1199f;
import ag.C1201h;
import hg.C2718b;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import org.apache.xmlbeans.impl.jam.xml.JamXmlElements;
import rg.AbstractC3250C;

/* JADX INFO: loaded from: classes6.dex */
public final class P extends M implements Bf.O {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public d0 f2310m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Bf.O f2311n;

    /* JADX DEBUG: Multi-variable search result rejected for r1v10, resolved type: Ef.P */
    /* JADX DEBUG: Multi-variable search result rejected for r1v11, resolved type: Ef.P */
    /* JADX DEBUG: Multi-variable search result rejected for r1v9, resolved type: Ef.P */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public P(Bf.M m4, Cf.h hVar, Bf.A a10, Bf.r rVar, boolean z4, boolean z7, boolean z10, InterfaceC0749b.a aVar, Bf.O o10, Bf.U u10) {
        Bf.O o11;
        P p10;
        super(a10, rVar, m4, hVar, C1199f.i("<set-" + m4.getName() + ">"), z4, z7, z10, aVar, u10);
        if (hVar == null) {
            G(1);
            throw null;
        }
        if (a10 == null) {
            G(2);
            throw null;
        }
        if (rVar == null) {
            G(3);
            throw null;
        }
        if (aVar == null) {
            G(4);
            throw null;
        }
        if (u10 == null) {
            G(5);
            throw null;
        }
        if (o10 != null) {
            p10 = this;
            o11 = o10;
        } else {
            o11 = this;
            p10 = o11;
        }
        p10.f2311n = o11;
    }

    public static Z D0(P p10, AbstractC3250C abstractC3250C, Cf.h hVar) {
        if (abstractC3250C == null) {
            G(8);
            throw null;
        }
        if (hVar != null) {
            return new Z(p10, null, 0, hVar, C1201h.f10874g, abstractC3250C, false, false, false, null, Bf.U.f1202v);
        }
        G(9);
        throw null;
    }

    public static /* synthetic */ void G(int i10) {
        String str;
        int i11;
        switch (i10) {
            case 10:
            case 11:
            case 12:
            case 13:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i10) {
            case 10:
            case 11:
            case 12:
            case 13:
                i11 = 2;
                break;
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
            case 9:
                objArr[0] = "annotations";
                break;
            case 2:
                objArr[0] = "modality";
                break;
            case 3:
                objArr[0] = "visibility";
                break;
            case 4:
                objArr[0] = "kind";
                break;
            case 5:
                objArr[0] = "source";
                break;
            case 6:
                objArr[0] = JamXmlElements.PARAMETER;
                break;
            case 7:
                objArr[0] = "setterDescriptor";
                break;
            case 8:
                objArr[0] = "type";
                break;
            case 10:
            case 11:
            case 12:
            case 13:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertySetterDescriptorImpl";
                break;
            default:
                objArr[0] = "correspondingProperty";
                break;
        }
        switch (i10) {
            case 10:
                objArr[1] = "getOverriddenDescriptors";
                break;
            case 11:
                objArr[1] = "getValueParameters";
                break;
            case 12:
                objArr[1] = "getReturnType";
                break;
            case 13:
                objArr[1] = "getOriginal";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertySetterDescriptorImpl";
                break;
        }
        switch (i10) {
            case 6:
                objArr[2] = "initialize";
                break;
            case 7:
            case 8:
            case 9:
                objArr[2] = "createSetterParameter";
                break;
            case 10:
            case 11:
            case 12:
            case 13:
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i10) {
            case 10:
            case 11:
            case 12:
            case 13:
                throw new IllegalStateException(str2);
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    /* JADX DEBUG: Method merged with bridge method: B0()LBf/L; */
    /* JADX DEBUG: Method merged with bridge method: a()LBf/a; */
    /* JADX DEBUG: Method merged with bridge method: a()LBf/b; */
    /* JADX DEBUG: Method merged with bridge method: a()LBf/k; */
    /* JADX DEBUG: Method merged with bridge method: a()LBf/u; */
    /* JADX DEBUG: Method merged with bridge method: z0()LBf/n; */
    @Override // Ef.M, Ef.AbstractC0814q
    /* JADX INFO: renamed from: E0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final Bf.O a() {
        Bf.O o10 = this.f2311n;
        if (o10 != null) {
            return o10;
        }
        G(13);
        throw null;
    }

    @Override // Bf.InterfaceC0748a
    public final List<d0> e() {
        d0 d0Var = this.f2310m;
        if (d0Var == null) {
            throw new IllegalStateException();
        }
        List<d0> listSingletonList = Collections.singletonList(d0Var);
        if (listSingletonList != null) {
            return listSingletonList;
        }
        G(11);
        throw null;
    }

    @Override // Bf.InterfaceC0748a
    public final AbstractC3250C getReturnType() {
        return C2718b.e(this).w();
    }

    @Override // Bf.InterfaceC0749b, Bf.InterfaceC0748a
    public final Collection<? extends Bf.O> k() {
        return C0(false);
    }

    @Override // Bf.InterfaceC0758k
    public final <R, D> R n0(InterfaceC0760m<R, D> interfaceC0760m, D d) {
        return (R) interfaceC0760m.e(this, d);
    }
}
