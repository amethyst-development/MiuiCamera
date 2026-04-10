package Af;

import A.C0535a3;
import A3.H2;
import A3.s2;
import Af.h;
import Bf.A;
import Bf.C0764q;
import Bf.EnumC0753f;
import Bf.InterfaceC0749b;
import Bf.InterfaceC0751d;
import Bf.InterfaceC0752e;
import Bf.InterfaceC0755h;
import Bf.InterfaceC0758k;
import Bf.InterfaceC0767u;
import Bf.T;
import Bf.d0;
import Ef.C0811n;
import Ef.I;
import Xe.y;
import ag.C1195b;
import ag.C1196c;
import ag.C1197d;
import ag.C1199f;
import dg.m;
import hg.C2718b;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kg.i;
import kotlin.jvm.internal.C;
import kotlin.jvm.internal.D;
import kotlin.jvm.internal.E;
import kotlin.jvm.internal.Lambda;
import pg.C3164d;
import qg.InterfaceC3195a;
import qg.c;
import rg.AbstractC3250C;
import rg.C3253F;
import rg.J;
import rg.m0;
import sf.InterfaceC3339k;
import yf.m;

/* JADX INFO: loaded from: classes6.dex */
public final class n implements Df.a, Df.c {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ InterfaceC3339k<Object>[] f953g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final I f954a;
    public final qg.i b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final J f955c;
    public final qg.i d;
    public final InterfaceC3195a<C1196c, InterfaceC0752e> e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final qg.i f956f;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f957a;
        public static final a b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f958c;
        public static final a d;
        public static final /* synthetic */ a[] e;

        static {
            a aVar = new a("HIDDEN", 0);
            f957a = aVar;
            a aVar2 = new a("VISIBLE", 1);
            b = aVar2;
            a aVar3 = new a("NOT_CONSIDERED", 2);
            f958c = aVar3;
            a aVar4 = new a("DROP", 3);
            d = aVar4;
            e = new a[]{aVar, aVar2, aVar3, aVar4};
        }

