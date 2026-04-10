package i8;

import f8.C2347b;

/* JADX INFO: loaded from: classes4.dex */
public final class e extends b {
    public static final byte[] b = "ICC_PROFILE\u0000\u0001\u0001".getBytes(C2347b.f22083k0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f22710a = null;

    @Override // i8.b
    public final byte[] b() {
        return this.f22710a;
    }

    @Override // i8.b
    public final byte[] c() {
        return b;
    }

    @Override // i8.b
    public final byte d() {
        return (byte) -30;
    }

    @Override // i8.b
    public final String e() {
        return "IccProfileIdentifier";
    }

    @Override // i8.b
    public final void h(byte[] bArr) {
        this.f22710a = bArr;
    }
}
