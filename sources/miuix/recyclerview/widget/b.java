package miuix.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import miuix.recyclerview.widget.MiuiDefaultItemAnimator;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MiuiDefaultItemAnimator.f f26472a;
    public final /* synthetic */ ViewPropertyAnimator b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f26473c;
    public final /* synthetic */ MiuiDefaultItemAnimator d;

    public b(MiuiDefaultItemAnimator miuiDefaultItemAnimator, MiuiDefaultItemAnimator.f fVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.d = miuiDefaultItemAnimator;
        this.f26472a = fVar;
        this.b = viewPropertyAnimator;
        this.f26473c = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.b.setListener(null);
        View view = this.f26473c;
        view.setAlpha(1.0f);
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        MiuiDefaultItemAnimator.f fVar = this.f26472a;
        RecyclerView.ViewHolder viewHolder = fVar.b;
        MiuiDefaultItemAnimator miuiDefaultItemAnimator = this.d;
        miuiDefaultItemAnimator.dispatchChangeFinished(viewHolder, false);
        miuiDefaultItemAnimator.f26435k.remove(fVar.b);
        miuiDefaultItemAnimator.dispatchFinishedWhenDone();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.d.dispatchChangeStarting(this.f26472a.b, false);
    }
}
