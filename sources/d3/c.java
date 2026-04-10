package d3;

import android.animation.ValueAnimator;
import android.view.View;
import com.android.camera.guide.CircleIndicatorFull;
import com.android.camera.ui.zoom.ZoomRatioToggleView;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20647a;
    public final /* synthetic */ View b;

    public /* synthetic */ c(View view, int i10) {
        this.f20647a = i10;
        this.b = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        View view = this.b;
        switch (this.f20647a) {
            case 0:
                int i10 = CircleIndicatorFull.f15407h;
                CircleIndicatorFull circleIndicatorFull = (CircleIndicatorFull) view;
                circleIndicatorFull.getClass();
                circleIndicatorFull.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                circleIndicatorFull.invalidate();
                break;
            default:
                int i11 = ZoomRatioToggleView.f17109v0;
                ZoomRatioToggleView zoomRatioToggleView = (ZoomRatioToggleView) view;
                zoomRatioToggleView.getClass();
                zoomRatioToggleView.f17120f0 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                zoomRatioToggleView.invalidate();
                break;
        }
    }
}
