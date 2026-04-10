package Bi;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import miuix.recyclerview.widget.MiuiDefaultItemAnimator;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecyclerView.ViewHolder f1287a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f1288c;
    public final /* synthetic */ int d;
    public final /* synthetic */ ViewPropertyAnimator e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MiuiDefaultItemAnimator f1289f;

    public a(MiuiDefaultItemAnimator miuiDefaultItemAnimator, RecyclerView.ViewHolder viewHolder, int i10, View view, int i11, ViewPropertyAnimator viewPropertyAnimator) {
        this.f1289f = miuiDefaultItemAnimator;
        this.f1287a = viewHolder;
        this.b = i10;
        this.f1288c = view;
        this.d = i11;
        this.e = viewPropertyAnimator;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        int i10 = this.b;
        View view = this.f1288c;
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
        MiuiDefaultItemAnimator miuiDefaultItemAnimator = this.f1289f;
        RecyclerView.ViewHolder viewHolder = this.f1287a;
        miuiDefaultItemAnimator.dispatchMoveFinished(viewHolder);
        miuiDefaultItemAnimator.f26433i.remove(viewHolder);
        miuiDefaultItemAnimator.dispatchFinishedWhenDone();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.f1289f.dispatchMoveStarting(this.f1287a);
    }
}
