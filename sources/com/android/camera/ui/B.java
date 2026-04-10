package com.android.camera.ui;

import android.animation.ValueAnimator;
import com.android.camera2.compat.theme.custom.mm.top.StrikethroughDrawable;
import i5.C2758c;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class B implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15935a;
    public final /* synthetic */ Object b;

    public /* synthetic */ B(Object obj, int i10) {
        this.f15935a = i10;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f15935a) {
            case 0:
                HorizontalScopeZoomView horizontalScopeZoomView = (HorizontalScopeZoomView) this.b;
                if (horizontalScopeZoomView.f16377i0) {
                    horizontalScopeZoomView.f16386x.setTextSize(((Float) valueAnimator.getAnimatedValue()).floatValue());
                } else if (horizontalScopeZoomView.f16378j0) {
                    horizontalScopeZoomView.f16387y.setTextSize(((Float) valueAnimator.getAnimatedValue()).floatValue());
                }
                horizontalScopeZoomView.invalidate();
                break;
            case 1:
                ((StrikethroughDrawable) this.b).lambda$showStrikethrough$0(valueAnimator);
                break;
            default:
                C2758c c2758c = (C2758c) this.b;
                c2758c.getClass();
                c2758c.d.e(((Integer) valueAnimator.getAnimatedValue()).intValue());
                c2758c.invalidateSelf();
                break;
        }
    }
}
