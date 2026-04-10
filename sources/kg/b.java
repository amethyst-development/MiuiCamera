package kg;

import Bf.InterfaceC0755h;
import Bf.InterfaceC0756i;
import Bf.InterfaceC0758k;
import Bf.T;
import Xe.w;
import Xe.y;
import ag.C1199f;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kg.i;
import zg.C3793a;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements i {
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i[] f23343c;

    public static final class a {
        public static i a(String debugName, Iterable iterable) {
            kotlin.jvm.internal.l.f(debugName, "debugName");
            Ag.f fVar = new Ag.f();
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                i iVar = (i) it.next();
                if (iVar != i.b.b) {
                    if (iVar instanceof b) {
                        Xe.q.I(fVar, ((b) iVar).f23343c);
                    } else {
                        fVar.add(iVar);
                    }
                }
            }
            int i10 = fVar.f981a;
            return i10 != 0 ? i10 != 1 ? new b(debugName, (i[]) fVar.toArray(new i[0])) : (i) fVar.get(0) : i.b.b;
        }
    }

    public b(String str, i[] iVarArr) {
        this.b = str;
        this.f23343c = iVarArr;
    }

    @Override // kg.i
    public final Set<C1199f> a() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (i iVar : this.f23343c) {
            Xe.q.H(linkedHashSet, iVar.a());
        }
        return linkedHashSet;
    }

    @Override // kg.i
    public final Collection b(C1199f name, Jf.b bVar) {
        kotlin.jvm.internal.l.f(name, "name");
        i[] iVarArr = this.f23343c;
        int length = iVarArr.length;
        if (length == 0) {
            return w.f10168a;
        }
        if (length == 1) {
            return iVarArr[0].b(name, bVar);
        }
        Collection collectionA = null;
        for (i iVar : iVarArr) {
            collectionA = C3793a.a(collectionA, iVar.b(name, bVar));
        }
        return collectionA == null ? y.f10170a : collectionA;
    }

    @Override // kg.i
    public final Set<C1199f> c() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (i iVar : this.f23343c) {
            Xe.q.H(linkedHashSet, iVar.c());
        }
        return linkedHashSet;
    }

    @Override // kg.l
    public final Collection<InterfaceC0758k> d(d kindFilter, lf.l<? super C1199f, Boolean> nameFilter) {
        kotlin.jvm.internal.l.f(kindFilter, "kindFilter");
        kotlin.jvm.internal.l.f(nameFilter, "nameFilter");
        i[] iVarArr = this.f23343c;
        int length = iVarArr.length;
        if (length == 0) {
            return w.f10168a;
        }
        if (length == 1) {
            return iVarArr[0].d(kindFilter, nameFilter);
        }
        Collection<InterfaceC0758k> collectionA = null;
        for (i iVar : iVarArr) {
            collectionA = C3793a.a(collectionA, iVar.d(kindFilter, nameFilter));
        }
        return collectionA == null ? y.f10170a : collectionA;
    }

    @Override // kg.l
    public final InterfaceC0755h e(C1199f name, Jf.b location) {
        kotlin.jvm.internal.l.f(name, "name");
        kotlin.jvm.internal.l.f(location, "location");
        InterfaceC0755h interfaceC0755h = null;
        for (i iVar : this.f23343c) {
            InterfaceC0755h interfaceC0755hE = iVar.e(name, location);
            if (interfaceC0755hE != null) {
                if (!(interfaceC0755hE instanceof InterfaceC0756i) || !((InterfaceC0756i) interfaceC0755hE).m0()) {
                    return interfaceC0755hE;
                }
                if (interfaceC0755h == null) {
                    interfaceC0755h = interfaceC0755hE;
                }
            }
        }
        return interfaceC0755h;
    }

    @Override // kg.i
    public final Set<C1199f> f() {
        i[] iVarArr = this.f23343c;
        kotlin.jvm.internal.l.f(iVarArr, "<this>");
        return k.a(iVarArr.length == 0 ? w.f10168a : new Xe.j(iVarArr));
    }

    /* JADX DEBUG: Type inference failed for r1v2. Raw type applied. Possible types: java.util.Collection<? extends Bf.T>, java.util.Collection<Bf.T> */
    @Override // kg.i
    public final Collection<T> g(C1199f name, Jf.b bVar) {
        kotlin.jvm.internal.l.f(name, "name");
        i[] iVarArr = this.f23343c;
        int length = iVarArr.length;
        if (length == 0) {
            return w.f10168a;
        }
        if (length == 1) {
            return iVarArr[0].g(name, bVar);
        }
        Collection<T> collectionA = null;
        for (i iVar : iVarArr) {
            collectionA = C3793a.a(collectionA, iVar.g(name, bVar));
        }
        return collectionA == null ? y.f10170a : collectionA;
    }

    public final String toString() {
        return this.b;
    }
}
