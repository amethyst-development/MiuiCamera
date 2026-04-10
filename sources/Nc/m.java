package Nc;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import com.xiaomi.microfilm.vlogpro.vp.FragmentVlogProProcess;

/* JADX INFO: loaded from: classes6.dex */
public final class m extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f5781a;
    public final /* synthetic */ FragmentVlogProProcess b;

    public m(FragmentVlogProProcess fragmentVlogProProcess, View view) {
        this.b = fragmentVlogProProcess;
        this.f5781a = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.b.f19080a = null;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.b.f19080a = null;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        super.onAnimationStart(animator);
        this.f5781a.setVisibility(0);
    }
}
