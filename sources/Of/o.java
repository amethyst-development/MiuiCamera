package Of;

import A.C0535a3;
import A3.s2;
import Bf.EnumC0753f;
import Bf.InterfaceC0758k;
import Bf.M;
import Bf.P;
import Bf.T;
import Bf.d0;
import Ef.AbstractC0820x;
import Ef.Z;
import Eg.J;
import Eg.V;
import Kf.I;
import Xe.A;
import Xe.B;
import ag.C1199f;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import hg.C2718b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kg.c;
import kg.i;
import kotlin.jvm.internal.D;
import kotlin.jvm.internal.E;
import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;
import qg.c;
import rg.AbstractC3250C;
import rg.n0;
import rg.o0;
import rg.q0;
import sf.InterfaceC3339k;
import yf.m;

/* JADX INFO: loaded from: classes6.dex */
public abstract class o extends kg.j {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ InterfaceC3339k<Object>[] f6348m;
    public final Nf.g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o f6349c;
    public final qg.i<Collection<InterfaceC0758k>> d;
    public final qg.i<Of.b> e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final qg.g<C1199f, Collection<T>> f6350f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final qg.h<C1199f, M> f6351g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final qg.g<C1199f, Collection<T>> f6352h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final qg.i f6353i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final qg.i f6354j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final qg.i f6355k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final qg.g<C1199f, List<M>> f6356l;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AbstractC3250C f6357a;
        public final List<d0> b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ArrayList f6358c;
        public final List<String> d;

        public a(AbstractC3250C abstractC3250C, List list, ArrayList arrayList, List list2) {
            this.f6357a = abstractC3250C;
            this.b = list;
            this.f6358c = arrayList;
            this.d = list2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f6357a.equals(aVar.f6357a) && kotlin.jvm.internal.l.a(null, null) && this.b.equals(aVar.b) && this.f6358c.equals(aVar.f6358c) && this.d.equals(aVar.d);
        }

        public final int hashCode() {
            return this.d.hashCode() + ((this.f6358c.hashCode() + ((this.b.hashCode() + (this.f6357a.hashCode() * 961)) * 31)) * 961);
        }

        public final String toString() {
            return "MethodSignatureData(returnType=" + this.f6357a + ", receiverType=null, valueParameters=" + this.b + ", typeParameters=" + this.f6358c + ", hasStableParameterNames=false, errors=" + this.d + ')';
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List<d0> f6359a;
        public final boolean b;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.util.List<? extends Bf.d0> */
        /* JADX WARN: Multi-variable type inference failed */
        public b(List<? extends d0> list, boolean z4) {
            this.f6359a = list;
            this.b = z4;
        }
    }

    public static final class c extends Lambda implements InterfaceC2906a<Collection<? extends InterfaceC0758k>> {
        public c() {
            super(0);
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public final Collection<? extends InterfaceC0758k> invoke() {
            kg.d kindFilter = kg.d.f23354m;
            kg.i.f23366a.getClass();
            i.a.C0330a nameFilter = i.a.b;
            o oVar = o.this;
            oVar.getClass();
            kotlin.jvm.internal.l.f(kindFilter, "kindFilter");
            kotlin.jvm.internal.l.f(nameFilter, "nameFilter");
            Jf.b bVar = Jf.b.d;
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            if (kindFilter.a(kg.d.f23353l)) {
                for (C1199f c1199f : oVar.h(kindFilter, nameFilter)) {
                    nameFilter.invoke(c1199f);
                    Ag.a.e(linkedHashSet, oVar.e(c1199f, bVar));
                }
            }
            boolean zA = kindFilter.a(kg.d.f23350i);
            List<kg.c> list = kindFilter.f23361a;
            if (zA && !list.contains(c.a.f23344a)) {
                for (C1199f c1199f2 : oVar.i(kindFilter, nameFilter)) {
                    nameFilter.invoke(c1199f2);
                    linkedHashSet.addAll(oVar.g(c1199f2, bVar));
                }
            }
            if (kindFilter.a(kg.d.f23351j) && !list.contains(c.a.f23344a)) {
                for (C1199f c1199f3 : oVar.o(kindFilter)) {
                    nameFilter.invoke(c1199f3);
                    linkedHashSet.addAll(oVar.b(c1199f3, bVar));
                }
            }
            return Xe.u.s0(linkedHashSet);
        }
    }

    public static final class d extends Lambda implements InterfaceC2906a<Set<? extends C1199f>> {
        public d() {
            super(0);
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public final Set<? extends C1199f> invoke() {
            return o.this.h(kg.d.f23356o, null);
        }
    }

