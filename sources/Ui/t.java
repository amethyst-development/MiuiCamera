package Ui;

import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes7.dex */
public final class t implements Interpolator {
    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f10) {
        return (-((float) Math.cos(((double) f10) * 1.5707963267948966d))) + 1.0f;
    }
}
