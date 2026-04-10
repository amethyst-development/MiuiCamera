package com.android.camera.ui;

import A.C0542c0;
import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes2.dex */
public final class Z implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MotionDetectionView f16775a;

    public Z(MotionDetectionView motionDetectionView) {
        this.f16775a = motionDetectionView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        MotionDetectionView motionDetectionView = this.f16775a;
        motionDetectionView.getClass();
        float f10 = motionDetectionView.f16441c;
        motionDetectionView.f16441c = C0542c0.d(motionDetectionView.f16445f, f10, fFloatValue, f10);
        motionDetectionView.h();
    }
}
