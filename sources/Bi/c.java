package Bi;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import miuix.recyclerview.widget.TileItemAnimator;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecyclerView.ViewHolder f1292a;
    public final /* synthetic */ View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f1293c;
    public final /* synthetic */ TileItemAnimator d;

    public c(View view, ViewPropertyAnimator viewPropertyAnimator, RecyclerView.ViewHolder viewHolder, TileItemAnimator tileItemAnimator) {
        this.d = tileItemAnimator;
        this.f1292a = viewHolder;
        this.b = view;
        this.f1293c = viewPropertyAnimator;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.b.setAlpha(1.0f);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.f1293c.setListener(null);
        TileItemAnimator tileItemAnimator = this.d;
        RecyclerView.ViewHolder viewHolder = this.f1292a;
        tileItemAnimator.dispatchAddFinished(viewHolder);
        tileItemAnimator.f26461h.remove(viewHolder);
        tileItemAnimator.dispatchFinishedWhenDone();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.d.dispatchAddStarting(this.f1292a);
    }
}
