package com.android.camera.ui;

import A.C0628t2;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.android.camera.jacoco.JacocoForceIgnore;

/* JADX INFO: loaded from: classes2.dex */
public final class i0 extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16922a;
    public final /* synthetic */ SlideSwitchButton b;

    public i0(SlideSwitchButton slideSwitchButton, int i10) {
        this.b = slideSwitchButton;
        this.f16922a = i10;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    @JacocoForceIgnore
    public final void onAnimationCancel(Animator animator) {
        super.onAnimationCancel(animator);
        this.b.setIndex(this.f16922a);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        SlideSwitchButton slideSwitchButton = this.b;
        int i10 = this.f16922a;
        slideSwitchButton.f16611k = i10;
        slideSwitchButton.d(i10, true);
        if (C0628t2.f402f.d) {
            e0.q qVarF = Z.a.f();
            if (com.android.camera.data.data.o.d0(qVarF.B(qVarF.f21573r))) {
                return;
            }
            slideSwitchButton.getChildAt(i10).sendAccessibilityEvent(128);
        }
    }
}
