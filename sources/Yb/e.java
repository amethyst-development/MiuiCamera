package Yb;

import Ui.j;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes5.dex */
public final class e {
    public static final ValueAnimator a(View view) {
        return c(new a(0L, (j) null, new View[]{view}, 7), true);
    }

    public static final boolean b(Animator animator) {
        return animator != null && animator.isStarted();
    }

    public static final ValueAnimator c(a aVar, boolean z4) {
        float f10 = 1.0f;
        float f11 = 0.0f;
        if (z4) {
            f11 = 1.0f;
            f10 = 0.0f;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f10, f11);
        valueAnimatorOfFloat.addUpdateListener(new c(aVar, 0));
        valueAnimatorOfFloat.addListener(new f(aVar, z4));
        Interpolator interpolator = aVar.b;
        if (interpolator != null) {
            valueAnimatorOfFloat.setInterpolator(interpolator);
        }
        long j10 = aVar.f10298a;
        if (j10 > 0) {
            valueAnimatorOfFloat.setDuration(j10);
        }
        valueAnimatorOfFloat.start();
        return valueAnimatorOfFloat;
    }
}
