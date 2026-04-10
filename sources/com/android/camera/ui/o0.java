package com.android.camera.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.android.camera.ui.StrokeMarqueeTextView;

/* JADX INFO: loaded from: classes2.dex */
public final class o0 extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ StrokeMarqueeTextView f16976a;
    public final /* synthetic */ StrokeMarqueeTextView.a b;

    public o0(StrokeMarqueeTextView.a aVar, StrokeMarqueeTextView strokeMarqueeTextView) {
        this.b = aVar;
        this.f16976a = strokeMarqueeTextView;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        super.onAnimationCancel(animator);
        StrokeMarqueeTextView.a aVar = this.b;
        aVar.f16638h = 0.0f;
        this.f16976a.invalidate();
        aVar.f16634a = (byte) 0;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        super.onAnimationStart(animator);
        this.b.f16634a = (byte) 2;
    }
}
