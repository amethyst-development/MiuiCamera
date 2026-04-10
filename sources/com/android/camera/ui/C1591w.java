package com.android.camera.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.android.camera.log.Log;

/* JADX INFO: renamed from: com.android.camera.ui.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1591w extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FlashHaloView f17080a;

    public C1591w(FlashHaloView flashHaloView) {
        this.f17080a = flashHaloView;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        super.onAnimationCancel(animator);
        Log.d("FlashHaloView", "onAnimationCancel:   >AlphaShow< ", new Object[0]);
        this.f17080a.setAlpha(1.0f);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        Log.d("FlashHaloView", "onAnimationEnd:   >AlphaShow< ", new Object[0]);
        this.f17080a.setAlpha(1.0f);
    }
}
