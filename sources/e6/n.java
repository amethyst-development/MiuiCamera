package e6;

import A.C0594m2;
import com.xiaomi.onetrack.util.ab;

/* JADX INFO: loaded from: classes2.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f21632a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float[] f21633c;
    public final float[] d;
    public final long e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f21634f;

    public n(int i10, float f10, float[] fArr, float[] fArr2, long j10, float f11) {
        this.f21632a = i10;
        this.b = f10;
        this.f21633c = fArr;
        this.d = fArr2;
        this.e = j10;
        this.f21634f = f11;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SFE(fn: ");
        sb2.append(this.f21632a);
        sb2.append("\r\nsbr: ");
        sb2.append(this.b);
        sb2.append("\r\nscale1: [");
        float[] fArr = this.f21633c;
        sb2.append(fArr[0]);
        sb2.append(ab.b);
        sb2.append(fArr[1]);
        sb2.append("]\r\nscale2: [");
        float[] fArr2 = this.d;
        sb2.append(fArr2[0]);
        sb2.append(ab.b);
        sb2.append(fArr2[1]);
        sb2.append("]\r\nlet: ");
        sb2.append(this.e);
        sb2.append("\r\nllg: ");
        return C0594m2.g(sb2, ")", this.f21634f);
    }
}
