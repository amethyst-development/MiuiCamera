package com.android.camera.fragment;

import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class G implements Interpolator {
    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f10) {
        if (f10 == 1.0f) {
            return 1.0f;
        }
        return (float) ((-Math.pow(2.0d, f10 * (-10.0f))) + 1.0d);
    }
}
