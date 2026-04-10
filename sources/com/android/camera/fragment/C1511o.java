package com.android.camera.fragment;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: renamed from: com.android.camera.fragment.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1511o extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecyclerView.ViewHolder f14513a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f14514c;
    public final /* synthetic */ int d;
    public final /* synthetic */ ViewPropertyAnimator e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ DefaultItemAnimator f14515f;

    public C1511o(DefaultItemAnimator defaultItemAnimator, RecyclerView.ViewHolder viewHolder, int i10, View view, int i11, ViewPropertyAnimator viewPropertyAnimator) {
        this.f14515f = defaultItemAnimator;
        this.f14513a = viewHolder;
        this.b = i10;
        this.f14514c = view;
        this.d = i11;
        this.e = viewPropertyAnimator;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        int i10 = this.b;
        View view = this.f14514c;
        if (i10 != 0) {
            view.setTranslationX(0.0f);
        }
        if (this.d != 0) {
            view.setTranslationY(0.0f);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.e.setListener(null);
        DefaultItemAnimator defaultItemAnimator = this.f14515f;
        RecyclerView.ViewHolder viewHolder = this.f14513a;
        defaultItemAnimator.dispatchMoveFinished(viewHolder);
        defaultItemAnimator.f13285i.remove(viewHolder);
        defaultItemAnimator.dispatchFinishedWhenDone();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.f14515f.dispatchMoveStarting(this.f14513a);
    }
}
