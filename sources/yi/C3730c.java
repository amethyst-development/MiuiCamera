package yi;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import miuix.recyclerview.card.CardDefaultItemAnimator;

/* JADX INFO: renamed from: yi.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3730c extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecyclerView.ViewHolder f30529a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f30530c;
    public final /* synthetic */ int d;
    public final /* synthetic */ ViewPropertyAnimator e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ CardDefaultItemAnimator f30531f;

    public C3730c(CardDefaultItemAnimator cardDefaultItemAnimator, RecyclerView.ViewHolder viewHolder, int i10, View view, int i11, ViewPropertyAnimator viewPropertyAnimator) {
        this.f30531f = cardDefaultItemAnimator;
        this.f30529a = viewHolder;
        this.b = i10;
        this.f30530c = view;
        this.d = i11;
        this.e = viewPropertyAnimator;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        int i10 = this.b;
        View view = this.f30530c;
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
        CardDefaultItemAnimator cardDefaultItemAnimator = this.f30531f;
        RecyclerView.ViewHolder viewHolder = this.f30529a;
        cardDefaultItemAnimator.dispatchMoveFinished(viewHolder);
        cardDefaultItemAnimator.f26395i.remove(viewHolder);
        cardDefaultItemAnimator.dispatchFinishedWhenDone();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.f30531f.dispatchMoveStarting(this.f30529a);
    }
}
