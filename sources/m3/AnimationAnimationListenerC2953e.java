package m3;

import android.view.ViewGroupOverlay;
import android.view.animation.Animation;

/* JADX INFO: renamed from: m3.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class AnimationAnimationListenerC2953e implements Animation.AnimationListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ViewGroupOverlay f24030a;

    public AnimationAnimationListenerC2953e(ViewGroupOverlay viewGroupOverlay) {
        this.f24030a = viewGroupOverlay;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        this.f24030a.clear();
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
    }
}
