package e6;

import A.N;
import com.android.camera.jacoco.JacocoForceIgnore;

/* JADX INFO: loaded from: classes2.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f21640a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f21641c;
    public final int d;

    public q(int i10, int i11, int i12, int i13) {
        this.f21640a = i10;
        this.b = i11;
        this.f21641c = i12;
        this.d = i13;
    }

    @JacocoForceIgnore
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SlowMotionVideoConfiguration{width=");
        sb2.append(this.f21640a);
        sb2.append(", height=");
        sb2.append(this.b);
        sb2.append(", maxFps=");
        sb2.append(this.f21641c);
        sb2.append(", batchNbr=");
        return N.h(sb2, this.d, '}');
    }
}
