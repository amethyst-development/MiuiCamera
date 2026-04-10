package i8;

import f8.C2347b;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final byte[] f22709c = "CLOUD_WATER\u0000\u0001\u0000".getBytes(C2347b.f22083k0);
    public byte[] b = null;

    @Override // i8.b
    public final byte[] b() {
        return this.b;
    }

    @Override // i8.b
    public final byte[] c() {
        return f22709c;
    }

    @Override // i8.b
    public final byte d() {
        return (byte) -27;
    }

    @Override // i8.b
    public final String e() {
        return "CloudWaterIdentifier";
    }

    @Override // i8.b
    public final void h(byte[] bArr) {
        this.b = bArr;
    }
}
