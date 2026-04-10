package yi;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import miuix.recyclerview.card.CardDefaultItemAnimator;

/* JADX INFO: renamed from: yi.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3729b extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecyclerView.ViewHolder f30527a;
    public final /* synthetic */ View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f30528c;
    public final /* synthetic */ CardDefaultItemAnimator d;

    public C3729b(View view, ViewPropertyAnimator viewPropertyAnimator, RecyclerView.ViewHolder viewHolder, CardDefaultItemAnimator cardDefaultItemAnimator) {
        this.d = cardDefaultItemAnimator;
        this.f30527a = viewHolder;
        this.b = view;
        this.f30528c = viewPropertyAnimator;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.b.setAlpha(1.0f);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.f30528c.setListener(null);
        CardDefaultItemAnimator cardDefaultItemAnimator = this.d;
        RecyclerView.ViewHolder viewHolder = this.f30527a;
        cardDefaultItemAnimator.dispatchAddFinished(viewHolder);
        cardDefaultItemAnimator.f26394h.remove(viewHolder);
        cardDefaultItemAnimator.dispatchFinishedWhenDone();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.d.dispatchAddStarting(this.f30527a);
    }
}
