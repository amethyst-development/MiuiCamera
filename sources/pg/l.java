package pg;

import A3.s2;
import Bf.InterfaceC0755h;
import Bf.M;
import Bf.T;
import Bf.Y;
import Bf.Z;
import Bg.w;
import Cf.h;
import Vf.h;
import Vf.m;
import We.s;
import Xe.F;
import Xe.I;
import Xe.u;
import ag.C1195b;
import ag.C1199f;
import bg.AbstractC1376a;
import bg.AbstractC1377b;
import bg.C1380e;
import bg.C1381f;
import bg.InterfaceC1391p;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.D;
import kotlin.jvm.internal.E;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.v;
import lf.InterfaceC2906a;
import ng.C3046G;
import ng.C3048I;
import qg.c;
import rg.J;
import sf.InterfaceC3339k;

/* JADX INFO: loaded from: classes6.dex */
public abstract class l extends kg.j {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ InterfaceC3339k<Object>[] f27535f;
    public final ng.n b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f27536c;
    public final qg.i d;
    public final qg.j e;

    public interface a {
        Set<C1199f> a();

        Collection b(C1199f c1199f, Jf.b bVar);

        Set<C1199f> c();

        void d(ArrayList arrayList, kg.d dVar, lf.l lVar);

        Collection e(C1199f c1199f, Jf.b bVar);

        Set<C1199f> f();

        Y g(C1199f c1199f);
    }

    public final class b implements a {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final /* synthetic */ InterfaceC3339k<Object>[] f27537j;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final LinkedHashMap f27538a;
        public final LinkedHashMap b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Object f27539c;
        public final qg.g<C1199f, Collection<T>> d;
        public final qg.g<C1199f, Collection<M>> e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final qg.h<C1199f, Y> f27540f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final qg.i f27541g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final qg.i f27542h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final /* synthetic */ l f27543i;

        public static final class a extends Lambda implements InterfaceC2906a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ AbstractC1377b f27544a;
            public final /* synthetic */ ByteArrayInputStream b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ l f27545c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AbstractC1377b abstractC1377b, ByteArrayInputStream byteArrayInputStream, l lVar) {
                super(0);
                this.f27544a = abstractC1377b;
                this.b = byteArrayInputStream;
                this.f27545c = lVar;
            }

