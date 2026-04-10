package Of;

import A.C0535a3;
import Bf.A;
import Bf.C0764q;
import Bf.D;
import Bf.EnumC0753f;
import Bf.InterfaceC0751d;
import Bf.InterfaceC0752e;
import Bf.InterfaceC0755h;
import Bf.InterfaceC0758k;
import Bf.Q;
import Bf.X;
import Bf.Z;
import Bf.a0;
import Bf.b0;
import Bf.h0;
import Ef.AbstractC0810m;
import Ef.I;
import Eg.V;
import Kf.B;
import Kf.EnumC0902c;
import Kf.s;
import Rf.InterfaceC1047a;
import Xe.C;
import ag.C1196c;
import ag.C1199f;
import hg.C2718b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;
import rf.C3245c;
import rf.C3246d;
import rg.AbstractC3250C;
import rg.AbstractC3255b;
import rg.C3251D;
import rg.J;
import rg.Y;
import rg.m0;
import rg.n0;
import sg.g;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends AbstractC0810m implements Mf.c {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Nf.g f6288g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Rf.g f6289h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final InterfaceC0752e f6290i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Nf.g f6291j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final We.n f6292k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final EnumC0753f f6293l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final A f6294m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final h0 f6295n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f6296o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final a f6297p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final k f6298q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Q<k> f6299r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final kg.g f6300s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final x f6301t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Nf.e f6302u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final qg.i<List<Z>> f6303w;

    public final class a extends AbstractC3255b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final qg.i<List<Z>> f6304c;

        /* JADX INFO: renamed from: Of.e$a$a, reason: collision with other inner class name */
        public static final class C0082a extends Lambda implements InterfaceC2906a<List<? extends Z>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ e f6305a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0082a(e eVar) {
                super(0);
                this.f6305a = eVar;
            }

            /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
            @Override // lf.InterfaceC2906a
            public final List<? extends Z> invoke() {
                return a0.b(this.f6305a);
            }
        }

        /* JADX DEBUG: Incorrect args count in method signature: ()V */
        public a() {
            super(e.this.f6291j.f5867a.f5840a);
            this.f6304c = e.this.f6291j.f5867a.f5840a.e(new C0082a(e.this));
        }

        @Override // rg.AbstractC3255b, rg.a0
        public final InterfaceC0755h c() {
            return e.this;
        }

        @Override // rg.a0
        public final boolean d() {
            return true;
        }

        /* JADX DEBUG: Multi-variable search result rejected for r6v8, resolved type: T */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:100:0x0242  */
        /* JADX WARN: Removed duplicated region for block: B:28:0x0073  */
        /* JADX WARN: Removed duplicated region for block: B:46:0x00ad  */
        /* JADX WARN: Removed duplicated region for block: B:4:0x002a  */
        /* JADX WARN: Removed duplicated region for block: B:72:0x017f  */
        /* JADX WARN: Removed duplicated region for block: B:90:0x01f4  */
        /* JADX WARN: Removed duplicated region for block: B:91:0x0205  */
        /* JADX WARN: Removed duplicated region for block: B:94:0x0212  */
        @Override // rg.AbstractC3261h
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Collection<AbstractC3250C> f() {
            String str;
            C1196c c1196c;
            C1196c c1196c2;
            ArrayList arrayList;
            J jD;
            e eVar = e.this;
            Collection<Rf.j> collectionG = eVar.f6289h.g();
            ArrayList arrayList2 = new ArrayList(collectionG.size());
            boolean z4 = false;
            ArrayList<Rf.w> arrayList3 = new ArrayList(0);
            C1196c PURELY_IMPLEMENTS_ANNOTATION = B.f4400n;
            kotlin.jvm.internal.l.e(PURELY_IMPLEMENTS_ANNOTATION, "PURELY_IMPLEMENTS_ANNOTATION");
            Cf.c cVarA = eVar.f6302u.a(PURELY_IMPLEMENTS_ANNOTATION);
            if (cVarA == null) {
                c1196c = null;
            } else {
                Object objK0 = Xe.u.k0(cVarA.b().values());
                fg.v vVar = objK0 instanceof fg.v ? (fg.v) objK0 : null;
                if (vVar != null && (str = (String) vVar.f22162a) != null) {
                    ag.k kVar = ag.k.f10892a;
                    int i10 = 0;
                    while (true) {
                        int length = str.length();
                        ag.k kVar2 = ag.k.f10893c;
                        if (i10 < length) {
                            char cCharAt = str.charAt(i10);
                            int iOrdinal = kVar.ordinal();
                            if (iOrdinal != 0) {
                                if (iOrdinal == 1) {
                                    if (cCharAt != '.') {
                                        if (!Character.isJavaIdentifierPart(cCharAt)) {
                                            break;
                                        }
                                    } else {
                                        kVar = kVar2;
                                    }
                                } else if (iOrdinal != 2) {
                                    continue;
                                }
                                i10++;
                            } else {
                                if (!Character.isJavaIdentifierStart(cCharAt)) {
                                    break;
                                }
                                kVar = ag.k.b;
                                i10++;
                            }
                        } else if (kVar != kVar2) {
                            c1196c = new C1196c(str);
                        }
                    }
                    c1196c = null;
                }
            }
            if (c1196c == null || c1196c.d() || !c1196c.h(yf.m.f30449j)) {
                c1196c = null;
            }
            Nf.g gVar = eVar.f6291j;
            if (c1196c == null) {
                LinkedHashMap linkedHashMap = Kf.o.f4464a;
                c1196c2 = Kf.o.b.get(C2718b.g(eVar));
                if (c1196c2 == null) {
                    jD = null;
                }
                for (Rf.j jVar : collectionG) {
                    AbstractC3250C abstractC3250CD = gVar.e.d(jVar, V.o(n0.f28027a, z4, z4, null, 7));
                    Sf.s sVar = gVar.f5867a.f5854r;
                    sVar.getClass();
                    AbstractC3250C abstractC3250CB = sVar.b(new Sf.u(null, false, gVar, EnumC0902c.TYPE_USE, true), abstractC3250CD, Xe.w.f10168a, null, false);
                    if (abstractC3250CB == null) {
                        abstractC3250CB = abstractC3250CD;
                    }
                    if (abstractC3250CB.D0().c() instanceof D.b) {
                        arrayList3.add(jVar);
                    }
                    if (!kotlin.jvm.internal.l.a(abstractC3250CB.D0(), jD != null ? jD.D0() : null) && !yf.j.x(abstractC3250CB)) {
                        arrayList2.add(abstractC3250CB);
                    }
                    z4 = false;
                }
                InterfaceC0752e interfaceC0752e = eVar.f6290i;
                Ag.a.e(arrayList2, interfaceC0752e == null ? m0.e(Af.x.a(interfaceC0752e, eVar)).j(1, interfaceC0752e.m()) : null);
                Ag.a.e(arrayList2, jD);
                if (!arrayList3.isEmpty()) {
                    return !arrayList2.isEmpty() ? Xe.u.s0(arrayList2) : Bg.l.q(gVar.f5867a.f5851o.d.e());
                }
                Nf.c cVar = gVar.f5867a;
                ArrayList arrayList4 = new ArrayList(Xe.m.y(arrayList3, 10));
                for (Rf.w wVar : arrayList3) {
                    kotlin.jvm.internal.l.d(wVar, "null cannot be cast to non-null type org.jetbrains.kotlin.load.java.structure.JavaClassifierType");
                    arrayList4.add(((Rf.j) wVar).m());
                }
                cVar.f5842f.b(eVar, arrayList4);
                throw null;
            }
            c1196c2 = c1196c;
            Nf.c cVar2 = gVar.f5867a;
            Jf.b bVar = Jf.b.f4085h;
            int i11 = C2718b.f22506a;
            I i12 = cVar2.f5851o;
            kotlin.jvm.internal.l.f(i12, "<this>");
            c1196c2.d();
            C1196c c1196cE = c1196c2.e();
            kotlin.jvm.internal.l.e(c1196cE, "topLevelClassFqName.parent()");
            kg.i iVarL = i12.x(c1196cE).l();
            C1199f c1199fF = c1196c2.f();
            kotlin.jvm.internal.l.e(c1199fF, "topLevelClassFqName.shortName()");
            InterfaceC0755h interfaceC0755hE = ((kg.a) iVarL).e(c1199fF, bVar);
            InterfaceC0752e interfaceC0752e2 = interfaceC0755hE instanceof InterfaceC0752e ? (InterfaceC0752e) interfaceC0755hE : null;
            if (interfaceC0752e2 != null) {
                int size = interfaceC0752e2.i().getParameters().size();
                List<Z> parameters = eVar.f6297p.getParameters();
                kotlin.jvm.internal.l.e(parameters, "getTypeConstructor().parameters");
                int size2 = parameters.size();
                if (size2 == size) {
                    List<Z> list = parameters;
                    arrayList = new ArrayList(Xe.m.y(list, 10));
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(new rg.h0(1, ((Z) it.next()).m()));
                    }
                } else {
                    if (size2 == 1 && size > 1 && c1196c == null) {
                        rg.h0 h0Var = new rg.h0(1, ((Z) Xe.u.j0(parameters)).m());
                        C3246d c3246d = new C3246d(1, size, 1);
                        ArrayList arrayList5 = new ArrayList(Xe.m.y(c3246d, 10));
                        Iterator<Integer> it2 = c3246d.iterator();
                        while (((C3245c) it2).f27966c) {
                            ((C) it2).nextInt();
                            arrayList5.add(h0Var);
                        }
                        arrayList = arrayList5;
                    }
                    jD = null;
                }
                Y.b.getClass();
                jD = C3251D.d(Y.f27991c, interfaceC0752e2, arrayList);
            }
            while (r2.hasNext()) {
            }
            InterfaceC0752e interfaceC0752e3 = eVar.f6290i;
            Ag.a.e(arrayList2, interfaceC0752e3 == null ? m0.e(Af.x.a(interfaceC0752e3, eVar)).j(1, interfaceC0752e3.m()) : null);
            Ag.a.e(arrayList2, jD);
            if (!arrayList3.isEmpty()) {
            }
        }

        @Override // rg.a0
        public final List<Z> getParameters() {
            return this.f6304c.invoke();
        }

        @Override // rg.AbstractC3261h
        public final X k() {
            return e.this.f6291j.f5867a.f5849m;
        }

        @Override // rg.AbstractC3255b
        /* JADX INFO: renamed from: p */
        public final InterfaceC0752e c() {
            return e.this;
        }

        public final String toString() {
            String strB = e.this.getName().b();
            kotlin.jvm.internal.l.e(strB, "name.asString()");
            return strB;
        }
    }

    public static final class b extends Lambda implements InterfaceC2906a<List<? extends Z>> {
        public b() {
            super(0);
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public final List<? extends Z> invoke() {
            e eVar = e.this;
            ArrayList<Rf.x> typeParameters = eVar.f6289h.getTypeParameters();
            ArrayList arrayList = new ArrayList(Xe.m.y(typeParameters, 10));
            for (Rf.x xVar : typeParameters) {
                Z zA = eVar.f6291j.b.a(xVar);
                if (zA == null) {
                    throw new AssertionError("Parameter " + xVar + " surely belongs to class " + eVar.f6289h + ", so it must be resolved");
                }
                arrayList.add(zA);
            }
            return arrayList;
        }
    }

    public static final class c<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return Ti.b.c(C2718b.g((InterfaceC0752e) t10).b(), C2718b.g((InterfaceC0752e) t11).b());
        }
    }

    public static final class d extends Lambda implements InterfaceC2906a<List<? extends InterfaceC1047a>> {
        public d() {
            super(0);
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public final List<? extends InterfaceC1047a> invoke() {
            e eVar = e.this;
            if (C2718b.f(eVar) == null) {
                return null;
            }
            eVar.f6288g.f5867a.f5859w.getClass();
            return null;
        }
    }

    /* JADX INFO: renamed from: Of.e$e, reason: collision with other inner class name */
    public static final class C0083e extends Lambda implements lf.l<sg.g, k> {
        public C0083e() {
            super(1);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.l
        public final k invoke(sg.g gVar) {
            sg.g it = gVar;
            kotlin.jvm.internal.l.f(it, "it");
            e eVar = e.this;
            return new k(eVar.f6291j, eVar, eVar.f6289h, eVar.f6290i != null, eVar.f6298q);
        }
    }

    static {
        Xe.k.V(new String[]{"equals", "hashCode", "getClass", "wait", "notify", "notifyAll", "toString"});
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public e(Nf.g outerContext, InterfaceC0758k containingDeclaration, Rf.g jClass, InterfaceC0752e interfaceC0752e) {
        kotlin.jvm.internal.l.f(outerContext, "outerContext");
        kotlin.jvm.internal.l.f(containingDeclaration, "containingDeclaration");
        kotlin.jvm.internal.l.f(jClass, "jClass");
        Nf.c cVar = outerContext.f5867a;
        super(cVar.f5840a, containingDeclaration, jClass.getName(), cVar.f5846j.a(jClass));
        this.f6288g = outerContext;
        this.f6289h = jClass;
        this.f6290i = interfaceC0752e;
        Nf.g gVarA = Nf.b.a(outerContext, this, jClass, 4);
        this.f6291j = gVarA;
        Nf.c cVar2 = gVarA.f5867a;
        cVar2.f5843g.getClass();
        this.f6292k = Ag.a.w(new d());
        this.f6293l = jClass.isAnnotationType() ? EnumC0753f.e : jClass.isInterface() ? EnumC0753f.b : jClass.v() ? EnumC0753f.f1213c : EnumC0753f.f1212a;
        boolean zIsAnnotationType = jClass.isAnnotationType();
        A a10 = A.f1182a;
        if (!zIsAnnotationType && !jClass.v()) {
            boolean zW = jClass.w();
            boolean z4 = jClass.w() || jClass.isAbstract() || jClass.isInterface();
            boolean zIsFinal = jClass.isFinal();
            if (zW) {
                a10 = A.b;
            } else if (z4) {
                a10 = A.d;
            } else if (!zIsFinal) {
                a10 = A.f1183c;
            }
        }
        this.f6294m = a10;
        this.f6295n = jClass.getVisibility();
        this.f6296o = (jClass.q() == null || jClass.isStatic()) ? false : true;
        this.f6297p = new a();
        k kVar = new k(gVarA, this, jClass, interfaceC0752e != null, null);
        this.f6298q = kVar;
        Q.a aVar = Q.e;
        qg.c storageManager = cVar2.f5840a;
        g.a kotlinTypeRefinerForOwnerModule = cVar2.f5857u.f28368c;
        C0083e c0083e = new C0083e();
        aVar.getClass();
        kotlin.jvm.internal.l.f(storageManager, "storageManager");
        kotlin.jvm.internal.l.f(kotlinTypeRefinerForOwnerModule, "kotlinTypeRefinerForOwnerModule");
        this.f6299r = new Q<>(this, storageManager, c0083e, kotlinTypeRefinerForOwnerModule);
        this.f6300s = new kg.g(kVar);
        this.f6301t = new x(gVarA, jClass, this);
        this.f6302u = C0535a3.A(gVarA, jClass);
        this.f6303w = storageManager.e(new b());
    }

    @Override // Bf.InterfaceC0752e
    public final boolean A0() {
        return false;
    }

    @Override // Ef.AbstractC0799b, Bf.InterfaceC0752e
    public final kg.i B() {
        return this.f6300s;
    }

    @Override // Ef.AbstractC0799b, Bf.InterfaceC0752e
    public final kg.i C() {
        return (k) super.C();
    }

    public final k C0() {
        return (k) super.C();
    }

    @Override // Bf.InterfaceC0752e
    public final Collection<InterfaceC0752e> T() {
        if (this.f6294m != A.b) {
            return Xe.w.f10168a;
        }
        Pf.a aVarO = V.o(n0.b, false, false, null, 7);
        Collection<Rf.j> collectionL = this.f6289h.l();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = collectionL.iterator();
        while (it.hasNext()) {
            InterfaceC0755h interfaceC0755hC = this.f6291j.e.d((Rf.j) it.next(), aVarO).D0().c();
            InterfaceC0752e interfaceC0752e = interfaceC0755hC instanceof InterfaceC0752e ? (InterfaceC0752e) interfaceC0755hC : null;
            if (interfaceC0752e != null) {
                arrayList.add(interfaceC0752e);
            }
        }
        return Xe.u.n0(arrayList, new c());
    }

    @Override // Bf.InterfaceC0752e
    public final b0<J> c0() {
        return null;
    }

    @Override // Bf.InterfaceC0772z
    public final boolean e0() {
        return false;
    }

    @Override // Bf.InterfaceC0752e, Bf.InterfaceC0772z
    public final A f() {
        return this.f6294m;
    }

    @Override // Bf.InterfaceC0752e
    public final boolean g0() {
        return false;
    }

    @Override // Cf.a
    public final Cf.h getAnnotations() {
        return this.f6302u;
    }

    @Override // Bf.InterfaceC0752e
    public final Collection getConstructors() {
        return this.f6298q.f6315q.invoke();
    }

    @Override // Bf.InterfaceC0752e
    public final EnumC0753f getKind() {
        return this.f6293l;
    }

    @Override // Bf.InterfaceC0752e, Bf.InterfaceC0762o, Bf.InterfaceC0772z
    public final Bf.r getVisibility() {
        C0764q.d dVar = C0764q.f1228a;
        h0 h0Var = this.f6295n;
        if (!kotlin.jvm.internal.l.a(h0Var, dVar) || this.f6289h.q() != null) {
            return Kf.I.a(h0Var);
        }
        s.a aVar = Kf.s.f4468a;
        kotlin.jvm.internal.l.e(aVar, "{\n            JavaDescri…KAGE_VISIBILITY\n        }");
        return aVar;
    }

    @Override // Bf.InterfaceC0755h
    public final rg.a0 i() {
        return this.f6297p;
    }

    @Override // Bf.InterfaceC0752e
    public final boolean i0() {
        return false;
    }

    @Override // Bf.InterfaceC0752e
    public final boolean isInline() {
        return false;
    }

    @Override // Ef.E
    public final kg.i k0(sg.g kotlinTypeRefiner) {
        kotlin.jvm.internal.l.f(kotlinTypeRefiner, "kotlinTypeRefiner");
        return (k) this.f6299r.a(kotlinTypeRefiner);
    }

    @Override // Bf.InterfaceC0752e
    public final boolean l0() {
        return false;
    }

    @Override // Bf.InterfaceC0772z
    public final boolean m0() {
        return false;
    }

    @Override // Bf.InterfaceC0752e, Bf.InterfaceC0756i
    public final List<Z> n() {
        return this.f6303w.invoke();
    }

    @Override // Bf.InterfaceC0752e
    public final kg.i o0() {
        return this.f6301t;
    }

    @Override // Bf.InterfaceC0752e
    public final InterfaceC0752e p0() {
        return null;
    }

    @Override // Bf.InterfaceC0756i
    public final boolean q() {
        return this.f6296o;
    }

    public final String toString() {
        return "Lazy Java class " + C2718b.h(this);
    }

    @Override // Bf.InterfaceC0752e
    public final InterfaceC0751d u() {
        return null;
    }
}
