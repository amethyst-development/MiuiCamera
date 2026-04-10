package t2;

import A.W;
import Xb.I;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import c3.C1420d;
import com.airbnb.lottie.LottieAnimationView;
import com.android.camera.R;
import com.android.camera.fragment.presentation.LinearGradientSlideView;
import com.android.camera.log.Log;
import com.android.camera.ui.C1581l;
import kotlin.jvm.internal.l;
import m.C2938j;

/* JADX INFO: loaded from: classes2.dex */
public final class d extends i {

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public ValueAnimator f28480V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public int f28481W;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public TextView f28482u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public LottieAnimationView f28483w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public C2938j f28484x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public ValueAnimator f28485y;

    public class a implements Animator.AnimatorListener {
        public a() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(@NonNull Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(@NonNull Animator animator) {
            d dVar = d.this;
            int i10 = dVar.f28481W;
            if (i10 != 1) {
                if (i10 != 2 || dVar.f28504n || Z.a.f().g("pref_camera_flip_selfie_right_slide_success_once", false)) {
                    return;
                }
                dVar.f28499i.f();
                return;
            }
            if (dVar.f28480V == null) {
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                dVar.f28480V = valueAnimatorOfFloat;
                valueAnimatorOfFloat.setDuration(250L).addUpdateListener(new Nc.d(dVar, 2));
            }
            if (dVar.f28485y == null) {
                ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                dVar.f28485y = valueAnimatorOfFloat2;
                valueAnimatorOfFloat2.setDuration(250L).addUpdateListener(new C1581l(dVar, 2));
                dVar.f28485y.addListener(new C1420d(dVar, 3));
            }
            dVar.f28485y.start();
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(@NonNull Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(@NonNull Animator animator) {
            d.this.f28481W++;
        }
    }

    @Override // t2.i
    public final String a() {
        return "FlipTipPresentation";
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x010e  */
    @Override // t2.i, android.app.Dialog, android.view.Window.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean dispatchTouchEvent(@NonNull MotionEvent motionEvent) {
        ValueAnimator valueAnimator = this.f28503m;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            return false;
        }
        LinearGradientSlideView linearGradientSlideView = this.f28507q;
        LinearLayout linearLayout = this.f28500j;
        int x2 = (int) motionEvent.getX();
        int y10 = (int) motionEvent.getY();
        l.f(linearLayout, "<this>");
        linearGradientSlideView.a(motionEvent, I.a(linearLayout).contains(x2, y10), g(motionEvent), this.f28502l);
        int x6 = (int) motionEvent.getX();
        int action = motionEvent.getAction();
        if (action == 0) {
            LinearLayout linearLayout2 = this.f28500j;
            int x10 = (int) motionEvent.getX();
            int y11 = (int) motionEvent.getY();
            l.f(linearLayout2, "<this>");
            if (!I.a(linearLayout2).contains(x10, y11)) {
                return false;
            }
            this.f28502l = true;
            this.f28505o = x6;
        } else if (action == 1) {
            this.f28502l = false;
            if (this.f28498h.getRight() < this.f28501k.getRight() + this.f28509s) {
                b();
                return false;
            }
            d();
            i(-1);
        } else if (action != 2) {
            if (action != 3) {
                return false;
            }
            this.f28502l = false;
            if (this.f28498h.getRight() < this.f28501k.getRight() + this.f28509s) {
            }
        } else {
            if (!this.f28502l || !g(motionEvent)) {
                this.f28505o = x6;
                return false;
            }
            int i10 = x6 - this.f28505o;
            int left = this.f28498h.getLeft() + i10;
            int i11 = this.f28508r;
            if (left <= i11) {
                int left2 = i11 - this.f28498h.getLeft();
                LottieAnimationView lottieAnimationView = this.f28498h;
                lottieAnimationView.layout(lottieAnimationView.getLeft() + left2, this.f28498h.getTop(), this.f28498h.getRight() + left2, this.f28498h.getBottom());
                this.f28505o = x6;
                return false;
            }
            if (this.f28498h.getLeft() + i10 >= this.f28501k.getRight() + this.f28509s) {
                int right = (this.f28501k.getRight() + this.f28509s) - this.f28498h.getLeft();
                LottieAnimationView lottieAnimationView2 = this.f28498h;
                lottieAnimationView2.layout(lottieAnimationView2.getLeft() + right, this.f28498h.getTop(), this.f28498h.getRight() + right, this.f28498h.getBottom());
                this.f28505o = x6;
                LinearGradientSlideView linearGradientSlideView2 = this.f28507q;
                linearGradientSlideView2.f14523i = linearGradientSlideView2.b;
                return false;
            }
            LottieAnimationView lottieAnimationView3 = this.f28498h;
            lottieAnimationView3.layout(lottieAnimationView3.getLeft() + i10, this.f28498h.getTop(), this.f28498h.getRight() + i10, this.f28498h.getBottom());
            this.f28505o = x6;
            this.f28504n = true;
            i(i10);
        }
        return true;
    }

    @Override // t2.i
    public final void e() {
        super.e();
        this.f28484x.f();
    }

    public final boolean g(MotionEvent motionEvent) {
        Rect rect = new Rect();
        this.f28500j.getGlobalVisibleRect(rect);
        return motionEvent.getX() >= ((float) rect.left) && motionEvent.getX() <= ((float) rect.right);
    }

    public final void h(int i10) {
        Resources resources = getResources();
        miuix.autodensity.h hVarA = miuix.autodensity.e.c().a();
        miuix.autodensity.d dVar = hVarA == null ? null : hVarA.f25613o;
        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        Configuration configuration = resources.getConfiguration();
        int i11 = dVar.d;
        configuration.densityDpi = i11;
        displayMetrics.densityDpi = i11;
        displayMetrics.scaledDensity = dVar.f26595f;
        displayMetrics.density = dVar.e;
        configuration.fontScale = dVar.f26596g;
        try {
            Ci.a.e(Bitmap.class, null, "setDefaultDensity", new Class[]{Integer.TYPE}, Integer.valueOf(dVar.f26594c));
        } catch (Exception e) {
            Log.e("ViewUtil", W.d(e, "reflect exception: "), new Object[0]);
        }
        this.f28509s = getResources().getDimensionPixelSize(R.dimen.bvx);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f28483w.getLayoutParams();
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f28482u.getLayoutParams();
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.f28500j.getLayoutParams();
        if (i10 < 160) {
            layoutParams.topMargin = getResources().getDimensionPixelSize(R.dimen.bw0);
            layoutParams2.topMargin = getResources().getDimensionPixelSize(R.dimen.bw6);
        } else {
            layoutParams.topMargin = getResources().getDimensionPixelSize(R.dimen.bw1);
            layoutParams.height = getResources().getDimensionPixelSize(R.dimen.bw2);
            layoutParams2.topMargin = getResources().getDimensionPixelSize(R.dimen.bw7);
            layoutParams3.topMargin = getResources().getDimensionPixelSize(R.dimen.bw9);
        }
        this.f28483w.setLayoutParams(layoutParams);
        this.f28482u.setLayoutParams(layoutParams2);
    }

    public final void i(int i10) {
        if (i10 > 0) {
            this.f28501k.setAlpha(0.7f);
            this.f28506p = 0.7f;
        } else if (i10 >= 0) {
            this.f28501k.setAlpha(this.f28506p);
        } else {
            this.f28501k.setAlpha(1.0f);
            this.f28506p = 1.0f;
        }
    }

    @Override // t2.i, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.e8m);
        this.f28501k = (TextView) findViewById(R.id.slide_text);
        this.f28482u = (TextView) findViewById(R.id.selfie_text);
        this.f28501k.setText(getContext().getApplicationContext().getString(R.string.fl_));
        this.f28482u.setText(getContext().getApplicationContext().getString(R.string.fla));
        LottieAnimationView lottieAnimationView = (LottieAnimationView) findViewById(R.id.lottie_view);
        this.f28483w = lottieAnimationView;
        C2938j c2938j = this.f28484x;
        lottieAnimationView.setImageDrawable(c2938j);
        this.f28507q = (LinearGradientSlideView) findViewById(R.id.slide_mask);
        this.f28500j = (LinearLayout) findViewById(R.id.arrow_root);
        c2938j.f23928c.addListener(new a());
        LottieAnimationView lottieAnimationView2 = (LottieAnimationView) findViewById(R.id.arrow);
        this.f28498h = lottieAnimationView2;
        lottieAnimationView2.setImageDrawable(this.f28499i);
        this.f28508r = getResources().getDimensionPixelSize(R.dimen.bw_);
        h(180);
    }

    @Override // t2.i, android.app.Presentation, android.app.Dialog
    public final void show() {
        super.show();
        this.f28481W = 0;
        this.f28504n = false;
        this.f28498h.setImageAlpha(255);
        this.f28501k.setAlpha(1.0f);
    }
}
