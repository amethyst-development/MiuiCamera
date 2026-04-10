package d3;

import com.android.camera.guide.CircleIndicatorFull;

/* JADX INFO: loaded from: classes2.dex */
public final class d extends Ui.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CircleIndicatorFull f20648a;

    public d(CircleIndicatorFull circleIndicatorFull) {
        this.f20648a = circleIndicatorFull;
    }

    @Override // Ui.g, android.animation.TimeInterpolator
    public final float getInterpolation(float f10) {
        float interpolation = super.getInterpolation(f10);
        this.f20648a.f15409f = interpolation;
        return interpolation;
    }
}
