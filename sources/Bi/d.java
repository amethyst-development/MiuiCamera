package Bi;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import miuix.recyclerview.widget.TileItemAnimator;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecyclerView.ViewHolder f1294a;
    public final /* synthetic */ View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f1295c;
    public final /* synthetic */ TileItemAnimator d;

    public d(View view, ViewPropertyAnimator viewPropertyAnimator, RecyclerView.ViewHolder viewHolder, TileItemAnimator tileItemAnimator) {
        this.d = tileItemAnimator;
        this.f1294a = viewHolder;
        this.b = view;
        this.f1295c = viewPropertyAnimator;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        View view = this.b;
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.f1295c.setListener(null);
        TileItemAnimator tileItemAnimator = this.d;
        RecyclerView.ViewHolder viewHolder = this.f1294a;
        tileItemAnimator.dispatchMoveFinished(viewHolder);
        tileItemAnimator.f26462i.remove(viewHolder);
        tileItemAnimator.dispatchFinishedWhenDone();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.d.dispatchMoveStarting(this.f1294a);
    }
}
