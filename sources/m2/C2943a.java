package m2;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import com.android.camera.fragment.modeselector.menu.FragmentBottomMenu1;

/* JADX INFO: renamed from: m2.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2943a extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FragmentBottomMenu1 f24016a;

    public C2943a(FragmentBottomMenu1 fragmentBottomMenu1) {
        this.f24016a = fragmentBottomMenu1;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        this.f24016a.f14463l = ((Integer) ((ValueAnimator) animator).getAnimatedValue()).intValue();
    }
}
