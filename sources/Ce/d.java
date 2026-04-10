package Ce;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends b {
    public final int[] e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f1721f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f1722g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f1723h;

    public d(int i10, int i11, int i12, int i13) {
        this.e = new int[]{i11};
        this.f1721f = new int[]{i10};
        this.f1722g = i12;
        this.f1723h = i13;
    }

    @Override // Ce.b
    public final int a() {
        return this.f1721f[0];
    }

    @Override // Ce.b
    public final int b() {
        return this.f1723h;
    }

    @Override // Ce.b
    public final int c() {
        return this.e[0];
    }

    @Override // Ce.b
    public final int d() {
        return this.f1722g;
    }
}
