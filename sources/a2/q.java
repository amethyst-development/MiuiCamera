package a2;

import A3.Y1;
import V3.InterfaceC1098u0;
import android.animation.Animator;
import com.android.camera.fragment.dual.FragmentZoomPanel;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.xiaomi.camera.base.ui.fragments.BaseFragmentV2;

/* JADX INFO: loaded from: classes2.dex */
public final class q implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f10684a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ FragmentZoomPanel f10685c;

    /* JADX DEBUG: Incorrect args count in method signature: ()V */
    public q(FragmentZoomPanel fragmentZoomPanel, float f10, boolean z4) {
        this.f10685c = fragmentZoomPanel;
        this.f10684a = f10;
        this.b = z4;
    }

    @Override // android.animation.Animator.AnimatorListener
    @JacocoForceIgnore
    public final void onAnimationCancel(Animator animator) {
        FragmentZoomPanel fragmentZoomPanel = this.f10685c;
        fragmentZoomPanel.getClass();
        InterfaceC1098u0 interfaceC1098u0A = InterfaceC1098u0.a();
        if (interfaceC1098u0A != null) {
            interfaceC1098u0A.da(false);
        }
        if (this.b) {
            com.android.camera.data.data.j.E0(0.0f);
            a4.c.impl().ifPresent(new A.r(21));
            fragmentZoomPanel.f14110n = this.f10684a;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        FragmentZoomPanel fragmentZoomPanel = this.f10685c;
        fragmentZoomPanel.getClass();
        InterfaceC1098u0 interfaceC1098u0A = InterfaceC1098u0.a();
        if (interfaceC1098u0A != null) {
            interfaceC1098u0A.da(false);
        }
        if (this.b) {
            com.android.camera.data.data.j.E0(0.0f);
            a4.c.impl().ifPresent(new A.r(21));
            fragmentZoomPanel.f14110n = this.f10684a;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    @JacocoForceIgnore
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        Log.d(((BaseFragmentV2) this.f10685c).TAG, "Start Zoom Animator", new Object[0]);
        InterfaceC1098u0 interfaceC1098u0A = InterfaceC1098u0.a();
        if (interfaceC1098u0A != null) {
            interfaceC1098u0A.da(true);
        }
        InterfaceC1098u0 interfaceC1098u0A2 = InterfaceC1098u0.a();
        float f10 = this.f10684a;
        if (interfaceC1098u0A2 != null) {
            interfaceC1098u0A2.D(f10);
        }
        if (this.b) {
            a4.c.impl().ifPresent(new Y1(f10, 1));
        }
    }
}
