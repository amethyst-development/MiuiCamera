package pf;

import java.io.Serializable;

/* JADX INFO: renamed from: pf.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3160d extends AbstractC3159c implements Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f27483c;
    public int d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f27484f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f27485g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f27486h;

    @Override // pf.AbstractC3159c
    public final int a(int i10) {
        return (b() >>> (32 - i10)) & ((-i10) >> 31);
    }

    @Override // pf.AbstractC3159c
    public final int b() {
        int i10 = this.f27483c;
        int i11 = i10 ^ (i10 >>> 2);
        this.f27483c = this.d;
        this.d = this.e;
        this.e = this.f27484f;
        int i12 = this.f27485g;
        this.f27484f = i12;
        int i13 = ((i11 ^ (i11 << 1)) ^ i12) ^ (i12 << 4);
        this.f27485g = i13;
        int i14 = this.f27486h + 362437;
        this.f27486h = i14;
        return i13 + i14;
    }
}
