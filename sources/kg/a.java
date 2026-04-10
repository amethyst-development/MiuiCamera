package kg;

import Bf.InterfaceC0755h;
import Bf.InterfaceC0758k;
import Bf.T;
import ag.C1199f;
import java.util.Collection;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public abstract class a implements i {
    @Override // kg.i
    public final Set<C1199f> a() {
        return i().a();
    }

    @Override // kg.i
    public Collection b(C1199f name, Jf.b bVar) {
        kotlin.jvm.internal.l.f(name, "name");
        return i().b(name, bVar);
    }

    @Override // kg.i
    public final Set<C1199f> c() {
        return i().c();
    }

    @Override // kg.l
    public Collection<InterfaceC0758k> d(d kindFilter, lf.l<? super C1199f, Boolean> nameFilter) {
        kotlin.jvm.internal.l.f(kindFilter, "kindFilter");
        kotlin.jvm.internal.l.f(nameFilter, "nameFilter");
        return i().d(kindFilter, nameFilter);
    }

    @Override // kg.l
    public final InterfaceC0755h e(C1199f name, Jf.b location) {
        kotlin.jvm.internal.l.f(name, "name");
        kotlin.jvm.internal.l.f(location, "location");
        return i().e(name, location);
    }

    @Override // kg.i
    public final Set<C1199f> f() {
        return i().f();
    }

    /* JADX DEBUG: Type inference failed for r1v2. Raw type applied. Possible types: java.util.Collection<? extends Bf.T>, java.util.Collection<Bf.T> */
    @Override // kg.i
    public Collection<T> g(C1199f name, Jf.b bVar) {
        kotlin.jvm.internal.l.f(name, "name");
        return i().g(name, bVar);
    }

    public final i h() {
        if (!(i() instanceof a)) {
            return i();
        }
        i iVarI = i();
        kotlin.jvm.internal.l.d(iVarI, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.scopes.AbstractScopeAdapter");
        return ((a) iVarI).h();
    }

    public abstract i i();
}
