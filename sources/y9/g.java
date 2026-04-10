package y9;

/* JADX INFO: loaded from: classes4.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f30326a;
    public byte b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte f30327c = 1;
    public boolean d = false;

    public final byte[] a() {
        if (this.f30326a == null) {
            this.f30326a = new byte[7];
        }
        byte[] bArr = this.f30326a;
        bArr[0] = 2;
        bArr[1] = 1;
        bArr[2] = this.b;
        bArr[3] = this.f30327c;
        bArr[4] = 1;
        bArr[5] = 1;
        bArr[6] = this.d;
        return bArr;
    }

    public final void b(int i10, int i11) {
        byte b = 3;
        this.b = i10 == 5 ? (byte) 0 : i10 == 8 ? (byte) 2 : (i10 == 3001 || i10 == 13) ? (byte) 3 : (byte) 1;
        if (i11 == 24) {
            b = 0;
        } else if (i11 == 60) {
            b = 2;
        } else if (i11 != 120) {
            b = 1;
        }
        this.f30327c = b;
    }
}
