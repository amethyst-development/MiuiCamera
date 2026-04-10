package Mf;

import Bf.A;
import Bf.InterfaceC0748a;
import Bf.InterfaceC0749b;
import Bf.InterfaceC0758k;
import Bf.M;
import Bf.U;
import Bf.d0;
import Bf.r;
import Cf.h;
import Ef.N;
import Ef.O;
import Ef.P;
import Ef.Q;
import Kf.B;
import Sf.x;
import We.j;
import Xe.w;
import ag.C1196c;
import ag.C1199f;
import java.util.ArrayList;
import kotlin.jvm.internal.l;
import rg.AbstractC3250C;
import rg.o0;
import sg.InterfaceC3354b;
import yf.m;
import yf.q;

/* JADX INFO: loaded from: classes6.dex */
public class g extends N implements a {

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final boolean f5570Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final j<InterfaceC0748a.InterfaceC0012a<?>, ?> f5571Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(InterfaceC0758k interfaceC0758k, Cf.h hVar, A a10, r rVar, boolean z4, C1199f c1199f, U u10, M m4, InterfaceC0749b.a aVar, boolean z7, j<InterfaceC0748a.InterfaceC0012a<?>, ?> jVar) {
        super(interfaceC0758k, m4, hVar, a10, rVar, z4, c1199f, aVar, u10, false, false, false, false, false);
        if (interfaceC0758k == null) {
            G(0);
            throw null;
        }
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
        if (c1199f == null) {
            G(4);
            throw null;
        }
        if (u10 == null) {
            G(5);
            throw null;
        }
        if (aVar == null) {
            G(6);
            throw null;
        }
        this.f5570Y = z7;
        this.f5571Z = jVar;
    }

