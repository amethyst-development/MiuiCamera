package c3;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.android.camera.ActivityBase;
import com.android.camera.data.data.j;
import com.android.camera.fragment.zoomring.FragmentZoomRing;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.module.J;
import com.xiaomi.camera.base.ui.fragments.BaseFragmentV2;

/* JADX INFO: renamed from: c3.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1421e extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f11655a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f11656c;
    public final /* synthetic */ float d;
    public final /* synthetic */ FragmentZoomRing e;

    public C1421e(FragmentZoomRing fragmentZoomRing, float f10, int i10, int i11, float f11) {
        this.e = fragmentZoomRing;
        this.f11655a = f10;
        this.b = i10;
        this.f11656c = i11;
        this.d = f11;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    @JacocoForceIgnore
    public final void onAnimationCancel(Animator animator) {
        super.onAnimationCancel(animator);
        FragmentZoomRing fragmentZoomRing = this.e;
        Log.d(((BaseFragmentV2) fragmentZoomRing).TAG, "onAnimationCancel targetZoomRatio = " + this.d, new Object[0]);
        fragmentZoomRing.d.removeAllListeners();
        FragmentZoomRing.Zc(fragmentZoomRing, true, this.b, this.f11655a, this.f11656c);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        FragmentZoomRing fragmentZoomRing = this.e;
        String str = ((BaseFragmentV2) fragmentZoomRing).TAG;
        StringBuilder sb2 = new StringBuilder("onAnimationEnd targetZoomRatio = ");
        float f10 = this.f11655a;
        sb2.append(f10);
        Log.d(str, sb2.toString(), new Object[0]);
        fragmentZoomRing.d.removeAllListeners();
        FragmentZoomRing.Zc(fragmentZoomRing, false, this.b, f10, this.f11656c);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        ActivityBase activityBase;
        J j10;
        super.onAnimationStart(animator);
        Log.d(((BaseFragmentV2) this.e).TAG, "onAnimationStart targetZoomRatio = " + this.f11655a, new Object[0]);
        FragmentZoomRing fragmentZoomRing = this.e;
        float f10 = this.f11655a;
        if (!fragmentZoomRing.isAdded() || (activityBase = (ActivityBase) fragmentZoomRing.getActivity()) == null || (j10 = activityBase.Si().f18266i) == null) {
            return;
        }
        j.E0(f10);
        j10.getUserEventMgr().updatePreferenceInWorkThread(79, 24);
    }
}
