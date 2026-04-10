package Ui;

import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes7.dex */
public final class i implements Interpolator {
    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f10) {
        if (f10 == 0.0f) {
            return 0.0f;
        }
        if (f10 == 1.0f) {
            return 1.0f;
        }
        return ((float) (f10 * 2.0f < 1.0f ? Math.pow(2.0d, (r5 - 1.0f) * 10.0f) : (-Math.pow(2.0d, (r5 - 1.0f) * (-10.0f))) + 2.0d)) * 0.5f;
    }
}
