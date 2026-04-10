package k5;

import Ui.u;
import android.animation.Animator;
import android.animation.ValueAnimator;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.google.android.exoplayer2.ui.DefaultTimeBar;

/* JADX INFO: loaded from: classes2.dex */
public final class d implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f23257a;

    public d(h hVar) {
        this.f23257a = hVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    @JacocoForceIgnore
    public final void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        h hVar = this.f23257a;
        if (!hVar.f23262c || hVar.f23274q) {
            return;
        }
        hVar.f23274q = true;
        hVar.f23273p = -1;
        i iVar = hVar.b;
        iVar.e(51);
        iVar.i(51);
        iVar.f(DefaultTimeBar.DEFAULT_UNPLAYED_COLOR);
        iVar.j(DefaultTimeBar.DEFAULT_UNPLAYED_COLOR);
        hVar.a();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.548f, 0.576f);
        hVar.f23268k = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setInterpolator(new u());
        hVar.f23268k.setDuration(600L);
        hVar.f23268k.setRepeatMode(2);
        hVar.f23268k.setRepeatCount(-1);
        hVar.f23268k.addUpdateListener(new e(hVar));
        hVar.f23268k.addListener(new f(hVar));
        hVar.f23268k.start();
    }

    @Override // android.animation.Animator.AnimatorListener
    @JacocoForceIgnore
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }
}
