package Mf;

import Bf.A;
import Bf.InterfaceC0748a;
import Bf.InterfaceC0749b;
import Bf.InterfaceC0758k;
import Bf.InterfaceC0767u;
import Bf.P;
import Bf.T;
import Bf.U;
import Bf.d0;
import Bf.r;
import Cf.h;
import Ef.AbstractC0820x;
import Ef.Q;
import Ef.S;
import Jg.i;
import We.j;
import ag.C1199f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.l;
import rg.AbstractC3250C;
import rg.m0;
import xg.g;
import xg.k;
import xg.s;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends S implements Mf.a {

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final a f5565e0 = new a();

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final b f5566f0 = new b();

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public int f5567c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final boolean f5568d0;

    public static class a implements InterfaceC0748a.InterfaceC0012a<d0> {
    }

    public static class b implements InterfaceC0748a.InterfaceC0012a<Boolean> {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(InterfaceC0758k interfaceC0758k, T t10, Cf.h hVar, C1199f c1199f, InterfaceC0749b.a aVar, U u10, boolean z4) {
        super(interfaceC0758k, t10, hVar, c1199f, aVar, u10);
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
        if (aVar == null) {
            G(3);
            throw null;
        }
        if (u10 == null) {
            G(4);
            throw null;
        }
        this.f5567c0 = 0;
        this.f5568d0 = z4;
    }

    public static /* synthetic */ void G(int i10) {
        String str = (i10 == 13 || i10 == 18 || i10 == 21) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 13 || i10 == 18 || i10 == 21) ? 2 : 3];
        switch (i10) {
            case 1:
            case 6:
            case 16:
                objArr[0] = "annotations";
                break;
            case 2:
            case 7:
                objArr[0] = "name";
                break;
            case 3:
            case 15:
                objArr[0] = "kind";
                break;
            case 4:
            case 8:
            case 17:
                objArr[0] = "source";
                break;
            case 5:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 9:
                objArr[0] = "contextReceiverParameters";
                break;
            case 10:
                objArr[0] = "typeParameters";
                break;
            case 11:
                objArr[0] = "unsubstitutedValueParameters";
                break;
            case 12:
                objArr[0] = "visibility";
                break;
            case 13:
            case 18:
            case 21:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor";
                break;
            case 14:
                objArr[0] = "newOwner";
                break;
            case 19:
                objArr[0] = "enhancedValueParameterTypes";
                break;
            case 20:
                objArr[0] = "enhancedReturnType";
                break;
        }
        if (i10 == 13) {
            objArr[1] = "initialize";
        } else if (i10 == 18) {
            objArr[1] = "createSubstitutedCopy";
        } else if (i10 != 21) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor";
        } else {
            objArr[1] = "enhance";
        }
        switch (i10) {
            case 5:
            case 6:
            case 7:
            case 8:
                objArr[2] = "createJavaMethod";
                break;
            case 9:
            case 10:
            case 11:
            case 12:
                objArr[2] = "initialize";
                break;
            case 13:
            case 18:
            case 21:
                break;
            case 14:
            case 15:
            case 16:
            case 17:
                objArr[2] = "createSubstitutedCopy";
                break;
            case 19:
            case 20:
                objArr[2] = "enhance";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 13 && i10 != 18 && i10 != 21) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public static e Q0(InterfaceC0758k interfaceC0758k, Nf.e eVar, C1199f c1199f, Qf.a aVar, boolean z4) {
        if (interfaceC0758k == null) {
            G(5);
            throw null;
        }
        if (c1199f == null) {
            G(7);
            throw null;
        }
        if (aVar != null) {
            return new e(interfaceC0758k, null, eVar, c1199f, InterfaceC0749b.a.f1208a, aVar, z4);
        }
        G(8);
        throw null;
    }

    @Override // Ef.S, Ef.AbstractC0820x
    public final AbstractC0820x C0(InterfaceC0749b.a aVar, InterfaceC0758k interfaceC0758k, InterfaceC0767u interfaceC0767u, U u10, Cf.h hVar, C1199f c1199f) {
        if (interfaceC0758k == null) {
            G(14);
            throw null;
        }
        if (aVar == null) {
            G(15);
            throw null;
        }
        if (hVar == null) {
            G(16);
            throw null;
        }
        T t10 = (T) interfaceC0767u;
        if (c1199f == null) {
            c1199f = getName();
        }
        e eVar = new e(interfaceC0758k, t10, hVar, c1199f, aVar, u10, this.f5568d0);
        int i10 = this.f5567c0;
        boolean z4 = false;
        if (i10 != 1) {
            if (i10 == 2) {
                z4 = true;
            } else if (i10 != 3) {
                if (i10 != 4) {
                    throw null;
                }
                z4 = true;
            }
        }
        eVar.R0(z4, f.b(i10));
        return eVar;
    }

    @Override // Mf.a
    public final Mf.a J(AbstractC3250C abstractC3250C, ArrayList arrayList, AbstractC3250C abstractC3250C2, j jVar) {
        ArrayList arrayListJ = i.j(arrayList, e(), this);
        Q qH = abstractC3250C == null ? null : dg.h.h(this, abstractC3250C, h.a.f1738a);
        AbstractC0820x.a aVarG0 = G0(m0.b);
        aVarG0.f2404g = arrayListJ;
        aVarG0.f2408k = abstractC3250C2;
        aVarG0.f2406i = qH;
        aVarG0.f2413p = true;
        aVarG0.f2412o = true;
        e eVar = (e) aVarG0.f2421x.D0(aVarG0);
        if (jVar != null) {
            eVar.H0((InterfaceC0748a.InterfaceC0012a) jVar.f9910a, jVar.b);
        }
        if (eVar != null) {
            return eVar;
        }
        G(21);
        throw null;
    }

    @Override // Ef.S
    public final S P0(Q q10, P p10, List list, List list2, List list3, AbstractC3250C abstractC3250C, A a10, r rVar, Map map) {
        xg.g bVar;
        if (list == null) {
            G(9);
            throw null;
        }
        if (list2 == null) {
            G(10);
            throw null;
        }
        if (list3 == null) {
            G(11);
            throw null;
        }
        if (rVar == null) {
            G(12);
            throw null;
        }
        super.P0(q10, p10, list, list2, list3, abstractC3250C, a10, rVar, map);
        s.f30172a.getClass();
        for (k kVar : s.b) {
            kVar.getClass();
            C1199f c1199f = kVar.f30163a;
            if (c1199f == null || l.a(getName(), c1199f)) {
                Cg.g gVar = kVar.b;
                if (gVar != null) {
                    String strB = getName().b();
                    l.e(strB, "functionDescriptor.name.asString()");
                    if (!gVar.a(strB)) {
                        continue;
                    }
                }
                Collection<C1199f> collection = kVar.f30164c;
                if (collection == null || collection.contains(getName())) {
                    xg.f[] fVarArr = kVar.e;
                    int length = fVarArr.length;
                    int i10 = 0;
                    while (true) {
                        if (i10 >= length) {
                            bVar = kVar.d.invoke(this) != null ? new g.b(false) : g.c.b;
                        } else {
                            if (fVarArr[i10].a(this) != null) {
                                bVar = new g.b(false);
                                break;
                            }
                            i10++;
                        }
                    }
                    this.f2389m = bVar.f30159a;
                    return this;
                }
            }
        }
        bVar = g.a.b;
        this.f2389m = bVar.f30159a;
        return this;
    }

    public final void R0(boolean z4, boolean z7) {
        this.f5567c0 = z4 ? z7 ? 4 : 2 : z7 ? 3 : 1;
    }

    @Override // Ef.AbstractC0820x, Bf.InterfaceC0748a
    public final boolean j0() {
        return f.b(this.f5567c0);
    }
}
