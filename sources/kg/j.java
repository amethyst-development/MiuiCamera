package kg;

import Bf.InterfaceC0755h;
import Bf.InterfaceC0758k;
import Bf.T;
import Xe.w;
import ag.C1199f;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public abstract class j implements i {
    @Override // kg.i
    public Set<C1199f> a() {
        Collection<InterfaceC0758k> collectionD = d(d.f23357p, Ag.e.f974a);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Object obj : collectionD) {
            if (obj instanceof T) {
                C1199f name = ((T) obj).getName();
                kotlin.jvm.internal.l.e(name, "it.name");
                linkedHashSet.add(name);
            }
        }
        return linkedHashSet;
    }

    @Override // kg.i
    public Collection b(C1199f name, Jf.b bVar) {
        kotlin.jvm.internal.l.f(name, "name");
        return w.f10168a;
    }

    @Override // kg.i
    public Set<C1199f> c() {
        Collection<InterfaceC0758k> collectionD = d(d.f23358q, Ag.e.f974a);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Object obj : collectionD) {
            if (obj instanceof T) {
                C1199f name = ((T) obj).getName();
                kotlin.jvm.internal.l.e(name, "it.name");
                linkedHashSet.add(name);
            }
        }
        return linkedHashSet;
    }

    @Override // kg.l
    public Collection<InterfaceC0758k> d(d kindFilter, lf.l<? super C1199f, Boolean> nameFilter) {
        kotlin.jvm.internal.l.f(kindFilter, "kindFilter");
        kotlin.jvm.internal.l.f(nameFilter, "nameFilter");
        return w.f10168a;
    }

    @Override // kg.l
    public InterfaceC0755h e(C1199f name, Jf.b location) {
        kotlin.jvm.internal.l.f(name, "name");
        kotlin.jvm.internal.l.f(location, "location");
        return null;
    }

    @Override // kg.i
    public Set<C1199f> f() {
        return null;
    }

    @Override // kg.i
    public Collection<? extends T> g(C1199f name, Jf.b bVar) {
        kotlin.jvm.internal.l.f(name, "name");
        return w.f10168a;
    }
}
