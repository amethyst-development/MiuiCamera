package a2;

import A.S;
import android.animation.ValueAnimator;
import com.android.camera.fragment.dual.FragmentZoomToggle;
import com.android.camera.log.Log;
import com.xiaomi.camera.base.ui.fragments.BaseFragmentV2;

/* JADX INFO: loaded from: classes2.dex */
public final class v implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f10691a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ FragmentZoomToggle f10692c;

    /* JADX DEBUG: Incorrect args count in method signature: ()V */
    public v(FragmentZoomToggle fragmentZoomToggle, float f10, boolean z4) {
        this.f10692c = fragmentZoomToggle;
        this.f10691a = f10;
        this.b = z4;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        FragmentZoomToggle fragmentZoomToggle = this.f10692c;
        Log.d(((BaseFragmentV2) fragmentZoomToggle).TAG, S.e(fFloatValue, "onAnimationUpdate(): zoom ratio = "), new Object[0]);
        float f10 = this.f10691a;
        if ((f10 <= 0.0f || fragmentZoomToggle.f14128f.getDuration() != 0) && Math.abs(fFloatValue - f10) >= 1.0E-7f) {
            FragmentZoomToggle.yh(fFloatValue, fragmentZoomToggle.f14138p);
            return;
        }
        FragmentZoomToggle.yh(f10, fragmentZoomToggle.f14138p);
        if (this.b) {
            com.android.camera.data.data.j.E0(0.0f);
            a4.c.impl().ifPresent(new A.r(21));
        }
    }
}
