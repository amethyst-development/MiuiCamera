package m3;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.TranslateAnimation;

/* JADX INFO: loaded from: classes2.dex */
public final class h {

    public class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ View f24033a;
        public final /* synthetic */ ViewPropertyAnimator b;

        public a(View view, ViewPropertyAnimator viewPropertyAnimator) {
            this.f24033a = view;
            this.b = viewPropertyAnimator;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            View view = this.f24033a;
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            this.b.setListener(null);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
        }
    }

    public static void a(View view, boolean z4) {
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        viewPropertyAnimatorAnimate.setInterpolator(new Ui.g());
        viewPropertyAnimatorAnimate.scaleX(z4 ? 1.06f : 1.0f).scaleY(z4 ? 1.06f : 1.0f).setDuration(250L).setListener(new a(view, viewPropertyAnimatorAnimate)).start();
    }

    public static void b(View view, float f10, float f11) {
        if (view == null) {
            return;
        }
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, f10, f11);
        translateAnimation.setDuration(250L);
        translateAnimation.setInterpolator(new Ui.g());
        translateAnimation.setFillAfter(true);
        view.setVisibility(0);
        view.clearAnimation();
        view.startAnimation(translateAnimation);
    }
}
