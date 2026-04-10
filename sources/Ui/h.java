package Ui;

import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes7.dex */
public final class h implements Interpolator {
    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f10) {
        if (f10 == 0.0f) {
            return 0.0f;
        }
        return (float) Math.pow(2.0d, (f10 - 1.0f) * 10.0f);
    }
}
