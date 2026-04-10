package Of;

import A.C0535a3;
import A3.C0671c2;
import Bf.C0764q;
import Bf.InterfaceC0749b;
import Bf.InterfaceC0751d;
import Bf.InterfaceC0752e;
import Bf.InterfaceC0755h;
import Bf.InterfaceC0758k;
import Bf.InterfaceC0767u;
import Bf.M;
import Bf.N;
import Bf.T;
import Bf.Z;
import Bf.d0;
import Cf.h;
import Ef.C0815s;
import Ef.O;
import Ef.P;
import Ef.S;
import Eg.V;
import Kf.A;
import Kf.B;
import Kf.C0906g;
import Kf.C0907h;
import Kf.G;
import Kf.H;
import Kf.I;
import Kf.t;
import Of.o;
import Xe.F;
import ag.C1195b;
import ag.C1196c;
import ag.C1197d;
import ag.C1199f;
import dg.m;
import hg.C2718b;
import java.util.AbstractCollection;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kg.i;
import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;
import org.apache.xmlbeans.impl.common.NameUtil;
import qg.c;
import rg.AbstractC3250C;
import rg.n0;
import rg.o0;
import rg.q0;
import yf.m;

/* JADX INFO: loaded from: classes6.dex */
public final class k extends o {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final InterfaceC0752e f6312n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Rf.g f6313o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f6314p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final qg.i<List<InterfaceC0751d>> f6315q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final qg.i<Set<C1199f>> f6316r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final qg.i<Set<C1199f>> f6317s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final qg.i<Map<C1199f, Rf.n>> f6318t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final qg.h<C1199f, InterfaceC0752e> f6319u;

