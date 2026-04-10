package i8;

import f8.C2347b;

/* JADX INFO: renamed from: i8.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C2762a extends b {
    public static final byte[] b = "ALGO_COMMON\u0000\u0001\u0001".getBytes(C2347b.f22083k0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f22707a = null;

    @Override // i8.b
    public final byte[] b() {
        return this.f22707a;
    }

    @Override // i8.b
    public final byte[] c() {
        return b;
    }

    @Override // i8.b
    public final byte d() {
        return (byte) -29;
    }

    @Override // i8.b
    public final String e() {
        return "AlgoCommonIdentifier";
    }

    @Override // i8.b
    public final void h(byte[] bArr) {
        this.f22707a = bArr;
    }
}
