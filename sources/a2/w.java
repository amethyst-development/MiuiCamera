package a2;

import A3.Z1;
import V3.InterfaceC1098u0;
import android.animation.Animator;
import com.android.camera.fragment.dual.FragmentZoomToggle;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.xiaomi.camera.base.ui.fragments.BaseFragmentV2;

/* JADX INFO: loaded from: classes2.dex */
public final class w implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f10693a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ FragmentZoomToggle f10694c;

    /* JADX DEBUG: Incorrect args count in method signature: ()V */
    public w(FragmentZoomToggle fragmentZoomToggle, float f10, boolean z4) {
        this.f10694c = fragmentZoomToggle;
        this.f10693a = f10;
        this.b = z4;
    }

    @Override // android.animation.Animator.AnimatorListener
    @JacocoForceIgnore
    public final void onAnimationCancel(Animator animator) {
        FragmentZoomToggle fragmentZoomToggle = this.f10694c;
        fragmentZoomToggle.getClass();
        FragmentZoomToggle.Yf(false);
        if (this.b) {
            com.android.camera.data.data.j.E0(0.0f);
            a4.c.impl().ifPresent(new A.r(21));
            fragmentZoomToggle.e = this.f10693a;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        FragmentZoomToggle fragmentZoomToggle = this.f10694c;
        fragmentZoomToggle.getClass();
        FragmentZoomToggle.Yf(false);
        if (this.b) {
            com.android.camera.data.data.j.E0(0.0f);
            a4.c.impl().ifPresent(new A.r(21));
            fragmentZoomToggle.e = this.f10693a;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    @JacocoForceIgnore
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        FragmentZoomToggle fragmentZoomToggle = this.f10694c;
        Log.d(((BaseFragmentV2) fragmentZoomToggle).TAG, "Start Zoom Animator", new Object[0]);
        FragmentZoomToggle.Yf(true);
        InterfaceC1098u0 interfaceC1098u0A = InterfaceC1098u0.a();
        float f10 = this.f10693a;
        if (interfaceC1098u0A != null) {
            interfaceC1098u0A.D(f10);
        }
        if (this.b && fragmentZoomToggle.isAdded()) {
            a4.c.impl().ifPresent(new Z1(f10, 2));
        }
    }
}
