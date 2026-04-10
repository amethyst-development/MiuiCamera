package Af;

import A.C0644w3;
import A.M;
import A3.C0671c2;
import ag.C1195b;
import ag.C1196c;
import ag.C1197d;
import ag.C1198e;
import ag.C1199f;
import ag.C1201h;
import ig.EnumC2777c;
import java.lang.annotation.Annotation;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import org.apache.xmlbeans.impl.common.NameUtil;
import yf.m;
import zf.EnumC3790c;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f923a;
    public static final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f924c;
    public static final String d;
    public static final C1195b e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C1196c f925f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C1195b f926g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final HashMap<C1197d, C1195b> f927h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final HashMap<C1197d, C1195b> f928i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final HashMap<C1197d, C1196c> f929j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final HashMap<C1197d, C1196c> f930k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final HashMap<C1195b, C1195b> f931l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final HashMap<C1195b, C1195b> f932m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final List<a> f933n;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C1195b f934a;
        public final C1195b b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final C1195b f935c;

        public a(C1195b c1195b, C1195b c1195b2, C1195b c1195b3) {
            this.f934a = c1195b;
            this.b = c1195b2;
            this.f935c = c1195b3;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return kotlin.jvm.internal.l.a(this.f934a, aVar.f934a) && kotlin.jvm.internal.l.a(this.b, aVar.b) && kotlin.jvm.internal.l.a(this.f935c, aVar.f935c);
        }

        public final int hashCode() {
            return this.f935c.hashCode() + ((this.b.hashCode() + (this.f934a.hashCode() * 31)) * 31);
        }

        public final String toString() {
            return "PlatformMutabilityMapping(javaClass=" + this.f934a + ", kotlinReadOnly=" + this.b + ", kotlinMutable=" + this.f935c + ')';
        }
    }

    static {
        StringBuilder sb2 = new StringBuilder();
        EnumC3790c enumC3790c = EnumC3790c.d;
        sb2.append(enumC3790c.f30803a.f10864a.toString());
        sb2.append(NameUtil.PERIOD);
        sb2.append(enumC3790c.b);
        f923a = sb2.toString();
        StringBuilder sb3 = new StringBuilder();
        EnumC3790c enumC3790c2 = EnumC3790c.f30800f;
        sb3.append(enumC3790c2.f30803a.f10864a.toString());
        sb3.append(NameUtil.PERIOD);
        sb3.append(enumC3790c2.b);
        b = sb3.toString();
        StringBuilder sb4 = new StringBuilder();
        EnumC3790c enumC3790c3 = EnumC3790c.e;
        sb4.append(enumC3790c3.f30803a.f10864a.toString());
        sb4.append(NameUtil.PERIOD);
        sb4.append(enumC3790c3.b);
        f924c = sb4.toString();
        StringBuilder sb5 = new StringBuilder();
        EnumC3790c enumC3790c4 = EnumC3790c.f30801g;
        sb5.append(enumC3790c4.f30803a.f10864a.toString());
        sb5.append(NameUtil.PERIOD);
        sb5.append(enumC3790c4.b);
        d = sb5.toString();
        C1195b c1195bJ = C1195b.j(new C1196c("kotlin.jvm.functions.FunctionN"));
        e = c1195bJ;
        f925f = c1195bJ.b();
        f926g = ag.i.f10885n;
        d(Class.class);
        f927h = new HashMap<>();
        f928i = new HashMap<>();
        f929j = new HashMap<>();
        f930k = new HashMap<>();
        f931l = new HashMap<>();
        f932m = new HashMap<>();
        C1195b c1195bJ2 = C1195b.j(m.a.f30456A);
        C1196c c1196c = m.a.f30464I;
        C1196c c1196cG = c1195bJ2.g();
        C1196c c1196cG2 = c1195bJ2.g();
        kotlin.jvm.internal.l.e(c1196cG2, "kotlinReadOnly.packageFqName");
        C1196c c1196cA = C1198e.a(c1196c, c1196cG2);
        a aVar = new a(d(Iterable.class), c1195bJ2, new C1195b(c1196cG, c1196cA, false));
        C1195b c1195bJ3 = C1195b.j(m.a.f30506z);
        C1196c c1196c2 = m.a.f30463H;
        C1196c c1196cG3 = c1195bJ3.g();
        C1196c c1196cG4 = c1195bJ3.g();
        kotlin.jvm.internal.l.e(c1196cG4, "kotlinReadOnly.packageFqName");
        a aVar2 = new a(d(Iterator.class), c1195bJ3, new C1195b(c1196cG3, C1198e.a(c1196c2, c1196cG4), false));
        C1195b c1195bJ4 = C1195b.j(m.a.f30457B);
        C1196c c1196c3 = m.a.f30465J;
        C1196c c1196cG5 = c1195bJ4.g();
        C1196c c1196cG6 = c1195bJ4.g();
        kotlin.jvm.internal.l.e(c1196cG6, "kotlinReadOnly.packageFqName");
        a aVar3 = new a(d(Collection.class), c1195bJ4, new C1195b(c1196cG5, C1198e.a(c1196c3, c1196cG6), false));
        C1195b c1195bJ5 = C1195b.j(m.a.f30458C);
        C1196c c1196c4 = m.a.f30466K;
        C1196c c1196cG7 = c1195bJ5.g();
        C1196c c1196cG8 = c1195bJ5.g();
        kotlin.jvm.internal.l.e(c1196cG8, "kotlinReadOnly.packageFqName");
        a aVar4 = new a(d(List.class), c1195bJ5, new C1195b(c1196cG7, C1198e.a(c1196c4, c1196cG8), false));
        C1195b c1195bJ6 = C1195b.j(m.a.f30460E);
        C1196c c1196c5 = m.a.f30467M;
        C1196c c1196cG9 = c1195bJ6.g();
        C1196c c1196cG10 = c1195bJ6.g();
        kotlin.jvm.internal.l.e(c1196cG10, "kotlinReadOnly.packageFqName");
        a aVar5 = new a(d(Set.class), c1195bJ6, new C1195b(c1196cG9, C1198e.a(c1196c5, c1196cG10), false));
        C1195b c1195bJ7 = C1195b.j(m.a.f30459D);
        C1196c c1196c6 = m.a.L;
        C1196c c1196cG11 = c1195bJ7.g();
        C1196c c1196cG12 = c1195bJ7.g();
        kotlin.jvm.internal.l.e(c1196cG12, "kotlinReadOnly.packageFqName");
        a aVar6 = new a(d(ListIterator.class), c1195bJ7, new C1195b(c1196cG11, C1198e.a(c1196c6, c1196cG12), false));
        C1196c c1196c7 = m.a.f30461F;
        C1195b c1195bJ8 = C1195b.j(c1196c7);
        C1196c c1196c8 = m.a.f30468N;
        C1196c c1196cG13 = c1195bJ8.g();
        C1196c c1196cG14 = c1195bJ8.g();
        kotlin.jvm.internal.l.e(c1196cG14, "kotlinReadOnly.packageFqName");
        a aVar7 = new a(d(Map.class), c1195bJ8, new C1195b(c1196cG13, C1198e.a(c1196c8, c1196cG14), false));
        C1195b c1195bD = C1195b.j(c1196c7).d(m.a.f30462G.f());
        C1196c c1196c9 = m.a.f30469O;
        C1196c c1196cG15 = c1195bD.g();
        C1196c c1196cG16 = c1195bD.g();
        kotlin.jvm.internal.l.e(c1196cG16, "kotlinReadOnly.packageFqName");
        List<a> listA = Xe.m.A(aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7, new a(d(Map.Entry.class), c1195bD, new C1195b(c1196cG15, C1198e.a(c1196c9, c1196cG16), false)));
        f933n = listA;
        c(Object.class, m.a.f30481a);
        c(String.class, m.a.f30486f);
        c(CharSequence.class, m.a.e);
        a(d(Throwable.class), C1195b.j(m.a.f30491k));
        c(Cloneable.class, m.a.f30484c);
        c(Number.class, m.a.f30489i);
        a(d(Comparable.class), C1195b.j(m.a.f30492l));
        c(Enum.class, m.a.f30490j);
        a(d(Annotation.class), C1195b.j(m.a.f30499s));
        for (a aVar8 : listA) {
            C1195b c1195b = aVar8.f934a;
            C1195b c1195b2 = aVar8.b;
            a(c1195b, c1195b2);
            C1195b c1195b3 = aVar8.f935c;
            b(c1195b3.b(), c1195b);
            f931l.put(c1195b3, c1195b2);
            f932m.put(c1195b2, c1195b3);
            C1196c c1196cB = c1195b2.b();
            C1196c c1196cB2 = c1195b3.b();
            C1197d c1197dI = c1195b3.b().i();
            kotlin.jvm.internal.l.e(c1197dI, "mutableClassId.asSingleFqName().toUnsafe()");
            f929j.put(c1197dI, c1196cB);
            C1197d c1197dI2 = c1196cB.i();
            kotlin.jvm.internal.l.e(c1197dI2, "readOnlyFqName.toUnsafe()");
            f930k.put(c1197dI2, c1196cB2);
        }
        for (EnumC2777c enumC2777c : EnumC2777c.values()) {
            C1195b c1195bJ9 = C1195b.j(enumC2777c.f());
            yf.k kVarE = enumC2777c.e();
            kotlin.jvm.internal.l.e(kVarE, "jvmType.primitiveType");
            a(c1195bJ9, C1195b.j(yf.m.f30450k.c(kVarE.f30437a)));
        }
        for (C1195b c1195b4 : yf.c.f30420a) {
            a(C1195b.j(new C1196c("kotlin.jvm.internal." + c1195b4.i().b() + "CompanionObject")), c1195b4.d(C1201h.b));
        }
        for (int i10 = 0; i10 < 23; i10++) {
            a(C1195b.j(new C1196c(C0644w3.i("kotlin.jvm.functions.Function", i10))), new C1195b(yf.m.f30450k, C1199f.f("Function" + i10)));
            b(new C1196c(M.g(new StringBuilder(), b, i10)), f926g);
        }
        for (int i11 = 0; i11 < 22; i11++) {
            EnumC3790c enumC3790c5 = EnumC3790c.f30801g;
            b(new C1196c((enumC3790c5.f30803a.f10864a.toString() + NameUtil.PERIOD + enumC3790c5.b) + i11), f926g);
        }
        C1196c c1196cG17 = m.a.b.g();
        kotlin.jvm.internal.l.e(c1196cG17, "nothing.toSafe()");
        b(c1196cG17, d(Void.class));
    }

    public static void a(C1195b c1195b, C1195b c1195b2) {
        C1197d c1197dI = c1195b.b().i();
        kotlin.jvm.internal.l.e(c1197dI, "javaClassId.asSingleFqName().toUnsafe()");
        f927h.put(c1197dI, c1195b2);
        b(c1195b2.b(), c1195b);
    }

    public static void b(C1196c c1196c, C1195b c1195b) {
        C1197d c1197dI = c1196c.i();
        kotlin.jvm.internal.l.e(c1197dI, "kotlinFqNameUnsafe.toUnsafe()");
        f928i.put(c1197dI, c1195b);
    }

    public static void c(Class cls, C1197d c1197d) {
        C1196c c1196cG = c1197d.g();
        kotlin.jvm.internal.l.e(c1196cG, "kotlinFqName.toSafe()");
        a(d(cls), C1195b.j(c1196cG));
    }

    public static C1195b d(Class cls) {
        if (!cls.isPrimitive()) {
            cls.isArray();
        }
        Class<?> declaringClass = cls.getDeclaringClass();
        return declaringClass == null ? C1195b.j(new C1196c(cls.getCanonicalName())) : d(declaringClass).d(C1199f.f(cls.getSimpleName()));
    }

    public static boolean e(C1197d c1197d, String str) {
        Integer numE;
        String str2 = c1197d.f10867a;
        if (str2 == null) {
            C1197d.a(4);
            throw null;
        }
        String strJ0 = Cg.p.j0(str2, str, "");
        if (strJ0.length() <= 0) {
            return false;
        }
        boolean z4 = false;
        if (strJ0.length() > 0 && C0671c2.h(strJ0.charAt(0), '0', false)) {
            z4 = true;
        }
        return (z4 || (numE = Cg.l.E(strJ0)) == null || numE.intValue() < 23) ? false : true;
    }

    public static C1195b f(C1197d c1197d) {
        boolean zE = e(c1197d, f923a);
        C1195b c1195b = e;
        if (zE || e(c1197d, f924c)) {
            return c1195b;
        }
        boolean zE2 = e(c1197d, b);
        C1195b c1195b2 = f926g;
        return (zE2 || e(c1197d, d)) ? c1195b2 : f928i.get(c1197d);
    }
}
