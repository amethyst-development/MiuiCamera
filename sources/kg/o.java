package kg;

import A3.s2;
import Bf.InterfaceC0755h;
import Bf.M;
import Bf.T;
import Xe.u;
import ag.C1199f;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.D;
import kotlin.jvm.internal.E;
import kotlin.jvm.internal.v;
import pg.C3164d;
import sf.InterfaceC3339k;

/* JADX INFO: loaded from: classes6.dex */
public final class o extends j {
    public static final /* synthetic */ InterfaceC3339k<Object>[] e;
    public final C3164d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final qg.i f23371c;
    public final qg.i d;

    static {
        E e2 = D.f23411a;
        e = new InterfaceC3339k[]{e2.f(new v(e2.b(o.class), "functions", "getFunctions()Ljava/util/List;")), e2.f(new v(e2.b(o.class), "properties", "getProperties()Ljava/util/List;"))};
    }

    public o(qg.l storageManager, C3164d c3164d) {
        kotlin.jvm.internal.l.f(storageManager, "storageManager");
        this.b = c3164d;
        this.f23371c = storageManager.e(new m(this));
        this.d = storageManager.e(new n(this, 0));
    }

    @Override // kg.j, kg.i
    public final Collection b(C1199f name, Jf.b bVar) {
        kotlin.jvm.internal.l.f(name, "name");
        List list = (List) s2.k(this.d, e[1]);
        Ag.f fVar = new Ag.f();
        for (Object obj : list) {
            if (kotlin.jvm.internal.l.a(((M) obj).getName(), name)) {
                fVar.add(obj);
            }
        }
        return fVar;
    }

    @Override // kg.j, kg.l
    public final Collection d(d kindFilter, lf.l nameFilter) {
        kotlin.jvm.internal.l.f(kindFilter, "kindFilter");
        kotlin.jvm.internal.l.f(nameFilter, "nameFilter");
        InterfaceC3339k<Object>[] interfaceC3339kArr = e;
        return u.h0((List) s2.k(this.f23371c, interfaceC3339kArr[0]), (List) s2.k(this.d, interfaceC3339kArr[1]));
    }

    @Override // kg.j, kg.l
    public final InterfaceC0755h e(C1199f name, Jf.b location) {
        kotlin.jvm.internal.l.f(name, "name");
        kotlin.jvm.internal.l.f(location, "location");
        return null;
    }

    @Override // kg.j, kg.i
    public final Collection g(C1199f name, Jf.b bVar) {
        kotlin.jvm.internal.l.f(name, "name");
        List list = (List) s2.k(this.f23371c, e[0]);
        Ag.f fVar = new Ag.f();
        for (Object obj : list) {
            if (kotlin.jvm.internal.l.a(((T) obj).getName(), name)) {
                fVar.add(obj);
            }
        }
        return fVar;
    }
}
