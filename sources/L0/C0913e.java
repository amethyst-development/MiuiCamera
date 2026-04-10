package L0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: L0.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0913e extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0914f f4579a;

    public C0913e(C0914f c0914f) {
        this.f4579a = c0914f;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(@NonNull Animator animator, boolean z4) {
        super.onAnimationEnd(animator, z4);
        this.f4579a.f4582f = false;
        if (z4) {
            ((ValueAnimator) animator).removeAllUpdateListeners();
            animator.removeAllListeners();
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(@NonNull Animator animator, boolean z4) {
        super.onAnimationStart(animator, z4);
        this.f4579a.f4582f = true;
    }
}
