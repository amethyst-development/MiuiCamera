package Ui;

import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements Interpolator {
    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f10) {
        double d = f10;
        if (d < 0.36363636363636365d) {
            return 7.5625f * f10 * f10;
        }
        if (d < 0.7272727272727273d) {
            float f11 = (float) (d - 0.5454545454545454d);
            return (7.5625f * f11 * f11) + 0.75f;
        }
        if (d < 0.9090909090909091d) {
            float f12 = (float) (d - 0.8181818181818182d);
            return (7.5625f * f12 * f12) + 0.9375f;
        }
        float f13 = (float) (d - 0.9545454545454546d);
        return (7.5625f * f13 * f13) + 0.984375f;
    }
}