    public static final class e extends Lambda implements lf.l<C1199f, M> {
        public e() {
            super(1);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        /* JADX WARN: Removed duplicated region for block: B:42:0x00f2  */
        @Override // lf.l
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final M invoke(C1199f c1199f) {
            C1199f name = c1199f;
            kotlin.jvm.internal.l.f(name, "name");
            o oVar = o.this;
            o oVar2 = oVar.f6349c;
            if (oVar2 != null) {
                return oVar2.f6351g.invoke(name);
            }
            Rf.n nVarD = oVar.e.invoke().d(name);
            if (nVarD == null || nVarD.z()) {
                return null;
            }
            boolean z4 = !nVarD.isFinal();
            Nf.g gVar = oVar.b;
            Nf.e eVarA = C0535a3.A(gVar, nVarD);
            InterfaceC0758k interfaceC0758kQ = oVar.q();
            Bf.r rVarA = I.a(nVarD.getVisibility());
            C1199f name2 = nVarD.getName();
            Nf.c cVar = gVar.f5867a;
            Mf.g gVarI0 = Mf.g.I0(interfaceC0758kQ, eVarA, rVarA, z4, name2, cVar.f5846j.a(nVarD), nVarD.isFinal() && nVarD.isStatic());
            gVarI0.F0(null, null, null, null);
            AbstractC3250C abstractC3250CD = gVar.e.d(nVarD.getType(), V.o(n0.b, false, false, null, 7));
            if ((yf.j.G(abstractC3250CD) || yf.j.D(abstractC3250CD, m.a.f30486f)) && nVarD.isFinal()) {
                nVarD.isStatic();
            }
            Xe.w wVar = Xe.w.f10168a;
            gVarI0.H0(abstractC3250CD, wVar, oVar.p(), null, wVar);
            AbstractC3250C type = gVarI0.getType();
            if (type == null) {
                dg.i.a(67);
                throw null;
            }
            int i10 = dg.i.f21526a;
            if (!gVarI0.f2337f && !J.f(type)) {
                if (o0.b(type)) {
                    gVarI0.B0(null, new q(oVar, nVarD, gVarI0));
                } else {
                    yf.j jVarE = C2718b.e(gVarI0);
                    if (!yf.j.G(type)) {
                        sg.l lVar = sg.d.f28356a;
                        if (lVar.c(jVarE.u(), type) || lVar.c(jVarE.j("Number").m(), type) || lVar.c(jVarE.e(), type) || yf.q.a(type)) {
                        }
                    }
                }
            }
            cVar.f5843g.getClass();
            return gVarI0;
        }
    }

    public static final class f extends Lambda implements lf.l<C1199f, Collection<? extends T>> {
        public f() {
            super(1);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.l
        public final Collection<? extends T> invoke(C1199f c1199f) {
            C1199f name = c1199f;
            kotlin.jvm.internal.l.f(name, "name");
            o oVar = o.this;
            o oVar2 = oVar.f6349c;
            if (oVar2 != null) {
                return (Collection) ((c.k) oVar2.f6350f).invoke(name);
            }
            ArrayList arrayList = new ArrayList();
            Iterator<Rf.q> it = oVar.e.invoke().e(name).iterator();
            while (it.hasNext()) {
                Mf.e eVarT = oVar.t(it.next());
                if (oVar.r(eVarT)) {
                    oVar.b.f5867a.f5843g.getClass();
                    arrayList.add(eVarT);
                }
            }
            oVar.j(name, arrayList);
            return arrayList;
        }
    }

    public static final class g extends Lambda implements InterfaceC2906a<Of.b> {
        public g() {
            super(0);
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public final Of.b invoke() {
            return o.this.k();
        }
    }

    public static final class h extends Lambda implements InterfaceC2906a<Set<? extends C1199f>> {
        public h() {
            super(0);
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public final Set<? extends C1199f> invoke() {
            return o.this.i(kg.d.f23357p, null);
        }
    }

    public static final class i extends Lambda implements lf.l<C1199f, Collection<? extends T>> {
        public i() {
            super(1);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.l
        public final Collection<? extends T> invoke(C1199f c1199f) {
            C1199f name = c1199f;
            kotlin.jvm.internal.l.f(name, "name");
            o oVar = o.this;
            LinkedHashSet linkedHashSet = new LinkedHashSet((Collection) ((c.k) oVar.f6350f).invoke(name));
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : linkedHashSet) {
                String strA = Tf.u.a((T) obj, 2);
                Object arrayList = linkedHashMap.get(strA);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(strA, arrayList);
                }
                ((List) arrayList).add(obj);
            }
            for (List list : linkedHashMap.values()) {
                if (list.size() != 1) {
                    List list2 = list;
                    Collection collectionA = dg.s.a(list2, r.f6372a);
                    linkedHashSet.removeAll(list2);
                    linkedHashSet.addAll(collectionA);
                }
            }
            oVar.m(linkedHashSet, name);
            Nf.g gVar = oVar.b;
            return Xe.u.s0(gVar.f5867a.f5854r.c(gVar, linkedHashSet));
        }
    }

