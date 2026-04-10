package Of;

import A3.C0671c2;
import A3.s2;
import Bf.InterfaceC0752e;
import Bf.InterfaceC0755h;
import Bf.InterfaceC0756i;
import Bf.InterfaceC0758k;
import Bf.T;
import ag.C1199f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.D;
import kotlin.jvm.internal.E;
import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;
import sf.InterfaceC3339k;
import zg.C3793a;

/* JADX INFO: loaded from: classes6.dex */
public final class c implements kg.i {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ InterfaceC3339k<Object>[] f6276f;
    public final Nf.g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m f6277c;
    public final n d;
    public final qg.i e;

    public static final class a extends Lambda implements InterfaceC2906a<kg.i[]> {
        public a() {
            super(0);
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public final kg.i[] invoke() {
            c cVar = c.this;
            m mVar = cVar.f6277c;
            mVar.getClass();
            Collection<Tf.r> collectionValues = ((Map) s2.k(mVar.f6331j, m.f6327n[0])).values();
            ArrayList arrayList = new ArrayList();
            for (Tf.r rVar : collectionValues) {
                Nf.c cVar2 = cVar.b.f5867a;
                pg.m mVarA = cVar2.d.a(cVar.f6277c, rVar);
                if (mVarA != null) {
                    arrayList.add(mVarA);
                }
            }
            return (kg.i[]) C3793a.b(arrayList).toArray(new kg.i[0]);
        }
    }

    static {
        E e = D.f23411a;
        f6276f = new InterfaceC3339k[]{e.f(new kotlin.jvm.internal.v(e.b(c.class), "kotlinScopes", "getKotlinScopes()[Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;"))};
    }

    public c(Nf.g gVar, Rf.t tVar, m packageFragment) {
        kotlin.jvm.internal.l.f(packageFragment, "packageFragment");
        this.b = gVar;
        this.f6277c = packageFragment;
        this.d = new n(gVar, tVar, packageFragment);
        this.e = gVar.f5867a.f5840a.e(new a());
    }

    @Override // kg.i
    public final Set<C1199f> a() {
        kg.i[] iVarArrH = h();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (kg.i iVar : iVarArrH) {
            Xe.q.H(linkedHashSet, iVar.a());
        }
        linkedHashSet.addAll(this.d.a());
        return linkedHashSet;
    }

    @Override // kg.i
    public final Collection b(C1199f name, Jf.b bVar) {
        kotlin.jvm.internal.l.f(name, "name");
        i(name, bVar);
        kg.i[] iVarArrH = h();
        this.d.getClass();
        Collection collectionA = Xe.w.f10168a;
        for (kg.i iVar : iVarArrH) {
            collectionA = C3793a.a(collectionA, iVar.b(name, bVar));
        }
        return collectionA == null ? Xe.y.f10170a : collectionA;
    }

    @Override // kg.i
    public final Set<C1199f> c() {
        kg.i[] iVarArrH = h();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (kg.i iVar : iVarArrH) {
            Xe.q.H(linkedHashSet, iVar.c());
        }
        linkedHashSet.addAll(this.d.c());
        return linkedHashSet;
    }

    @Override // kg.l
    public final Collection<InterfaceC0758k> d(kg.d kindFilter, lf.l<? super C1199f, Boolean> nameFilter) {
        kotlin.jvm.internal.l.f(kindFilter, "kindFilter");
        kotlin.jvm.internal.l.f(nameFilter, "nameFilter");
        kg.i[] iVarArrH = h();
        Collection<InterfaceC0758k> collectionD = this.d.d(kindFilter, nameFilter);
        for (kg.i iVar : iVarArrH) {
            collectionD = C3793a.a(collectionD, iVar.d(kindFilter, nameFilter));
        }
        return collectionD == null ? Xe.y.f10170a : collectionD;
    }

    @Override // kg.l
    public final InterfaceC0755h e(C1199f name, Jf.b location) {
        kotlin.jvm.internal.l.f(name, "name");
        kotlin.jvm.internal.l.f(location, "location");
        i(name, location);
        n nVar = this.d;
        nVar.getClass();
        InterfaceC0755h interfaceC0755h = null;
        InterfaceC0752e interfaceC0752eW = nVar.w(name, null);
        if (interfaceC0752eW != null) {
            return interfaceC0752eW;
        }
        for (kg.i iVar : h()) {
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
        kg.i[] iVarArrH = h();
        kotlin.jvm.internal.l.f(iVarArrH, "<this>");
        HashSet hashSetA = kg.k.a(iVarArrH.length == 0 ? Xe.w.f10168a : new Xe.j(iVarArrH));
        if (hashSetA == null) {
            return null;
        }
        hashSetA.addAll(this.d.f());
        return hashSetA;
    }

    @Override // kg.i
    public final Collection<T> g(C1199f name, Jf.b bVar) {
        kotlin.jvm.internal.l.f(name, "name");
        i(name, bVar);
        kg.i[] iVarArrH = h();
        Collection<T> collectionG = this.d.g(name, bVar);
        for (kg.i iVar : iVarArrH) {
            collectionG = C3793a.a(collectionG, iVar.g(name, bVar));
        }
        return collectionG == null ? Xe.y.f10170a : collectionG;
    }

    public final kg.i[] h() {
        return (kg.i[]) s2.k(this.e, f6276f[0]);
    }

    public final void i(C1199f name, Jf.b location) {
        kotlin.jvm.internal.l.f(name, "name");
        kotlin.jvm.internal.l.f(location, "location");
        Nf.c cVar = this.b.f5867a;
        C0671c2.x(cVar.f5850n, location, this.f6277c, name);
    }

    public final String toString() {
        return "scope for " + this.f6277c;
    }
}
