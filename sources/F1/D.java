package F1;

import android.animation.Animator;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
public final class D implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ E f2556a;

    public D(E e) {
        this.f2556a = e;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(@NonNull Animator animator) {
        E e = this.f2556a;
        e.f2581x.setVisibility(8);
        e.f2561a.setVisibility(8);
        e.f2561a.setText("");
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(@NonNull Animator animator) {
        E e = this.f2556a;
        e.i(false);
        G1.l lVar = e.f2560D;
        if (lVar != null) {
            lVar.j();
        }
        e.f2581x.setVisibility(8);
        e.f2561a.setVisibility(8);
        e.f2561a.setText("");
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(@NonNull Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(@NonNull Animator animator) {
    }
}
