package com.android.camera.ui;

import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class z0 implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17104a;
    public final /* synthetic */ Object b;

    public /* synthetic */ z0(Object obj, int i10) {
        this.f17104a = i10;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f17104a) {
            case 0:
                B0 b02 = (B0) this.b;
                b02.getClass();
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f10 = b02.f15947o;
                b02.c((int) ((fFloatValue * f10 * 1.3f) + f10));
                break;
            default:
                i5.e eVar = (i5.e) this.b;
                i5.r rVar = eVar.d;
                if (rVar.e == 0) {
                    i5.v vVar = eVar.f22611g;
                    if (vVar.e == 0) {
                        rVar.e(((Integer) valueAnimator.getAnimatedValue()).intValue());
                        vVar.e(((Integer) valueAnimator.getAnimatedValue()).intValue());
                        eVar.invalidateSelf();
                    }
                }
                valueAnimator.cancel();
                break;
        }
    }
}
