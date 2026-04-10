package k5;

import android.animation.Animator;
import android.animation.ValueAnimator;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.google.android.exoplayer2.ui.DefaultTimeBar;

/* JADX INFO: loaded from: classes2.dex */
public final class f implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f23259a;

    public f(h hVar) {
        this.f23259a = hVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    @JacocoForceIgnore
    public final void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        h hVar = this.f23259a;
        if (0.576f - hVar.b.f22354m > 0.02f || hVar.f23273p != 2) {
            return;
        }
        hVar.a();
        i iVar = hVar.b;
        iVar.e(51);
        iVar.i(255);
        iVar.f(DefaultTimeBar.DEFAULT_UNPLAYED_COLOR);
        iVar.j(-1);
        iVar.f22354m = 0.576f;
        iVar.m(0.548f);
        j jVar = hVar.f23261a;
        jVar.f22354m = 0.576f;
        jVar.m(0.548f);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setInterpolator(new Ui.f());
        valueAnimatorOfFloat.setDuration(250L);
        valueAnimatorOfFloat.addUpdateListener(new g(hVar));
        valueAnimatorOfFloat.start();
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.f23259a.f23274q = false;
    }
}