    public static final class j extends Lambda implements lf.l<C1199f, List<? extends M>> {
        public j() {
            super(1);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.l
        public final List<? extends M> invoke(C1199f c1199f) {
            C1199f name = c1199f;
            kotlin.jvm.internal.l.f(name, "name");
            ArrayList arrayList = new ArrayList();
            o oVar = o.this;
            Ag.a.e(arrayList, oVar.f6351g.invoke(name));
            oVar.n(name, arrayList);
            if (dg.i.n(oVar.q(), EnumC0753f.e)) {
                return Xe.u.s0(arrayList);
            }
            Nf.g gVar = oVar.b;
            return Xe.u.s0(gVar.f5867a.f5854r.c(gVar, arrayList));
        }
    }

    public static final class k extends Lambda implements InterfaceC2906a<Set<? extends C1199f>> {
        public k() {
            super(0);
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public final Set<? extends C1199f> invoke() {
            return o.this.o(kg.d.f23358q);
        }
    }

    static {
        E e2 = D.f23411a;
        f6348m = new InterfaceC3339k[]{e2.f(new kotlin.jvm.internal.v(e2.b(o.class), "functionNamesLazy", "getFunctionNamesLazy()Ljava/util/Set;")), e2.f(new kotlin.jvm.internal.v(e2.b(o.class), "propertyNamesLazy", "getPropertyNamesLazy()Ljava/util/Set;")), e2.f(new kotlin.jvm.internal.v(e2.b(o.class), "classNamesLazy", "getClassNamesLazy()Ljava/util/Set;"))};
    }

    public o(Nf.g c6, o oVar) {
        kotlin.jvm.internal.l.f(c6, "c");
        this.b = c6;
        this.f6349c = oVar;
        qg.c cVar = c6.f5867a.f5840a;
        c cVar2 = new c();
        cVar.getClass();
        this.d = new qg.d(cVar, cVar2);
        this.e = cVar.e(new g());
        this.f6350f = cVar.c(new f());
        this.f6351g = cVar.b(new e());
        this.f6352h = cVar.c(new i());
        this.f6353i = cVar.e(new h());
        this.f6354j = cVar.e(new k());
        this.f6355k = cVar.e(new d());
        this.f6356l = cVar.c(new j());
    }

