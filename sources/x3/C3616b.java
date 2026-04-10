package x3;

import V3.M;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.util.Size;
import com.airbnb.lottie.LottieAnimationView;
import com.android.camera.module.L;
import e0.q;
import m3.j;
import s0.C3290b;

/* JADX INFO: renamed from: x3.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3616b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LottieAnimationView f29994a;
    public RectF b;
    public Size d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RectF f29995c = new RectF();
    public boolean e = true;

    /* JADX INFO: renamed from: x3.b$a */
    public class a implements ValueAnimator.AnimatorUpdateListener {
        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            if (valueAnimator.isRunning()) {
                M.impl().ifPresent(new j(valueAnimator, 2));
            }
        }
    }

    /* JADX INFO: renamed from: x3.b$b, reason: collision with other inner class name */
    public class C0445b implements Animator.AnimatorListener {
        public C0445b() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            C3616b.this.f29994a.setVisibility(8);
            q qVarF = Z.a.f();
            qVarF.f();
            qVarF.m("face_beauty_anim_played", true);
            qVarF.b();
            M.impl().ifPresent(new C3615a(0));
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            M.impl().ifPresent(new C3617c(0));
        }
    }

    public C3616b(LottieAnimationView lottieAnimationView) {
        this.f29994a = lottieAnimationView;
        lottieAnimationView.addAnimatorUpdateListener(new a());
        lottieAnimationView.addAnimatorListener(new C0445b());
    }

    public static boolean a() {
        return !Z.a.f().J() && (L.c() || com.android.camera.data.data.j.A()) && (Z.a.f().K() || C3290b.Z());
    }
}
