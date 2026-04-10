package t2;

import A.B2;
import Xb.I;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.app.Presentation;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.AlignmentSpan;
import android.text.style.TextAppearanceSpan;
import android.view.Display;
import android.view.MotionEvent;
import android.view.WindowManager;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.airbnb.lottie.LottieAnimationView;
import com.android.camera.ActivityBase;
import com.android.camera.R;
import com.android.camera.fragment.presentation.LinearGradientSlideView;
import com.android.camera.log.Log;
import com.google.android.material.internal.ViewUtils;
import com.xiaomi.camera.basic.Global;
import e0.q;
import g1.C2622c;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.l;
import m.C2933e;
import m.C2938j;

/* JADX INFO: loaded from: classes2.dex */
public class i extends Presentation {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f28494a;
    public TextView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public LottieAnimationView f28495c;
    public FrameLayout d;
    public final C2938j e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public LinearLayout f28496f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ValueAnimator f28497g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public LottieAnimationView f28498h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public C2938j f28499i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public LinearLayout f28500j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public TextView f28501k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f28502l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ValueAnimator f28503m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f28504n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f28505o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f28506p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public LinearGradientSlideView f28507q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f28508r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f28509s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public ValueAnimator f28510t;

    public class a implements Animator.AnimatorListener {
        public a() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            Log.d(i.this.f28494a, "onAnimationCancel", new Object[0]);
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            int i10 = 2;
            i iVar = i.this;
            Log.d(iVar.f28494a, "onAnimationEnd", new Object[0]);
            if (Q1.e.c().d() && !iVar.f28504n && !Z.a.f().g("pref_camera_flip_selfie_right_slide_success_once", false)) {
                iVar.f28499i.f();
                return;
            }
            Log.d(iVar.f28494a, "hideFlatSelfieAnimator", new Object[0]);
            if (iVar.f28497g == null) {
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                iVar.f28497g = valueAnimatorOfFloat;
                valueAnimatorOfFloat.setDuration(200L).addUpdateListener(new C2622c(iVar, i10));
                iVar.f28497g.addListener(new j(iVar));
            }
            iVar.f28497g.start();
            iVar.getWindow().addFlags(8);
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
            Log.d(i.this.f28494a, "onAnimationRepeat", new Object[0]);
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            Log.d(i.this.f28494a, "onAnimationStart", new Object[0]);
        }
    }

    public class b extends AnimatorListenerAdapter {
        public b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            i iVar = i.this;
            Log.d(iVar.f28494a, "onAnimationEnd", new Object[0]);
            iVar.f28498h.setVisibility(8);
            F0.g.c().d();
            G4.a.e("unfold_selfie_cancel", null, "slide", "none");
            iVar.f28507q.b();
            q qVarF = Z.a.f();
            qVarF.f();
            qVarF.m("pref_camera_flip_selfie_right_slide_success_once", true);
            qVarF.b();
        }
    }

    public class c extends PathInterpolator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f28513a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(int i10) {
            super(0.33f, 1.0f, 0.68f, 1.0f);
            this.f28513a = i10;
        }

        @Override // android.view.animation.PathInterpolator, android.animation.TimeInterpolator
        public final float getInterpolation(float f10) {
            float interpolation = super.getInterpolation(f10);
            i iVar = i.this;
            LottieAnimationView lottieAnimationView = iVar.f28498h;
            int i10 = iVar.f28508r;
            int i11 = this.f28513a;
            float f11 = 1.0f - interpolation;
            lottieAnimationView.layout(((int) ((i11 - i10) * f11)) + i10, lottieAnimationView.getTop(), iVar.f28498h.getWidth() + ((int) ((i11 - iVar.f28508r) * f11)) + iVar.f28508r, iVar.f28498h.getBottom());
            return interpolation;
        }
    }

    public i(ActivityBase activityBase, Display display) {
        super(activityBase, display);
        this.f28494a = a();
        this.f28504n = false;
        this.f28506p = 1.0f;
        getWindow().getDecorView().setSystemUiVisibility(ViewUtils.EDGE_TO_EDGE_FLAGS);
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        attributes.layoutInDisplayCutoutMode = 1;
        getWindow().setAttributes(attributes);
        getWindow().addFlags(8);
        C2938j c2938j = new C2938j();
        this.e = c2938j;
        this.f28499i = new C2938j();
        if (Q1.e.c().d()) {
            c2938j.i(C2933e.d(Global.getApplication().getApplicationContext(), R.raw.flat_selfie_in2out).f23988a);
            this.f28499i.i(C2933e.d(Global.getApplication().getApplicationContext(), R.raw.flip_arrow).f23988a);
        } else {
            c2938j.i(C2933e.d(Global.getApplication().getApplicationContext(), R.raw.flat_selfie_out2in).f23988a);
        }
        c2938j.u(0.3f);
        c2938j.t(1);
    }

    public String a() {
        return "TipPresentation";
    }

    public final void b() {
        Log.d(this.f28494a, "hideArrowAnimator", new Object[0]);
        if (this.f28503m == null) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.f28503m = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setDuration(300L).addUpdateListener(new Yb.c(this, 1));
            this.f28503m.addListener(new b());
        }
        this.f28503m.start();
    }

    public final boolean c(MotionEvent motionEvent) {
        Rect rect = new Rect();
        this.f28500j.getGlobalVisibleRect(rect);
        int i10 = F0.g.c().b;
        if (i10 != 0) {
            if (i10 != 90) {
                if (i10 != 180) {
                    if (i10 != 270) {
                        return false;
                    }
                }
            }
            return motionEvent.getY() >= ((float) rect.top) && motionEvent.getY() <= ((float) rect.bottom);
        }
        return motionEvent.getX() >= ((float) rect.left) && motionEvent.getX() <= ((float) rect.right);
    }

    public final void d() {
        if (Q1.e.c().d()) {
            int left = this.f28498h.getLeft();
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.f28510t = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setDuration(200L);
            this.f28510t.setInterpolator(new c(left));
            this.f28510t.start();
            this.f28507q.b();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x013e  */
    @Override // android.app.Dialog, android.view.Window.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean dispatchTouchEvent(@NonNull MotionEvent motionEvent) {
        float x2;
        int i10;
        int action;
        float x6;
        ValueAnimator valueAnimator = this.f28503m;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            return false;
        }
        LinearGradientSlideView linearGradientSlideView = this.f28507q;
        LinearLayout linearLayout = this.f28500j;
        int x10 = (int) motionEvent.getX();
        int y10 = (int) motionEvent.getY();
        l.f(linearLayout, "<this>");
        linearGradientSlideView.a(motionEvent, I.a(linearLayout).contains(x10, y10), c(motionEvent), this.f28502l);
        int i11 = F0.g.c().b;
        if (i11 == 0) {
            x2 = motionEvent.getX();
        } else {
            if (i11 != 90) {
                if (i11 == 180) {
                    x6 = motionEvent.getX();
                } else {
                    if (i11 != 270) {
                        i10 = 0;
                        action = motionEvent.getAction();
                        if (action == 0) {
                            if (Q1.e.c().d()) {
                                LinearLayout linearLayout2 = this.f28500j;
                                int x11 = (int) motionEvent.getX();
                                int y11 = (int) motionEvent.getY();
                                l.f(linearLayout2, "<this>");
                                if (!I.a(linearLayout2).contains(x11, y11)) {
                                    return false;
                                }
                            }
                            this.f28502l = true;
                            this.f28505o = i10;
                        } else if (action == 1) {
                            this.f28502l = false;
                            if (this.f28498h.getRight() < this.f28501k.getRight() + this.f28509s) {
                                b();
                                return false;
                            }
                            d();
                            f(-1);
                        } else if (action != 2) {
                            if (action != 3) {
                                return false;
                            }
                            this.f28502l = false;
                            if (this.f28498h.getRight() < this.f28501k.getRight() + this.f28509s) {
                            }
                        } else {
                            if (!this.f28502l || !c(motionEvent)) {
                                this.f28505o = i10;
                                return false;
                            }
                            int i12 = i10 - this.f28505o;
                            int left = this.f28498h.getLeft() + i12;
                            int i13 = this.f28508r;
                            if (left <= i13) {
                                int left2 = i13 - this.f28498h.getLeft();
                                LottieAnimationView lottieAnimationView = this.f28498h;
                                lottieAnimationView.layout(lottieAnimationView.getLeft() + left2, this.f28498h.getTop(), this.f28498h.getRight() + left2, this.f28498h.getBottom());
                                this.f28505o = i10;
                                return false;
                            }
                            if (this.f28498h.getLeft() + i12 >= this.f28501k.getRight() + this.f28509s) {
                                int right = (this.f28501k.getRight() + this.f28509s) - this.f28498h.getLeft();
                                LottieAnimationView lottieAnimationView2 = this.f28498h;
                                lottieAnimationView2.layout(lottieAnimationView2.getLeft() + right, this.f28498h.getTop(), this.f28498h.getRight() + right, this.f28498h.getBottom());
                                this.f28505o = i10;
                                LinearGradientSlideView linearGradientSlideView2 = this.f28507q;
                                linearGradientSlideView2.f14523i = linearGradientSlideView2.b;
                                return false;
                            }
                            LottieAnimationView lottieAnimationView3 = this.f28498h;
                            lottieAnimationView3.layout(lottieAnimationView3.getLeft() + i12, this.f28498h.getTop(), this.f28498h.getRight() + i12, this.f28498h.getBottom());
                            this.f28505o = i10;
                            this.f28504n = true;
                            f(i12);
                        }
                        return super.dispatchTouchEvent(motionEvent);
                    }
                    x6 = motionEvent.getY();
                }
                i10 = -((int) x6);
                action = motionEvent.getAction();
                if (action == 0) {
                }
                return super.dispatchTouchEvent(motionEvent);
            }
            x2 = motionEvent.getY();
        }
        i10 = (int) x2;
        action = motionEvent.getAction();
        if (action == 0) {
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void e() {
        Log.d(this.f28494a, "startAnimation", new Object[0]);
        C2938j c2938j = this.e;
        if (c2938j != null) {
            c2938j.f();
        }
    }

    public final void f(int i10) {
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

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        String str = this.f28494a;
        Log.d(str, "onCreate", new Object[0]);
        setContentView(R.layout.e8l);
        this.f28496f = (LinearLayout) findViewById(R.id.root);
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.exit_view);
        this.d = frameLayout;
        frameLayout.setOnClickListener(new c1.g(9));
        this.b = (TextView) findViewById(R.id.ayf);
        LottieAnimationView lottieAnimationView = (LottieAnimationView) findViewById(R.id.lottie_view);
        this.f28495c = lottieAnimationView;
        C2938j c2938j = this.e;
        lottieAnimationView.setImageDrawable(c2938j);
        this.f28501k = (TextView) findViewById(R.id.slide_text);
        this.f28500j = (LinearLayout) findViewById(R.id.arrow_root);
        LottieAnimationView lottieAnimationView2 = (LottieAnimationView) findViewById(R.id.arrow);
        this.f28498h = lottieAnimationView2;
        lottieAnimationView2.setImageDrawable(this.f28499i);
        this.f28507q = (LinearGradientSlideView) findViewById(R.id.slide_mask);
        this.f28508r = getResources().getDimensionPixelSize(R.dimen.bw_);
        this.f28509s = getResources().getDimensionPixelSize(R.dimen.bvx);
        c2938j.f23928c.addListener(new a());
        Log.d(str, "initView", new Object[0]);
        ValueAnimator valueAnimator = this.f28497g;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (Q1.e.c().d()) {
            String strG = B2.g(getContext().getResources().getString(R.string.fl5), "\n", getContext().getResources().getString(R.string.fl6));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strG);
            Matcher matcher = Pattern.compile("\\n").matcher(strG);
            if (matcher.find()) {
                spannableStringBuilder.setSpan(new AbsoluteSizeSpan(58, false), 0, matcher.start(), 33);
                TextAppearanceSpan textAppearanceSpan = new TextAppearanceSpan(getContext(), R.style.h5y);
                spannableStringBuilder.setSpan(new AlignmentSpan.Standard(Layout.Alignment.ALIGN_CENTER), 0, matcher.end(), 17);
                spannableStringBuilder.setSpan(textAppearanceSpan, matcher.end(), strG.length(), 33);
            }
            this.b.setText(spannableStringBuilder);
            this.d.setVisibility(8);
            this.f28500j.setVisibility(0);
            this.f28496f.setRotation(F0.g.c().b);
            this.f28501k.setVisibility(0);
        } else {
            this.b.setText(R.string.fl4);
            this.f28496f.setRotation(0.0f);
            this.d.setVisibility(0);
            this.f28500j.setVisibility(8);
            F0.g.c().b = 0;
        }
        this.f28501k.setText(getContext().getApplicationContext().getString(R.string.fl_));
        this.f28495c.setVisibility(0);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f28495c.getLayoutParams();
        if (Q1.e.c().d()) {
            return;
        }
        layoutParams.topMargin = getResources().getDimensionPixelSize(R.dimen.dbe) + getResources().getDimensionPixelSize(R.dimen.dbd);
    }

    @Override // android.app.Presentation, android.app.Dialog
    public void show() {
        super.show();
        this.f28495c.setVisibility(0);
        this.b.setVisibility(0);
        this.f28495c.setImageAlpha(255);
        this.b.setAlpha(1.0f);
        this.f28504n = false;
    }
}
