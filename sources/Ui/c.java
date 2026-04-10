package Ui;

import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements Interpolator {
    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f10) {
        float f11;
        float f12;
        float f13;
        if (f10 < 0.5f) {
            return new b().getInterpolation(f10 * 2.0f) * 0.5f;
        }
        float f14 = (f10 * 2.0f) - 1.0f;
        double d = f14;
        if (d < 0.36363636363636365d) {
            f13 = 7.5625f * f14 * f14;
        } else {
            if (d < 0.7272727272727273d) {
                float f15 = (float) (d - 0.5454545454545454d);
                f11 = 7.5625f * f15 * f15;
                f12 = 0.75f;
            } else if (d < 0.9090909090909091d) {
                float f16 = (float) (d - 0.8181818181818182d);
                f11 = 7.5625f * f16 * f16;
                f12 = 0.9375f;
            } else {
                float f17 = (float) (d - 0.9545454545454546d);
                f11 = 7.5625f * f17 * f17;
                f12 = 0.984375f;
            }
            f13 = f11 + f12;
        }
        return (f13 * 0.5f) + 0.5f;
    }
}
