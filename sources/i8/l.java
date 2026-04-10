package i8;

import f8.C2347b;

/* JADX INFO: loaded from: classes4.dex */
public final class l extends b {
    public static final byte[] b = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(C2347b.f22083k0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f22720a = null;

    @Override // i8.b
    public final byte[] b() {
        return this.f22720a;
    }

    @Override // i8.b
    public final byte[] c() {
        return b;
    }

    @Override // i8.b
    public final byte d() {
        return (byte) -31;
    }

    @Override // i8.b
    public final String e() {
        return "XmpIdentifier";
    }

    @Override // i8.b
    public final void h(byte[] bArr) {
        this.f22720a = bArr;
    }
}
