package A3;

import S3.g;

/* JADX INFO: loaded from: classes2.dex */
public final class z2 implements V3.l1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f849a;
    public long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f850c;

    @Override // V3.l1
    public final void A1(long j10) {
        this.b = j10;
    }

    @Override // V3.l1
    public final void Ra(boolean z4) {
        this.f850c = z4;
    }

    @Override // V3.l1
    public final void T7(boolean z4) {
        this.f849a = z4;
    }

    @Override // V3.l1
    public final boolean li() {
        return this.f849a;
    }

    @Override // S3.a
    public final void registerProtocol() {
        g.a.f8386a.a(V3.l1.class, this);
    }

    @Override // S3.a
    public final void unRegisterProtocol() {
        g.a.f8386a.b(V3.l1.class, this);
    }

    @Override // V3.l1
    public final boolean w3() {
        return this.f850c;
    }

    @Override // V3.l1
    public final long z8() {
        return this.b;
    }
}
