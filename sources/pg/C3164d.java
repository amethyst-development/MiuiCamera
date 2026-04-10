package pg;

import A3.C0671c2;
import Bf.A;
import Bf.AbstractC0763p;
import Bf.C;
import Bf.C0764q;
import Bf.C0768v;
import Bf.D;
import Bf.E;
import Bf.EnumC0753f;
import Bf.InterfaceC0749b;
import Bf.InterfaceC0751d;
import Bf.InterfaceC0752e;
import Bf.InterfaceC0755h;
import Bf.InterfaceC0758k;
import Bf.M;
import Bf.P;
import Bf.Q;
import Bf.T;
import Bf.U;
import Bf.X;
import Bf.Z;
import Bf.a0;
import Bf.b0;
import Bf.d0;
import Cf.h;
import Ef.AbstractC0799b;
import Ef.C0815s;
import Vf.b;
import Vf.s;
import Vf.v;
import Xe.F;
import Xe.I;
import Xe.u;
import Xe.w;
import Xf.h;
import ag.C1195b;
import ag.C1199f;
import dg.C2245a;
import dg.C2246b;
import dg.h;
import hg.C2718b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kg.i;
import kg.l;
import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;
import lg.C2917a;
import ng.AbstractC3044E;
import ng.C3045F;
import ng.C3046G;
import rg.AbstractC3250C;
import rg.AbstractC3255b;
import rg.J;
import sf.InterfaceC3334f;

