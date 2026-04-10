package com.android.camera.fragment;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.RelativeLayout;

/* JADX INFO: loaded from: classes2.dex */
public final class H extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FragmentPanorama f13484a;

    public H(FragmentPanorama fragmentPanorama) {
        this.f13484a = fragmentPanorama;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        FragmentPanorama fragmentPanorama = this.f13484a;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) fragmentPanorama.f13430r.getLayoutParams();
        int i10 = fragmentPanorama.d;
        if (i10 == 4) {
            layoutParams.removeRule(9);
            layoutParams.addRule(11);
        } else if (i10 == 3) {
            layoutParams.removeRule(11);
            layoutParams.addRule(9);
        } else if (i10 == 5) {
            layoutParams.removeRule(10);
            layoutParams.addRule(12);
        } else if (i10 == 6) {
            layoutParams.removeRule(12);
            layoutParams.addRule(10);
        }
        fragmentPanorama.f13430r.requestLayout();
    }
}
