package C6;

/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f1676a;

    @Deprecated
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1677c;
    public final boolean d;
    public final I6.a e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public byte[] f1678f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public byte[] f1679g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public char[] f1680h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public char[] f1681i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public char[] f1682j;

    public c(I6.a aVar, b bVar, boolean z4) {
        this.e = aVar;
        this.f1676a = bVar;
        this.b = bVar.f1675a;
        this.d = z4;
    }

    public static void a(Object obj) {
        if (obj != null) {
            throw new IllegalStateException("Trying to call same allocXxx() method second time");
        }
    }

    public final void b(byte[] bArr) {
        byte[] bArr2 = this.f1679g;
        if (bArr != bArr2 && bArr.length < bArr2.length) {
            throw new IllegalArgumentException("Trying to release buffer smaller than original");
        }
        this.f1679g = null;
        this.e.f3701a.set(3, bArr);
    }

    public final void c(byte[] bArr) {
        if (bArr != null) {
            byte[] bArr2 = this.f1678f;
            if (bArr != bArr2 && bArr.length < bArr2.length) {
                throw new IllegalArgumentException("Trying to release buffer smaller than original");
            }
            this.f1678f = null;
            this.e.f3701a.set(0, bArr);
        }
    }
}
