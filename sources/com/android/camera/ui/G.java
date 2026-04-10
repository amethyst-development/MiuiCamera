package com.android.camera.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: loaded from: classes2.dex */
public final class G extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f16285a;
    public final /* synthetic */ HorizontalZoomView b;

    public G(HorizontalZoomView horizontalZoomView, float f10) {
        this.b = horizontalZoomView;
        this.f16285a = f10;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        super.onAnimationCancel(animator);
        HorizontalZoomView horizontalZoomView = this.b;
        horizontalZoomView.f16406u.removeAllListeners();
        horizontalZoomView.invalidate();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        HorizontalZoomView horizontalZoomView = this.b;
        horizontalZoomView.f16406u.removeAllListeners();
        horizontalZoomView.f16397l = this.f16285a;
        horizontalZoomView.invalidate();
    }
}
