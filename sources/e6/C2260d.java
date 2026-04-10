package e6;

import A.C0542c0;
import android.util.Size;

/* JADX INFO: renamed from: e6.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2260d {
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f21610c;
    public int d = 15;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f21609a = false;
    public Size e = new Size(0, 0);

    public C2260d() {
        new Size(0, 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BinningSrData{mBinningSrEnabled=");
        sb2.append(this.f21609a);
        sb2.append(", mMaxYuvWidthForWideSensor=");
        sb2.append(this.b);
        sb2.append(", mMaxJpegWidthForWideSensor=");
        sb2.append(this.f21610c);
        sb2.append(", mMaxBufferSize=");
        return C0542c0.k(sb2, "}", this.d);
    }
}
