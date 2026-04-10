package com.android.camera.fragment.top;

import A.RunnableC0650y;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import com.android.camera.jacoco.JacocoForceIgnore;

/* JADX INFO: loaded from: classes2.dex */
public final class Q extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f14859a;
    public final /* synthetic */ RunnableC0650y b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ TopExpendView f14860c;

    public Q(TopExpendView topExpendView, View view, RunnableC0650y runnableC0650y) {
        this.f14860c = topExpendView;
        this.f14859a = view;
        this.b = runnableC0650y;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    @JacocoForceIgnore
    public final void onAnimationCancel(Animator animator) {
        TopExpendView topExpendView = this.f14860c;
        topExpendView.f14873f = false;
        this.f14859a.setVisibility(4);
        RunnableC0650y runnableC0650y = this.b;
        if (runnableC0650y != null) {
            runnableC0650y.run();
        }
        topExpendView.setOnClickListener(null);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        TopExpendView topExpendView = this.f14860c;
        topExpendView.f14873f = false;
        this.f14859a.setVisibility(4);
        RunnableC0650y runnableC0650y = this.b;
        if (runnableC0650y != null) {
            runnableC0650y.run();
        }
        topExpendView.setOnClickListener(null);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.f14859a.setEnabled(false);
        this.f14860c.f14873f = true;
    }
}
