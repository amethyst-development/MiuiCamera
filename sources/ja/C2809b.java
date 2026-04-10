package ja;

import A.N;

/* JADX INFO: renamed from: ja.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C2809b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f23042a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public short f23043c;
    public float d;
    public int e;

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("CvWatermarkExif{mExposureTime=");
        sb2.append(this.f23042a);
        sb2.append(", mIso=");
        sb2.append(this.b);
        sb2.append(", mFocalLength35mm=");
        sb2.append((int) this.f23043c);
        sb2.append(", mAperture=");
        sb2.append(this.d);
        sb2.append(", mOrientation=");
        return N.h(sb2, this.e, '}');
    }
}
