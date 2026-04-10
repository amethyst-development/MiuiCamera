package R6;

import A.N2;
import J6.AbstractC0891a;
import J6.AbstractC0892b;
import b7.k;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import y6.InterfaceC3684h;
import y6.InterfaceC3687k;

/* JADX INFO: loaded from: classes2.dex */
public final class q extends AbstractC0892b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Class<?>[] f8243j = new Class[0];
    public final C b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final L6.n<?> f8244c;
    public final AbstractC0891a d;
    public final C1042d e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Class<?>[] f8245f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f8246g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public List<s> f8247h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final B f8248i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public q(C c6) {
        super(c6.d);
        this.b = c6;
        L6.n<?> nVar = c6.f8169a;
        this.f8244c = nVar;
        if (nVar == null) {
            this.d = null;
        } else {
            this.d = nVar.d();
        }
        C1042d c1042d = c6.e;
        this.e = c1042d;
        AbstractC0891a abstractC0891a = c6.f8172g;
        B bY = abstractC0891a.y(c1042d);
        this.f8248i = bY != null ? abstractC0891a.z(c1042d, bY) : bY;
    }

    public static q g(J6.i iVar, L6.n nVar, C1042d c1042d) {
        return new q(nVar, iVar, c1042d, Collections.emptyList());
    }

    @Override // J6.AbstractC0892b
    public final List<k> a() {
        Class<?> clsU;
        List<k> list = this.e.g().f8223c;
        if (list.isEmpty()) {
            return list;
        }
        ArrayList arrayList = null;
        for (k kVar : list) {
            if (this.f3941a.f3983a.isAssignableFrom(kVar.d.getReturnType())) {
                InterfaceC3684h.a aVarE = this.d.e(this.f8244c, kVar);
                if (aVarE == null || aVarE == InterfaceC3684h.a.d) {
                    Method method = kVar.d;
                    String name = method.getName();
                    if ((!"valueOf".equals(name) || method.getParameterCount() != 1) && (!"fromString".equals(name) || method.getParameterCount() != 1 || ((clsU = kVar.u(0)) != String.class && !CharSequence.class.isAssignableFrom(clsU)))) {
                    }
                }
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(kVar);
            }
        }
        return arrayList == null ? Collections.emptyList() : arrayList;
    }

    public final b7.k<Object, Object> b(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof b7.k) {
            return (b7.k) obj;
        }
        if (!(obj instanceof Class)) {
            throw new IllegalStateException("AnnotationIntrospector returned Converter definition of type " + obj.getClass().getName() + "; expected type Converter or Class<Converter> instead");
        }
        Class cls = (Class) obj;
        if (cls == k.a.class || b7.i.t(cls)) {
            return null;
        }
        if (!b7.k.class.isAssignableFrom(cls)) {
            throw new IllegalStateException(N2.f(cls, new StringBuilder("AnnotationIntrospector returned Class "), "; expected Class<Converter>"));
        }
        L6.n<?> nVar = this.f8244c;
        nVar.h();
        return (b7.k) b7.i.h(cls, nVar.k(J6.p.CAN_OVERRIDE_ACCESS_MODIFIERS));
    }

    public final List<s> c() {
        if (this.f8247h == null) {
            C c6 = this.b;
            if (!c6.f8174i) {
                c6.g();
            }
            this.f8247h = new ArrayList(c6.f8175j.values());
        }
        return this.f8247h;
    }

    public final Class<?>[] d() {
        if (!this.f8246g) {
            this.f8246g = true;
            AbstractC0891a abstractC0891a = this.d;
            Class<?>[] clsArrC0 = abstractC0891a == null ? null : abstractC0891a.c0(this.e);
            if (clsArrC0 == null && !this.f8244c.k(J6.p.DEFAULT_VIEW_INCLUSION)) {
                clsArrC0 = f8243j;
            }
            this.f8245f = clsArrC0;
        }
        return this.f8245f;
    }

    public final InterfaceC3687k.d e() {
        InterfaceC3687k.d dVarN;
        C1042d c1042d = this.e;
        AbstractC0891a abstractC0891a = this.d;
        if (abstractC0891a == null || (dVarN = abstractC0891a.n(c1042d)) == null) {
            dVarN = null;
        }
        InterfaceC3687k.d dVarF = this.f8244c.f(c1042d.b);
        return dVarF != null ? dVarN == null ? dVarF : dVarN.e(dVarF) : dVarN;
    }

    public final j f() {
        C c6 = this.b;
        if (c6 == null) {
            return null;
        }
        if (!c6.f8174i) {
            c6.g();
        }
        LinkedList<j> linkedList = c6.f8183r;
        if (linkedList == null) {
            return null;
        }
        if (linkedList.size() <= 1) {
            return c6.f8183r.get(0);
        }
        c6.h("Multiple 'as-value' properties defined (%s vs %s)", c6.f8183r.get(0), c6.f8183r.get(1));
        throw null;
    }

    public final boolean h(J6.x xVar) {
        s next;
        Iterator<s> it = c().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (next.w(xVar)) {
                break;
            }
        }
        return next != null;
    }

    public q(L6.n<?> nVar, J6.i iVar, C1042d c1042d, List<s> list) {
        super(iVar);
        this.b = null;
        this.f8244c = nVar;
        if (nVar == null) {
            this.d = null;
        } else {
            this.d = nVar.d();
        }
        this.e = c1042d;
        this.f8247h = list;
    }
}
