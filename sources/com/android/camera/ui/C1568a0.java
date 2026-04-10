package com.android.camera.ui;

import A.C0542c0;
import android.animation.ValueAnimator;

/* JADX INFO: renamed from: com.android.camera.ui.a0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1568a0 implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MotionDetectionView f16830a;

    public C1568a0(MotionDetectionView motionDetectionView) {
        this.f16830a = motionDetectionView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        MotionDetectionView motionDetectionView = this.f16830a;
        motionDetectionView.getClass();
        float f10 = motionDetectionView.d;
        motionDetectionView.d = C0542c0.d(motionDetectionView.f16445f, f10, fFloatValue, f10);
        motionDetectionView.h();
    }
}
