package j5;

import android.animation.ValueAnimator;
import com.android.camera.fragment.presentation.MainScreenSlideFragment;
import com.android.camera.ui.drawable.focus.trackfocus.TrackFocusView;

/* JADX INFO: renamed from: j5.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2794b implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22944a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C2794b(Object obj, int i10) {
        this.f22944a = i10;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        Object obj = this.b;
        switch (this.f22944a) {
            case 0:
                int i10 = TrackFocusView.f16902i;
                TrackFocusView trackFocusView = (TrackFocusView) obj;
                trackFocusView.getClass();
                trackFocusView.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                MainScreenSlideFragment mainScreenSlideFragment = (MainScreenSlideFragment) obj;
                mainScreenSlideFragment.getClass();
                mainScreenSlideFragment.f14540a.setImageAlpha((int) ((1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue()) * 255.0f));
                break;
        }
    }
}
