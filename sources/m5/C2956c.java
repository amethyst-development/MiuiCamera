package m5;

import android.animation.ValueAnimator;

/* JADX INFO: renamed from: m5.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2956c implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C2958e f24081a;

    public C2956c(C2958e c2958e) {
        this.f24081a = c2958e;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        C2958e c2958e = this.f24081a;
        c2958e.f24088g.o(((Float) valueAnimator.getAnimatedValue()).floatValue());
        c2958e.invalidateSelf();
    }
}
