package com.android.camera.ui;

import android.animation.ValueAnimator;
import com.android.camera2.compat.theme.custom.mm.top.MenuIndicatorView;
import i5.C2758c;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class A implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15888a;
    public final /* synthetic */ Object b;

    public /* synthetic */ A(Object obj, int i10) {
        this.f15888a = i10;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        Object obj = this.b;
        switch (this.f15888a) {
            case 0:
                int i10 = HorizontalScopeZoomView.f16366r0;
                HorizontalScopeZoomView horizontalScopeZoomView = (HorizontalScopeZoomView) obj;
                horizontalScopeZoomView.getClass();
                horizontalScopeZoomView.f16407w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                horizontalScopeZoomView.invalidate();
                break;
            case 1:
                ((MenuIndicatorView) obj).lambda$update$1(valueAnimator);
                break;
            default:
                C2758c c2758c = (C2758c) obj;
                i5.r rVar = c2758c.d;
                if (rVar.e == 0) {
                    rVar.e(((Integer) valueAnimator.getAnimatedValue()).intValue());
                    c2758c.invalidateSelf();
                } else {
                    valueAnimator.cancel();
                }
                break;
        }
    }
}
