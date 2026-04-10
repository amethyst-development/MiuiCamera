package k5;

import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes2.dex */
public final class g implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f23260a;

    public g(h hVar) {
        this.f23260a = hVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        h hVar = this.f23260a;
        hVar.f23261a.n(fFloatValue);
        hVar.b.n(fFloatValue);
        hVar.invalidateSelf();
    }
}
