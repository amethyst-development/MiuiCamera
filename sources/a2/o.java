package a2;

import A3.Y1;
import V3.InterfaceC1098u0;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.android.camera.fragment.dual.FragmentZoomPanel;
import com.android.camera.log.Log;
import com.android.camera.ui.zoom.ZoomRatioToggleView;
import com.xiaomi.camera.base.ui.fragments.BaseFragmentV2;
import java.util.Optional;

/* JADX INFO: loaded from: classes2.dex */
public final class o extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10680a;
    public final /* synthetic */ float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f10681c;

    public /* synthetic */ o(Object obj, float f10, int i10) {
        this.f10680a = i10;
        this.f10681c = obj;
        this.b = f10;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        switch (this.f10680a) {
            case 0:
                super.onAnimationCancel(animator);
                FragmentZoomPanel fragmentZoomPanel = (FragmentZoomPanel) this.f10681c;
                fragmentZoomPanel.f14113q.removeAllListeners();
                com.android.camera.data.data.j.E0(0.0f);
                a4.c.impl().ifPresent(new A.r(21));
                fragmentZoomPanel.onTouchUpState(19);
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f10680a) {
            case 0:
                super.onAnimationEnd(animator);
                FragmentZoomPanel fragmentZoomPanel = (FragmentZoomPanel) this.f10681c;
                fragmentZoomPanel.getClass();
                InterfaceC1098u0 interfaceC1098u0A = InterfaceC1098u0.a();
                if (interfaceC1098u0A != null) {
                    interfaceC1098u0A.I1(this.b, 19);
                }
                com.android.camera.data.data.j.E0(0.0f);
                a4.c.impl().ifPresent(new A.r(21));
                fragmentZoomPanel.onTouchUpState(19);
                break;
            default:
                ((ZoomRatioToggleView) this.f10681c).setZoomSelectedViewPosition(this.b);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        switch (this.f10680a) {
            case 0:
                Log.d(((BaseFragmentV2) ((FragmentZoomPanel) this.f10681c)).TAG, "Start Zoom Process Animator", new Object[0]);
                Optional<a4.c> optionalImpl = a4.c.impl();
                float f10 = this.b;
                optionalImpl.ifPresent(new Y1(f10, 1));
                InterfaceC1098u0 interfaceC1098u0A = InterfaceC1098u0.a();
                if (interfaceC1098u0A != null) {
                    interfaceC1098u0A.D(f10);
                }
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
