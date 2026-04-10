package com.android.camera.fragment;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.fragment.DefaultItemAnimator;

/* JADX INFO: renamed from: com.android.camera.fragment.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1513q extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DefaultItemAnimator.d f14546a;
    public final /* synthetic */ ViewPropertyAnimator b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f14547c;
    public final /* synthetic */ DefaultItemAnimator d;

    public C1513q(DefaultItemAnimator defaultItemAnimator, DefaultItemAnimator.d dVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.d = defaultItemAnimator;
        this.f14546a = dVar;
        this.b = viewPropertyAnimator;
        this.f14547c = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.b.setListener(null);
        View view = this.f14547c;
        view.setAlpha(1.0f);
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        DefaultItemAnimator.d dVar = this.f14546a;
        RecyclerView.ViewHolder viewHolder = dVar.b;
        DefaultItemAnimator defaultItemAnimator = this.d;
        defaultItemAnimator.dispatchChangeFinished(viewHolder, false);
        defaultItemAnimator.f13287k.remove(dVar.b);
        defaultItemAnimator.dispatchFinishedWhenDone();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.d.dispatchChangeStarting(this.f14546a.b, false);
    }
}
