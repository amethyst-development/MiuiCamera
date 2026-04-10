package t2;

import android.view.animation.PathInterpolator;
import com.airbnb.lottie.LottieAnimationView;
import com.android.camera.fragment.presentation.MainScreenSlideFragment;

/* JADX INFO: loaded from: classes2.dex */
public final class e extends PathInterpolator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28487a;
    public final /* synthetic */ MainScreenSlideFragment b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(MainScreenSlideFragment mainScreenSlideFragment, int i10) {
        super(0.33f, 1.0f, 0.68f, 1.0f);
        this.b = mainScreenSlideFragment;
        this.f28487a = i10;
    }

    @Override // android.view.animation.PathInterpolator, android.animation.TimeInterpolator
    public final float getInterpolation(float f10) {
        float interpolation = super.getInterpolation(f10);
        MainScreenSlideFragment mainScreenSlideFragment = this.b;
        LottieAnimationView lottieAnimationView = mainScreenSlideFragment.f14540a;
        int i10 = mainScreenSlideFragment.f14545i;
        int i11 = this.f28487a;
        float f11 = 1.0f - interpolation;
        lottieAnimationView.layout(((int) ((i11 - i10) * f11)) + i10, lottieAnimationView.getTop(), mainScreenSlideFragment.f14540a.getWidth() + ((int) ((i11 - mainScreenSlideFragment.f14545i) * f11)) + mainScreenSlideFragment.f14545i, mainScreenSlideFragment.f14540a.getBottom());
        return interpolation;
    }
}
