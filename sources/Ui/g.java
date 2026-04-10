package Ui;

import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes7.dex */
public class g implements Interpolator {
    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f10) {
        float f11 = f10 - 1.0f;
        return (f11 * f11 * f11) + 1.0f;
    }
}
