package O1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.android.camera.ActivityBase;
import com.android.camera.features.mode.street.ui.BaseFragmentStreetZoomRing;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.module.J;
import com.xiaomi.camera.base.ui.fragments.BaseFragmentV2;

/* JADX INFO: loaded from: classes2.dex */
public final class q extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f5952a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f5953c;
    public final /* synthetic */ float d;
    public final /* synthetic */ BaseFragmentStreetZoomRing e;

    public q(BaseFragmentStreetZoomRing baseFragmentStreetZoomRing, float f10, int i10, int i11, float f11) {
        this.e = baseFragmentStreetZoomRing;
        this.f5952a = f10;
        this.b = i10;
        this.f5953c = i11;
        this.d = f11;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    @JacocoForceIgnore
    public final void onAnimationCancel(Animator animator) {
        super.onAnimationCancel(animator);
        BaseFragmentStreetZoomRing baseFragmentStreetZoomRing = this.e;
        Log.d(((BaseFragmentV2) baseFragmentStreetZoomRing).TAG, "onAnimationCancel targetZoomRatio = " + this.d, new Object[0]);
        baseFragmentStreetZoomRing.e.removeAllListeners();
        baseFragmentStreetZoomRing.Td(this.f5952a, this.b, this.f5953c, true);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        BaseFragmentStreetZoomRing baseFragmentStreetZoomRing = this.e;
        String str = ((BaseFragmentV2) baseFragmentStreetZoomRing).TAG;
        StringBuilder sb2 = new StringBuilder("onAnimationEnd targetZoomRatio = ");
        float f10 = this.f5952a;
        sb2.append(f10);
        Log.d(str, sb2.toString(), new Object[0]);
        baseFragmentStreetZoomRing.e.removeAllListeners();
        baseFragmentStreetZoomRing.Td(f10, this.b, this.f5953c, false);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        ActivityBase activityBase;
        J j10;
        super.onAnimationStart(animator);
        Log.d(((BaseFragmentV2) this.e).TAG, "onAnimationStart targetZoomRatio = " + this.f5952a, new Object[0]);
        BaseFragmentStreetZoomRing baseFragmentStreetZoomRing = this.e;
        float f10 = this.f5952a;
        if (!baseFragmentStreetZoomRing.isAdded() || (activityBase = (ActivityBase) baseFragmentStreetZoomRing.getActivity()) == null || (j10 = activityBase.Si().f18266i) == null) {
            return;
        }
        com.android.camera.data.data.j.E0(f10);
        j10.getUserEventMgr().updatePreferenceInWorkThread(79, 24);
    }
}
