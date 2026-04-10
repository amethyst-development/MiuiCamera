package miuix.recyclerview.card;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import miuix.recyclerview.card.CardDefaultItemAnimator;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CardDefaultItemAnimator.a f26421a;
    public final /* synthetic */ ViewPropertyAnimator b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f26422c;
    public final /* synthetic */ CardDefaultItemAnimator d;

    public b(CardDefaultItemAnimator cardDefaultItemAnimator, CardDefaultItemAnimator.a aVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.d = cardDefaultItemAnimator;
        this.f26421a = aVar;
        this.b = viewPropertyAnimator;
        this.f26422c = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.b.setListener(null);
        View view = this.f26422c;
        view.setAlpha(1.0f);
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        CardDefaultItemAnimator.a aVar = this.f26421a;
        RecyclerView.ViewHolder viewHolder = aVar.b;
        CardDefaultItemAnimator cardDefaultItemAnimator = this.d;
        cardDefaultItemAnimator.dispatchChangeFinished(viewHolder, false);
        cardDefaultItemAnimator.f26397k.remove(aVar.b);
        cardDefaultItemAnimator.dispatchFinishedWhenDone();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.d.dispatchChangeStarting(this.f26421a.b, false);
    }
}