    public static /* synthetic */ void G(int i10) {
        String str = i10 != 21 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i10 != 21 ? 3 : 2];
        switch (i10) {
            case 1:
            case 8:
                objArr[0] = "annotations";
                break;
            case 2:
            case 9:
                objArr[0] = "modality";
                break;
            case 3:
            case 10:
                objArr[0] = "visibility";
                break;
            case 4:
            case 11:
                objArr[0] = "name";
                break;
            case 5:
            case 12:
            case 18:
                objArr[0] = "source";
                break;
            case 6:
            case 16:
                objArr[0] = "kind";
                break;
            case 7:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 13:
                objArr[0] = "newOwner";
                break;
            case 14:
                objArr[0] = "newModality";
                break;
            case 15:
                objArr[0] = "newVisibility";
                break;
            case 17:
                objArr[0] = "newName";
                break;
            case 19:
                objArr[0] = "enhancedValueParameterTypes";
                break;
            case 20:
                objArr[0] = "enhancedReturnType";
                break;
            case 21:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaPropertyDescriptor";
                break;
            case 22:
                objArr[0] = "inType";
                break;
        }
        if (i10 != 21) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaPropertyDescriptor";
        } else {
            objArr[1] = "enhance";
        }
        switch (i10) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
                objArr[2] = "create";
                break;
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
                objArr[2] = "createSubstitutedCopy";
                break;
            case 19:
            case 20:
                objArr[2] = "enhance";
                break;
            case 21:
                break;
            case 22:
                objArr[2] = "setInType";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 == 21) {
            throw new IllegalStateException(str2);
        }
    }

    public static g I0(InterfaceC0758k interfaceC0758k, Nf.e eVar, r rVar, boolean z4, C1199f c1199f, Qf.a aVar, boolean z7) {
        A a10 = A.f1182a;
        if (interfaceC0758k == null) {
            G(7);
            throw null;
        }
        if (c1199f == null) {
            G(11);
            throw null;
        }
        if (aVar != null) {
            return new g(interfaceC0758k, eVar, a10, rVar, z4, c1199f, aVar, null, InterfaceC0749b.a.f1208a, z7, null);
        }
        G(12);
        throw null;
    }

    @Override // Ef.N
    public final N E0(InterfaceC0758k interfaceC0758k, A a10, r rVar, M m4, InterfaceC0749b.a aVar, C1199f c1199f) {
        U.a aVar2 = U.f1202v;
        if (interfaceC0758k == null) {
            G(13);
            throw null;
        }
        if (a10 == null) {
            G(14);
            throw null;
        }
        if (rVar == null) {
            G(15);
            throw null;
        }
        if (aVar == null) {
            G(16);
            throw null;
        }
        if (c1199f == null) {
            G(17);
            throw null;
        }
        return new g(interfaceC0758k, getAnnotations(), a10, rVar, this.f2337f, c1199f, aVar2, m4, aVar, this.f5570Y, this.f5571Z);
    }

    @Override // Ef.N
    public final void G0(AbstractC3250C abstractC3250C) {
    }

    /* JADX DEBUG: Multi-variable search result rejected for r15v0, resolved type: Mf.g */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v4, types: [kotlin.jvm.internal.n, lf.a] */
    @Override // Mf.a
    public final a J(AbstractC3250C abstractC3250C, ArrayList arrayList, AbstractC3250C abstractC3250C2, j jVar) {
        O o10;
        Q q10;
        P p10;
        M mA = a() == this ? null : a();
        g gVar = new g(d(), getAnnotations(), f(), getVisibility(), this.f2337f, getName(), getSource(), mA, getKind(), this.f5570Y, jVar);
        O o11 = this.f2298x;
        if (o11 != null) {
            o10 = o;
            O o12 = new O(gVar, o11.getAnnotations(), o11.f(), o11.getVisibility(), o11.e, o11.f2275f, o11.f2278i, getKind(), mA == null ? null : mA.getGetter(), o11.getSource());
            o10.f2281l = o11.f2281l;
            o10.f2308m = abstractC3250C2;
        } else {
            o10 = null;
        }
        P p11 = this.f2299y;
        if (p11 != null) {
            p10 = p;
            P p12 = new P(gVar, p11.getAnnotations(), p11.f(), p11.getVisibility(), p11.e, p11.f2275f, p11.f2278i, getKind(), mA == null ? null : mA.getSetter(), p11.getSource());
            p10.f2281l = p10.f2281l;
            d0 d0Var = p11.e().get(0);
            if (d0Var == null) {
                P.G(6);
                throw null;
            }
            p10.f2310m = d0Var;
            q10 = null;
        } else {
            q10 = null;
            p10 = null;
        }
        gVar.F0(o10, p10, this.f2282V, this.f2283W);
        ?? r22 = this.f2339h;
        if (r22 != 0) {
            gVar.B0(this.f2338g, r22);
        }
        gVar.N(k());
        gVar.H0(abstractC3250C2, getTypeParameters(), this.f2295t, abstractC3250C == null ? q10 : dg.h.h(this, abstractC3250C, h.a.f1738a), w.f10168a);
        return gVar;
    }

    @Override // Ef.N, Bf.InterfaceC0748a
    public final <V> V R(InterfaceC0748a.InterfaceC0012a<V> interfaceC0012a) {
        j<InterfaceC0748a.InterfaceC0012a<?>, ?> jVar = this.f5571Z;
        if (jVar == null || !jVar.f9910a.equals(interfaceC0012a)) {
            return null;
        }
        return (V) jVar.b;
    }

    @Override // Ef.N, Bf.e0
    public final boolean isConst() {
        AbstractC3250C type = getType();
        if (this.f5570Y) {
            l.f(type, "type");
            if (((yf.j.G(type) || q.a(type)) && !o0.f(type)) || yf.j.D(type, m.a.f30486f)) {
                Sf.f fVar = x.f8482a;
                C1196c ENHANCED_NULLABILITY_ANNOTATION = B.f4402p;
                l.e(ENHANCED_NULLABILITY_ANNOTATION, "ENHANCED_NULLABILITY_ANNOTATION");
                if (!InterfaceC3354b.a.t(type, ENHANCED_NULLABILITY_ANNOTATION) || yf.j.D(type, m.a.f30486f)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // Ef.a0, Bf.InterfaceC0748a
    public final boolean j0() {
        return false;
    }
}
