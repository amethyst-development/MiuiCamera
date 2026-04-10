package k5;

import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes2.dex */
public final class e implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f23258a;

    public e(h hVar) {
        this.f23258a = hVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        h hVar = this.f23258a;
        hVar.f23261a.f22354m = fFloatValue;
        hVar.b.f22354m = fFloatValue;
        hVar.invalidateSelf();
    }
}
