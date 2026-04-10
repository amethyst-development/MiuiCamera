package com.android.camera.ui;

import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes2.dex */
public final class g0 implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16915a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f16916c;
    public final /* synthetic */ int d;
    public final /* synthetic */ ShapeBackGroundView e;

    /* JADX DEBUG: Incorrect args count in method signature: ()V */
    public g0(ShapeBackGroundView shapeBackGroundView, int i10, int i11, int i12, int i13) {
        this.e = shapeBackGroundView;
        this.f16915a = i10;
        this.b = i11;
        this.f16916c = i12;
        this.d = i13;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        int i10 = (int) (((this.b - r0) * fFloatValue) + this.f16915a);
        ShapeBackGroundView shapeBackGroundView = this.e;
        shapeBackGroundView.f16584t = i10;
        shapeBackGroundView.d = (int) (((this.d - r0) * fFloatValue) + this.f16916c);
        shapeBackGroundView.invalidate();
    }
}
