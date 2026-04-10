package a2;

import A3.Z1;
import V3.InterfaceC1098u0;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.android.camera.fragment.dual.FragmentZoomToggle;
import com.android.camera.log.Log;
import com.xiaomi.camera.base.ui.fragments.BaseFragmentV2;
import f0.k0;

/* JADX INFO: loaded from: classes2.dex */
public final class x extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f10695a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f10696c;
    public final /* synthetic */ int d;
    public final /* synthetic */ k0 e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FragmentZoomToggle f10697f;

    public x(float f10, int i10, FragmentZoomToggle fragmentZoomToggle, k0 k0Var, boolean z4, boolean z7) {
        this.f10697f = fragmentZoomToggle;
        this.f10695a = f10;
        this.b = z4;
        this.f10696c = z7;
        this.d = i10;
        this.e = k0Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        super.onAnimationCancel(animator);
        FragmentZoomToggle fragmentZoomToggle = this.f10697f;
        fragmentZoomToggle.f14129g.removeAllListeners();
        fragmentZoomToggle.onScrollEnd(true, this.f10695a, this.d);
        k0 k0Var = this.e;
        boolean z4 = this.b;
        boolean z7 = this.f10696c;
        FragmentZoomToggle.ud(this.f10695a, this.d, this.f10697f, k0Var, z4, z7);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        FragmentZoomToggle fragmentZoomToggle = this.f10697f;
        fragmentZoomToggle.f14129g.removeAllListeners();
        fragmentZoomToggle.onScrollEnd(false, this.f10695a, this.d);
        k0 k0Var = this.e;
        boolean z4 = this.b;
        boolean z7 = this.f10696c;
        FragmentZoomToggle.ud(this.f10695a, this.d, this.f10697f, k0Var, z4, z7);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        FragmentZoomToggle fragmentZoomToggle = this.f10697f;
        Log.d(((BaseFragmentV2) fragmentZoomToggle).TAG, "Start Zoom Process Animator", new Object[0]);
        boolean zIsAdded = fragmentZoomToggle.isAdded();
        float f10 = this.f10695a;
        if (zIsAdded) {
            a4.c.impl().ifPresent(new Z1(f10, 2));
        }
        InterfaceC1098u0 interfaceC1098u0A = InterfaceC1098u0.a();
        if (interfaceC1098u0A != null) {
            interfaceC1098u0A.D(f10);
        }
        if (this.b) {
            fragmentZoomToggle.f14127c.setSuppressedZoomRatio(f10);
            FragmentZoomToggle.Yf(true);
        }
        if (this.f10696c && this.d == 16) {
            FragmentZoomToggle.Yf(true);
        }
    }
}
