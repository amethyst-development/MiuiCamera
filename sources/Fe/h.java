package Fe;

import android.graphics.PointF;
import android.graphics.RectF;
import androidx.annotation.NonNull;
import java.util.Locale;

/* JADX INFO: loaded from: classes6.dex */
public final class h extends A5.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public RectF f2942c;
    public PointF d;
    public PointF e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2943f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f2944g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f2945h;

    @Override // A5.a
    @NonNull
    public final String toString() {
        return String.format(Locale.ENGLISH, "[%s] mEffectRect:(%s), mStartPoint:(%s), mEndPoint:(%s), mInvertFlag:%d, mRangeWidth:%f, mTiltShiftMaskAlpha:%f", "TiltShiftRendererAttribute", this.f2942c.toString(), this.d.toString(), this.e.toString(), Integer.valueOf(this.f2943f), Float.valueOf(this.f2944g), Float.valueOf(this.f2945h));
    }
}
