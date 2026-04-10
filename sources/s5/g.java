package s5;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.android.camera.ui.zoom.ZoomRatioToggleView;

/* JADX INFO: loaded from: classes2.dex */
public final class g extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f28272a;
    public final /* synthetic */ ZoomRatioToggleView b;

    public g(ZoomRatioToggleView zoomRatioToggleView, boolean z4) {
        this.b = zoomRatioToggleView;
        this.f28272a = z4;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        super.onAnimationCancel(animator);
        ZoomRatioToggleView zoomRatioToggleView = this.b;
        boolean z4 = this.f28272a;
        zoomRatioToggleView.f17120f0 = z4 ? zoomRatioToggleView.f17117d0 : 0;
        zoomRatioToggleView.f17116c0.setAlpha(z4 ? zoomRatioToggleView.f17146s0 : 0);
        zoomRatioToggleView.f17114b0.setAlpha(z4 ? zoomRatioToggleView.f17144r0 : 0);
        zoomRatioToggleView.invalidate();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        ZoomRatioToggleView zoomRatioToggleView = this.b;
        boolean z4 = this.f28272a;
        zoomRatioToggleView.f17120f0 = z4 ? zoomRatioToggleView.f17117d0 : 0;
        if (!z4) {
            zoomRatioToggleView.f17116c0.setAlpha(0);
            zoomRatioToggleView.f17114b0.setAlpha(0);
        }
        zoomRatioToggleView.invalidate();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        super.onAnimationStart(animator);
        if (this.f28272a) {
            ZoomRatioToggleView zoomRatioToggleView = this.b;
            zoomRatioToggleView.f17116c0.setAlpha(zoomRatioToggleView.f17146s0);
            zoomRatioToggleView.f17114b0.setAlpha(zoomRatioToggleView.f17144r0);
        }
    }
}
