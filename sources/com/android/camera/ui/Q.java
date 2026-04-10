package com.android.camera.ui;

import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes2.dex */
public final class Q implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MotionDetectionView f16492a;

    public Q(MotionDetectionView motionDetectionView) {
        this.f16492a = motionDetectionView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        MotionDetectionView motionDetectionView = this.f16492a;
        motionDetectionView.getClass();
        float f10 = motionDetectionView.d;
        motionDetectionView.d = f10 - ((f10 - motionDetectionView.f16447g) * fFloatValue);
        motionDetectionView.h();
    }
}
