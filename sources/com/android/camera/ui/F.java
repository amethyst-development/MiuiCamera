package com.android.camera.ui;

import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes2.dex */
public final class F implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ HorizontalZoomView f16132a;

    public F(HorizontalZoomView horizontalZoomView) {
        this.f16132a = horizontalZoomView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        HorizontalZoomView horizontalZoomView = this.f16132a;
        horizontalZoomView.f16397l = fFloatValue;
        horizontalZoomView.getClass();
        horizontalZoomView.invalidate();
    }
}
