package Ef;

import A3.s2;
import Bf.InterfaceC0758k;
import Bf.InterfaceC0760m;
import Cf.h;
import ag.C1196c;
import java.util.List;
import sf.InterfaceC3339k;

/* JADX INFO: loaded from: classes6.dex */
public final class C extends AbstractC0813p implements Bf.I {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ InterfaceC3339k<Object>[] f2248h;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final I f2249c;
    public final C1196c d;
    public final qg.i e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final qg.i f2250f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final kg.h f2251g;

    static {
        kotlin.jvm.internal.E e = kotlin.jvm.internal.D.f23411a;
        f2248h = new InterfaceC3339k[]{e.f(new kotlin.jvm.internal.v(e.b(C.class), "fragments", "getFragments()Ljava/util/List;")), e.f(new kotlin.jvm.internal.v(e.b(C.class), "empty", "getEmpty()Z"))};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C(I module, C1196c fqName, qg.c storageManager) {
        super(h.a.f1738a, fqName.g());
        kotlin.jvm.internal.l.f(module, "module");
        kotlin.jvm.internal.l.f(fqName, "fqName");
        kotlin.jvm.internal.l.f(storageManager, "storageManager");
        this.f2249c = module;
        this.d = fqName;
        this.e = storageManager.e(new A(this));
        this.f2250f = storageManager.e(new C0822z(this));
        this.f2251g = new kg.h(storageManager, new B(this));
    }

    @Override // Bf.I
    public final List<Bf.E> H() {
        return (List) s2.k(this.e, f2248h[0]);
    }

    @Override // Bf.I
    public final C1196c c() {
        return this.d;
    }

    @Override // Bf.InterfaceC0758k
    public final InterfaceC0758k d() {
        C1196c c1196c = this.d;
        if (c1196c.d()) {
            return null;
        }
        C1196c c1196cE = c1196c.e();
        kotlin.jvm.internal.l.e(c1196cE, "fqName.parent()");
        return this.f2249c.x(c1196cE);
    }

    public final boolean equals(Object obj) {
        Bf.I i10 = obj instanceof Bf.I ? (Bf.I) obj : null;
        if (i10 == null) {
            return false;
        }
        if (kotlin.jvm.internal.l.a(this.d, i10.c())) {
            return kotlin.jvm.internal.l.a(this.f2249c, i10.getModule());
        }
        return false;
    }

    @Override // Bf.I
    public final I getModule() {
        return this.f2249c;
    }

    public final int hashCode() {
        return this.d.hashCode() + (this.f2249c.hashCode() * 31);
    }

    @Override // Bf.I
    public final boolean isEmpty() {
        return ((Boolean) s2.k(this.f2250f, f2248h[1])).booleanValue();
    }

    @Override // Bf.I
    public final kg.i l() {
        return this.f2251g;
    }

    @Override // Bf.InterfaceC0758k
    public final <R, D> R n0(InterfaceC0760m<R, D> interfaceC0760m, D d) {
        return (R) interfaceC0760m.m(this, d);
    }
}
