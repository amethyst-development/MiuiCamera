package k5;

import android.animation.Animator;
import android.animation.ValueAnimator;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.google.android.exoplayer2.ui.DefaultTimeBar;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f23255a;

    public b(h hVar) {
        this.f23255a = hVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    @JacocoForceIgnore
    public final void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        h hVar = this.f23255a;
        i iVar = hVar.b;
        iVar.e = 0;
        iVar.f22354m = 0.548f;
        iVar.m(0.548f);
        iVar.e(51);
        iVar.i(51);
        iVar.f(DefaultTimeBar.DEFAULT_UNPLAYED_COLOR);
        iVar.j(DefaultTimeBar.DEFAULT_UNPLAYED_COLOR);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        hVar.f23269l = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(200L);
        hVar.f23269l.setInterpolator(new Ui.f());
        hVar.f23269l.addUpdateListener(new c(hVar));
        hVar.f23269l.addListener(new d(hVar));
        hVar.f23269l.start();
    }

    @Override // android.animation.Animator.AnimatorListener
    @JacocoForceIgnore
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }
}
