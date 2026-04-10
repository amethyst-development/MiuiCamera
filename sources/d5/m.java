package d5;

import android.graphics.Rect;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class m {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final m f20682f = new m(new Rect(0, 0, 0, 0), -1, 0, 0.0f, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Rect f20683a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f20684c;
    public final float d;
    public final int[] e;

    public m(Rect rect, int i10, int i11, float f10, int[] iArr) {
        this.f20683a = rect;
        this.b = i10;
        this.f20684c = i11;
        this.d = f10;
        this.e = iArr;
    }

    public final boolean a() {
        Rect rect = this.f20683a;
        return (((rect.width() == 0 || rect.height() == 0) && this.e == null) || this.b == -1) ? false : true;
    }

    public final String toString() {
        return "TrackResult{mResultROI=" + this.f20683a + ", mResultType=" + this.b + ", mTrackMode=" + this.f20684c + ", mZoomRatio=" + this.d + ", mSaliencyResult=" + Arrays.toString(this.e) + '}';
    }
}
