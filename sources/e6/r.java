package e6;

import A.C0542c0;
import com.android.camera.jacoco.JacocoForceIgnore;

/* JADX INFO: loaded from: classes2.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f21642a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f21643c;
    public final int d;
    public final int e;

    public r(int i10, int i11, int i12, int i13, int i14) {
        this.f21642a = i10;
        this.b = i11;
        this.f21643c = i12;
        this.d = i13;
        this.e = i14;
    }

    @JacocoForceIgnore
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SmvrV2Config{width=");
        sb2.append(this.f21642a);
        sb2.append(", height=");
        sb2.append(this.b);
        sb2.append(", minFps=");
        sb2.append(this.f21643c);
        sb2.append(", maxFps=");
        sb2.append(this.d);
        sb2.append(", batchNbr=");
        return C0542c0.k(sb2, "}", this.e);
    }
}
