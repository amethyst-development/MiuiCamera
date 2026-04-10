package Bi;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import miuix.recyclerview.widget.TileItemAnimator;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecyclerView.ViewHolder f1290a;
    public final /* synthetic */ ViewPropertyAnimator b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f1291c;
    public final /* synthetic */ TileItemAnimator d;

    public b(View view, ViewPropertyAnimator viewPropertyAnimator, RecyclerView.ViewHolder viewHolder, TileItemAnimator tileItemAnimator) {
        this.d = tileItemAnimator;
        this.f1290a = viewHolder;
        this.b = viewPropertyAnimator;
        this.f1291c = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.b.setListener(null);
        this.f1291c.setAlpha(1.0f);
        TileItemAnimator tileItemAnimator = this.d;
        RecyclerView.ViewHolder viewHolder = this.f1290a;
        tileItemAnimator.dispatchRemoveFinished(viewHolder);
        tileItemAnimator.f26463j.remove(viewHolder);
        tileItemAnimator.dispatchFinishedWhenDone();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.d.dispatchRemoveStarting(this.f1290a);
    }
}