    public static final class a extends Lambda implements InterfaceC2906a<List<? extends InterfaceC0751d>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ k f6320a;
        public final /* synthetic */ Nf.g b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Nf.g gVar, k kVar) {
            super(0);
            this.f6320a = kVar;
            this.b = gVar;
        }

        /* JADX DEBUG: Failed to insert an additional move for type inference into block B:81:0x02b9 */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Type inference failed for r1v17. Raw type applied. Possible types: A */
        /* JADX DEBUG: Type inference failed for r1v18. Raw type applied. Possible types: B */
        /* JADX DEBUG: Type inference failed for r1v9. Raw type applied. Possible types: java.util.Iterator<T>, java.util.Iterator */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v17, types: [Of.k] */
        /* JADX WARN: Type inference failed for: r0v19, types: [Of.k] */
        /* JADX WARN: Type inference failed for: r11v12, types: [We.f, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r11v2 */
        /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r11v4 */
        /* JADX WARN: Type inference failed for: r12v1, types: [Ef.l, Ef.x, Mf.b] */
        /* JADX WARN: Type inference failed for: r13v1, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r13v2, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r13v3, types: [java.util.ArrayList] */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // lf.InterfaceC2906a
        public final List<? extends InterfaceC0751d> invoke() {
            Nf.g gVar;
            InterfaceC0752e interfaceC0752e;
            k kVar;
            String str;
            Object obj;
            Nf.g gVar2;
            Nf.c cVar;
            List listB;
            Nf.c cVar2;
            String str2;
            ?? EmptyList;
            ?? r11;
            Pf.d dVar;
            We.j jVar;
            k kVar2 = this.f6320a;
            Collection<Rf.k> constructors = kVar2.f6313o.getConstructors();
            ArrayList arrayList = new ArrayList(constructors.size());
            Iterator<Rf.k> it = constructors.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                gVar = kVar2.b;
                interfaceC0752e = kVar2.f6312n;
                if (!zHasNext) {
                    break;
                }
                Rf.k next = it.next();
                Nf.e eVarA = C0535a3.A(gVar, next);
                Nf.c cVar3 = gVar.f5867a;
                Mf.b bVarP0 = Mf.b.P0(interfaceC0752e, eVarA, false, cVar3.f5846j.a(next));
                Nf.g gVar3 = new Nf.g(cVar3, new Nf.i(gVar, bVarP0, next, interfaceC0752e.n().size()), gVar.f5868c);
                o.b bVarU = o.u(gVar3, bVarP0, next.e());
                List<Z> listN = interfaceC0752e.n();
                kotlin.jvm.internal.l.e(listN, "classDescriptor.declaredTypeParameters");
                List<Z> list = listN;
                ArrayList typeParameters = next.getTypeParameters();
                ArrayList arrayList2 = new ArrayList(Xe.m.y(typeParameters, 10));
                Iterator it2 = typeParameters.iterator();
                while (it2.hasNext()) {
                    Z zA = gVar3.b.a((Rf.x) it2.next());
                    kotlin.jvm.internal.l.c(zA);
                    arrayList2.add(zA);
                }
                bVarP0.O0(bVarU.f6359a, I.a(next.getVisibility()), Xe.u.h0(list, arrayList2));
                bVarP0.I0(false);
                bVarP0.J0(bVarU.b);
                bVarP0.K0(interfaceC0752e.m());
                gVar3.f5867a.f5843g.getClass();
                arrayList.add(bVarP0);
            }
            Rf.g gVar4 = kVar2.f6313o;
            boolean zR = gVar4.r();
            n0 n0Var = n0.b;
            h.a.C0016a c0016a = h.a.f1738a;
            String str3 = "classDescriptor.visibility";
            Nf.g gVar5 = this.b;
            if (zR) {
                Mf.b bVarP02 = Mf.b.P0(interfaceC0752e, c0016a, true, gVar.f5867a.f5846j.a(gVar4));
                ArrayList<Rf.v> arrayListO = gVar4.o();
                ArrayList arrayList3 = new ArrayList(arrayListO.size());
                kVar = kVar2;
                Pf.a aVarO = V.o(n0Var, false, false, null, 6);
                int i10 = 0;
                for (Rf.v vVar : arrayListO) {
                    arrayList3.add(new Ef.Z(bVarP02, null, i10, c0016a, vVar.getName(), gVar.e.d(vVar.getType(), aVarO), false, false, false, null, gVar.f5867a.f5846j.a(vVar)));
                    aVarO = aVarO;
                    i10++;
                    str3 = str3;
                }
                obj = null;
                bVarP02.J0(false);
                Bf.r PROTECTED_AND_PACKAGE = interfaceC0752e.getVisibility();
                str = str3;
                kotlin.jvm.internal.l.e(PROTECTED_AND_PACKAGE, str);
                if (PROTECTED_AND_PACKAGE.equals(Kf.s.b)) {
                    PROTECTED_AND_PACKAGE = Kf.s.f4469c;
                    kotlin.jvm.internal.l.e(PROTECTED_AND_PACKAGE, "PROTECTED_AND_PACKAGE");
                }
                bVarP02.N0(arrayList3, PROTECTED_AND_PACKAGE);
                bVarP02.I0(false);
                bVarP02.K0(interfaceC0752e.m());
                String strA = Tf.u.a(bVarP02, 2);
                if (arrayList.isEmpty()) {
                    arrayList.add(bVarP02);
                    gVar5.f5867a.f5843g.getClass();
                } else {
                    Iterator it3 = arrayList.iterator();
                    while (it3.hasNext()) {
                        if (Tf.u.a((InterfaceC0751d) it3.next(), 2).equals(strA)) {
                            break;
                        }
                    }
                    arrayList.add(bVarP02);
                    gVar5.f5867a.f5843g.getClass();
                }
            } else {
                kVar = kVar2;
                str = "classDescriptor.visibility";
                obj = null;
            }
            gVar5.f5867a.f5860x.d(gVar5, interfaceC0752e, arrayList);
            Nf.c cVar4 = gVar5.f5867a;
            if (arrayList.isEmpty()) {
                boolean zIsAnnotationType = gVar4.isAnnotationType();
                gVar4.isInterface();
                if (zIsAnnotationType) {
                    ?? P02 = Mf.b.P0(interfaceC0752e, c0016a, true, gVar.f5867a.f5846j.a(gVar4));
                    if (zIsAnnotationType) {
                        Collection<Rf.q> methods = gVar4.getMethods();
                        EmptyList = new ArrayList(methods.size());
                        Pf.a aVarO2 = V.o(n0Var, true, false, null, 6);
                        ArrayList arrayList4 = new ArrayList();
                        ArrayList<Rf.q> arrayList5 = new ArrayList();
                        for (Object obj2 : methods) {
                            if (kotlin.jvm.internal.l.a(((Rf.q) obj2).getName(), B.b)) {
                                arrayList4.add(obj2);
                            } else {
                                arrayList5.add(obj2);
                            }
                        }
                        arrayList4.size();
                        Rf.q qVar = (Rf.q) Xe.u.W(arrayList4);
                        Pf.d dVar2 = gVar.e;
                        if (qVar != null) {
                            Rf.w wVarY = qVar.y();
                            if (wVarY instanceof Rf.f) {
                                Rf.f fVar = (Rf.f) wVarY;
                                jVar = new We.j(dVar2.c(fVar, aVarO2, true), dVar2.d(fVar.x(), aVarO2));
                            } else {
                                jVar = new We.j(dVar2.d(wVarY, aVarO2), obj);
                            }
                            gVar2 = gVar5;
                            dVar = dVar2;
                            cVar2 = cVar4;
                            str2 = "PROTECTED_AND_PACKAGE";
                            kVar.x(EmptyList, P02, 0, qVar, (AbstractC3250C) jVar.f9910a, (AbstractC3250C) jVar.b);
                        } else {
                            gVar2 = gVar5;
                            dVar = dVar2;
                            cVar2 = cVar4;
                            str2 = "PROTECTED_AND_PACKAGE";
                        }
                        int i11 = qVar != null ? 1 : 0;
                        int i12 = 0;
                        for (Rf.q qVar2 : arrayList5) {
                            Pf.d dVar3 = dVar;
                            kVar.x(EmptyList, P02, i12 + i11, qVar2, dVar3.d(qVar2.y(), aVarO2), null);
                            i12++;
                            dVar = dVar3;
                        }
                    } else {
                        gVar2 = gVar5;
                        cVar2 = cVar4;
                        str2 = "PROTECTED_AND_PACKAGE";
                        EmptyList = Collections.emptyList();
                    }
                    P02.J0(false);
                    Bf.r visibility = interfaceC0752e.getVisibility();
                    kotlin.jvm.internal.l.e(visibility, str);
                    if (visibility.equals(Kf.s.b)) {
                        visibility = Kf.s.f4469c;
                        kotlin.jvm.internal.l.e(visibility, str2);
                    }
                    P02.N0(EmptyList, visibility);
                    P02.I0(true);
                    P02.K0(interfaceC0752e.m());
                    gVar.f5867a.f5843g.getClass();
                    r11 = P02;
                } else {
                    gVar2 = gVar5;
                    cVar2 = cVar4;
                    r11 = obj;
                }
                cVar = cVar2;
                listB = Xe.m.B(r11);
            } else {
                gVar2 = gVar5;
                cVar = cVar4;
                listB = arrayList;
            }
            return Xe.u.s0(cVar.f5854r.c(gVar2, listB));
        }
    }

    public static final class b extends Lambda implements InterfaceC2906a<Map<C1199f, ? extends Rf.n>> {
        public b() {
            super(0);
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public final Map<C1199f, ? extends Rf.n> invoke() {
            Collection<Rf.n> fields = k.this.f6313o.getFields();
            ArrayList arrayList = new ArrayList();
            for (Object obj : fields) {
                if (((Rf.n) obj).z()) {
                    arrayList.add(obj);
                }
            }
            int iH = F.H(Xe.m.y(arrayList, 10));
            if (iH < 16) {
                iH = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iH);
            for (Object obj2 : arrayList) {
                linkedHashMap.put(((Rf.n) obj2).getName(), obj2);
            }
            return linkedHashMap;
        }
    }

    public static final class c extends Lambda implements InterfaceC2906a<Set<? extends C1199f>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Nf.g f6322a;
        public final /* synthetic */ k b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Nf.g gVar, k kVar) {
            super(0);
            this.f6322a = gVar;
            this.b = kVar;
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public final Set<? extends C1199f> invoke() {
            Nf.g gVar = this.f6322a;
            Nf.c cVar = gVar.f5867a;
            return Xe.u.w0(cVar.f5860x.c(gVar, this.b.f6312n));
        }
    }

    public static final class d extends Lambda implements lf.l<C1199f, Collection<? extends T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ T f6323a;
        public final /* synthetic */ k b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(T t10, k kVar) {
            super(1);
            this.f6323a = t10;
            this.b = kVar;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.l
        public final Collection<? extends T> invoke(C1199f c1199f) {
            C1199f accessorName = c1199f;
            kotlin.jvm.internal.l.f(accessorName, "accessorName");
            T t10 = this.f6323a;
            if (kotlin.jvm.internal.l.a(t10.getName(), accessorName)) {
                return Bg.l.q(t10);
            }
            k kVar = this.b;
            return Xe.u.h0(k.v(kVar, accessorName), k.w(kVar, accessorName));
        }
    }

    public static final class e extends Lambda implements InterfaceC2906a<Set<? extends C1199f>> {
        public e() {
            super(0);
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public final Set<? extends C1199f> invoke() {
            return Xe.u.w0(k.this.f6313o.k());
        }
    }

    public static final class f extends Lambda implements lf.l<C1199f, InterfaceC0752e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ k f6325a;
        public final /* synthetic */ Nf.g b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Nf.g gVar, k kVar) {
            super(1);
            this.f6325a = kVar;
            this.b = gVar;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.l
        public final InterfaceC0752e invoke(C1199f c1199f) {
            C1199f name = c1199f;
            kotlin.jvm.internal.l.f(name, "name");
            k kVar = this.f6325a;
            boolean zContains = kVar.f6316r.invoke().contains(name);
            Nf.g gVar = this.b;
            InterfaceC0752e interfaceC0752e = kVar.f6312n;
            if (!zContains) {
                if (!kVar.f6317s.invoke().contains(name)) {
                    Rf.n nVar = kVar.f6318t.invoke().get(name);
                    if (nVar == null) {
                        return null;
                    }
                    c.h hVarE = gVar.f5867a.f5840a.e(new l(kVar));
                    Nf.c cVar = gVar.f5867a;
                    return C0815s.C0(cVar.f5840a, kVar.f6312n, name, hVarE, C0535a3.A(gVar, nVar), cVar.f5846j.a(nVar));
                }
                Ye.b bVarJ = Bg.l.j();
                gVar.f5867a.f5860x.b(gVar, interfaceC0752e, name, bVarJ);
                Ye.b bVarG = Bg.l.g(bVarJ);
                int iC = bVarG.c();
                if (iC == 0) {
                    return null;
                }
                if (iC == 1) {
                    return (InterfaceC0752e) Xe.u.j0(bVarG);
                }
                throw new IllegalStateException(("Multiple classes with same name are generated: " + bVarG).toString());
            }
            Nf.c cVar2 = gVar.f5867a;
            C1195b c1195bF = C2718b.f(interfaceC0752e);
            kotlin.jvm.internal.l.c(c1195bF);
            C1195b c1195bD = c1195bF.d(name);
            Af.m mVar = cVar2.b;
            mVar.getClass();
            C1196c c1196cG = c1195bD.g();
            kotlin.jvm.internal.l.e(c1196cG, "classId.packageFqName");
            String strM = Cg.m.M(c1195bD.h().b(), NameUtil.PERIOD, '$');
            if (!c1196cG.d()) {
                strM = c1196cG.b() + NameUtil.PERIOD + strM;
            }
            Class clsP = Ti.b.p((ClassLoader) mVar.b, strM);
            Hf.r rVar = clsP != null ? new Hf.r(clsP) : null;
            if (rVar == null) {
                return null;
            }
            Of.e eVar = new Of.e(gVar, interfaceC0752e, rVar, null);
            gVar.f5867a.f5855s.getClass();
            return eVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(Nf.g c6, InterfaceC0752e ownerDescriptor, Rf.g jClass, boolean z4, k kVar) {
        super(c6, kVar);
        kotlin.jvm.internal.l.f(c6, "c");
        kotlin.jvm.internal.l.f(ownerDescriptor, "ownerDescriptor");
        kotlin.jvm.internal.l.f(jClass, "jClass");
        this.f6312n = ownerDescriptor;
        this.f6313o = jClass;
        this.f6314p = z4;
        qg.c cVar = c6.f5867a.f5840a;
        this.f6315q = cVar.e(new a(c6, this));
        this.f6316r = cVar.e(new e());
        this.f6317s = cVar.e(new c(c6, this));
        this.f6318t = cVar.e(new b());
        this.f6319u = cVar.b(new f(c6, this));
    }

    public static T C(T t10, InterfaceC0767u interfaceC0767u, AbstractCollection abstractCollection) {
        if (abstractCollection.isEmpty()) {
            return t10;
        }
        Iterator it = abstractCollection.iterator();
        while (it.hasNext()) {
            T t11 = (T) it.next();
            if (!t10.equals(t11) && t11.t0() == null && F(t11, interfaceC0767u)) {
                InterfaceC0767u interfaceC0767uBuild = t10.P().d().build();
                kotlin.jvm.internal.l.c(interfaceC0767uBuild);
                return (T) interfaceC0767uBuild;
            }
        }
        return t10;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static T D(T t10) {
        List<d0> valueParameters = t10.e();
        kotlin.jvm.internal.l.e(valueParameters, "valueParameters");
        d0 d0Var = (d0) Xe.u.d0(valueParameters);
        if (d0Var != null) {
            InterfaceC0755h interfaceC0755hC = d0Var.getType().D0().c();
            if (interfaceC0755hC != null) {
                C1197d c1197dH = C2718b.h(interfaceC0755hC);
                if (!c1197dH.d()) {
                    c1197dH = null;
                }
                C1196c c1196cG = c1197dH != null ? c1197dH.g() : null;
                if (!kotlin.jvm.internal.l.a(c1196cG, yf.m.f30445f)) {
                    d0Var = null;
                }
                if (d0Var != null) {
                    InterfaceC0767u.a<? extends InterfaceC0767u> aVarP = t10.P();
                    List<d0> valueParameters2 = t10.e();
                    kotlin.jvm.internal.l.e(valueParameters2, "valueParameters");
                    T t11 = (T) aVarP.k(Xe.u.Q(valueParameters2)).g(d0Var.getType().B0().get(0).getType()).build();
                    S s9 = (S) t11;
                    if (s9 != null) {
                        s9.f2398w = true;
                    }
                    return t11;
                }
            }
        }
        return null;
    }

    public static boolean F(InterfaceC0767u interfaceC0767u, InterfaceC0767u interfaceC0767u2) {
        m.b.a aVarC = dg.m.e.n(interfaceC0767u2, interfaceC0767u, true).c();
        kotlin.jvm.internal.l.e(aVarC, "DEFAULT.isOverridableByW…iptor, this, true).result");
        return aVarC == m.b.a.f21536a && !t.a.a(interfaceC0767u2, interfaceC0767u);
    }

    public static boolean G(T t10, T t11) {
        int i10 = C0906g.f4454l;
        kotlin.jvm.internal.l.f(t10, "<this>");
        T tA = t11;
        if (kotlin.jvm.internal.l.a(t10.getName().b(), "removeAt")) {
            tA = t11;
            if (kotlin.jvm.internal.l.a(Tf.u.b(t10), H.f4430g.b)) {
                tA = t11.a();
            }
        }
        kotlin.jvm.internal.l.e(tA, "if (superDescriptor.isRe…iginal else subDescriptor");
        return F(tA, t10);
    }

    public static T H(M m4, String str, lf.l lVar) {
        T t10;
        Iterator it = ((Iterable) lVar.invoke(C1199f.f(str))).iterator();
        do {
            t10 = null;
            if (!it.hasNext()) {
                break;
            }
            T t11 = (T) it.next();
            if (t11.e().size() == 0) {
                sg.l lVar2 = sg.d.f28356a;
                AbstractC3250C returnType = t11.getReturnType();
                if (returnType == null ? false : lVar2.d(returnType, m4.getType())) {
                    t10 = t11;
                }
            }
        } while (t10 == null);
        return t10;
    }

    public static T J(M m4, lf.l lVar) {
        T t10;
        AbstractC3250C returnType;
        String strB = m4.getName().b();
        kotlin.jvm.internal.l.e(strB, "name.asString()");
        Iterator it = ((Iterable) lVar.invoke(C1199f.f(A.b(strB)))).iterator();
        do {
            t10 = null;
            if (!it.hasNext()) {
                break;
            }
            T t11 = (T) it.next();
            if (t11.e().size() == 1 && (returnType = t11.getReturnType()) != null) {
                C1199f c1199f = yf.j.e;
                if (yf.j.D(returnType, m.a.d)) {
                    sg.l lVar2 = sg.d.f28356a;
                    List<d0> listE = t11.e();
                    kotlin.jvm.internal.l.e(listE, "descriptor.valueParameters");
                    if (lVar2.c(((d0) Xe.u.j0(listE)).getType(), m4.getType())) {
                        t10 = t11;
                    }
                }
            }
        } while (t10 == null);
        return t10;
    }

    public static boolean M(T t10, InterfaceC0767u interfaceC0767u) {
        String strA = Tf.u.a(t10, 2);
        InterfaceC0767u interfaceC0767uA = interfaceC0767u.a();
        kotlin.jvm.internal.l.e(interfaceC0767uA, "builtinWithErasedParameters.original");
        return strA.equals(Tf.u.a(interfaceC0767uA, 2)) && !F(t10, interfaceC0767u);
    }

    public static final ArrayList v(k kVar, C1199f c1199f) {
        Collection<Rf.q> collectionE = kVar.e.invoke().e(c1199f);
        ArrayList arrayList = new ArrayList(Xe.m.y(collectionE, 10));
        Iterator<T> it = collectionE.iterator();
        while (it.hasNext()) {
            arrayList.add(kVar.t((Rf.q) it.next()));
        }
        return arrayList;
    }

    public static final ArrayList w(k kVar, C1199f c1199f) {
        LinkedHashSet linkedHashSetK = kVar.K(c1199f);
        ArrayList arrayList = new ArrayList();
        for (Object obj : linkedHashSetK) {
            T t10 = (T) obj;
            kotlin.jvm.internal.l.f(t10, "<this>");
            if (G.b(t10) == null && C0907h.a(t10) == null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final void A(Set set, AbstractCollection abstractCollection, Ag.g gVar, lf.l lVar) {
        T tJ;
        P pJ;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            M m4 = (M) it.next();
            Mf.d dVar = null;
            if (E(m4, lVar)) {
                T tI = I(m4, lVar);
                kotlin.jvm.internal.l.c(tI);
                if (m4.w()) {
                    tJ = J(m4, lVar);
                    kotlin.jvm.internal.l.c(tJ);
                } else {
                    tJ = null;
                }
                if (tJ != null) {
                    tJ.f();
                    tI.f();
                }
                Mf.d dVar2 = new Mf.d(this.f6312n, tI, tJ, m4);
                AbstractC3250C returnType = tI.getReturnType();
                kotlin.jvm.internal.l.c(returnType);
                Xe.w wVar = Xe.w.f10168a;
                dVar2.H0(returnType, wVar, p(), null, wVar);
                O oI = dg.h.i(dVar2, tI.getAnnotations(), false, tI.getSource());
                oI.f2281l = tI;
                oI.E0(dVar2.getType());
                if (tJ != null) {
                    List<d0> listE = tJ.e();
                    kotlin.jvm.internal.l.e(listE, "setterMethod.valueParameters");
                    d0 d0Var = (d0) Xe.u.W(listE);
                    if (d0Var == null) {
                        throw new AssertionError("No parameter found for " + tJ);
                    }
                    pJ = dg.h.j(dVar2, tJ.getAnnotations(), d0Var.getAnnotations(), false, tJ.getVisibility(), tJ.getSource());
                    pJ.f2281l = tJ;
                } else {
                    pJ = null;
                }
                dVar2.F0(oI, pJ, null, null);
                dVar = dVar2;
            }
            if (dVar != null) {
                abstractCollection.add(dVar);
                if (gVar != null) {
                    gVar.add(m4);
                    return;
                }
                return;
            }
        }
    }

    public final Collection<AbstractC3250C> B() {
        boolean z4 = this.f6314p;
        InterfaceC0752e interfaceC0752e = this.f6312n;
        if (!z4) {
            return this.b.f5867a.f5857u.f28368c.g(interfaceC0752e);
        }
        Collection<AbstractC3250C> collectionG = interfaceC0752e.i().g();
        kotlin.jvm.internal.l.e(collectionG, "ownerDescriptor.typeConstructor.supertypes");
        return collectionG;
    }

    public final boolean E(M m4, lf.l<? super C1199f, ? extends Collection<? extends T>> lVar) {
        if (Ag.c.w(m4)) {
            return false;
        }
        T tI = I(m4, lVar);
        T tJ = J(m4, lVar);
        if (tI == null) {
            return false;
        }
        if (m4.w()) {
            return tJ != null && tJ.f() == tI.f();
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object, java.util.Map] */
    public final T I(M m4, lf.l<? super C1199f, ? extends Collection<? extends T>> lVar) {
        C1199f c1199f;
        O getter = m4.getGetter();
        String strB = null;
        N n5 = getter != null ? (N) G.b(getter) : null;
        if (n5 != null) {
            yf.j.z(n5);
            InterfaceC0749b interfaceC0749bB = C2718b.b(C2718b.k(n5), Kf.k.f4460a);
            if (interfaceC0749bB != null && (c1199f = (C1199f) Kf.j.f4458a.get(C2718b.g(interfaceC0749bB))) != null) {
                strB = c1199f.b();
            }
        }
        if (strB != null && !G.d(this.f6312n, n5)) {
            return H(m4, strB, lVar);
        }
        String strB2 = m4.getName().b();
        kotlin.jvm.internal.l.e(strB2, "name.asString()");
        return H(m4, A.a(strB2), lVar);
    }

    public final LinkedHashSet K(C1199f c1199f) {
        Collection<AbstractC3250C> collectionB = B();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<T> it = collectionB.iterator();
        while (it.hasNext()) {
            Xe.q.H(linkedHashSet, ((AbstractC3250C) it.next()).l().g(c1199f, Jf.b.e));
        }
        return linkedHashSet;
    }

    public final Set<M> L(C1199f c1199f) {
        Collection<AbstractC3250C> collectionB = B();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = collectionB.iterator();
        while (it.hasNext()) {
            Collection collectionB2 = ((AbstractC3250C) it.next()).l().b(c1199f, Jf.b.e);
            ArrayList arrayList2 = new ArrayList(Xe.m.y(collectionB2, 10));
            Iterator it2 = collectionB2.iterator();
            while (it2.hasNext()) {
                arrayList2.add((M) it2.next());
            }
            Xe.q.H(arrayList, arrayList2);
        }
        return Xe.u.w0(arrayList);
    }

    public final boolean N(T t10) {
        Iterable iterableB;
        C1199f name = t10.getName();
        kotlin.jvm.internal.l.e(name, "function.name");
        String strB = name.b();
        kotlin.jvm.internal.l.e(strB, "name.asString()");
        C1196c c1196c = A.f4389a;
        if (Cg.m.P(strB, "get", false) || Cg.m.P(strB, "is", false)) {
            C1199f c1199fY = Jg.i.y(name, "get", null, 12);
            if (c1199fY == null) {
                c1199fY = Jg.i.y(name, "is", null, 8);
            }
            iterableB = Xe.m.B(c1199fY);
        } else if (Cg.m.P(strB, "set", false)) {
            iterableB = Xe.k.F(new C1199f[]{Jg.i.y(name, "set", null, 4), Jg.i.y(name, "set", "is", 4)});
        } else {
            iterableB = (List) Kf.j.b.get(name);
            if (iterableB == null) {
                iterableB = Xe.w.f10168a;
            }
        }
        Iterable iterable = iterableB;
        if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                Set<M> setL = L((C1199f) it.next());
                if (!setL.isEmpty()) {
                    for (M m4 : setL) {
                        if (E(m4, new d(t10, this))) {
                            if (!m4.w()) {
                                String strB2 = t10.getName().b();
                                kotlin.jvm.internal.l.e(strB2, "function.name.asString()");
                                if (!Cg.m.P(strB2, "set", false)) {
                                }
                            }
                            return false;
                        }
                    }
                }
            }
        }
        ArrayList arrayList = H.f4427a;
        C1199f name2 = t10.getName();
        kotlin.jvm.internal.l.e(name2, "name");
        C1199f c1199f = (C1199f) H.f4434k.get(name2);
        if (c1199f != null) {
            LinkedHashSet linkedHashSetK = K(c1199f);
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : linkedHashSetK) {
                T t11 = (T) obj;
                kotlin.jvm.internal.l.f(t11, "<this>");
                if (G.b(t11) != null) {
                    arrayList2.add(obj);
                }
            }
            if (!arrayList2.isEmpty()) {
                InterfaceC0767u.a<? extends InterfaceC0767u> aVarP = t10.P();
                aVarP.p(c1199f);
                aVarP.r();
                aVarP.i();
                InterfaceC0767u interfaceC0767uBuild = aVarP.build();
                kotlin.jvm.internal.l.c(interfaceC0767uBuild);
                T t12 = (T) interfaceC0767uBuild;
                if (!arrayList2.isEmpty()) {
                    Iterator it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        if (G((T) it2.next(), t12)) {
                            return false;
                        }
                    }
                }
            }
        }
        int i10 = C0907h.f4455l;
        C1199f name3 = t10.getName();
        kotlin.jvm.internal.l.e(name3, "name");
        if (C0907h.b(name3)) {
            C1199f name4 = t10.getName();
            kotlin.jvm.internal.l.e(name4, "name");
            LinkedHashSet linkedHashSetK2 = K(name4);
            ArrayList arrayList3 = new ArrayList();
            Iterator it3 = linkedHashSetK2.iterator();
            while (it3.hasNext()) {
                InterfaceC0767u interfaceC0767uA = C0907h.a((T) it3.next());
                if (interfaceC0767uA != null) {
                    arrayList3.add(interfaceC0767uA);
                }
            }
            if (!arrayList3.isEmpty()) {
                Iterator it4 = arrayList3.iterator();
                while (it4.hasNext()) {
                    if (M(t10, (InterfaceC0767u) it4.next())) {
                        return false;
                    }
                }
            }
        }
        T tD = D(t10);
        if (tD != null) {
            C1199f name5 = t10.getName();
            kotlin.jvm.internal.l.e(name5, "name");
            LinkedHashSet<T> linkedHashSetK3 = K(name5);
            if (!linkedHashSetK3.isEmpty()) {
                for (T t13 : linkedHashSetK3) {
                    if (t13.isSuspend() && F(tD, t13)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public final void O(C1199f name, Jf.b location) {
        kotlin.jvm.internal.l.f(name, "name");
        kotlin.jvm.internal.l.f(location, "location");
        Nf.c cVar = this.b.f5867a;
        C0671c2.w(cVar.f5850n, location, this.f6312n, name);
    }

    @Override // Of.o, kg.j, kg.i
    public final Collection b(C1199f name, Jf.b bVar) {
        kotlin.jvm.internal.l.f(name, "name");
        O(name, bVar);
        return super.b(name, bVar);
    }

    @Override // kg.j, kg.l
    public final InterfaceC0755h e(C1199f name, Jf.b location) {
        qg.h<C1199f, InterfaceC0752e> hVar;
        InterfaceC0752e interfaceC0752eInvoke;
        kotlin.jvm.internal.l.f(name, "name");
        kotlin.jvm.internal.l.f(location, "location");
        O(name, location);
        k kVar = (k) this.f6349c;
        return (kVar == null || (hVar = kVar.f6319u) == null || (interfaceC0752eInvoke = hVar.invoke(name)) == null) ? this.f6319u.invoke(name) : interfaceC0752eInvoke;
    }

    @Override // Of.o, kg.j, kg.i
    public final Collection<T> g(C1199f name, Jf.b bVar) {
        kotlin.jvm.internal.l.f(name, "name");
        O(name, bVar);
        return super.g(name, bVar);
    }

    @Override // Of.o
    public final Set h(kg.d kindFilter, i.a.C0330a c0330a) {
        kotlin.jvm.internal.l.f(kindFilter, "kindFilter");
        return Xe.I.B(this.f6316r.invoke(), this.f6318t.invoke().keySet());
    }

    @Override // Of.o
    public final Set i(kg.d kindFilter, i.a.C0330a c0330a) {
        kotlin.jvm.internal.l.f(kindFilter, "kindFilter");
        InterfaceC0752e interfaceC0752e = this.f6312n;
        Collection<AbstractC3250C> collectionG = interfaceC0752e.i().g();
        kotlin.jvm.internal.l.e(collectionG, "ownerDescriptor.typeConstructor.supertypes");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<T> it = collectionG.iterator();
        while (it.hasNext()) {
            Xe.q.H(linkedHashSet, ((AbstractC3250C) it.next()).l().a());
        }
        qg.i<Of.b> iVar = this.e;
        linkedHashSet.addAll(iVar.invoke().b());
        linkedHashSet.addAll(iVar.invoke().c());
        linkedHashSet.addAll(h(kindFilter, c0330a));
        Nf.g gVar = this.b;
        linkedHashSet.addAll(gVar.f5867a.f5860x.a(gVar, interfaceC0752e));
        return linkedHashSet;
    }

    @Override // Of.o
    public final void j(C1199f name, ArrayList arrayList) {
        kotlin.jvm.internal.l.f(name, "name");
        boolean zR = this.f6313o.r();
        InterfaceC0752e interfaceC0752e = this.f6312n;
        Nf.g gVar = this.b;
        if (zR) {
            qg.i<Of.b> iVar = this.e;
            if (iVar.invoke().a(name) != null) {
                if (arrayList.isEmpty()) {
                    Rf.v vVarA = iVar.invoke().a(name);
                    kotlin.jvm.internal.l.c(vVarA);
                    Nf.e eVarA = C0535a3.A(gVar, vVarA);
                    C1199f name2 = vVarA.getName();
                    Nf.c cVar = gVar.f5867a;
                    Mf.e eVarQ0 = Mf.e.Q0(interfaceC0752e, eVarA, name2, cVar.f5846j.a(vVarA), true);
                    Pf.a aVarO = V.o(n0.b, false, false, null, 6);
                    AbstractC3250C abstractC3250CD = gVar.e.d(vVarA.getType(), aVarO);
                    Bf.P p10 = p();
                    Xe.w wVar = Xe.w.f10168a;
                    eVarQ0.P0(null, p10, wVar, wVar, wVar, abstractC3250CD, Bf.A.f1183c, C0764q.e, null);
                    eVarQ0.f5567c0 = 1;
                    cVar.f5843g.getClass();
                    arrayList.add(eVarQ0);
                } else {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        if (((T) it.next()).e().isEmpty()) {
                            break;
                        }
                    }
                    Rf.v vVarA2 = iVar.invoke().a(name);
                    kotlin.jvm.internal.l.c(vVarA2);
                    Nf.e eVarA2 = C0535a3.A(gVar, vVarA2);
                    C1199f name22 = vVarA2.getName();
                    Nf.c cVar2 = gVar.f5867a;
                    Mf.e eVarQ02 = Mf.e.Q0(interfaceC0752e, eVarA2, name22, cVar2.f5846j.a(vVarA2), true);
                    Pf.a aVarO2 = V.o(n0.b, false, false, null, 6);
                    AbstractC3250C abstractC3250CD2 = gVar.e.d(vVarA2.getType(), aVarO2);
                    Bf.P p102 = p();
                    Xe.w wVar2 = Xe.w.f10168a;
                    eVarQ02.P0(null, p102, wVar2, wVar2, wVar2, abstractC3250CD2, Bf.A.f1183c, C0764q.e, null);
                    eVarQ02.f5567c0 = 1;
                    cVar2.f5843g.getClass();
                    arrayList.add(eVarQ02);
                }
            }
        }
        gVar.f5867a.f5860x.g(gVar, interfaceC0752e, name, arrayList);
    }

    @Override // Of.o
    public final Of.b k() {
        return new Of.a(this.f6313o, Of.f.f6309a);
    }

    @Override // Of.o
    public final void m(LinkedHashSet linkedHashSet, C1199f name) {
        kotlin.jvm.internal.l.f(name, "name");
        LinkedHashSet linkedHashSetK = K(name);
        ArrayList arrayList = H.f4427a;
        if (!H.f4433j.contains(name)) {
            int i10 = C0907h.f4455l;
            if (!C0907h.b(name)) {
                if (!linkedHashSetK.isEmpty()) {
                    Iterator it = linkedHashSetK.iterator();
                    while (it.hasNext()) {
                        if (((InterfaceC0767u) it.next()).isSuspend()) {
                        }
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : linkedHashSetK) {
                    if (N((T) obj)) {
                        arrayList2.add(obj);
                    }
                }
                y(linkedHashSet, name, arrayList2, false);
                return;
            }
        }
        Ag.g gVar = new Ag.g();
        LinkedHashSet linkedHashSetZ = C0671c2.z(name, linkedHashSetK, Xe.w.f10168a, this.f6312n, ng.r.f26885a, this.b.f5867a.f5857u.e);
        z(name, linkedHashSet, linkedHashSetZ, linkedHashSet, new g(1, this));
        z(name, linkedHashSet, linkedHashSetZ, gVar, new h(1, this));
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : linkedHashSetK) {
            if (N((T) obj2)) {
                arrayList3.add(obj2);
            }
        }
        y(linkedHashSet, name, Xe.u.h0(arrayList3, gVar), true);
    }

    /* JADX WARN: Type inference failed for: r8v6, types: [We.f, java.lang.Object] */
    @Override // Of.o
    public final void n(C1199f name, ArrayList arrayList) {
        Set setW0;
        Rf.q qVar;
        kotlin.jvm.internal.l.f(name, "name");
        boolean zIsAnnotationType = this.f6313o.isAnnotationType();
        Nf.g gVar = this.b;
        if (zIsAnnotationType && (qVar = (Rf.q) Xe.u.k0(this.e.invoke().e(name))) != null) {
            Mf.g gVarI0 = Mf.g.I0(this.f6312n, C0535a3.A(gVar, qVar), I.a(qVar.getVisibility()), false, qVar.getName(), gVar.f5867a.f5846j.a(qVar), false);
            O oC = dg.h.c(gVarI0, h.a.f1738a);
            gVarI0.F0(oC, null, null, null);
            kotlin.jvm.internal.l.f(gVar, "<this>");
            AbstractC3250C abstractC3250CL = o.l(qVar, new Nf.g(gVar.f5867a, new Nf.i(gVar, gVarI0, qVar, 0), gVar.f5868c));
            Xe.w wVar = Xe.w.f10168a;
            gVarI0.H0(abstractC3250CL, wVar, p(), null, wVar);
            oC.f2308m = abstractC3250CL;
            arrayList.add(gVarI0);
        }
        Set<M> setL = L(name);
        if (setL.isEmpty()) {
            return;
        }
        Ag.g gVar2 = new Ag.g();
        Ag.g gVar3 = new Ag.g();
        A(setL, arrayList, gVar2, new i(this, 0));
        if (gVar2.isEmpty()) {
            setW0 = Xe.u.w0(setL);
        } else {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            for (Object obj : setL) {
                if (!gVar2.contains(obj)) {
                    linkedHashSet.add(obj);
                }
            }
            setW0 = linkedHashSet;
        }
        A(setW0, gVar3, null, new j(this, 0));
        LinkedHashSet linkedHashSetB = Xe.I.B(setL, gVar3);
        Nf.c cVar = gVar.f5867a;
        arrayList.addAll(C0671c2.z(name, linkedHashSetB, arrayList, this.f6312n, cVar.f5842f, cVar.f5857u.e));
    }

    @Override // Of.o
    public final Set o(kg.d kindFilter) {
        kotlin.jvm.internal.l.f(kindFilter, "kindFilter");
        if (this.f6313o.isAnnotationType()) {
            return a();
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(this.e.invoke().f());
        Collection<AbstractC3250C> collectionG = this.f6312n.i().g();
        kotlin.jvm.internal.l.e(collectionG, "ownerDescriptor.typeConstructor.supertypes");
        Iterator<T> it = collectionG.iterator();
        while (it.hasNext()) {
            Xe.q.H(linkedHashSet, ((AbstractC3250C) it.next()).l().c());
        }
        return linkedHashSet;
    }

    @Override // Of.o
    public final Bf.P p() {
        InterfaceC0752e interfaceC0752e = this.f6312n;
        if (interfaceC0752e != null) {
            int i10 = dg.i.f21526a;
            return interfaceC0752e.S();
        }
        dg.i.a(0);
        throw null;
    }

    @Override // Of.o
    public final InterfaceC0758k q() {
        return this.f6312n;
    }

    @Override // Of.o
    public final boolean r(Mf.e eVar) {
        if (this.f6313o.isAnnotationType()) {
            return false;
        }
        return N(eVar);
    }

    @Override // Of.o
    public final o.a s(Rf.q method, ArrayList arrayList, AbstractC3250C abstractC3250C, List list) {
        kotlin.jvm.internal.l.f(method, "method");
        this.b.f5867a.e.getClass();
        if (this.f6312n != null) {
            List listEmptyList = Collections.emptyList();
            if (listEmptyList != null) {
                return new o.a(abstractC3250C, list, arrayList, listEmptyList);
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "signatureErrors", "kotlin/reflect/jvm/internal/impl/load/java/components/SignaturePropagator$PropagatedSignature", "<init>"));
        }
        Object[] objArr = new Object[3];
        switch (1) {
            case 1:
                objArr[0] = "owner";
                break;
            case 2:
                objArr[0] = "returnType";
                break;
            case 3:
                objArr[0] = "valueParameters";
                break;
            case 4:
                objArr[0] = "typeParameters";
                break;
            case 5:
                objArr[0] = "descriptor";
                break;
            case 6:
                objArr[0] = "signatureErrors";
                break;
            default:
                objArr[0] = "method";
                break;
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/SignaturePropagator$1";
        objArr[2] = "resolvePropagatedSignature";
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    @Override // Of.o
    public final String toString() {
        return "Lazy Java member scope for " + this.f6313o.c();
    }

    public final void x(ArrayList arrayList, Mf.b bVar, int i10, Rf.q qVar, AbstractC3250C abstractC3250C, AbstractC3250C abstractC3250C2) {
        k kVar;
        q0 q0VarH;
        h.a.C0016a c0016a = h.a.f1738a;
        C1199f name = qVar.getName();
        if (abstractC3250C == null) {
            o0.a(2);
            throw null;
        }
        q0 q0VarH2 = o0.h(abstractC3250C, false);
        boolean zB = qVar.B();
        if (abstractC3250C2 != null) {
            q0VarH = o0.h(abstractC3250C2, false);
            kVar = this;
        } else {
            kVar = this;
            q0VarH = null;
        }
        arrayList.add(new Ef.Z(bVar, null, i10, c0016a, name, q0VarH2, zB, false, false, q0VarH, kVar.b.f5867a.f5846j.a(qVar)));
    }

    public final void y(LinkedHashSet linkedHashSet, C1199f c1199f, ArrayList arrayList, boolean z4) {
        Nf.c cVar = this.b.f5867a;
        LinkedHashSet<T> linkedHashSetZ = C0671c2.z(c1199f, arrayList, linkedHashSet, this.f6312n, cVar.f5842f, cVar.f5857u.e);
        if (!z4) {
            linkedHashSet.addAll(linkedHashSetZ);
            return;
        }
        ArrayList arrayListH0 = Xe.u.h0(linkedHashSet, linkedHashSetZ);
        ArrayList arrayList2 = new ArrayList(Xe.m.y(linkedHashSetZ, 10));
        for (T tC : linkedHashSetZ) {
            T t10 = (T) G.c(tC);
            if (t10 != null) {
                tC = C(tC, t10, arrayListH0);
            }
            arrayList2.add(tC);
        }
        linkedHashSet.addAll(arrayList2);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void z(C1199f c1199f, LinkedHashSet linkedHashSet, LinkedHashSet linkedHashSet2, AbstractSet abstractSet, lf.l lVar) {
        T tC;
        Object next;
        T t10;
        T tC2;
        Iterator it = linkedHashSet2.iterator();
        while (it.hasNext()) {
            T t11 = (T) it.next();
            T t12 = (T) G.b(t11);
            T t13 = null;
            if (t12 == null) {
                tC = null;
            } else {
                String strA = G.a(t12);
                kotlin.jvm.internal.l.c(strA);
                Iterator it2 = ((Collection) lVar.invoke(C1199f.f(strA))).iterator();
                while (it2.hasNext()) {
                    InterfaceC0767u.a<? extends InterfaceC0767u> aVarP = ((T) it2.next()).P();
                    aVarP.p(c1199f);
                    aVarP.r();
                    aVarP.i();
                    InterfaceC0767u interfaceC0767uBuild = aVarP.build();
                    kotlin.jvm.internal.l.c(interfaceC0767uBuild);
                    T t14 = (T) interfaceC0767uBuild;
                    if (G(t12, t14)) {
                        tC = C(t14, t12, linkedHashSet);
                        break;
                    }
                }
                tC = null;
            }
            Ag.a.e(abstractSet, tC);
            InterfaceC0767u interfaceC0767uA = C0907h.a(t11);
            if (interfaceC0767uA == null) {
                tC2 = null;
            } else {
                C1199f name = interfaceC0767uA.getName();
                kotlin.jvm.internal.l.e(name, "overridden.name");
                Iterator it3 = ((Iterable) lVar.invoke(name)).iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        next = null;
                        break;
                    } else {
                        next = it3.next();
                        if (M((T) next, interfaceC0767uA)) {
                            break;
                        }
                    }
                }
                T t15 = (T) next;
                if (t15 != null) {
                    InterfaceC0767u.a<? extends InterfaceC0767u> aVarP2 = t15.P();
                    List<d0> listE = interfaceC0767uA.e();
                    kotlin.jvm.internal.l.e(listE, "overridden.valueParameters");
                    List<d0> list = listE;
                    ArrayList arrayList = new ArrayList(Xe.m.y(list, 10));
                    Iterator<T> it4 = list.iterator();
                    while (it4.hasNext()) {
                        arrayList.add(((d0) it4.next()).getType());
                    }
                    List<d0> listE2 = t15.e();
                    kotlin.jvm.internal.l.e(listE2, "override.valueParameters");
                    aVarP2.k(Jg.i.j(arrayList, listE2, interfaceC0767uA));
                    aVarP2.r();
                    aVarP2.i();
                    aVarP2.j();
                    t10 = (T) aVarP2.build();
                } else {
                    t10 = null;
                }
                if (t10 != null) {
                    if (!N(t10)) {
                        t10 = null;
                    }
                    if (t10 != null) {
                        tC2 = C(t10, interfaceC0767uA, linkedHashSet);
                    }
                }
            }
            Ag.a.e(abstractSet, tC2);
            if (t11.isSuspend()) {
                C1199f name2 = t11.getName();
                kotlin.jvm.internal.l.e(name2, "descriptor.name");
                Iterator it5 = ((Iterable) lVar.invoke(name2)).iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        break;
                    }
                    T tD = D((T) it5.next());
                    if (tD == null || !F(tD, t11)) {
                        tD = null;
                    }
                    if (tD != null) {
                        t13 = tD;
                        break;
                    }
                }
            }
            Ag.a.e(abstractSet, t13);
        }
    }
}
