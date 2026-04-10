package Tf;

/* JADX INFO: loaded from: classes6.dex */
public final class z {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final z f8679k = new z(false, false, false, false, false, new z(false, false, false, false, false, null, false, null, null, false, 1023), false, null, null, false, 988);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f8680a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f8681c;
    public final boolean d;
    public final boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final z f8682f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f8683g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final z f8684h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final z f8685i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f8686j;

    public z(boolean z4, boolean z7, boolean z10, boolean z11, boolean z12, z zVar, boolean z13, z zVar2, z zVar3, boolean z14, int i10) {
        z4 = (i10 & 1) != 0 ? true : z4;
        z7 = (i10 & 2) != 0 ? true : z7;
        z10 = (i10 & 4) != 0 ? false : z10;
        z11 = (i10 & 8) != 0 ? false : z11;
        z12 = (i10 & 16) != 0 ? false : z12;
        zVar = (i10 & 32) != 0 ? null : zVar;
        z13 = (i10 & 64) != 0 ? true : z13;
        zVar2 = (i10 & 128) != 0 ? zVar : zVar2;
        zVar3 = (i10 & 256) != 0 ? zVar : zVar3;
        z14 = (i10 & 512) != 0 ? false : z14;
        this.f8680a = z4;
        this.b = z7;
        this.f8681c = z10;
        this.d = z11;
        this.e = z12;
        this.f8682f = zVar;
        this.f8683g = z13;
        this.f8684h = zVar2;
        this.f8685i = zVar3;
        this.f8686j = z14;
    }
}
