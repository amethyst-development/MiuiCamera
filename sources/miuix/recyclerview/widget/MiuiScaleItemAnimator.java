package miuix.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes6.dex */
public class MiuiScaleItemAnimator extends MiuiDefaultItemAnimator {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f26448n = Float.NaN;

    public class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ RecyclerView.ViewHolder f26449a;
        public final /* synthetic */ View b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ ViewPropertyAnimator f26450c;
        public final /* synthetic */ MiuiScaleItemAnimator d;

        public a(View view, ViewPropertyAnimator viewPropertyAnimator, RecyclerView.ViewHolder viewHolder, MiuiScaleItemAnimator miuiScaleItemAnimator) {
            this.d = miuiScaleItemAnimator;
            this.f26449a = viewHolder;
            this.b = view;
            this.f26450c = viewPropertyAnimator;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            View view = this.b;
            view.setAlpha(1.0f);
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            this.f26450c.setListener(null);
            MiuiScaleItemAnimator miuiScaleItemAnimator = this.d;
            RecyclerView.ViewHolder viewHolder = this.f26449a;
            miuiScaleItemAnimator.dispatchAddFinished(viewHolder);
            miuiScaleItemAnimator.f26432h.remove(viewHolder);
            miuiScaleItemAnimator.dispatchFinishedWhenDone();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            this.d.dispatchAddStarting(this.f26449a);
        }
    }

    public class b extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ RecyclerView.ViewHolder f26451a;
        public final /* synthetic */ ViewPropertyAnimator b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ View f26452c;
        public final /* synthetic */ MiuiScaleItemAnimator d;

        public b(View view, ViewPropertyAnimator viewPropertyAnimator, RecyclerView.ViewHolder viewHolder, MiuiScaleItemAnimator miuiScaleItemAnimator) {
            this.d = miuiScaleItemAnimator;
            this.f26451a = viewHolder;
            this.b = viewPropertyAnimator;
            this.f26452c = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            this.b.setListener(null);
            View view = this.f26452c;
            view.setAlpha(1.0f);
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
            MiuiScaleItemAnimator miuiScaleItemAnimator = this.d;
            RecyclerView.ViewHolder viewHolder = this.f26451a;
            miuiScaleItemAnimator.dispatchRemoveFinished(viewHolder);
            miuiScaleItemAnimator.f26434j.remove(viewHolder);
            miuiScaleItemAnimator.dispatchFinishedWhenDone();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            this.d.dispatchRemoveStarting(this.f26451a);
        }
    }

    @Override // miuix.recyclerview.widget.MiuiDefaultItemAnimator, androidx.recyclerview.widget.SimpleItemAnimator
    public final boolean animateAdd(RecyclerView.ViewHolder viewHolder) {
        float fE = e(viewHolder);
        resetAnimation(viewHolder);
        viewHolder.itemView.setAlpha(0.0f);
        viewHolder.itemView.setScaleX(fE);
        viewHolder.itemView.setScaleY(fE);
        this.b.add(viewHolder);
        return true;
    }

    @Override // miuix.recyclerview.widget.MiuiDefaultItemAnimator
    public final void animateAddImpl(RecyclerView.ViewHolder viewHolder) {
        View view = viewHolder.itemView;
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.f26432h.add(viewHolder);
        viewPropertyAnimatorAnimate.setInterpolator(MiuiDefaultItemAnimator.f26427m);
        viewPropertyAnimatorAnimate.scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(getAddDuration()).setListener(new a(view, viewPropertyAnimatorAnimate, viewHolder, this)).start();
    }

    @Override // miuix.recyclerview.widget.MiuiDefaultItemAnimator
    public final void animateRemoveImpl(RecyclerView.ViewHolder viewHolder) {
        View view = viewHolder.itemView;
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        float fE = e(viewHolder);
        this.f26434j.add(viewHolder);
        viewPropertyAnimatorAnimate.setInterpolator(MiuiDefaultItemAnimator.f26427m);
        viewPropertyAnimatorAnimate.setDuration(getRemoveDuration()).scaleX(fE).scaleY(fE).alpha(0.0f).setListener(new b(view, viewPropertyAnimatorAnimate, viewHolder, this)).start();
    }

    @Override // miuix.recyclerview.widget.MiuiDefaultItemAnimator
    public final void c(RecyclerView.ViewHolder viewHolder) {
        View view = viewHolder.itemView;
        view.setAlpha(1.0f);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
    }

    @Override // miuix.recyclerview.widget.MiuiDefaultItemAnimator
    public final void d(RecyclerView.ViewHolder viewHolder) {
        View view = viewHolder.itemView;
        view.setAlpha(1.0f);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
    }

    public final float e(RecyclerView.ViewHolder viewHolder) {
        if (Float.isNaN(this.f26448n)) {
            this.f26448n = TypedValue.applyDimension(1, 20.0f, viewHolder.itemView.getResources().getDisplayMetrics());
        }
        float fMax = Math.max(viewHolder.itemView.getWidth(), viewHolder.itemView.getHeight());
        return Math.max((fMax - this.f26448n) / fMax, 0.8f);
    }
}
