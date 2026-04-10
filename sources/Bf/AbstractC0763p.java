package Bf;

/* JADX INFO: renamed from: Bf.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC0763p extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h0 f1227a;

    public AbstractC0763p(h0 delegate) {
        kotlin.jvm.internal.l.f(delegate, "delegate");
        this.f1227a = delegate;
    }

    @Override // Bf.r
    public final h0 a() {
        return this.f1227a;
    }

    @Override // Bf.r
    public final String b() {
        return this.f1227a.b();
    }

    @Override // Bf.r
    public final r d() {
        return C0764q.g(this.f1227a.c());
    }
}
