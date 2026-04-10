package Md;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5254a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f5255c;
    public final int d;
    public final float e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public a(String str, int i10, int i11, int i12) {
        this.e = 1.0f;
        this.f5254a = str;
        this.b = i10;
        this.f5255c = i11;
        this.d = i12;
    }

    public final Object clone() throws CloneNotSupportedException {
        return new a(this.f5254a, this.b, this.f5255c, this.d, this.e);
    }

    public a(String str, int i10, int i11, int i12, float f10) {
        this.f5254a = str;
        this.b = i10;
        this.f5255c = i11;
        this.d = i12;
        this.e = f10;
    }
}
