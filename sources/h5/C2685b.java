package h5;

import android.animation.Animator;
import androidx.annotation.NonNull;
import com.android.camera.jacoco.JacocoForceIgnore;

/* JADX INFO: renamed from: h5.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2685b implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22336a;
    public final /* synthetic */ C2684a b;

    /* JADX DEBUG: Incorrect args count in method signature: ()V */
    public C2685b(C2684a c2684a, int i10) {
        this.b = c2684a;
        this.f22336a = i10;
    }

    @Override // android.animation.Animator.AnimatorListener
    @JacocoForceIgnore
    public final void onAnimationCancel(@NonNull Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(@NonNull Animator animator) {
        C2684a c2684a = this.b;
        c2684a.e = !c2684a.e;
        c2684a.b(this.f22336a, 0.0f, false);
    }

    @Override // android.animation.Animator.AnimatorListener
    @JacocoForceIgnore
    public final void onAnimationRepeat(@NonNull Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(@NonNull Animator animator) {
    }
}
