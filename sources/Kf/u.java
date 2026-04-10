package Kf;

import ag.C1196c;

/* JADX INFO: loaded from: classes6.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1196c f4470a;
    public static final C1196c[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final E f4471c;
    public static final v d;

    static {
        C1196c c1196c = new C1196c("org.jspecify.nullness");
        C1196c c1196c2 = new C1196c("org.jspecify.annotations");
        f4470a = c1196c2;
        C1196c c1196c3 = new C1196c("io.reactivex.rxjava3.annotations");
        C1196c c1196c4 = new C1196c("org.checkerframework.checker.nullness.compatqual");
        String strB = c1196c3.b();
        b = new C1196c[]{new C1196c(strB.concat(".Nullable")), new C1196c(strB.concat(".NonNull"))};
        C1196c c1196c5 = new C1196c("org.jetbrains.annotations");
        v vVar = v.d;
        We.j jVar = new We.j(c1196c5, vVar);
        We.j jVar2 = new We.j(new C1196c("androidx.annotation"), vVar);
        We.j jVar3 = new We.j(new C1196c("android.support.annotation"), vVar);
        We.j jVar4 = new We.j(new C1196c("android.annotation"), vVar);
        We.j jVar5 = new We.j(new C1196c("com.android.annotations"), vVar);
        We.j jVar6 = new We.j(new C1196c("org.eclipse.jdt.annotation"), vVar);
        We.j jVar7 = new We.j(new C1196c("org.checkerframework.checker.nullness.qual"), vVar);
        We.j jVar8 = new We.j(c1196c4, vVar);
        We.j jVar9 = new We.j(new C1196c("javax.annotation"), vVar);
        We.j jVar10 = new We.j(new C1196c("edu.umd.cs.findbugs.annotations"), vVar);
        We.j jVar11 = new We.j(new C1196c("io.reactivex.annotations"), vVar);
        C1196c c1196c6 = new C1196c("androidx.annotation.RecentlyNullable");
        F f10 = F.WARN;
        We.j jVar12 = new We.j(c1196c6, new v(f10, 4));
        We.j jVar13 = new We.j(new C1196c("androidx.annotation.RecentlyNonNull"), new v(f10, 4));
        We.j jVar14 = new We.j(new C1196c("lombok"), vVar);
        We.e eVar = new We.e(1, 9, 0);
        F f11 = F.STRICT;
        f4471c = new E(Xe.G.L(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, new We.j(c1196c, new v(f10, eVar, f11)), new We.j(c1196c2, new v(f10, new We.e(1, 9, 0), f11)), new We.j(c1196c3, new v(f10, new We.e(1, 8, 0), f11))));
        d = new v(f10, 4);
    }
}