        public a() {
            throw null;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) e.clone();
        }
    }

    public static final class b extends Lambda implements lf.l<kg.i, Collection<? extends T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ C1199f f959a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C1199f c1199f) {
            super(1);
            this.f959a = c1199f;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.l
        public final Collection<? extends T> invoke(kg.i iVar) {
            kg.i it = iVar;
            kotlin.jvm.internal.l.f(it, "it");
            return it.g(this.f959a, Jf.b.f4081a);
        }
    }

    static {
        E e = D.f23411a;
        f953g = new InterfaceC3339k[]{e.f(new kotlin.jvm.internal.v(e.b(n.class), "settings", "getSettings()Lorg/jetbrains/kotlin/builtins/jvm/JvmBuiltIns$Settings;")), e.f(new kotlin.jvm.internal.v(e.b(n.class), "cloneableType", "getCloneableType()Lorg/jetbrains/kotlin/types/SimpleType;")), e.f(new kotlin.jvm.internal.v(e.b(n.class), "notConsideredDeprecation", "getNotConsideredDeprecation()Lorg/jetbrains/kotlin/descriptors/annotations/Annotations;"))};
    }

    public n(I i10, qg.c cVar, i iVar) {
        this.f954a = i10;
        this.b = cVar.e(iVar);
        C0811n c0811n = new C0811n(new p(i10, new C1196c("java.io")), C1199f.f("Serializable"), A.d, EnumC0753f.b, Bg.l.q(new C3253F(cVar, new q(this, 0))), cVar);
        c0811n.C0(i.b.b, y.f10170a, null);
        J jM = c0811n.m();
        kotlin.jvm.internal.l.e(jM, "mockSerializableClass.defaultType");
        this.f955c = jM;
        this.d = cVar.e(new o(this, cVar));
        this.e = cVar.g();
        this.f956f = cVar.e(new u(this));
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01c1 A[EDGE_INSN: B:122:0x01c1->B:61:0x01c1 BREAK  A[LOOP:3: B:74:0x01f5->B:123:?]] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x024d  */
    @Override // Df.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Collection<T> a(C1199f name, InterfaceC0752e classDescriptor) throws Throwable {
        T t10;
        List listZ;
        Object objG;
        InterfaceC0752e interfaceC0752e;
        InterfaceC0758k interfaceC0758kD;
        boolean zBooleanValue;
        boolean z4;
        int i10 = 0;
        kotlin.jvm.internal.l.f(name, "name");
        kotlin.jvm.internal.l.f(classDescriptor, "classDescriptor");
        boolean zEquals = name.equals(Af.a.e);
        List<T> list = Xe.w.f10168a;
        InterfaceC3339k<Object>[] interfaceC3339kArr = f953g;
        if (zEquals && (classDescriptor instanceof C3164d)) {
            C1199f c1199f = yf.j.e;
            if (yf.j.b(classDescriptor, m.a.f30487g) || yf.j.r(classDescriptor) != null) {
                C3164d c3164d = (C3164d) classDescriptor;
                List<Vf.h> list2 = c3164d.e.f9123q;
                kotlin.jvm.internal.l.e(list2, "classDescriptor.classProto.functionList");
                List<Vf.h> list3 = list2;
                if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                    Iterator<T> it = list3.iterator();
                    while (it.hasNext()) {
                        if (Ag.a.s(c3164d.f27499l.b, ((Vf.h) it.next()).f9207f).equals(Af.a.e)) {
                            return list;
                        }
                    }
                }
                InterfaceC0767u.a<? extends InterfaceC0767u> aVarP = ((T) Xe.u.i0(((J) s2.k(this.d, interfaceC3339kArr[1])).l().g(name, Jf.b.f4081a))).P();
                aVarP.h(c3164d);
                aVarP.a(C0764q.e);
                aVarP.g(c3164d.m());
                aVarP.l(c3164d.S());
                InterfaceC0767u interfaceC0767uBuild = aVarP.build();
                kotlin.jvm.internal.l.c(interfaceC0767uBuild);
                return Bg.l.q((T) interfaceC0767uBuild);
            }
        }
        g().getClass();
        b bVar = new b(name);
        Of.e eVarF = f(classDescriptor);
        if (eVarF != null) {
            C1196c c1196cG = C2718b.g(eVarF);
            Af.b builtIns = Af.b.f922f;
            kotlin.jvm.internal.l.f(builtIns, "builtIns");
            InterfaceC0752e interfaceC0752eB = d.b(c1196cG, builtIns);
            if (interfaceC0752eB == null) {
                listZ = y.f10170a;
            } else {
                String str = c.f923a;
                C1196c c1196c = c.f930k.get(C2718b.h(interfaceC0752eB));
                listZ = c1196c == null ? Jg.i.z(interfaceC0752eB) : Xe.m.A(interfaceC0752eB, builtIns.i(c1196c));
            }
            Iterable iterable = listZ;
            if (iterable instanceof List) {
                List list4 = (List) iterable;
                objG = list4.isEmpty() ? null : H2.g(1, list4);
                interfaceC0752e = (InterfaceC0752e) objG;
                if (interfaceC0752e != null) {
                    int i11 = Ag.g.f985c;
                    ArrayList arrayList = new ArrayList(Xe.m.y(iterable, 10));
                    Iterator it2 = iterable.iterator();
                    while (it2.hasNext()) {
                        arrayList.add(C2718b.g((InterfaceC0752e) it2.next()));
                    }
                    Ag.g gVar = new Ag.g();
                    gVar.addAll(arrayList);
                    String str2 = c.f923a;
                    boolean zContainsKey = c.f929j.containsKey(dg.i.g(classDescriptor));
                    C1196c c1196cG2 = C2718b.g(eVarF);
                    r rVar = new r(eVarF, interfaceC0752e);
                    c.b bVar2 = (c.b) this.e;
                    bVar2.getClass();
                    V vInvoke = bVar2.invoke(new c.e(c1196cG2, rVar));
                    if (vInvoke == 0) {
                        c.b.a(3);
                        throw null;
                    }
                    kg.i iVarC = ((InterfaceC0752e) vInvoke).C();
                    kotlin.jvm.internal.l.e(iVarC, "fakeJavaClassDescriptor.unsubstitutedMemberScope");
                    Collection<? extends T> collectionInvoke = bVar.invoke(iVarC);
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : collectionInvoke) {
                        T t11 = (T) obj;
                        if (t11.getKind() == InterfaceC0749b.a.f1208a && t11.getVisibility().a().b && !yf.j.C(t11)) {
                            Collection<? extends InterfaceC0749b> collectionK = t11.k();
                            kotlin.jvm.internal.l.e(collectionK, "analogueMember.overriddenDescriptors");
                            Collection<? extends InterfaceC0749b> collection = collectionK;
                            if ((collection instanceof Collection) && collection.isEmpty()) {
                                interfaceC0758kD = t11.d();
                                kotlin.jvm.internal.l.d(interfaceC0758kD, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                                if (w.d.contains(C0535a3.D((InterfaceC0752e) interfaceC0758kD, Tf.u.a(t11, 3))) ^ zContainsKey) {
                                }
                                if (zBooleanValue) {
                                }
                            } else {
                                Iterator<T> it3 = collection.iterator();
                                while (it3.hasNext()) {
                                    InterfaceC0758k interfaceC0758kD2 = ((InterfaceC0767u) it3.next()).d();
                                    kotlin.jvm.internal.l.e(interfaceC0758kD2, "it.containingDeclaration");
                                    if (gVar.contains(C2718b.g(interfaceC0758kD2))) {
                                        break;
                                    }
                                }
                                interfaceC0758kD = t11.d();
                                kotlin.jvm.internal.l.d(interfaceC0758kD, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                                if (w.d.contains(C0535a3.D((InterfaceC0752e) interfaceC0758kD, Tf.u.a(t11, 3))) ^ zContainsKey) {
                                    Boolean boolD = Ag.b.d(Bg.l.q(t11), l.f951a, new t(this));
                                    kotlin.jvm.internal.l.e(boolD, "private fun SimpleFuncti…scriptor)\n        }\n    }");
                                    zBooleanValue = boolD.booleanValue();
                                } else {
                                    zBooleanValue = true;
                                }
                                z4 = zBooleanValue;
                            }
                        }
                        if (z4) {
                            arrayList2.add(obj);
                        }
                    }
                    list = arrayList2;
                }
            } else {
                Iterator it4 = iterable.iterator();
                if (it4.hasNext()) {
                    Object next = it4.next();
                    while (it4.hasNext()) {
                        next = it4.next();
                    }
                    objG = next;
                }
                interfaceC0752e = (InterfaceC0752e) objG;
                if (interfaceC0752e != null) {
                }
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (T t12 : list) {
            InterfaceC0758k interfaceC0758kD3 = t12.d();
            kotlin.jvm.internal.l.d(interfaceC0758kD3, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            InterfaceC0767u interfaceC0767uB = t12.b(m0.e(x.a((InterfaceC0752e) interfaceC0758kD3, classDescriptor)));
            kotlin.jvm.internal.l.d(interfaceC0767uB, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.SimpleFunctionDescriptor");
            InterfaceC0767u.a<? extends InterfaceC0767u> aVarP2 = ((T) interfaceC0767uB).P();
            aVarP2.h(classDescriptor);
            aVarP2.l(classDescriptor.S());
            aVarP2.i();
            InterfaceC0758k interfaceC0758kD4 = t12.d();
            kotlin.jvm.internal.l.d(interfaceC0758kD4, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            Object objB = Ag.b.b(Bg.l.q((InterfaceC0752e) interfaceC0758kD4), new m(this, i10), new s(Tf.u.a(t12, 3), new C()));
            kotlin.jvm.internal.l.e(objB, "jvmDescriptor = computeJ…CONSIDERED\n            })");
            int iOrdinal = ((a) objB).ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal == 2) {
                    aVarP2.f((Cf.h) s2.k(this.f956f, interfaceC3339kArr[2]));
                } else if (iOrdinal == 3) {
                    t10 = null;
                }
                InterfaceC0767u interfaceC0767uBuild2 = aVarP2.build();
                kotlin.jvm.internal.l.c(interfaceC0767uBuild2);
                t10 = (T) interfaceC0767uBuild2;
            } else {
                if (!(classDescriptor.f() == A.f1182a && classDescriptor.getKind() != EnumC0753f.f1213c)) {
                    aVarP2.m();
                    InterfaceC0767u interfaceC0767uBuild22 = aVarP2.build();
                    kotlin.jvm.internal.l.c(interfaceC0767uBuild22);
                    t10 = (T) interfaceC0767uBuild22;
                }
                t10 = null;
            }
            if (t10 != null) {
                arrayList3.add(t10);
            }
        }
        return arrayList3;
    }

    @Override // Df.a
    public final Collection<AbstractC3250C> b(InterfaceC0752e classDescriptor) {
        boolean zIsAssignableFrom = true;
        kotlin.jvm.internal.l.f(classDescriptor, "classDescriptor");
        C1197d c1197dH = C2718b.h(classDescriptor);
        LinkedHashSet linkedHashSet = w.f966a;
        C1197d c1197d = m.a.f30487g;
        boolean z4 = c1197dH.equals(c1197d) || m.a.f30485c0.get(c1197dH) != null;
        J j10 = this.f955c;
        if (z4) {
            J cloneableType = (J) s2.k(this.d, f953g[1]);
            kotlin.jvm.internal.l.e(cloneableType, "cloneableType");
            return Xe.m.A(cloneableType, j10);
        }
        if (!c1197dH.equals(c1197d) && m.a.f30485c0.get(c1197dH) == null) {
            String str = c.f923a;
            C1195b c1195bF = c.f(c1197dH);
            if (c1195bF == null) {
                zIsAssignableFrom = false;
            } else {
                try {
                    zIsAssignableFrom = Serializable.class.isAssignableFrom(Class.forName(c1195bF.b().b()));
                } catch (ClassNotFoundException unused) {
                    zIsAssignableFrom = false;
                }
            }
        }
        return zIsAssignableFrom ? Bg.l.q(j10) : Xe.w.f10168a;
    }

    @Override // Df.a
    public final Collection<InterfaceC0751d> c(InterfaceC0752e classDescriptor) {
        InterfaceC0752e interfaceC0752eB;
        kotlin.jvm.internal.l.f(classDescriptor, "classDescriptor");
        EnumC0753f kind = classDescriptor.getKind();
        EnumC0753f enumC0753f = EnumC0753f.f1212a;
        Xe.w wVar = Xe.w.f10168a;
        if (kind != enumC0753f) {
            return wVar;
        }
        g().getClass();
        Of.e eVarF = f(classDescriptor);
        if (eVarF == null || (interfaceC0752eB = d.b(C2718b.g(eVarF), Af.b.f922f)) == null) {
            return wVar;
        }
        m0 m0VarE = m0.e(x.a(interfaceC0752eB, eVarF));
        List<InterfaceC0751d> listInvoke = eVarF.f6298q.f6315q.invoke();
        ArrayList<InterfaceC0751d> arrayList = new ArrayList();
        for (Object obj : listInvoke) {
            InterfaceC0751d interfaceC0751d = (InterfaceC0751d) obj;
            if (interfaceC0751d.getVisibility().a().b) {
                Collection<InterfaceC0751d> constructors = interfaceC0752eB.getConstructors();
                kotlin.jvm.internal.l.e(constructors, "defaultKotlinVersion.constructors");
                Collection<InterfaceC0751d> collection = constructors;
                if (!(collection instanceof Collection) || !collection.isEmpty()) {
                    for (InterfaceC0751d it : collection) {
                        kotlin.jvm.internal.l.e(it, "it");
                        if (dg.m.j(it, interfaceC0751d.b(m0VarE)) == m.b.a.f21536a) {
                            break;
                        }
                    }
                }
                if (interfaceC0751d.e().size() == 1) {
                    List<d0> valueParameters = interfaceC0751d.e();
                    kotlin.jvm.internal.l.e(valueParameters, "valueParameters");
                    InterfaceC0755h interfaceC0755hC = ((d0) Xe.u.j0(valueParameters)).getType().D0().c();
                    if (kotlin.jvm.internal.l.a(interfaceC0755hC != null ? C2718b.h(interfaceC0755hC) : null, C2718b.h(classDescriptor))) {
                    }
                }
                if (!yf.j.C(interfaceC0751d) && !w.e.contains(C0535a3.D(eVarF, Tf.u.a(interfaceC0751d, 3)))) {
                    arrayList.add(obj);
                }
            }
        }
        ArrayList arrayList2 = new ArrayList(Xe.m.y(arrayList, 10));
        for (InterfaceC0751d interfaceC0751d2 : arrayList) {
            InterfaceC0767u.a<? extends InterfaceC0767u> aVarP = interfaceC0751d2.P();
            aVarP.h(classDescriptor);
            aVarP.g(classDescriptor.m());
            aVarP.i();
            aVarP.c(m0VarE.g());
            if (!w.f968f.contains(C0535a3.D(eVarF, Tf.u.a(interfaceC0751d2, 3)))) {
                aVarP.f((Cf.h) s2.k(this.f956f, f953g[2]));
            }
            InterfaceC0767u interfaceC0767uBuild = aVarP.build();
            kotlin.jvm.internal.l.d(interfaceC0767uBuild, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassConstructorDescriptor");
            arrayList2.add((InterfaceC0751d) interfaceC0767uBuild);
        }
        return arrayList2;
    }

    @Override // Df.c
    public final boolean d(InterfaceC0752e classDescriptor, pg.o oVar) {
        kotlin.jvm.internal.l.f(classDescriptor, "classDescriptor");
        Of.e eVarF = f(classDescriptor);
        if (eVarF == null || !oVar.getAnnotations().e(Df.d.f1982a)) {
            return true;
        }
        g().getClass();
        String strA = Tf.u.a(oVar, 3);
        Of.k kVarC0 = eVarF.C0();
        C1199f name = oVar.getName();
        kotlin.jvm.internal.l.e(name, "functionDescriptor.name");
        Collection<T> collectionG = kVarC0.g(name, Jf.b.f4081a);
        if (!(collectionG instanceof Collection) || !collectionG.isEmpty()) {
            Iterator<T> it = collectionG.iterator();
            while (it.hasNext()) {
                if (Tf.u.a((T) it.next(), 3).equals(strA)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // Df.a
    public final Collection e(InterfaceC0752e classDescriptor) {
        Set<C1199f> setA;
        kotlin.jvm.internal.l.f(classDescriptor, "classDescriptor");
        g().getClass();
        y yVar = y.f10170a;
        Of.e eVarF = f(classDescriptor);
        return (eVarF == null || (setA = eVarF.C0().a()) == null) ? yVar : setA;
    }

    public final Of.e f(InterfaceC0752e interfaceC0752e) {
        if (interfaceC0752e == null) {
            yf.j.a(108);
            throw null;
        }
        C1199f c1199f = yf.j.e;
        if (yf.j.b(interfaceC0752e, m.a.f30481a) || !yf.j.I(interfaceC0752e)) {
            return null;
        }
        C1197d c1197dH = C2718b.h(interfaceC0752e);
        if (!c1197dH.d()) {
            return null;
        }
        String str = c.f923a;
        C1195b c1195bF = c.f(c1197dH);
        if (c1195bF == null) {
            return null;
        }
        InterfaceC0752e interfaceC0752eG = Eg.J.g(g().f947a, c1195bF.b());
        if (interfaceC0752eG instanceof Of.e) {
            return (Of.e) interfaceC0752eG;
        }
        return null;
    }

    public final h.a g() {
        return (h.a) s2.k(this.b, f953g[0]);
    }
}