            @Override // lf.InterfaceC2906a
            public final Object invoke() {
                C1381f c1381f = this.f27545c.b.f26872a.f26866p;
                return this.f27544a.c(this.b, c1381f);
            }
        }

        /* JADX INFO: renamed from: pg.l$b$b, reason: collision with other inner class name */
        public static final class C0381b extends Lambda implements InterfaceC2906a<Set<? extends C1199f>> {
            public final /* synthetic */ l b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0381b(l lVar) {
                super(0);
                this.b = lVar;
            }

            /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
            @Override // lf.InterfaceC2906a
            public final Set<? extends C1199f> invoke() {
                return I.B(b.this.f27538a.keySet(), this.b.o());
            }
        }

        public static final class c extends Lambda implements lf.l<C1199f, Collection<? extends T>> {
            public c() {
                super(1);
            }

            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
            @Override // lf.l
            public final Collection<? extends T> invoke(C1199f c1199f) {
                C1199f it = c1199f;
                kotlin.jvm.internal.l.f(it, "it");
                b bVar = b.this;
                LinkedHashMap linkedHashMap = bVar.f27538a;
                h.a PARSER = Vf.h.f9205w;
                kotlin.jvm.internal.l.e(PARSER, "PARSER");
                byte[] bArr = (byte[]) linkedHashMap.get(it);
                l lVar = bVar.f27543i;
                Collection<Vf.h> collectionK = bArr != null ? w.K(Bg.q.A(new a(PARSER, new ByteArrayInputStream(bArr), lVar))) : Xe.w.f10168a;
                ArrayList arrayList = new ArrayList(collectionK.size());
                for (Vf.h it2 : collectionK) {
                    ng.w wVar = lVar.b.f26877i;
                    kotlin.jvm.internal.l.e(it2, "it");
                    o oVarE = wVar.e(it2);
                    if (!lVar.r(oVarE)) {
                        oVarE = null;
                    }
                    if (oVarE != null) {
                        arrayList.add(oVarE);
                    }
                }
                lVar.j(it, arrayList);
                return Ag.a.h(arrayList);
            }
        }

        public static final class d extends Lambda implements lf.l<C1199f, Collection<? extends M>> {
            public d() {
                super(1);
            }

            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
            @Override // lf.l
            public final Collection<? extends M> invoke(C1199f c1199f) {
                C1199f it = c1199f;
                kotlin.jvm.internal.l.f(it, "it");
                b bVar = b.this;
                LinkedHashMap linkedHashMap = bVar.b;
                m.a PARSER = Vf.m.f9260w;
                kotlin.jvm.internal.l.e(PARSER, "PARSER");
                byte[] bArr = (byte[]) linkedHashMap.get(it);
                l lVar = bVar.f27543i;
                Collection<Vf.m> collectionK = bArr != null ? w.K(Bg.q.A(new a(PARSER, new ByteArrayInputStream(bArr), lVar))) : Xe.w.f10168a;
                ArrayList arrayList = new ArrayList(collectionK.size());
                for (Vf.m it2 : collectionK) {
                    ng.w wVar = lVar.b.f26877i;
                    kotlin.jvm.internal.l.e(it2, "it");
                    arrayList.add(wVar.f(it2));
                }
                lVar.k(it, arrayList);
                return Ag.a.h(arrayList);
            }
        }

        public static final class e extends Lambda implements lf.l<C1199f, Y> {
            public e() {
                super(1);
            }

            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
            /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.Map] */
            @Override // lf.l
            public final Y invoke(C1199f c1199f) {
                ng.n nVar;
                Vf.p underlyingType;
                Vf.p expandedType;
                C1199f it = c1199f;
                kotlin.jvm.internal.l.f(it, "it");
                b bVar = b.this;
                byte[] bArr = (byte[]) bVar.f27539c.get(it);
                p pVar = null;
                if (bArr != null) {
                    ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
                    l lVar = bVar.f27543i;
                    Vf.q proto = (Vf.q) Vf.q.f9348p.c(byteArrayInputStream, lVar.b.f26872a.f26866p);
                    if (proto != null) {
                        ng.w wVar = lVar.b.f26877i;
                        wVar.getClass();
                        kotlin.jvm.internal.l.f(proto, "proto");
                        List<Vf.a> list = proto.f9355k;
                        kotlin.jvm.internal.l.e(list, "proto.annotationList");
                        List<Vf.a> list2 = list;
                        ArrayList arrayList = new ArrayList(Xe.m.y(list2, 10));
                        Iterator<T> it2 = list2.iterator();
                        while (true) {
                            boolean zHasNext = it2.hasNext();
                            nVar = wVar.f26893a;
                            if (!zHasNext) {
                                break;
                            }
                            Vf.a it3 = (Vf.a) it2.next();
                            kotlin.jvm.internal.l.e(it3, "it");
                            arrayList.add(wVar.b.a(it3, nVar.b));
                        }
                        Cf.h iVar = arrayList.isEmpty() ? h.a.f1738a : new Cf.i(arrayList);
                        pVar = new p(nVar.f26872a.f26854a, nVar.f26873c, iVar, Ag.a.s(nVar.b, proto.e), C3046G.a((Vf.w) Xf.b.d.c(proto.d)), proto, nVar.b, nVar.d, nVar.e, nVar.f26875g);
                        List<Vf.r> list3 = proto.f9350f;
                        kotlin.jvm.internal.l.e(list3, "proto.typeParameterList");
                        C3048I c3048i = nVar.a(pVar, list3, nVar.b, nVar.d, nVar.e, nVar.f26874f).f26876h;
                        List<Z> listB = c3048i.b();
                        Xf.g typeTable = nVar.d;
                        kotlin.jvm.internal.l.f(typeTable, "typeTable");
                        int i10 = proto.f9349c;
                        if ((i10 & 4) == 4) {
                            underlyingType = proto.f9351g;
                            kotlin.jvm.internal.l.e(underlyingType, "underlyingType");
                        } else {
                            if ((i10 & 8) != 8) {
                                throw new IllegalStateException("No underlyingType in ProtoBuf.TypeAlias");
                            }
                            underlyingType = typeTable.a(proto.f9352h);
                        }
                        J jD = c3048i.d(underlyingType, false);
                        kotlin.jvm.internal.l.f(typeTable, "typeTable");
                        int i11 = proto.f9349c;
                        if ((i11 & 16) == 16) {
                            expandedType = proto.f9353i;
                            kotlin.jvm.internal.l.e(expandedType, "expandedType");
                        } else {
                            if ((i11 & 32) != 32) {
                                throw new IllegalStateException("No expandedType in ProtoBuf.TypeAlias");
                            }
                            expandedType = typeTable.a(proto.f9354j);
                        }
                        pVar.B0(listB, jD, c3048i.d(expandedType, false));
                    }
                }
                return pVar;
            }
        }

        public static final class f extends Lambda implements InterfaceC2906a<Set<? extends C1199f>> {
            public final /* synthetic */ l b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public f(l lVar) {
                super(0);
                this.b = lVar;
            }

            /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
            @Override // lf.InterfaceC2906a
            public final Set<? extends C1199f> invoke() {
                return I.B(b.this.b.keySet(), this.b.p());
            }
        }

        static {
            E e2 = D.f23411a;
            f27537j = new InterfaceC3339k[]{e2.f(new v(e2.b(b.class), "functionNames", "getFunctionNames()Ljava/util/Set;")), e2.f(new v(e2.b(b.class), "variableNames", "getVariableNames()Ljava/util/Set;"))};
        }

        public b(l lVar, List<Vf.h> functionList, List<Vf.m> propertyList, List<Vf.q> typeAliasList) {
            kotlin.jvm.internal.l.f(functionList, "functionList");
            kotlin.jvm.internal.l.f(propertyList, "propertyList");
            kotlin.jvm.internal.l.f(typeAliasList, "typeAliasList");
            this.f27543i = lVar;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : functionList) {
                C1199f c1199fS = Ag.a.s(lVar.b.b, ((Vf.h) ((InterfaceC1391p) obj)).f9207f);
                Object arrayList = linkedHashMap.get(c1199fS);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(c1199fS, arrayList);
                }
                ((List) arrayList).add(obj);
            }
            this.f27538a = h(linkedHashMap);
            l lVar2 = this.f27543i;
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Object obj2 : propertyList) {
                C1199f c1199fS2 = Ag.a.s(lVar2.b.b, ((Vf.m) ((InterfaceC1391p) obj2)).f9262f);
                Object arrayList2 = linkedHashMap2.get(c1199fS2);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    linkedHashMap2.put(c1199fS2, arrayList2);
                }
                ((List) arrayList2).add(obj2);
            }
            this.b = h(linkedHashMap2);
            this.f27543i.b.f26872a.f26855c.getClass();
            l lVar3 = this.f27543i;
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            for (Object obj3 : typeAliasList) {
                C1199f c1199fS3 = Ag.a.s(lVar3.b.b, ((Vf.q) ((InterfaceC1391p) obj3)).e);
                Object arrayList3 = linkedHashMap3.get(c1199fS3);
                if (arrayList3 == null) {
                    arrayList3 = new ArrayList();
                    linkedHashMap3.put(c1199fS3, arrayList3);
                }
                ((List) arrayList3).add(obj3);
            }
            this.f27539c = h(linkedHashMap3);
            this.d = this.f27543i.b.f26872a.f26854a.c(new c());
            this.e = this.f27543i.b.f26872a.f26854a.c(new d());
            this.f27540f = this.f27543i.b.f26872a.f26854a.b(new e());
            l lVar4 = this.f27543i;
            this.f27541g = lVar4.b.f26872a.f26854a.e(new C0381b(lVar4));
            l lVar5 = this.f27543i;
            this.f27542h = lVar5.b.f26872a.f26854a.e(new f(lVar5));
        }

        public static LinkedHashMap h(LinkedHashMap linkedHashMap) throws IOException {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(F.H(linkedHashMap.size()));
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                Object key = entry.getKey();
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                Iterable<AbstractC1376a> iterable = (Iterable) entry.getValue();
                ArrayList arrayList = new ArrayList(Xe.m.y(iterable, 10));
                for (AbstractC1376a abstractC1376a : iterable) {
                    int serializedSize = abstractC1376a.getSerializedSize();
                    int iF = C1380e.f(serializedSize) + serializedSize;
                    if (iF > 4096) {
                        iF = 4096;
                    }
                    C1380e c1380eJ = C1380e.j(byteArrayOutputStream, iF);
                    c1380eJ.v(serializedSize);
                    abstractC1376a.a(c1380eJ);
                    c1380eJ.i();
                    arrayList.add(s.f9920a);
                }
                linkedHashMap2.put(key, byteArrayOutputStream.toByteArray());
            }
            return linkedHashMap2;
        }

        @Override // pg.l.a
        public final Set<C1199f> a() {
            return (Set) s2.k(this.f27541g, f27537j[0]);
        }

        @Override // pg.l.a
        public final Collection b(C1199f name, Jf.b bVar) {
            kotlin.jvm.internal.l.f(name, "name");
            return !c().contains(name) ? Xe.w.f10168a : (Collection) ((c.k) this.e).invoke(name);
        }

        @Override // pg.l.a
        public final Set<C1199f> c() {
            return (Set) s2.k(this.f27542h, f27537j[1]);
        }

        @Override // pg.l.a
        public final void d(ArrayList arrayList, kg.d kindFilter, lf.l nameFilter) {
            Jf.b bVar = Jf.b.d;
            kotlin.jvm.internal.l.f(kindFilter, "kindFilter");
            kotlin.jvm.internal.l.f(nameFilter, "nameFilter");
            boolean zA = kindFilter.a(kg.d.f23351j);
            dg.l lVar = dg.l.f21531a;
            if (zA) {
                Set<C1199f> setC = c();
                ArrayList arrayList2 = new ArrayList();
                for (C1199f c1199f : setC) {
                    if (((Boolean) nameFilter.invoke(c1199f)).booleanValue()) {
                        arrayList2.addAll(b(c1199f, bVar));
                    }
                }
                Xe.q.M(arrayList2, lVar);
                arrayList.addAll(arrayList2);
            }
            if (kindFilter.a(kg.d.f23350i)) {
                Set<C1199f> setA = a();
                ArrayList arrayList3 = new ArrayList();
                for (C1199f c1199f2 : setA) {
                    if (((Boolean) nameFilter.invoke(c1199f2)).booleanValue()) {
                        arrayList3.addAll(e(c1199f2, bVar));
                    }
                }
                Xe.q.M(arrayList3, lVar);
                arrayList.addAll(arrayList3);
            }
        }

        @Override // pg.l.a
        public final Collection e(C1199f name, Jf.b bVar) {
            kotlin.jvm.internal.l.f(name, "name");
            return !a().contains(name) ? Xe.w.f10168a : (Collection) ((c.k) this.d).invoke(name);
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.Map] */
        @Override // pg.l.a
        public final Set<C1199f> f() {
            return this.f27539c.keySet();
        }

        @Override // pg.l.a
        public final Y g(C1199f name) {
            kotlin.jvm.internal.l.f(name, "name");
            return this.f27540f.invoke(name);
        }
    }

    public static final class c extends Lambda implements InterfaceC2906a<Set<? extends C1199f>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Lambda f27551a;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: lf.a<? extends java.util.Collection<ag.f>> */
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(InterfaceC2906a<? extends Collection<C1199f>> interfaceC2906a) {
            super(0);
            this.f27551a = (Lambda) interfaceC2906a;
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        /* JADX WARN: Type inference failed for: r0v1, types: [kotlin.jvm.internal.n, lf.a] */
        @Override // lf.InterfaceC2906a
        public final Set<? extends C1199f> invoke() {
            return u.w0((Iterable) this.f27551a.invoke());
        }
    }

    public static final class d extends Lambda implements InterfaceC2906a<Set<? extends C1199f>> {
        public d() {
            super(0);
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public final Set<? extends C1199f> invoke() {
            l lVar = l.this;
            Set<C1199f> setN = lVar.n();
            if (setN == null) {
                return null;
            }
            return I.B(I.B(lVar.m(), lVar.f27536c.f()), setN);
        }
    }

    static {
        E e = D.f23411a;
        f27535f = new InterfaceC3339k[]{e.f(new v(e.b(l.class), "classNames", "getClassNames$deserialization()Ljava/util/Set;")), e.f(new v(e.b(l.class), "classifierNamesLazy", "getClassifierNamesLazy()Ljava/util/Set;"))};
    }

    public l(ng.n c6, List<Vf.h> functionList, List<Vf.m> propertyList, List<Vf.q> typeAliasList, InterfaceC2906a<? extends Collection<C1199f>> classNames) {
        kotlin.jvm.internal.l.f(c6, "c");
        kotlin.jvm.internal.l.f(functionList, "functionList");
        kotlin.jvm.internal.l.f(propertyList, "propertyList");
        kotlin.jvm.internal.l.f(typeAliasList, "typeAliasList");
        kotlin.jvm.internal.l.f(classNames, "classNames");
        this.b = c6;
        ng.l lVar = c6.f26872a;
        lVar.f26855c.getClass();
        this.f27536c = new b(this, functionList, propertyList, typeAliasList);
        c cVar = new c(classNames);
        qg.l lVar2 = lVar.f26854a;
        this.d = lVar2.e(cVar);
        this.e = lVar2.d(new d());
    }

    @Override // kg.j, kg.i
    public final Set<C1199f> a() {
        return this.f27536c.a();
    }

    @Override // kg.j, kg.i
    public Collection b(C1199f name, Jf.b bVar) {
        kotlin.jvm.internal.l.f(name, "name");
        return this.f27536c.b(name, bVar);
    }

    @Override // kg.j, kg.i
    public final Set<C1199f> c() {
        return this.f27536c.c();
    }

    @Override // kg.j, kg.l
    public InterfaceC0755h e(C1199f name, Jf.b location) {
        kotlin.jvm.internal.l.f(name, "name");
        kotlin.jvm.internal.l.f(location, "location");
        if (q(name)) {
            return this.b.f26872a.b(l(name));
        }
        a aVar = this.f27536c;
        if (aVar.f().contains(name)) {
            return aVar.g(name);
        }
        return null;
    }

    @Override // kg.j, kg.i
    public final Set<C1199f> f() {
        InterfaceC3339k<Object> p10 = f27535f[1];
        qg.j jVar = this.e;
        kotlin.jvm.internal.l.f(jVar, "<this>");
        kotlin.jvm.internal.l.f(p10, "p");
        return (Set) jVar.invoke();
    }

    @Override // kg.j, kg.i
    public Collection<T> g(C1199f name, Jf.b bVar) {
        kotlin.jvm.internal.l.f(name, "name");
        return this.f27536c.e(name, bVar);
    }

    public abstract void h(ArrayList arrayList, lf.l lVar);

    public final Collection i(kg.d kindFilter, lf.l nameFilter) {
        kotlin.jvm.internal.l.f(kindFilter, "kindFilter");
        kotlin.jvm.internal.l.f(nameFilter, "nameFilter");
        ArrayList arrayList = new ArrayList(0);
        if (kindFilter.a(kg.d.f23347f)) {
            h(arrayList, nameFilter);
        }
        a aVar = this.f27536c;
        aVar.d(arrayList, kindFilter, nameFilter);
        if (kindFilter.a(kg.d.f23353l)) {
            for (C1199f c1199f : m()) {
                if (((Boolean) nameFilter.invoke(c1199f)).booleanValue()) {
                    Ag.a.e(arrayList, this.b.f26872a.b(l(c1199f)));
                }
            }
        }
        if (kindFilter.a(kg.d.f23348g)) {
            for (C1199f c1199f2 : aVar.f()) {
                if (((Boolean) nameFilter.invoke(c1199f2)).booleanValue()) {
                    Ag.a.e(arrayList, aVar.g(c1199f2));
                }
            }
        }
        return Ag.a.h(arrayList);
    }

    public void j(C1199f name, ArrayList arrayList) {
        kotlin.jvm.internal.l.f(name, "name");
    }

    public void k(C1199f name, ArrayList arrayList) {
        kotlin.jvm.internal.l.f(name, "name");
    }

    public abstract C1195b l(C1199f c1199f);

    public final Set<C1199f> m() {
        return (Set) s2.k(this.d, f27535f[0]);
    }

    public abstract Set<C1199f> n();

    public abstract Set<C1199f> o();

    public abstract Set<C1199f> p();

    public boolean q(C1199f name) {
        kotlin.jvm.internal.l.f(name, "name");
        return m().contains(name);
    }

    public boolean r(o oVar) {
        return true;
    }
}
