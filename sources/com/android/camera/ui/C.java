package com.android.camera.ui;

import android.animation.ValueAnimator;
import android.graphics.PointF;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15963a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C(Object obj, int i10) {
        this.f15963a = i10;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        Object obj = this.b;
        switch (this.f15963a) {
            case 0:
                int i10 = HorizontalScopeZoomView.f16366r0;
                HorizontalScopeZoomView horizontalScopeZoomView = (HorizontalScopeZoomView) obj;
                horizontalScopeZoomView.getClass();
                horizontalScopeZoomView.f16376h0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                horizontalScopeZoomView.invalidate();
                break;
            case 1:
                B0 b02 = (B0) obj;
                b02.getClass();
                b02.f15942j.setTranslationX((Xb.I.b(b02.f15945m) ? 1 : -1) * ((PointF) valueAnimator.getAnimatedValue()).x * b02.f15947o * 1.3f);
                break;
            default:
                i5.e eVar = (i5.e) obj;
                eVar.getClass();
                eVar.d.e(((Integer) valueAnimator.getAnimatedValue()).intValue());
                eVar.f22611g.e(((Integer) valueAnimator.getAnimatedValue()).intValue());
                eVar.invalidateSelf();
                break;
        }
    }
}
