package yi;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import miuix.recyclerview.card.CardDefaultItemAnimator;

/* JADX INFO: renamed from: yi.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3728a extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecyclerView.ViewHolder f30525a;
    public final /* synthetic */ ViewPropertyAnimator b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f30526c;
    public final /* synthetic */ CardDefaultItemAnimator d;

    public C3728a(View view, ViewPropertyAnimator viewPropertyAnimator, RecyclerView.ViewHolder viewHolder, CardDefaultItemAnimator cardDefaultItemAnimator) {
        this.d = cardDefaultItemAnimator;
        this.f30525a = viewHolder;
        this.b = viewPropertyAnimator;
        this.f30526c = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.b.setListener(null);
        this.f30526c.setAlpha(1.0f);
        CardDefaultItemAnimator cardDefaultItemAnimator = this.d;
        RecyclerView.ViewHolder viewHolder = this.f30525a;
        cardDefaultItemAnimator.dispatchRemoveFinished(viewHolder);
        cardDefaultItemAnimator.f26396j.remove(viewHolder);
        cardDefaultItemAnimator.dispatchFinishedWhenDone();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.d.dispatchRemoveStarting(this.f30525a);
    }
}