    public static AbstractC3250C l(Rf.q method, Nf.g gVar) {
        kotlin.jvm.internal.l.f(method, "method");
        Pf.a aVarO = V.o(n0.b, method.p().f3559a.isAnnotation(), false, null, 6);
        return gVar.e.d(method.y(), aVarO);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v6, resolved type: A */
    /* JADX DEBUG: Multi-variable search result rejected for r7v4, resolved type: B */
    /* JADX WARN: Multi-variable type inference failed */
    public static b u(Nf.g gVar, AbstractC0820x abstractC0820x, List jValueParameters) {
        We.j jVar;
        C1199f name;
        kotlin.jvm.internal.l.f(jValueParameters, "jValueParameters");
        A aX0 = Xe.u.x0(jValueParameters);
        ArrayList arrayList = new ArrayList(Xe.m.y(aX0, 10));
        Iterator it = aX0.iterator();
        boolean z4 = false;
        boolean z7 = false;
        while (true) {
            B b4 = (B) it;
            if (!b4.f10149a.hasNext()) {
                return new b(Xe.u.s0(arrayList), z7);
            }
            Xe.z zVar = (Xe.z) b4.next();
            int i10 = zVar.f10171a;
            Rf.z zVar2 = (Rf.z) zVar.b;
            Nf.e eVarA = C0535a3.A(gVar, zVar2);
            Pf.a aVarO = V.o(n0.b, z4, z4, null, 7);
            boolean zB = zVar2.b();
            Nf.c cVar = gVar.f5867a;
            Pf.d dVar = gVar.e;
            Ef.I i11 = cVar.f5851o;
            if (zB) {
                Rf.w type = zVar2.getType();
                Rf.f fVar = type instanceof Rf.f ? (Rf.f) type : null;
                if (fVar == null) {
                    throw new AssertionError("Vararg parameter should be an array: " + zVar2);
                }
                q0 q0VarC = dVar.c(fVar, aVarO, true);
                jVar = new We.j(q0VarC, i11.d.f(q0VarC));
            } else {
                jVar = new We.j(dVar.d(zVar2.getType(), aVarO), null);
            }
            AbstractC3250C abstractC3250C = (AbstractC3250C) jVar.f9910a;
            AbstractC3250C abstractC3250C2 = (AbstractC3250C) jVar.b;
            if (kotlin.jvm.internal.l.a(abstractC0820x.getName().b(), "equals") && jValueParameters.size() == 1 && i11.d.o().equals(abstractC3250C)) {
                name = C1199f.f("other");
            } else {
                name = zVar2.getName();
                if (name == null) {
                    z7 = true;
                }
                if (name == null) {
                    name = C1199f.f(TtmlNode.TAG_P + i10);
                }
            }
            arrayList.add(new Z(abstractC0820x, null, i10, eVarA, name, abstractC3250C, false, false, false, abstractC3250C2, cVar.f5846j.a(zVar2)));
            z4 = false;
        }
    }

    @Override // kg.j, kg.i
    public final Set<C1199f> a() {
        return (Set) s2.k(this.f6353i, f6348m[0]);
    }

    @Override // kg.j, kg.i
    public Collection b(C1199f name, Jf.b bVar) {
        kotlin.jvm.internal.l.f(name, "name");
        return !c().contains(name) ? Xe.w.f10168a : (Collection) ((c.k) this.f6356l).invoke(name);
    }

    @Override // kg.j, kg.i
    public final Set<C1199f> c() {
        return (Set) s2.k(this.f6354j, f6348m[1]);
    }

    @Override // kg.j, kg.l
    public Collection<InterfaceC0758k> d(kg.d kindFilter, lf.l<? super C1199f, Boolean> nameFilter) {
        kotlin.jvm.internal.l.f(kindFilter, "kindFilter");
        kotlin.jvm.internal.l.f(nameFilter, "nameFilter");
        return this.d.invoke();
    }

    @Override // kg.j, kg.i
    public final Set<C1199f> f() {
        return (Set) s2.k(this.f6355k, f6348m[2]);
    }

    @Override // kg.j, kg.i
    public Collection<T> g(C1199f name, Jf.b location) {
        kotlin.jvm.internal.l.f(name, "name");
        kotlin.jvm.internal.l.f(location, "location");
        return !a().contains(name) ? Xe.w.f10168a : (Collection) ((c.k) this.f6352h).invoke(name);
    }

    public abstract Set h(kg.d dVar, i.a.C0330a c0330a);

    public abstract Set i(kg.d dVar, i.a.C0330a c0330a);

    public void j(C1199f name, ArrayList arrayList) {
        kotlin.jvm.internal.l.f(name, "name");
    }

    public abstract Of.b k();

    public abstract void m(LinkedHashSet linkedHashSet, C1199f c1199f);

    public abstract void n(C1199f c1199f, ArrayList arrayList);

    public abstract Set o(kg.d dVar);

    public abstract P p();

    public abstract InterfaceC0758k q();

    public boolean r(Mf.e eVar) {
        return true;
    }

    public abstract a s(Rf.q qVar, ArrayList arrayList, AbstractC3250C abstractC3250C, List list);

    /* JADX WARN: Type inference failed for: r4v2, types: [We.f, java.lang.Object] */
    public final Mf.e t(Rf.q method) {
        kotlin.jvm.internal.l.f(method, "method");
        Nf.g gVar = this.b;
        Mf.e eVarQ0 = Mf.e.Q0(q(), C0535a3.A(gVar, method), method.getName(), gVar.f5867a.f5846j.a(method), this.e.invoke().a(method.getName()) != null && ((ArrayList) method.e()).isEmpty());
        kotlin.jvm.internal.l.f(gVar, "<this>");
        Nf.g gVar2 = new Nf.g(gVar.f5867a, new Nf.i(gVar, eVarQ0, method, 0), gVar.f5868c);
        ArrayList typeParameters = method.getTypeParameters();
        ArrayList arrayList = new ArrayList(Xe.m.y(typeParameters, 10));
        Iterator it = typeParameters.iterator();
        while (it.hasNext()) {
            Bf.Z zA = gVar2.b.a((Rf.x) it.next());
            kotlin.jvm.internal.l.c(zA);
            arrayList.add(zA);
        }
        b bVarU = u(gVar2, eVarQ0, method.e());
        a aVarS = s(method, arrayList, l(method, gVar2), bVarU.f6359a);
        eVarQ0.P0(null, p(), Xe.w.f10168a, aVarS.f6358c, aVarS.b, aVarS.f6357a, method.isAbstract() ? Bf.A.d : !method.isFinal() ? Bf.A.f1183c : Bf.A.f1182a, I.a(method.getVisibility()), Xe.x.f10169a);
        eVarQ0.R0(false, bVarU.b);
        if (aVarS.d.isEmpty()) {
            return eVarQ0;
        }
        gVar2.f5867a.e.getClass();
        throw new UnsupportedOperationException("Should not be called");
    }

    public String toString() {
        return "Lazy scope for " + q();
    }
}
