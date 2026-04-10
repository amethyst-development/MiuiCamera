package com.android.camera.ui;

import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes2.dex */
public final class V implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MotionDetectionView f16716a;

    public V(MotionDetectionView motionDetectionView) {
        this.f16716a = motionDetectionView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        MotionDetectionView motionDetectionView = this.f16716a;
        motionDetectionView.getClass();
        motionDetectionView.f16448g0 = fFloatValue * 127.0f;
        motionDetectionView.f16451i.setAlpha((int) (255.0f * fFloatValue));
        motionDetectionView.f16449h.setAlpha((int) motionDetectionView.f16448g0);
        motionDetectionView.h();
    }
}
