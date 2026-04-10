package com.android.camera.ui;

import android.animation.ValueAnimator;

/* JADX INFO: renamed from: com.android.camera.ui.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1581l implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16927a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C1581l(Object obj, int i10) {
        this.f16927a = i10;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f16927a) {
            case 0:
                DollyProcessView dollyProcessView = (DollyProcessView) this.b;
                dollyProcessView.f16051h = (((float) Math.sin(((Float) dollyProcessView.f16054k.getAnimatedValue()).floatValue())) * 7.0f) + dollyProcessView.f16050g;
                dollyProcessView.invalidate();
                break;
            case 1:
                ((i5.h) this.b).b.n(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                t2.d dVar = (t2.d) this.b;
                dVar.getClass();
                dVar.f28483w.setImageAlpha((int) ((1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue()) * 255.0f));
                break;
        }
    }
}
