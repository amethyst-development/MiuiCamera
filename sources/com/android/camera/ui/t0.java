package com.android.camera.ui;

import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes2.dex */
public final class t0 implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ToggleSwitch f17070a;

    public t0(ToggleSwitch toggleSwitch) {
        this.f17070a = toggleSwitch;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        ToggleSwitch toggleSwitch = this.f17070a;
        toggleSwitch.f16675r = fFloatValue;
        toggleSwitch.invalidate();
    }
}
