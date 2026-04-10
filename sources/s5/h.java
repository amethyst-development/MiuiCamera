package s5;

import android.animation.ValueAnimator;
import com.android.camera.ui.zoom.ZoomRatioToggleView;

/* JADX INFO: loaded from: classes2.dex */
public final class h implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ZoomRatioToggleView f28273a;

    public h(ZoomRatioToggleView zoomRatioToggleView) {
        this.f28273a = zoomRatioToggleView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f28273a.setZoomSelectedViewPosition(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }
}
