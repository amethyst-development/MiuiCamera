package com.android.camera.ui;

import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes2.dex */
public final class W implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MotionDetectionView f16765a;

    public W(MotionDetectionView motionDetectionView) {
        this.f16765a = motionDetectionView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        MotionDetectionView motionDetectionView = this.f16765a;
        motionDetectionView.getClass();
        motionDetectionView.f16449h.setAlpha((int) ((fFloatValue * 128.0f) + 127.0f));
        motionDetectionView.h();
    }
}
