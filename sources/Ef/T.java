package Ef;

import Bf.InterfaceC0758k;
import ag.C1196c;
import ag.C1199f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kg.c;

/* JADX INFO: loaded from: classes6.dex */
public final class T extends kg.j {
    public final Bf.B b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C1196c f2313c;

    public T(Bf.B moduleDescriptor, C1196c fqName) {
        kotlin.jvm.internal.l.f(moduleDescriptor, "moduleDescriptor");
        kotlin.jvm.internal.l.f(fqName, "fqName");
        this.b = moduleDescriptor;
        this.f2313c = fqName;
    }

    @Override // kg.j, kg.l
    public final Collection<InterfaceC0758k> d(kg.d kindFilter, lf.l<? super C1199f, Boolean> nameFilter) {
        kotlin.jvm.internal.l.f(kindFilter, "kindFilter");
        kotlin.jvm.internal.l.f(nameFilter, "nameFilter");
        boolean zA = kindFilter.a(kg.d.f23349h);
        Xe.w wVar = Xe.w.f10168a;
        if (!zA) {
            return wVar;
        }
        C1196c c1196c = this.f2313c;
        if (c1196c.d()) {
            if (kindFilter.f23361a.contains(c.b.f23345a)) {
                return wVar;
            }
        }
        Bf.B b = this.b;
        Collection<C1196c> collectionG = b.g(c1196c, nameFilter);
        ArrayList arrayList = new ArrayList(collectionG.size());
        Iterator<C1196c> it = collectionG.iterator();
        while (it.hasNext()) {
            C1199f c1199fF = it.next().f();
            kotlin.jvm.internal.l.e(c1199fF, "subFqName.shortName()");
            if (nameFilter.invoke(c1199fF).booleanValue()) {
                Bf.I i10 = null;
                if (!c1199fF.b) {
                    Bf.I iX = b.x(c1196c.c(c1199fF));
                    if (!iX.isEmpty()) {
                        i10 = iX;
                    }
                }
                Ag.a.e(arrayList, i10);
            }
        }
        return arrayList;
    }

    @Override // kg.j, kg.i
    public final Set<C1199f> f() {
        return Xe.y.f10170a;
    }

    public final String toString() {
        return "subpackages of " + this.f2313c + " from " + this.b;
    }
}
