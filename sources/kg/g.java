package kg;

import Bf.InterfaceC0752e;
import Bf.InterfaceC0755h;
import Bf.InterfaceC0756i;
import Bf.InterfaceC0758k;
import Bf.Y;
import Xe.w;
import ag.C1199f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public final class g extends j {
    public final i b;

    public g(i workerScope) {
        kotlin.jvm.internal.l.f(workerScope, "workerScope");
        this.b = workerScope;
    }

    @Override // kg.j, kg.i
    public final Set<C1199f> a() {
        return this.b.a();
    }

    @Override // kg.j, kg.i
    public final Set<C1199f> c() {
        return this.b.c();
    }

    @Override // kg.j, kg.l
    public final Collection d(d kindFilter, lf.l nameFilter) {
        Collection collection;
        kotlin.jvm.internal.l.f(kindFilter, "kindFilter");
        kotlin.jvm.internal.l.f(nameFilter, "nameFilter");
        int i10 = d.f23353l & kindFilter.b;
        d dVar = i10 == 0 ? null : new d(i10, kindFilter.f23361a);
        if (dVar == null) {
            collection = w.f10168a;
        } else {
            Collection<InterfaceC0758k> collectionD = this.b.d(dVar, nameFilter);
            ArrayList arrayList = new ArrayList();
            for (Object obj : collectionD) {
                if (obj instanceof InterfaceC0756i) {
                    arrayList.add(obj);
                }
            }
            collection = arrayList;
        }
        return collection;
    }

    @Override // kg.j, kg.l
    public final InterfaceC0755h e(C1199f name, Jf.b location) {
        kotlin.jvm.internal.l.f(name, "name");
        kotlin.jvm.internal.l.f(location, "location");
        InterfaceC0755h interfaceC0755hE = this.b.e(name, location);
        if (interfaceC0755hE == null) {
            return null;
        }
        InterfaceC0752e interfaceC0752e = interfaceC0755hE instanceof InterfaceC0752e ? (InterfaceC0752e) interfaceC0755hE : null;
        if (interfaceC0752e != null) {
            return interfaceC0752e;
        }
        if (interfaceC0755hE instanceof Y) {
            return (Y) interfaceC0755hE;
        }
        return null;
    }

    @Override // kg.j, kg.i
    public final Set<C1199f> f() {
        return this.b.f();
    }

    public final String toString() {
        return "Classes from " + this.b;
    }
}
