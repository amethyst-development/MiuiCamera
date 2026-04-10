package ai;

import miuix.animation.physics.DynamicAnimation;

/* JADX INFO: loaded from: classes6.dex */
public final class d implements DynamicAnimation.OnAnimationUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1205c f10920a;

    public d(C1205c c1205c) {
        this.f10920a = c1205c;
    }

    @Override // miuix.animation.physics.DynamicAnimation.OnAnimationUpdateListener
    public final void onAnimationUpdate(DynamicAnimation dynamicAnimation, float f10, float f11) {
        this.f10920a.f10905g.invalidateSelf();
    }
}
