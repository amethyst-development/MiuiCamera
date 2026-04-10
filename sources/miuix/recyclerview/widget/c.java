package miuix.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import miuix.recyclerview.widget.TileItemAnimator;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TileItemAnimator.a f26474a;
    public final /* synthetic */ ViewPropertyAnimator b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f26475c;
    public final /* synthetic */ TileItemAnimator d;

    public c(TileItemAnimator tileItemAnimator, TileItemAnimator.a aVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.d = tileItemAnimator;
        this.f26474a = aVar;
        this.b = viewPropertyAnimator;
        this.f26475c = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.b.setListener(null);
        View view = this.f26475c;
        view.setAlpha(1.0f);
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        TileItemAnimator.a aVar = this.f26474a;
        RecyclerView.ViewHolder viewHolder = aVar.f26465a;
        TileItemAnimator tileItemAnimator = this.d;
        tileItemAnimator.dispatchChangeFinished(viewHolder, true);
        tileItemAnimator.f26464k.remove(aVar.f26465a);
        tileItemAnimator.dispatchFinishedWhenDone();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.d.dispatchChangeStarting(this.f26474a.f26465a, true);
    }
}
