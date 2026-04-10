package P5;

/* JADX INFO: loaded from: classes2.dex */
public final class H0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6774a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f6775c;

    public H0(int i10, int i11, int i12) {
        this.f6775c = i12;
        if (i10 <= 0) {
            throw new IllegalArgumentException("width must be positive");
        }
        this.f6774a = i10;
        if (i11 <= 0) {
            throw new IllegalArgumentException("height must be positive");
        }
        this.b = i11;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("MiCustomFpsRange{mWidth=");
        sb2.append(this.f6774a);
        sb2.append(", mHeight=");
        sb2.append(this.b);
        sb2.append(", mFpsMax=");
        return A.N.h(sb2, this.f6775c, '}');
    }
}
