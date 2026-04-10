package e6;

import com.android.camera.jacoco.JacocoForceIgnore;

/* JADX INFO: loaded from: classes2.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte f21637a;
    public final byte b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte f21638c;
    public final byte d;
    public final float[] e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float[] f21639f;

    public p(byte b, byte b4, byte b10, byte b11, float[] fArr, float[] fArr2) {
        this.f21637a = b;
        this.b = b4;
        this.f21638c = b10;
        this.e = fArr;
        this.f21639f = fArr2;
        this.d = b11;
    }

    @JacocoForceIgnore
    public final String toString() {
        return "SatZoomSplineData(type: " + ((int) this.f21637a) + ", size: " + ((int) this.b) + ", totalsize: " + ((int) this.f21638c) + ", supportOutZoomAnimate: " + ((int) this.d) + ", zooms: " + this.e + ", times: " + this.f21639f + ")";
    }
}
