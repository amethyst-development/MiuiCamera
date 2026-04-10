package o3;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import com.android.camera.log.Log;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f27075a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f27076c;
    public final float d;
    public final long e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f27077f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Ui.g f27078g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public AnimatorListenerAdapter f27079h;

    public class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ View f27080a;

        public a(View view) {
            this.f27080a = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            Log.d("FeatureUIAnimator", "onAnimationCancel: ", new Object[0]);
            k kVar = k.this;
            kVar.getClass();
            View view = this.f27080a;
            view.setTranslationX(0.0f);
            view.setTranslationY(kVar.b);
            view.setAlpha(kVar.d);
            kVar.getClass();
            view.setScaleX(1.0f);
            kVar.getClass();
            view.setScaleY(1.0f);
            kVar.getClass();
            view.setRotationX(0.0f);
            kVar.getClass();
            view.setRotationY(0.0f);
            AnimatorListenerAdapter animatorListenerAdapter = kVar.f27079h;
            if (animatorListenerAdapter != null) {
                animatorListenerAdapter.onAnimationCancel(animator);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            k kVar = k.this;
            int i10 = kVar.f27077f;
            View view = this.f27080a;
            view.setVisibility(i10);
            view.setTranslationX(0.0f);
            view.setTranslationY(0.0f);
            view.setAlpha(1.0f);
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
            view.setRotationX(0.0f);
            view.setRotationY(0.0f);
            view.setClickable(false);
            AnimatorListenerAdapter animatorListenerAdapter = kVar.f27079h;
            if (animatorListenerAdapter != null) {
                animatorListenerAdapter.onAnimationEnd(animator);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            View view = this.f27080a;
            view.setClickable(true);
            k kVar = k.this;
            if (kVar.f27077f == 0) {
                view.setAlpha(kVar.f27076c);
                view.setVisibility(0);
            }
            AnimatorListenerAdapter animatorListenerAdapter = kVar.f27079h;
            if (animatorListenerAdapter != null) {
                animatorListenerAdapter.onAnimationStart(animator);
            }
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f27081a;
        public float b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f27082c;
        public float d;
        public long e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f27083f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public Ui.g f27084g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public AnimatorListenerAdapter f27085h;
    }

    public k(b bVar) {
        this.f27075a = bVar.f27081a;
        this.b = bVar.b;
        this.f27076c = bVar.f27082c;
        this.d = bVar.d;
        this.e = bVar.e;
        this.f27077f = bVar.f27083f;
        this.f27078g = bVar.f27084g;
        this.f27079h = bVar.f27085h;
    }

    public final void a(View... viewArr) {
        Arrays.stream(viewArr).forEach(new l4.w(this, 2));
    }
}
