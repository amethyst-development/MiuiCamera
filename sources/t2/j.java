package t2;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: loaded from: classes2.dex */
public final class j extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f28514a;

    public j(i iVar) {
        this.f28514a = iVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        i iVar = this.f28514a;
        iVar.d.setVisibility(8);
        iVar.f28495c.setVisibility(4);
        if (Q1.e.c().d()) {
            return;
        }
        iVar.b.setVisibility(4);
    }
}
