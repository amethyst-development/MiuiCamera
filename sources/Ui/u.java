package Ui;

import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes7.dex */
public final class u implements Interpolator {
    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f10) {
        return ((float) (Math.cos(((double) f10) * 3.141592653589793d) - 1.0d)) * (-0.5f);
    }
}
