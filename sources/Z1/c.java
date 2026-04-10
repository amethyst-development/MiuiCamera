package Z1;

import android.animation.Animator;
import com.android.camera.fragment.dollyZoom.FragmentDollyZoomProcess;
import com.android.camera.jacoco.JacocoForceIgnore;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FragmentDollyZoomProcess f10409a;

    public c(FragmentDollyZoomProcess fragmentDollyZoomProcess) {
        this.f10409a = fragmentDollyZoomProcess;
    }

    @Override // android.animation.Animator.AnimatorListener
    @JacocoForceIgnore
    public final void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    @JacocoForceIgnore
    public final void onAnimationEnd(Animator animator) {
        this.f10409a.f14082s.setVisibility(8);
    }

    @Override // android.animation.Animator.AnimatorListener
    @JacocoForceIgnore
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    @JacocoForceIgnore
    public final void onAnimationStart(Animator animator) {
    }
}
