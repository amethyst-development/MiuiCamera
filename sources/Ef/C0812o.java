package Ef;

import A3.C0671c2;
import ag.C1196c;
import ag.C1199f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: Ef.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C0812o implements Bf.H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<Bf.F> f2363a;
    public final String b;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.util.List<? extends Bf.F> */
    /* JADX WARN: Multi-variable type inference failed */
    public C0812o(List<? extends Bf.F> list, String debugName) {
        kotlin.jvm.internal.l.f(debugName, "debugName");
        this.f2363a = list;
        this.b = debugName;
        list.size();
        Xe.u.w0(list).size();
    }

    @Override // Bf.H
    public final boolean a(C1196c fqName) {
        kotlin.jvm.internal.l.f(fqName, "fqName");
        List<Bf.F> list = this.f2363a;
        if ((list instanceof Collection) && list.isEmpty()) {
            return true;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (!C0671c2.n((Bf.F) it.next(), fqName)) {
                return false;
            }
        }
        return true;
    }

    @Override // Bf.F
    public final List<Bf.E> b(C1196c fqName) {
        kotlin.jvm.internal.l.f(fqName, "fqName");
        ArrayList arrayList = new ArrayList();
        Iterator<Bf.F> it = this.f2363a.iterator();
        while (it.hasNext()) {
            C0671c2.e(it.next(), fqName, arrayList);
        }
        return Xe.u.s0(arrayList);
    }

    @Override // Bf.H
    public final void c(C1196c fqName, ArrayList arrayList) {
        kotlin.jvm.internal.l.f(fqName, "fqName");
        Iterator<Bf.F> it = this.f2363a.iterator();
        while (it.hasNext()) {
            C0671c2.e(it.next(), fqName, arrayList);
        }
    }

    @Override // Bf.F
    public final Collection<C1196c> g(C1196c fqName, lf.l<? super C1199f, Boolean> nameFilter) {
        kotlin.jvm.internal.l.f(fqName, "fqName");
        kotlin.jvm.internal.l.f(nameFilter, "nameFilter");
        HashSet hashSet = new HashSet();
        Iterator<Bf.F> it = this.f2363a.iterator();
        while (it.hasNext()) {
            hashSet.addAll(it.next().g(fqName, nameFilter));
        }
        return hashSet;
    }

    public final String toString() {
        return this.b;
    }
}
