package w6;

import A.M;

/* JADX INFO: renamed from: w6.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3588c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C3588c f29841c = a(40.0d, 7.0d);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f29842a;
    public final double b;

    public C3588c(double d, double d10) {
        this.b = d;
        this.f29842a = d10;
    }

    public static C3588c a(double d, double d10) {
        return new C3588c(d == 0.0d ? 0.0d : M.b(d, 30.0d, 3.62d, 194.0d), d10 != 0.0d ? M.b(d10, 8.0d, 3.0d, 25.0d) : 0.0d);
    }
}