/* JADX INFO: renamed from: pg.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3164d extends AbstractC0799b implements InterfaceC0758k {
    public final Vf.b e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Xf.a f27493f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final U f27494g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C1195b f27495h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final A f27496i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final AbstractC0763p f27497j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final EnumC0753f f27498k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ng.n f27499l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final kg.j f27500m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final b f27501n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Q<a> f27502o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final c f27503p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final InterfaceC0758k f27504q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final qg.j<InterfaceC0751d> f27505r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final qg.i<Collection<InterfaceC0751d>> f27506s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final qg.j<InterfaceC0752e> f27507t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final qg.i<Collection<InterfaceC0752e>> f27508u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final qg.j<b0<J>> f27509w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final AbstractC3044E.a f27510x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final Cf.h f27511y;

    /* JADX INFO: renamed from: pg.d$a */
    public final class a extends l {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final sg.g f27512g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final qg.i<Collection<InterfaceC0758k>> f27513h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final qg.i<Collection<AbstractC3250C>> f27514i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ C3164d f27515j;

        /* JADX INFO: renamed from: pg.d$a$a, reason: collision with other inner class name */
        public static final class C0379a extends Lambda implements InterfaceC2906a<List<? extends C1199f>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ ArrayList f27516a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0379a(ArrayList arrayList) {
                super(0);
                this.f27516a = arrayList;
            }

            /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
            @Override // lf.InterfaceC2906a
            public final List<? extends C1199f> invoke() {
                return this.f27516a;
            }
        }

        /* JADX INFO: renamed from: pg.d$a$b */
        public static final class b extends Lambda implements InterfaceC2906a<Collection<? extends InterfaceC0758k>> {
            public b() {
                super(0);
            }

            /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
            @Override // lf.InterfaceC2906a
            public final Collection<? extends InterfaceC0758k> invoke() {
                kg.d dVar = kg.d.f23354m;
                kg.i.f23366a.getClass();
                return a.this.i(dVar, i.a.b);
            }
        }

        /* JADX INFO: renamed from: pg.d$a$c */
        public static final class c extends Lambda implements InterfaceC2906a<Collection<? extends AbstractC3250C>> {
            public c() {
                super(0);
            }

            /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
            @Override // lf.InterfaceC2906a
            public final Collection<? extends AbstractC3250C> invoke() {
                a aVar = a.this;
                return aVar.f27512g.g(aVar.f27515j);
            }
        }

        public a(C3164d c3164d, sg.g kotlinTypeRefiner) {
            kotlin.jvm.internal.l.f(kotlinTypeRefiner, "kotlinTypeRefiner");
            this.f27515j = c3164d;
            ng.n nVar = c3164d.f27499l;
            Vf.b bVar = c3164d.e;
            List<Vf.h> list = bVar.f9123q;
            kotlin.jvm.internal.l.e(list, "classProto.functionList");
            List<Vf.m> list2 = bVar.f9124r;
            kotlin.jvm.internal.l.e(list2, "classProto.propertyList");
            List<Vf.q> list3 = bVar.f9125s;
            kotlin.jvm.internal.l.e(list3, "classProto.typeAliasList");
            List<Integer> list4 = bVar.f9117k;
            kotlin.jvm.internal.l.e(list4, "classProto.nestedClassNameList");
            List<Integer> list5 = list4;
            Xf.c cVar = c3164d.f27499l.b;
            ArrayList arrayList = new ArrayList(Xe.m.y(list5, 10));
            Iterator<T> it = list5.iterator();
            while (it.hasNext()) {
                arrayList.add(Ag.a.s(cVar, ((Number) it.next()).intValue()));
            }
            super(nVar, list, list2, list3, new C0379a(arrayList));
            this.f27512g = kotlinTypeRefiner;
            this.f27513h = this.b.f26872a.f26854a.e(new b());
            this.f27514i = this.b.f26872a.f26854a.e(new c());
        }

        @Override // pg.l, kg.j, kg.i
        public final Collection b(C1199f name, Jf.b bVar) {
            kotlin.jvm.internal.l.f(name, "name");
            s(name, bVar);
            return super.b(name, bVar);
        }

        @Override // kg.j, kg.l
        public final Collection<InterfaceC0758k> d(kg.d kindFilter, lf.l<? super C1199f, Boolean> nameFilter) {
            kotlin.jvm.internal.l.f(kindFilter, "kindFilter");
            kotlin.jvm.internal.l.f(nameFilter, "nameFilter");
            return this.f27513h.invoke();
        }

        @Override // pg.l, kg.j, kg.l
        public final InterfaceC0755h e(C1199f name, Jf.b location) {
            InterfaceC0752e interfaceC0752eInvoke;
            kotlin.jvm.internal.l.f(name, "name");
            kotlin.jvm.internal.l.f(location, "location");
            s(name, location);
            c cVar = this.f27515j.f27503p;
            return (cVar == null || (interfaceC0752eInvoke = cVar.b.invoke(name)) == null) ? super.e(name, location) : interfaceC0752eInvoke;
        }

        @Override // pg.l, kg.j, kg.i
        public final Collection<T> g(C1199f name, Jf.b bVar) {
            kotlin.jvm.internal.l.f(name, "name");
            s(name, bVar);
            return super.g(name, bVar);
        }

        /* JADX DEBUG: Failed to insert an additional move for type inference into block B:11:0x003a */
        /* JADX DEBUG: Failed to insert an additional move for type inference into block B:15:0x003a */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1 */
        /* JADX WARN: Type inference failed for: r0v2 */
        /* JADX WARN: Type inference failed for: r0v3, types: [java.util.Collection] */
        /* JADX WARN: Type inference failed for: r0v4, types: [Xe.w] */
        /* JADX WARN: Type inference failed for: r0v5, types: [java.util.ArrayList] */
        @Override // pg.l
        public final void h(ArrayList arrayList, lf.l nameFilter) {
            ?? arrayList2;
            kotlin.jvm.internal.l.f(nameFilter, "nameFilter");
            c cVar = this.f27515j.f27503p;
            if (cVar != null) {
                Set<C1199f> setKeySet = cVar.f27521a.keySet();
                arrayList2 = new ArrayList();
                for (C1199f name : setKeySet) {
                    kotlin.jvm.internal.l.f(name, "name");
                    InterfaceC0752e interfaceC0752eInvoke = cVar.b.invoke(name);
                    if (interfaceC0752eInvoke != null) {
                        arrayList2.add(interfaceC0752eInvoke);
                    }
                }
            } else {
                arrayList2 = 0;
            }
            if (arrayList2 == 0) {
                arrayList2 = w.f10168a;
            }
            arrayList.addAll(arrayList2);
        }

        @Override // pg.l
        public final void j(C1199f name, ArrayList arrayList) {
            kotlin.jvm.internal.l.f(name, "name");
            ArrayList arrayList2 = new ArrayList();
            Iterator<AbstractC3250C> it = this.f27514i.invoke().iterator();
            while (it.hasNext()) {
                arrayList2.addAll(it.next().l().g(name, Jf.b.f4082c));
            }
            ng.n nVar = this.b;
            arrayList.addAll(nVar.f26872a.f26864n.a(name, this.f27515j));
            ArrayList arrayList3 = new ArrayList(arrayList);
            nVar.f26872a.f26867q.a().h(name, arrayList2, arrayList3, this.f27515j, new C3165e(arrayList));
        }

        @Override // pg.l
        public final void k(C1199f name, ArrayList arrayList) {
            kotlin.jvm.internal.l.f(name, "name");
            ArrayList arrayList2 = new ArrayList();
            Iterator<AbstractC3250C> it = this.f27514i.invoke().iterator();
            while (it.hasNext()) {
                arrayList2.addAll(it.next().l().b(name, Jf.b.f4082c));
            }
            ArrayList arrayList3 = new ArrayList(arrayList);
            this.b.f26872a.f26867q.a().h(name, arrayList2, arrayList3, this.f27515j, new C3165e(arrayList));
        }

        @Override // pg.l
        public final C1195b l(C1199f name) {
            kotlin.jvm.internal.l.f(name, "name");
            return this.f27515j.f27495h.d(name);
        }

        @Override // pg.l
        public final Set<C1199f> n() {
            List<AbstractC3250C> listG = this.f27515j.f27501n.g();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator<T> it = listG.iterator();
            while (it.hasNext()) {
                Set<C1199f> setF = ((AbstractC3250C) it.next()).l().f();
                if (setF == null) {
                    return null;
                }
                Xe.q.H(linkedHashSet, setF);
            }
            return linkedHashSet;
        }

        @Override // pg.l
        public final Set<C1199f> o() {
            C3164d c3164d = this.f27515j;
            List<AbstractC3250C> listG = c3164d.f27501n.g();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator<T> it = listG.iterator();
            while (it.hasNext()) {
                Xe.q.H(linkedHashSet, ((AbstractC3250C) it.next()).l().a());
            }
            linkedHashSet.addAll(this.b.f26872a.f26864n.e(c3164d));
            return linkedHashSet;
        }

        @Override // pg.l
        public final Set<C1199f> p() {
            List<AbstractC3250C> listG = this.f27515j.f27501n.g();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator<T> it = listG.iterator();
            while (it.hasNext()) {
                Xe.q.H(linkedHashSet, ((AbstractC3250C) it.next()).l().c());
            }
            return linkedHashSet;
        }

        @Override // pg.l
        public final boolean r(o oVar) {
            return this.b.f26872a.f26865o.d(this.f27515j, oVar);
        }

        public final void s(C1199f name, Jf.b location) {
            kotlin.jvm.internal.l.f(name, "name");
            kotlin.jvm.internal.l.f(location, "location");
            C0671c2.w(this.b.f26872a.f26859i, location, this.f27515j, name);
        }
    }

    /* JADX INFO: renamed from: pg.d$b */
    public final class b extends AbstractC3255b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final qg.i<List<Z>> f27519c;

        /* JADX INFO: renamed from: pg.d$b$a */
        public static final class a extends Lambda implements InterfaceC2906a<List<? extends Z>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ C3164d f27520a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C3164d c3164d) {
                super(0);
                this.f27520a = c3164d;
            }

            /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
            @Override // lf.InterfaceC2906a
            public final List<? extends Z> invoke() {
                return a0.b(this.f27520a);
            }
        }

        /* JADX DEBUG: Incorrect args count in method signature: ()V */
        public b() {
            super(C3164d.this.f27499l.f26872a.f26854a);
            this.f27519c = C3164d.this.f27499l.f26872a.f26854a.e(new a(C3164d.this));
        }

        @Override // rg.AbstractC3255b, rg.a0
        public final InterfaceC0755h c() {
            return C3164d.this;
        }

        @Override // rg.a0
        public final boolean d() {
            return true;
        }

        /* JADX DEBUG: Failed to insert an additional move for type inference into block B:38:0x0057 */
        /* JADX DEBUG: Type inference failed for r0v5. Raw type applied. Possible types: java.util.Iterator<T>, java.util.Iterator */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v14, types: [java.util.ArrayList] */
        /* JADX WARN: Type inference failed for: r3v15 */
        /* JADX WARN: Type inference failed for: r3v16 */
        /* JADX WARN: Type inference failed for: r3v3 */
        /* JADX WARN: Type inference failed for: r3v4 */
        @Override // rg.AbstractC3261h
        public final Collection<AbstractC3250C> f() {
            C3164d c3164d = C3164d.this;
            Vf.b bVar = c3164d.e;
            ng.n nVar = c3164d.f27499l;
            Xf.g typeTable = nVar.d;
            kotlin.jvm.internal.l.f(bVar, "<this>");
            kotlin.jvm.internal.l.f(typeTable, "typeTable");
            List<Vf.p> list = bVar.f9114h;
            boolean zIsEmpty = list.isEmpty();
            ?? arrayList = list;
            if (zIsEmpty) {
                arrayList = 0;
            }
            if (arrayList == 0) {
                List<Integer> supertypeIdList = bVar.f9115i;
                kotlin.jvm.internal.l.e(supertypeIdList, "supertypeIdList");
                List<Integer> list2 = supertypeIdList;
                arrayList = new ArrayList(Xe.m.y(list2, 10));
                for (Integer it : list2) {
                    kotlin.jvm.internal.l.e(it, "it");
                    arrayList.add(typeTable.a(it.intValue()));
                }
            }
            Iterable iterable = (Iterable) arrayList;
            ArrayList arrayList2 = new ArrayList(Xe.m.y(iterable, 10));
            Iterator it2 = iterable.iterator();
            while (it2.hasNext()) {
                arrayList2.add(nVar.f26876h.g((Vf.p) it2.next()));
            }
            ArrayList arrayListH0 = u.h0(arrayList2, nVar.f26872a.f26864n.b(c3164d));
            ArrayList<D.b> arrayList3 = new ArrayList();
            Iterator it3 = arrayListH0.iterator();
            while (it3.hasNext()) {
                InterfaceC0755h interfaceC0755hC = ((AbstractC3250C) it3.next()).D0().c();
                D.b bVar2 = interfaceC0755hC instanceof D.b ? (D.b) interfaceC0755hC : null;
                if (bVar2 != null) {
                    arrayList3.add(bVar2);
                }
            }
            if (!arrayList3.isEmpty()) {
                ng.r rVar = nVar.f26872a.f26858h;
                ArrayList arrayList4 = new ArrayList(Xe.m.y(arrayList3, 10));
                for (D.b bVar3 : arrayList3) {
                    C1195b c1195bF = C2718b.f(bVar3);
                    arrayList4.add(c1195bF != null ? c1195bF.b().b() : bVar3.getName().b());
                }
                rVar.b(c3164d, arrayList4);
            }
            return u.s0(arrayListH0);
        }

        @Override // rg.a0
        public final List<Z> getParameters() {
            return this.f27519c.invoke();
        }

        @Override // rg.AbstractC3261h
        public final X k() {
            return X.a.f1204a;
        }

        @Override // rg.AbstractC3255b
        /* JADX INFO: renamed from: p */
        public final InterfaceC0752e c() {
            return C3164d.this;
        }

        public final String toString() {
            String str = C3164d.this.getName().f10869a;
            kotlin.jvm.internal.l.e(str, "name.toString()");
            return str;
        }
    }

    /* JADX INFO: renamed from: pg.d$c */
    public final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final LinkedHashMap f27521a;
        public final qg.h<C1199f, InterfaceC0752e> b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final qg.i<Set<C1199f>> f27522c;

        /* JADX INFO: renamed from: pg.d$c$a */
        public static final class a extends Lambda implements lf.l<C1199f, InterfaceC0752e> {
            public final /* synthetic */ C3164d b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C3164d c3164d) {
                super(1);
                this.b = c3164d;
            }

            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
            @Override // lf.l
            public final InterfaceC0752e invoke(C1199f c1199f) {
                C1199f name = c1199f;
                kotlin.jvm.internal.l.f(name, "name");
                c cVar = c.this;
                Vf.f fVar = (Vf.f) cVar.f27521a.get(name);
                if (fVar == null) {
                    return null;
                }
                C3164d c3164d = this.b;
                return C0815s.C0(c3164d.f27499l.f26872a.f26854a, c3164d, name, cVar.f27522c, new C3161a(c3164d.f27499l.f26872a.f26854a, new pg.f(c3164d, fVar)), U.f1202v);
            }
        }

        /* JADX INFO: renamed from: pg.d$c$b */
        public static final class b extends Lambda implements InterfaceC2906a<Set<? extends C1199f>> {
            public b() {
                super(0);
            }

            /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
            @Override // lf.InterfaceC2906a
            public final Set<? extends C1199f> invoke() {
                ng.n nVar;
                c cVar = c.this;
                cVar.getClass();
                HashSet hashSet = new HashSet();
                C3164d c3164d = C3164d.this;
                Iterator<AbstractC3250C> it = c3164d.f27501n.g().iterator();
                while (it.hasNext()) {
                    for (InterfaceC0758k interfaceC0758k : l.a.a(it.next().l(), null, 3)) {
                        if ((interfaceC0758k instanceof T) || (interfaceC0758k instanceof M)) {
                            hashSet.add(interfaceC0758k.getName());
                        }
                    }
                }
                Vf.b bVar = c3164d.e;
                List<Vf.h> list = bVar.f9123q;
                kotlin.jvm.internal.l.e(list, "classProto.functionList");
                Iterator<T> it2 = list.iterator();
                while (true) {
                    boolean zHasNext = it2.hasNext();
                    nVar = c3164d.f27499l;
                    if (!zHasNext) {
                        break;
                    }
                    hashSet.add(Ag.a.s(nVar.b, ((Vf.h) it2.next()).f9207f));
                }
                List<Vf.m> list2 = bVar.f9124r;
                kotlin.jvm.internal.l.e(list2, "classProto.propertyList");
                Iterator<T> it3 = list2.iterator();
                while (it3.hasNext()) {
                    hashSet.add(Ag.a.s(nVar.b, ((Vf.m) it3.next()).f9262f));
                }
                return I.B(hashSet, hashSet);
            }
        }

        /* JADX DEBUG: Incorrect args count in method signature: ()V */
        public c() {
            List<Vf.f> list = C3164d.this.e.f9126t;
            kotlin.jvm.internal.l.e(list, "classProto.enumEntryList");
            List<Vf.f> list2 = list;
            int iH = F.H(Xe.m.y(list2, 10));
            LinkedHashMap linkedHashMap = new LinkedHashMap(iH < 16 ? 16 : iH);
            for (Object obj : list2) {
                linkedHashMap.put(Ag.a.s(C3164d.this.f27499l.b, ((Vf.f) obj).d), obj);
            }
            this.f27521a = linkedHashMap;
            C3164d c3164d = C3164d.this;
            this.b = c3164d.f27499l.f26872a.f26854a.b(new a(c3164d));
            this.f27522c = C3164d.this.f27499l.f26872a.f26854a.e(new b());
        }
    }

    /* JADX INFO: renamed from: pg.d$d, reason: collision with other inner class name */
    public static final class C0380d extends Lambda implements InterfaceC2906a<List<? extends Cf.c>> {
        public C0380d() {
            super(0);
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public final List<? extends Cf.c> invoke() {
            C3164d c3164d = C3164d.this;
            return u.s0(c3164d.f27499l.f26872a.e.b(c3164d.f27510x));
        }
    }

    /* JADX INFO: renamed from: pg.d$e */
    public static final class e extends Lambda implements InterfaceC2906a<InterfaceC0752e> {
        public e() {
            super(0);
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public final InterfaceC0752e invoke() {
            C3164d c3164d = C3164d.this;
            Vf.b bVar = c3164d.e;
            if (!((bVar.f9106c & 4) == 4)) {
                return null;
            }
            InterfaceC0755h interfaceC0755hE = c3164d.C0().e(Ag.a.s(c3164d.f27499l.b, bVar.f9110f), Jf.b.f4084g);
            if (interfaceC0755hE instanceof InterfaceC0752e) {
                return (InterfaceC0752e) interfaceC0755hE;
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: pg.d$f */
    public static final class f extends Lambda implements InterfaceC2906a<Collection<? extends InterfaceC0751d>> {
        public f() {
            super(0);
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public final Collection<? extends InterfaceC0751d> invoke() {
            C3164d c3164d = C3164d.this;
            List<Vf.c> list = c3164d.e.f9122p;
            kotlin.jvm.internal.l.e(list, "classProto.constructorList");
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (Xf.b.f10195m.c(((Vf.c) obj).d).booleanValue()) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(Xe.m.y(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                ng.n nVar = c3164d.f27499l;
                if (!zHasNext) {
                    return u.h0(u.h0(arrayList2, Xe.m.B(c3164d.u())), nVar.f26872a.f26864n.c(c3164d));
                }
                Vf.c it2 = (Vf.c) it.next();
                ng.w wVar = nVar.f26877i;
                kotlin.jvm.internal.l.e(it2, "it");
                arrayList2.add(wVar.d(it2, false));
            }
        }
    }

    /* JADX INFO: renamed from: pg.d$g */
    public /* synthetic */ class g extends kotlin.jvm.internal.j implements lf.l<sg.g, a> {
        @Override // kotlin.jvm.internal.AbstractC2856d, sf.InterfaceC3331c
        public final String getName() {
            return "<init>";
        }

        @Override // kotlin.jvm.internal.AbstractC2856d
        public final InterfaceC3334f getOwner() {
            return kotlin.jvm.internal.D.f23411a.b(a.class);
        }

        @Override // kotlin.jvm.internal.AbstractC2856d
        public final String getSignature() {
            return "<init>(Lorg/jetbrains/kotlin/serialization/deserialization/descriptors/DeserializedClassDescriptor;Lorg/jetbrains/kotlin/types/checker/KotlinTypeRefiner;)V";
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.l
        public final a invoke(sg.g gVar) {
            sg.g p02 = gVar;
            kotlin.jvm.internal.l.f(p02, "p0");
            return new a((C3164d) this.receiver, p02);
        }
    }

    /* JADX INFO: renamed from: pg.d$h */
    public static final class h extends Lambda implements InterfaceC2906a<InterfaceC0751d> {
        public h() {
            super(0);
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public final InterfaceC0751d invoke() {
            Object next;
            Bf.r rVar;
            C3164d c3164d = C3164d.this;
            if (!c3164d.f27498k.a()) {
                List<Vf.c> list = c3164d.e.f9122p;
                kotlin.jvm.internal.l.e(list, "classProto.constructorList");
                Iterator<T> it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (!Xf.b.f10195m.c(((Vf.c) next).d).booleanValue()) {
                        break;
                    }
                }
                Vf.c cVar = (Vf.c) next;
                return cVar != null ? c3164d.f27499l.f26877i.d(cVar, true) : null;
            }
            h.a aVar = new h.a(c3164d, null, h.a.f1738a, true, InterfaceC0749b.a.f1208a, U.f1202v);
            List listEmptyList = Collections.emptyList();
            int i10 = dg.i.f21526a;
            EnumC0753f enumC0753f = EnumC0753f.f1213c;
            EnumC0753f enumC0753f2 = c3164d.f27498k;
            if (enumC0753f2 == enumC0753f || enumC0753f2.a()) {
                rVar = C0764q.f1228a;
                if (rVar == null) {
                    dg.i.a(49);
                    throw null;
                }
            } else if (dg.i.q(c3164d)) {
                rVar = C0764q.f1228a;
                if (rVar == null) {
                    dg.i.a(51);
                    throw null;
                }
            } else if (dg.i.k(c3164d)) {
                rVar = C0764q.f1235k;
                if (rVar == null) {
                    dg.i.a(52);
                    throw null;
                }
            } else {
                rVar = C0764q.e;
                if (rVar == null) {
                    dg.i.a(53);
                    throw null;
                }
            }
            aVar.N0(listEmptyList, rVar);
            aVar.K0(c3164d.m());
            return aVar;
        }
    }

    /* JADX INFO: renamed from: pg.d$i */
    public static final class i extends Lambda implements InterfaceC2906a<Collection<? extends InterfaceC0752e>> {
        public i() {
            super(0);
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public final Collection<? extends InterfaceC0752e> invoke() {
            A a10 = A.b;
            w wVar = w.f10168a;
            C3164d c3164d = C3164d.this;
            if (c3164d.f27496i != a10) {
                return wVar;
            }
            List<Integer> fqNames = c3164d.e.f9127u;
            kotlin.jvm.internal.l.e(fqNames, "fqNames");
            if (fqNames.isEmpty()) {
                if (c3164d.f27496i != a10) {
                    return wVar;
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                InterfaceC0758k interfaceC0758k = c3164d.f27504q;
                if (interfaceC0758k instanceof E) {
                    C2246b.d(c3164d, linkedHashSet, ((E) interfaceC0758k).l(), false);
                }
                kg.i iVarB = c3164d.B();
                kotlin.jvm.internal.l.e(iVarB, "sealedClass.unsubstitutedInnerClassesScope");
                C2246b.d(c3164d, linkedHashSet, iVarB, true);
                return u.n0(linkedHashSet, new C2245a());
            }
            ArrayList arrayList = new ArrayList();
            for (Integer index : fqNames) {
                ng.n nVar = c3164d.f27499l;
                ng.l lVar = nVar.f26872a;
                kotlin.jvm.internal.l.e(index, "index");
                InterfaceC0752e interfaceC0752eB = lVar.b(Ag.a.q(nVar.b, index.intValue()));
                if (interfaceC0752eB != null) {
                    arrayList.add(interfaceC0752eB);
                }
            }
            return arrayList;
        }
    }

    /* JADX INFO: renamed from: pg.d$j */
    public static final class j extends Lambda implements InterfaceC2906a<b0<J>> {
        public j() {
            super(0);
        }

        /* JADX DEBUG: Failed to insert an additional move for type inference into block B:62:0x00ed */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Type inference failed for r2v12. Raw type applied. Possible types: java.util.Iterator<T>, java.util.Iterator */
        /* JADX DEBUG: Type inference failed for r4v4. Raw type applied. Possible types: java.util.Iterator<T>, java.util.Iterator */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v0, types: [kotlin.jvm.internal.j, pg.g] */
        /* JADX WARN: Type inference failed for: r4v13, types: [java.util.List<Vf.p>] */
        /* JADX WARN: Type inference failed for: r4v14, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r4v20, types: [java.util.ArrayList] */
        @Override // lf.InterfaceC2906a
        public final b0<J> invoke() {
            b0<J> c0768v;
            ug.h hVar;
            ?? arrayList;
            C3164d c3164d = C3164d.this;
            if (!c3164d.isInline() && !c3164d.l0()) {
                return null;
            }
            ng.n nVar = c3164d.f27499l;
            Xf.c nameResolver = nVar.b;
            ?? gVar = new pg.g(1, nVar.f26876h);
            pg.h hVar2 = new pg.h(1, c3164d);
            Vf.b bVar = c3164d.e;
            kotlin.jvm.internal.l.f(bVar, "<this>");
            kotlin.jvm.internal.l.f(nameResolver, "nameResolver");
            Xf.g typeTable = nVar.d;
            kotlin.jvm.internal.l.f(typeTable, "typeTable");
            if (bVar.f9101W.size() > 0) {
                List<Integer> multiFieldValueClassUnderlyingNameList = bVar.f9101W;
                kotlin.jvm.internal.l.e(multiFieldValueClassUnderlyingNameList, "multiFieldValueClassUnderlyingNameList");
                List<Integer> list = multiFieldValueClassUnderlyingNameList;
                ArrayList arrayList2 = new ArrayList(Xe.m.y(list, 10));
                for (Integer it : list) {
                    kotlin.jvm.internal.l.e(it, "it");
                    arrayList2.add(Ag.a.s(nameResolver, it.intValue()));
                }
                We.j jVar = new We.j(Integer.valueOf(bVar.f9104a0.size()), Integer.valueOf(bVar.f9103Z.size()));
                if (jVar.equals(new We.j(Integer.valueOf(arrayList2.size()), 0))) {
                    List<Integer> multiFieldValueClassUnderlyingTypeIdList = bVar.f9104a0;
                    kotlin.jvm.internal.l.e(multiFieldValueClassUnderlyingTypeIdList, "multiFieldValueClassUnderlyingTypeIdList");
                    List<Integer> list2 = multiFieldValueClassUnderlyingTypeIdList;
                    arrayList = new ArrayList(Xe.m.y(list2, 10));
                    for (Integer it2 : list2) {
                        kotlin.jvm.internal.l.e(it2, "it");
                        arrayList.add(typeTable.a(it2.intValue()));
                    }
                } else {
                    if (!jVar.equals(new We.j(0, Integer.valueOf(arrayList2.size())))) {
                        throw new IllegalStateException(("class " + Ag.a.s(nameResolver, bVar.e) + " has illegal multi-field value class representation").toString());
                    }
                    arrayList = bVar.f9103Z;
                }
                kotlin.jvm.internal.l.e(arrayList, "when (typeIdCount to typ…epresentation\")\n        }");
                Iterable iterable = (Iterable) arrayList;
                ArrayList arrayList3 = new ArrayList(Xe.m.y(iterable, 10));
                Iterator it3 = iterable.iterator();
                while (it3.hasNext()) {
                    arrayList3.add(gVar.invoke(it3.next()));
                }
                c0768v = new C<>(u.y0(arrayList2, arrayList3));
            } else if ((bVar.f9106c & 8) == 8) {
                C1199f c1199fS = Ag.a.s(nameResolver, bVar.f9129x);
                int i10 = bVar.f9106c;
                Vf.p pVarA = (i10 & 16) == 16 ? bVar.f9130y : (i10 & 32) == 32 ? typeTable.a(bVar.f9100V) : null;
                if ((pVarA == null || (hVar = (ug.h) gVar.invoke(pVarA)) == null) && (hVar = (ug.h) hVar2.invoke(c1199fS)) == null) {
                    throw new IllegalStateException(("cannot determine underlying type for value class " + Ag.a.s(nameResolver, bVar.e) + " with property " + c1199fS).toString());
                }
                c0768v = new C0768v<>(c1199fS, hVar);
            } else {
                c0768v = null;
            }
            if (c0768v != null) {
                return c0768v;
            }
            if (c3164d.f27493f.a(1, 5, 1)) {
                return null;
            }
            InterfaceC0751d interfaceC0751dU = c3164d.u();
            if (interfaceC0751dU == null) {
                throw new IllegalStateException(("Inline class has no primary constructor: " + c3164d).toString());
            }
            List<d0> listE = interfaceC0751dU.e();
            kotlin.jvm.internal.l.e(listE, "constructor.valueParameters");
            C1199f name = ((d0) u.U(listE)).getName();
            kotlin.jvm.internal.l.e(name, "constructor.valueParameters.first().name");
            J jD0 = c3164d.D0(name);
            if (jD0 != null) {
                return new C0768v(name, jD0);
            }
            throw new IllegalStateException(("Value class has no underlying property: " + c3164d).toString());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3164d(ng.n outerContext, Vf.b classProto, Xf.c nameResolver, Xf.a aVar, U sourceElement) {
        super(outerContext.f26872a.f26854a, Ag.a.q(nameResolver, classProto.e).i());
        kotlin.jvm.internal.l.f(outerContext, "outerContext");
        kotlin.jvm.internal.l.f(classProto, "classProto");
        kotlin.jvm.internal.l.f(nameResolver, "nameResolver");
        kotlin.jvm.internal.l.f(sourceElement, "sourceElement");
        this.e = classProto;
        this.f27493f = aVar;
        this.f27494g = sourceElement;
        this.f27495h = Ag.a.q(nameResolver, classProto.e);
        this.f27496i = C3045F.a((Vf.j) Xf.b.e.c(classProto.d));
        this.f27497j = C3046G.a((Vf.w) Xf.b.d.c(classProto.d));
        b.c cVar = (b.c) Xf.b.f10188f.c(classProto.d);
        int i10 = cVar == null ? -1 : C3045F.a.b[cVar.ordinal()];
        EnumC0753f enumC0753f = EnumC0753f.f1212a;
        EnumC0753f enumC0753f2 = EnumC0753f.f1213c;
        switch (i10) {
            case 2:
                enumC0753f = EnumC0753f.b;
                break;
            case 3:
                enumC0753f = enumC0753f2;
                break;
            case 4:
                enumC0753f = EnumC0753f.d;
                break;
            case 5:
                enumC0753f = EnumC0753f.e;
                break;
            case 6:
            case 7:
                enumC0753f = EnumC0753f.f1214f;
                break;
        }
        this.f27498k = enumC0753f;
        List<Vf.r> list = classProto.f9112g;
        kotlin.jvm.internal.l.e(list, "classProto.typeParameterList");
        s sVar = classProto.f9107c0;
        kotlin.jvm.internal.l.e(sVar, "classProto.typeTable");
        Xf.g gVar = new Xf.g(sVar);
        Xf.h hVar = Xf.h.b;
        v vVar = classProto.f9109e0;
        kotlin.jvm.internal.l.e(vVar, "classProto.versionRequirementTable");
        ng.n nVarA = outerContext.a(this, list, nameResolver, gVar, h.a.a(vVar), aVar);
        this.f27499l = nVarA;
        ng.l lVar = nVarA.f26872a;
        this.f27500m = enumC0753f == enumC0753f2 ? new kg.o(lVar.f26854a, this) : i.b.b;
        this.f27501n = new b();
        Q.a aVar2 = Q.e;
        qg.l storageManager = lVar.f26854a;
        sg.g kotlinTypeRefinerForOwnerModule = lVar.f26867q.b();
        g gVar2 = new g(1, this);
        aVar2.getClass();
        kotlin.jvm.internal.l.f(storageManager, "storageManager");
        kotlin.jvm.internal.l.f(kotlinTypeRefinerForOwnerModule, "kotlinTypeRefinerForOwnerModule");
        this.f27502o = new Q<>(this, storageManager, gVar2, kotlinTypeRefinerForOwnerModule);
        this.f27503p = enumC0753f == enumC0753f2 ? new c() : null;
        InterfaceC0758k interfaceC0758k = outerContext.f26873c;
        this.f27504q = interfaceC0758k;
        h hVar2 = new h();
        qg.l lVar2 = lVar.f26854a;
        this.f27505r = lVar2.d(hVar2);
        this.f27506s = lVar2.e(new f());
        this.f27507t = lVar2.d(new e());
        this.f27508u = lVar2.e(new i());
        this.f27509w = lVar2.d(new j());
        C3164d c3164d = interfaceC0758k instanceof C3164d ? (C3164d) interfaceC0758k : null;
        this.f27510x = new AbstractC3044E.a(classProto, nVarA.b, nVarA.d, sourceElement, c3164d != null ? c3164d.f27510x : null);
        this.f27511y = !Xf.b.f10187c.c(classProto.d).booleanValue() ? h.a.f1738a : new r(lVar2, new C0380d());
    }

    @Override // Bf.InterfaceC0752e
    public final boolean A0() {
        return Xf.b.f10190h.c(this.e.d).booleanValue();
    }

    public final a C0() {
        return (a) this.f27502o.a(this.f27499l.f26872a.f26867q.b());
    }

    public final J D0(C1199f c1199f) {
        Iterator it = C0().b(c1199f, Jf.b.f4084g).iterator();
        boolean z4 = false;
        Object obj = null;
        while (true) {
            if (!it.hasNext()) {
                if (!z4) {
                    break;
                }
            } else {
                Object next = it.next();
                if (((M) next).b0() == null) {
                    if (z4) {
                        break;
                    }
                    z4 = true;
                    obj = next;
                }
            }
        }
        obj = null;
        M m4 = (M) obj;
        return (J) (m4 != null ? m4.getType() : null);
    }

    @Override // Bf.InterfaceC0752e
    public final Collection<InterfaceC0752e> T() {
        return this.f27508u.invoke();
    }

    @Override // Bf.InterfaceC0752e
    public final b0<J> c0() {
        return this.f27509w.invoke();
    }

    @Override // Bf.InterfaceC0758k
    public final InterfaceC0758k d() {
        return this.f27504q;
    }

    @Override // Bf.InterfaceC0772z
    public final boolean e0() {
        return false;
    }

    @Override // Bf.InterfaceC0752e, Bf.InterfaceC0772z
    public final A f() {
        return this.f27496i;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:17:0x0055 */
    /* JADX DEBUG: Type inference failed for r2v5. Raw type applied. Possible types: java.util.Iterator<T>, java.util.Iterator */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v12, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    @Override // Ef.AbstractC0799b, Bf.InterfaceC0752e
    public final List<P> f0() {
        ng.n nVar = this.f27499l;
        Xf.g typeTable = nVar.d;
        Vf.b bVar = this.e;
        kotlin.jvm.internal.l.f(bVar, "<this>");
        kotlin.jvm.internal.l.f(typeTable, "typeTable");
        List<Vf.p> list = bVar.f9119m;
        boolean zIsEmpty = list.isEmpty();
        ?? arrayList = list;
        if (zIsEmpty) {
            arrayList = 0;
        }
        if (arrayList == 0) {
            List<Integer> contextReceiverTypeIdList = bVar.f9120n;
            kotlin.jvm.internal.l.e(contextReceiverTypeIdList, "contextReceiverTypeIdList");
            List<Integer> list2 = contextReceiverTypeIdList;
            arrayList = new ArrayList(Xe.m.y(list2, 10));
            for (Integer it : list2) {
                kotlin.jvm.internal.l.e(it, "it");
                arrayList.add(typeTable.a(it.intValue()));
            }
        }
        Iterable iterable = (Iterable) arrayList;
        ArrayList arrayList2 = new ArrayList(Xe.m.y(iterable, 10));
        Iterator it2 = iterable.iterator();
        while (it2.hasNext()) {
            arrayList2.add(new Ef.Q(S(), new C2917a(this, nVar.f26876h.g((Vf.p) it2.next()), null), h.a.f1738a));
        }
        return arrayList2;
    }

    @Override // Bf.InterfaceC0752e
    public final boolean g0() {
        return Xf.b.f10188f.c(this.e.d) == b.c.COMPANION_OBJECT;
    }

    @Override // Cf.a
    public final Cf.h getAnnotations() {
        return this.f27511y;
    }

    @Override // Bf.InterfaceC0752e
    public final Collection<InterfaceC0751d> getConstructors() {
        return this.f27506s.invoke();
    }

    @Override // Bf.InterfaceC0752e
    public final EnumC0753f getKind() {
        return this.f27498k;
    }

    @Override // Bf.InterfaceC0761n
    public final U getSource() {
        return this.f27494g;
    }

    @Override // Bf.InterfaceC0752e, Bf.InterfaceC0762o, Bf.InterfaceC0772z
    public final Bf.r getVisibility() {
        return this.f27497j;
    }

    @Override // Bf.InterfaceC0755h
    public final rg.a0 i() {
        return this.f27501n;
    }

    @Override // Bf.InterfaceC0752e
    public final boolean i0() {
        return Xf.b.f10194l.c(this.e.d).booleanValue();
    }

    @Override // Bf.InterfaceC0772z
    public final boolean isExternal() {
        return Xf.b.f10191i.c(this.e.d).booleanValue();
    }

    @Override // Bf.InterfaceC0752e
    public final boolean isInline() {
        if (Xf.b.f10193k.c(this.e.d).booleanValue()) {
            Xf.a aVar = this.f27493f;
            int i10 = aVar.b;
            if (i10 < 1) {
                return true;
            }
            if (i10 <= 1) {
                int i11 = aVar.f10173c;
                if (i11 < 4) {
                    return true;
                }
                if (i11 <= 4 && aVar.d <= 1) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // Ef.E
    public final kg.i k0(sg.g kotlinTypeRefiner) {
        kotlin.jvm.internal.l.f(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this.f27502o.a(kotlinTypeRefiner);
    }

    @Override // Bf.InterfaceC0752e
    public final boolean l0() {
        return Xf.b.f10193k.c(this.e.d).booleanValue() && this.f27493f.a(1, 4, 2);
    }

    @Override // Bf.InterfaceC0772z
    public final boolean m0() {
        return Xf.b.f10192j.c(this.e.d).booleanValue();
    }

    @Override // Bf.InterfaceC0752e, Bf.InterfaceC0756i
    public final List<Z> n() {
        return this.f27499l.f26876h.b();
    }

    @Override // Bf.InterfaceC0752e
    public final kg.i o0() {
        return this.f27500m;
    }

    @Override // Bf.InterfaceC0752e
    public final InterfaceC0752e p0() {
        return this.f27507t.invoke();
    }

    @Override // Bf.InterfaceC0756i
    public final boolean q() {
        return Xf.b.f10189g.c(this.e.d).booleanValue();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("deserialized ");
        sb2.append(m0() ? "expect " : "");
        sb2.append("class ");
        sb2.append(getName());
        return sb2.toString();
    }

    @Override // Bf.InterfaceC0752e
    public final InterfaceC0751d u() {
        return this.f27505r.invoke();
    }
}
