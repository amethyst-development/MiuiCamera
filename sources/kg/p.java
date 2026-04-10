package kg;

import Bf.InterfaceC0755h;
import Bf.InterfaceC0758k;
import Bf.T;
import Bf.W;
import ag.C1199f;
import eg.C2275d;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kg.l;
import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;
import rg.i0;
import rg.m0;

/* JADX INFO: loaded from: classes6.dex */
public final class p implements i {
    public final i b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m0 f23372c;
    public HashMap d;
    public final We.n e;

    public static final class a extends Lambda implements InterfaceC2906a<Collection<? extends InterfaceC0758k>> {
        public a() {
            super(0);
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public final Collection<? extends InterfaceC0758k> invoke() {
            p pVar = p.this;
            return pVar.i(l.a.a(pVar.b, null, 3));
        }
    }

    public static final class b extends Lambda implements InterfaceC2906a<m0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ m0 f23374a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(m0 m0Var) {
            super(0);
            this.f23374a = m0Var;
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public final m0 invoke() {
            i0 i0VarG = this.f23374a.g();
            i0VarG.getClass();
            return m0.e(i0VarG);
        }
    }

    public p(i workerScope, m0 givenSubstitutor) {
        kotlin.jvm.internal.l.f(workerScope, "workerScope");
        kotlin.jvm.internal.l.f(givenSubstitutor, "givenSubstitutor");
        this.b = workerScope;
        Ag.a.w(new b(givenSubstitutor));
        i0 i0VarG = givenSubstitutor.g();
        kotlin.jvm.internal.l.e(i0VarG, "givenSubstitutor.substitution");
        this.f23372c = m0.e(C2275d.b(i0VarG));
        this.e = Ag.a.w(new a());
    }

    @Override // kg.i
    public final Set<C1199f> a() {
        return this.b.a();
    }

    @Override // kg.i
    public final Collection b(C1199f name, Jf.b bVar) {
        kotlin.jvm.internal.l.f(name, "name");
        return i(this.b.b(name, bVar));
    }

    @Override // kg.i
    public final Set<C1199f> c() {
        return this.b.c();
    }

    @Override // kg.l
    public final Collection<InterfaceC0758k> d(d kindFilter, lf.l<? super C1199f, Boolean> nameFilter) {
        kotlin.jvm.internal.l.f(kindFilter, "kindFilter");
        kotlin.jvm.internal.l.f(nameFilter, "nameFilter");
        return (Collection) this.e.getValue();
    }

    @Override // kg.l
    public final InterfaceC0755h e(C1199f name, Jf.b location) {
        kotlin.jvm.internal.l.f(name, "name");
        kotlin.jvm.internal.l.f(location, "location");
        InterfaceC0755h interfaceC0755hE = this.b.e(name, location);
        if (interfaceC0755hE != null) {
            return (InterfaceC0755h) h(interfaceC0755hE);
        }
        return null;
    }

    @Override // kg.i
    public final Set<C1199f> f() {
        return this.b.f();
    }

    @Override // kg.i
    public final Collection<? extends T> g(C1199f name, Jf.b bVar) {
        kotlin.jvm.internal.l.f(name, "name");
        return i(this.b.g(name, bVar));
    }

    public final <D extends InterfaceC0758k> D h(D d) {
        m0 m0Var = this.f23372c;
        if (m0Var.f28023a.e()) {
            return d;
        }
        if (this.d == null) {
            this.d = new HashMap();
        }
        HashMap map = this.d;
        kotlin.jvm.internal.l.c(map);
        Object objB = map.get(d);
        if (objB == null) {
            if (!(d instanceof W)) {
                throw new IllegalStateException(("Unknown descriptor in scope: " + d).toString());
            }
            objB = ((W) d).b(m0Var);
            if (objB == null) {
                throw new AssertionError("We expect that no conflict should happen while substitution is guaranteed to generate invariant projection, but " + d + " substitution fails");
            }
            map.put(d, objB);
        }
        return (D) objB;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: kg.p */
    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: java.util.Collection<? extends D extends Bf.k> */
    /* JADX WARN: Multi-variable type inference failed */
    public final <D extends InterfaceC0758k> Collection<D> i(Collection<? extends D> collection) {
        if (this.f23372c.f28023a.e() || collection.isEmpty()) {
            return collection;
        }
        int size = collection.size();
        LinkedHashSet linkedHashSet = new LinkedHashSet(size >= 3 ? (size / 3) + size + 1 : 3);
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(h((InterfaceC0758k) it.next()));
        }
        return linkedHashSet;
    }
}
