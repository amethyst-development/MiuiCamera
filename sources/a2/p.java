package a2;

import A.S;
import V3.InterfaceC1098u0;
import android.animation.ValueAnimator;
import com.android.camera.fragment.dual.FragmentZoomPanel;
import com.android.camera.log.Log;
import com.xiaomi.camera.base.ui.fragments.BaseFragmentV2;

/* JADX INFO: loaded from: classes2.dex */
public final class p implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f10682a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ FragmentZoomPanel f10683c;

    public p(FragmentZoomPanel fragmentZoomPanel, float f10, boolean z4) {
        this.f10683c = fragmentZoomPanel;
        this.f10682a = f10;
        this.b = z4;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        FragmentZoomPanel fragmentZoomPanel = this.f10683c;
        Log.d(((BaseFragmentV2) fragmentZoomPanel).TAG, S.e(fFloatValue, "onAnimationUpdate(): zoom ratio = "), new Object[0]);
        float f10 = this.f10682a;
        if ((f10 <= 0.0f || fragmentZoomPanel.f14112p.getDuration() != 0) && Math.abs(fFloatValue - f10) >= 1.0E-7f) {
            InterfaceC1098u0 interfaceC1098u0A = InterfaceC1098u0.a();
            if (interfaceC1098u0A != null) {
                interfaceC1098u0A.I1(fFloatValue, 19);
                return;
            }
            return;
        }
        InterfaceC1098u0 interfaceC1098u0A2 = InterfaceC1098u0.a();
        if (interfaceC1098u0A2 != null) {
            interfaceC1098u0A2.I1(f10, 19);
        }
        if (this.b) {
            com.android.camera.data.data.j.E0(0.0f);
            a4.c.impl().ifPresent(new A.r(21));
        }
    }
}
