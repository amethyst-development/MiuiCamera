package com.android.camera.fragment;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: renamed from: com.android.camera.fragment.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1509m extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecyclerView.ViewHolder f14301a;
    public final /* synthetic */ ViewPropertyAnimator b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f14302c;
    public final /* synthetic */ DefaultItemAnimator d;

    public C1509m(View view, ViewPropertyAnimator viewPropertyAnimator, RecyclerView.ViewHolder viewHolder, DefaultItemAnimator defaultItemAnimator) {
        this.d = defaultItemAnimator;
        this.f14301a = viewHolder;
        this.b = viewPropertyAnimator;
        this.f14302c = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.b.setListener(null);
        this.f14302c.setAlpha(1.0f);
        DefaultItemAnimator defaultItemAnimator = this.d;
        RecyclerView.ViewHolder viewHolder = this.f14301a;
        defaultItemAnimator.dispatchRemoveFinished(viewHolder);
        defaultItemAnimator.f13286j.remove(viewHolder);
        defaultItemAnimator.dispatchFinishedWhenDone();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.d.dispatchRemoveStarting(this.f14301a);
    }
}
