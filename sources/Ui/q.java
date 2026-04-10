package Ui;

import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes7.dex */
public final class q implements Interpolator {
    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f10) {
        return f10 * f10 * f10 * f10 * f10;
    }
}
