package Ef;

import Bf.C0769w;
import Bf.C0770x;
import Bf.InterfaceC0758k;
import Bf.InterfaceC0760m;
import Bf.InterfaceC0771y;
import Cf.h;
import Ef.L;
import ag.C1196c;
import ag.C1199f;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import qg.c;

/* JADX INFO: loaded from: classes6.dex */
public final class I extends AbstractC0813p implements Bf.B {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final qg.c f2258c;
    public final yf.j d;
    public final Map<kotlin.jvm.internal.G, Object> e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final L f2259f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public F f2260g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Bf.F f2261h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f2262i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final qg.g<C1196c, Bf.I> f2263j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final We.n f2264k;

    public I() {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I(C1199f moduleName, qg.c cVar, yf.j jVar, int i10) {
        super(h.a.f1738a, moduleName);
        Xe.x xVar = Xe.x.f10169a;
        kotlin.jvm.internal.l.f(moduleName, "moduleName");
        this.f2258c = cVar;
        this.d = jVar;
        if (!moduleName.b) {
            throw new IllegalArgumentException("Module name must be special: " + moduleName);
        }
        this.e = xVar;
        L.f2273a.getClass();
        L l8 = (L) D(L.a.b);
        this.f2259f = l8 == null ? L.b.b : l8;
        this.f2262i = true;
        this.f2263j = cVar.c(new H(this));
        this.f2264k = Ag.a.w(new G(this));
    }

    @Override // Bf.B
    public final <T> T D(kotlin.jvm.internal.G capability) {
        kotlin.jvm.internal.l.f(capability, "capability");
        T t10 = (T) this.e.get(capability);
        if (t10 == null) {
            return null;
        }
        return t10;
    }

    @Override // Bf.B
    public final List<Bf.B> L() {
        if (this.f2260g != null) {
            return Xe.w.f10168a;
        }
        StringBuilder sb2 = new StringBuilder("Dependencies of module ");
        String str = getName().f10869a;
        kotlin.jvm.internal.l.e(str, "name.toString()");
        sb2.append(str);
        sb2.append(" were not set");
        throw new AssertionError(sb2.toString());
    }

    @Override // Bf.InterfaceC0758k
    public final InterfaceC0758k d() {
        return null;
    }

    @Override // Bf.B
    public final Collection<C1196c> g(C1196c fqName, lf.l<? super C1199f, Boolean> nameFilter) {
        kotlin.jvm.internal.l.f(fqName, "fqName");
        kotlin.jvm.internal.l.f(nameFilter, "nameFilter");
        z0();
        z0();
        return ((C0812o) this.f2264k.getValue()).g(fqName, nameFilter);
    }

    @Override // Bf.B
    public final yf.j j() {
        return this.d;
    }

    @Override // Bf.InterfaceC0758k
    public final <R, D> R n0(InterfaceC0760m<R, D> interfaceC0760m, D d) {
        return (R) interfaceC0760m.n(this, d);
    }

    @Override // Bf.B
    public final boolean t(Bf.B targetModule) {
        kotlin.jvm.internal.l.f(targetModule, "targetModule");
        if (equals(targetModule)) {
            return true;
        }
        kotlin.jvm.internal.l.c(this.f2260g);
        if (Xe.u.O(Xe.y.f10170a, targetModule)) {
            return true;
        }
        L();
        Xe.w.f10168a.contains(targetModule);
        return targetModule.L().contains(this);
    }

    @Override // Ef.AbstractC0813p
    public final String toString() {
        String strK0 = AbstractC0813p.k0(this);
        return this.f2262i ? strK0 : strK0.concat(" !isValid");
    }

    @Override // Bf.B
    public final Bf.I x(C1196c fqName) {
        kotlin.jvm.internal.l.f(fqName, "fqName");
        z0();
        return (Bf.I) ((c.k) this.f2263j).invoke(fqName);
    }

    public final void z0() {
        We.s sVar;
        if (this.f2262i) {
            return;
        }
        InterfaceC0771y interfaceC0771y = (InterfaceC0771y) D(C0770x.f1245a);
        if (interfaceC0771y != null) {
            interfaceC0771y.a();
            sVar = We.s.f9920a;
        } else {
            sVar = null;
        }
        if (sVar != null) {
            return;
        }
        String message = "Accessing invalid module descriptor " + this;
        kotlin.jvm.internal.l.f(message, "message");
        throw new C0769w(message);
    }
}
