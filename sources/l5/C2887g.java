package l5;

import android.animation.Animator;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: l5.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2887g implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f23692a;
    public final /* synthetic */ C2882b b;

    /* JADX DEBUG: Incorrect args count in method signature: ()V */
    public C2887g(C2882b c2882b, boolean z4) {
        this.b = c2882b;
        this.f23692a = z4;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(@NonNull Animator animator) {
        C2882b c2882b = this.b;
        if (this.f23692a) {
            c2882b.d.e(255);
            c2882b.f23658f.p(255);
        } else {
            c2882b.d.e(77);
            c2882b.f23658f.p(77);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(@NonNull Animator animator) {
        C2882b c2882b = this.b;
        if (this.f23692a) {
            c2882b.d.e(255);
            c2882b.f23658f.p(255);
        } else {
            c2882b.d.e(77);
            c2882b.f23658f.p(77);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(@NonNull Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(@NonNull Animator animator) {
    }
}
