package l5;

import A.C0542c0;
import android.graphics.Canvas;
import androidx.annotation.FloatRange;
import com.google.android.material.color.utilities.Contrast;
import h5.AbstractC2686c;

/* JADX INFO: loaded from: classes2.dex */
public abstract class D<P extends AbstractC2686c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final P f23637a;

    public D(P p10) {
        this.f23637a = p10;
        e();
    }

    public static float a(float f10, float f11, float f12) {
        return C0542c0.d(f11, f10, f12, f10);
    }

    public abstract void b();

    public void c(Canvas canvas) {
    }

    public abstract boolean d();

    public abstract void e();

    public abstract void f(@FloatRange(from = 0.0d, to = Contrast.RATIO_MIN) float f10);
}
