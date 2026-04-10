package c3;

import A3.W;
import V3.InterfaceC1098u0;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.android.camera.fragment.zoomring.FragmentZoomRing;
import com.android.camera.ui.FaceView;
import com.android.camera.ui.ToggleSwitch;

/* JADX INFO: renamed from: c3.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1420d extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11654a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C1420d(Object obj, int i10) {
        this.f11654a = i10;
        this.b = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        switch (this.f11654a) {
            case 0:
                ((FragmentZoomRing) this.b).getClass();
                InterfaceC1098u0.impl().ifPresent(new W(false, 4));
                break;
            case 1:
                FaceView faceView = (FaceView) this.b;
                faceView.f16160t.setAlpha(0);
                faceView.f16161u.setAlpha(0);
                faceView.invalidate();
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        switch (this.f11654a) {
            case 0:
                ((FragmentZoomRing) this.b).getClass();
                InterfaceC1098u0.impl().ifPresent(new W(false, 4));
                break;
            case 1:
            default:
                super.onAnimationEnd(animator);
                break;
            case 2:
                super.onAnimationEnd(animator);
                ((ToggleSwitch) this.b).f16674q = false;
                break;
            case 3:
                super.onAnimationEnd(animator);
                t2.d dVar = (t2.d) this.b;
                dVar.f28484x.f();
                dVar.f28480V.start();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        switch (this.f11654a) {
            case 0:
                ((FragmentZoomRing) this.b).getClass();
                InterfaceC1098u0.impl().ifPresent(new W(true, 4));
                break;
            case 1:
                FaceView faceView = (FaceView) this.b;
                faceView.f16156p = faceView.getFaces();
                break;
            case 2:
                super.onAnimationStart(animator);
                ((ToggleSwitch) this.b).f16674q = true;
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
