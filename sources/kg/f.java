package kg;

import A3.s2;
import Bf.InterfaceC0758k;
import Bf.InterfaceC0767u;
import Bf.M;
import Bf.T;
import Ef.AbstractC0799b;
import Xe.w;
import ag.C1199f;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.D;
import kotlin.jvm.internal.E;
import kotlin.jvm.internal.v;
import sf.InterfaceC3339k;

/* JADX INFO: loaded from: classes6.dex */
public abstract class f extends j {
    public static final /* synthetic */ InterfaceC3339k<Object>[] d;
    public final AbstractC0799b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final qg.i f23364c;

    static {
        E e = D.f23411a;
        d = new InterfaceC3339k[]{e.f(new v(e.b(f.class), "allDescriptors", "getAllDescriptors()Ljava/util/List;"))};
    }

    public f(qg.c cVar, AbstractC0799b abstractC0799b) {
        this.b = abstractC0799b;
        this.f23364c = cVar.e(new G7.c(this, 1));
    }

    @Override // kg.j, kg.i
    public final Collection b(C1199f name, Jf.b bVar) {
        kotlin.jvm.internal.l.f(name, "name");
        List list = (List) s2.k(this.f23364c, d[0]);
        Ag.f fVar = new Ag.f();
        for (Object obj : list) {
            if ((obj instanceof M) && kotlin.jvm.internal.l.a(((M) obj).getName(), name)) {
                fVar.add(obj);
            }
        }
        return fVar;
    }

    @Override // kg.j, kg.l
    public final Collection<InterfaceC0758k> d(d kindFilter, lf.l<? super C1199f, Boolean> nameFilter) {
        kotlin.jvm.internal.l.f(kindFilter, "kindFilter");
        kotlin.jvm.internal.l.f(nameFilter, "nameFilter");
        if (!kindFilter.a(d.f23355n.b)) {
            return w.f10168a;
        }
        return (List) s2.k(this.f23364c, d[0]);
    }

    @Override // kg.j, kg.i
    public final Collection<T> g(C1199f name, Jf.b bVar) {
        kotlin.jvm.internal.l.f(name, "name");
        List list = (List) s2.k(this.f23364c, d[0]);
        Ag.f fVar = new Ag.f();
        for (Object obj : list) {
            if ((obj instanceof T) && kotlin.jvm.internal.l.a(((T) obj).getName(), name)) {
                fVar.add(obj);
            }
        }
        return fVar;
    }

    public abstract List<InterfaceC0767u> h();
}
