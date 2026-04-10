package Ji;

import Ji.b;
import miuix.animation.physics.DynamicAnimation;

/* JADX INFO: loaded from: classes6.dex */
public final class c implements DynamicAnimation.OnAnimationEndListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b.d f4175a;

    public c(b.d dVar) {
        this.f4175a = dVar;
    }

    @Override // miuix.animation.physics.DynamicAnimation.OnAnimationEndListener
    public final void onAnimationEnd(DynamicAnimation dynamicAnimation, boolean z4, float f10, float f11) {
        this.f4175a.run();
    }
}
