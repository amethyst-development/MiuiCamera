package l5;

import android.animation.Animator;

/* JADX INFO: renamed from: l5.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2886f implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C2882b f23691a;

    public C2886f(C2882b c2882b) {
        this.f23691a = c2882b;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.f23691a.d.b = false;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }
}
