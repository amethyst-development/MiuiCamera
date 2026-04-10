package com.android.camera.ui;

import A.C0542c0;
import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes2.dex */
public final class Y implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MotionDetectionView f16774a;

    public Y(MotionDetectionView motionDetectionView) {
        this.f16774a = motionDetectionView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        MotionDetectionView motionDetectionView = this.f16774a;
        motionDetectionView.getClass();
        float f10 = motionDetectionView.b;
        motionDetectionView.b = C0542c0.d(motionDetectionView.f16445f, f10, fFloatValue, f10);
        motionDetectionView.h();
    }
}
