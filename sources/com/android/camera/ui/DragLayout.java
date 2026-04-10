package com.android.camera.ui;

import A.C0607p0;
import A.C0644w3;
import A.K0;
import A.RunnableC0532a0;
import A3.C0704l;
import A3.C0713o;
import A3.C0729t1;
import A3.H0;
import M.i;
import S3.g;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.util.Range;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.DumpTrace;
import com.android.camera.log.Log;
import com.android.camera2.compat.theme.custom.cv.more.DragAnimationConfigCV;
import com.android.camera2.compat.theme.custom.cv.more.DragLayoutBar;
import g5.InterfaceC2632a;
import j6.C2797b;
import java.util.function.Consumer;
import miuix.animation.Folme;
import miuix.animation.base.AnimConfig;
import miuix.animation.controller.AnimState;
import miuix.animation.listener.TransitionListener;
import miuix.animation.property.ViewProperty;
import s0.C3290b;
import s0.C3294f;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class DragLayout extends FrameLayout {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final boolean f16062r = C2797b.f22965H;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static DragAnimationConfigCV f16063s;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AbstractC1567a f16064a;
    public final LinearInterpolator b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C1585p f16065c;
    public float d;
    public float e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f16066f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public VelocityTracker f16067g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f16068h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f16069i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f16070j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f16071k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f16072l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f16073m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f16074n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public FrameLayout f16075o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public FrameLayout f16076p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f16077q;

    public class a extends TransitionListener {
        public a() {
        }

        @Override // miuix.animation.listener.TransitionListener
        public final void onComplete(Object obj) {
            super.onComplete(obj);
            DragLayout dragLayout = DragLayout.this;
            dragLayout.f16077q = dragLayout.getDragChildren().getTranslationY();
        }
    }

    @JacocoIgnore(ignore = false, key = "!isSupportThemeCV", type = 0)
    public static class b {
        protected float mAlphaThreshold;
        protected Range<Float> mBgAlphaRange;
        protected int mBottomMargin;
        protected Range<Float> mCornerRadiusRange;
        protected Range<Float> mDisappearAlphaRange;
        protected Range<Float> mDisappearRange;
        protected Range<Float> mDisplayAlphaRange;
        protected Range<Float> mDisplayRange;
        protected float mDragThreshold;
        protected int mDuration;
        protected float mSpringDistance;
        protected float mTotalDragDistance;

        public b(Context context) {
            this.mDuration = context.getResources().getInteger(R.integer.e3j);
            this.mTotalDragDistance = context.getResources().getDimension(R.dimen.cwq);
            this.mDragThreshold = context.getResources().getDimension(R.dimen.bpu);
            Float fValueOf = Float.valueOf(0.0f);
            this.mDisappearRange = new Range<>(fValueOf, Float.valueOf(context.getResources().getDimension(R.dimen.cwo)));
            this.mDisplayRange = new Range<>(Float.valueOf(context.getResources().getDimension(R.dimen.cwo)), Float.valueOf(context.getResources().getDimension(R.dimen.cwp)));
            this.mCornerRadiusRange = new Range<>(fValueOf, Float.valueOf(context.getResources().getDimension(R.dimen.cx6)));
            Float fValueOf2 = Float.valueOf(1.0f);
            this.mDisappearAlphaRange = new Range<>(fValueOf, fValueOf2);
            this.mDisplayAlphaRange = new Range<>(Float.valueOf(0.1f), fValueOf2);
            this.mBgAlphaRange = new Range<>(fValueOf, fValueOf2);
            this.mSpringDistance = this.mTotalDragDistance / 2.0f;
            this.mAlphaThreshold = context.getResources().getDimension(R.dimen.cwo);
        }

        /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
        /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void calDragLayoutHeight(Context context, int i10) {
            int iB;
            if (context == null) {
                return;
            }
            int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(R.dimen.cuc);
            if (C3290b.b()) {
                boolean z4 = C3593b.f29847h;
                C3593b.C0436b.f29857a.getClass();
                if (C3593b.T()) {
                    iB = 3;
                } else if (i10 > 9 && i10 <= 15) {
                    iB = androidx.appcompat.widget.a.b(i10, 1, 3, 1);
                } else if (i10 > 9) {
                    iB = 5;
                }
            }
            this.mTotalDragDistance = (((dimensionPixelOffset * iB) + ((C3290b.V() ? 0 : C3294f.i()) + (context.getResources().getDimensionPixelOffset(R.dimen.cxb) * 2))) - C3290b.n().b.J()) + (iB == 3 ? context.getResources().getDimensionPixelSize(R.dimen.cx_) : 0);
            if (C3290b.L()) {
                this.mTotalDragDistance = C3290b.x().height() - C3290b.n().b.J();
            }
        }

        @JacocoIgnore(ignore = false, key = "isPad", type = 0)
        public int getBottomMargin() {
            return this.mBottomMargin;
        }

        public Range<Float> getCornerRadiusRange() {
            return this.mCornerRadiusRange;
        }

        public float getDisappearDistance() {
            return ((Float) this.mDisappearRange.getUpper()).floatValue() - ((Float) this.mDisappearRange.getLower()).floatValue();
        }

        public Range<Float> getDisplayRange() {
            return this.mDisplayRange;
        }

        public float getDragThreshold() {
            return this.mDragThreshold;
        }

        @JacocoIgnore(ignore = false, key = "isPad", type = 0)
        public int getDuration() {
            return this.mDuration;
        }

        public float getMaxDragDistance() {
            return this.mSpringDistance + this.mTotalDragDistance;
        }

        @JacocoIgnore(ignore = false, key = "isPad", type = 0)
        public int getPopupTopMargin(Context context) {
            return context.getResources().getDimensionPixelOffset(R.dimen.cuv);
        }

        @JacocoIgnore(ignore = false, key = "isPad", type = 0)
        public AnimConfig getPromptAnimConfig() {
            return new AnimConfig().setEase(-2, 0.9f, 0.3f);
        }

        public float getSpringDistance() {
            return this.mSpringDistance;
        }

        public float getTotalDragDistance() {
            return this.mTotalDragDistance;
        }
    }

    public interface c {
        @JacocoForceIgnore
        default void E8(A.Z z4) {
        }

        void L6(boolean z4);

        @JacocoForceIgnore
        default void T6(RunnableC0532a0 runnableC0532a0) {
        }

        void Z(int i10, boolean z4);

        default void Z5() {
        }

        default void h0() {
        }

        void h7(boolean z4);

        @JacocoForceIgnore
        default boolean i8(int i10, int i11) {
            return false;
        }

        @JacocoForceIgnore
        default boolean na() {
            return false;
        }
    }

    public DragLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f16070j = false;
        this.f16071k = false;
        this.f16072l = false;
        this.f16073m = false;
        this.f16074n = 0;
        this.f16077q = 0.0f;
        if (f16063s == null) {
            f16063s = new DragAnimationConfigCV(context);
        }
        this.b = new LinearInterpolator();
        this.f16065c = new C1585p(this);
    }

    public static void d(String str) {
        if (f16062r) {
            Log.d("DragLayout", str, new Object[0]);
        }
    }

    public static void e(String str) {
        if (f16062r) {
            Log.v("DragLayout", str);
        }
    }

    public static void g(Consumer consumer) {
        g.a.f8386a.d(InterfaceC2632a.class).map(new C0607p0(21)).ifPresent(consumer);
    }

    public static b getAnimationConfig() {
        return f16063s;
    }

    private FrameLayout getModeSelectLayout() {
        if (this.f16076p == null) {
            this.f16076p = (FrameLayout) findViewById(R.id.mode_select_layout);
        }
        return this.f16076p;
    }

    public static boolean j(FrameLayout frameLayout, float f10, float f11) {
        if (frameLayout == null) {
            return true;
        }
        boolean z4 = !Xb.I.a(frameLayout).contains((int) f10, (int) f11);
        Log.d("DragLayout", "isTouchEventInView: result = " + z4 + " x = " + f10 + " y = " + f11, new Object[0]);
        return z4;
    }

    public static void o(float f10, float f11, i.c cVar) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.addUpdateListener(new C1583n(0, cVar, valueAnimator));
        valueAnimator.addListener(new C1586q(cVar));
        valueAnimator.setFloatValues(f10, f11);
        valueAnimator.setInterpolator(new Ui.j());
        valueAnimator.setDuration((long) ((Math.abs(f10 - f11) * 200.0f) / getAnimationConfig().getTotalDragDistance()));
        valueAnimator.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setState(int i10) {
        if (this.f16074n != i10) {
            Log.d("DragLayout", C0644w3.i("setState: ", i10), new Object[0]);
            this.f16074n = i10;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int i10;
        int actionMasked = motionEvent.getActionMasked();
        StringBuilder sbG = Mf.f.g(actionMasked, "dispatchTouchEvent ", ", mDragMode = ");
        sbG.append(this.f16072l);
        sbG.append(", mPromptMode = ");
        sbG.append(this.f16073m);
        sbG.append(",mState ");
        sbG.append(this.f16074n);
        e(sbG.toString());
        if ((!this.f16072l && !this.f16073m) || (i10 = this.f16074n) == 5) {
            return super.dispatchTouchEvent(motionEvent);
        }
        if (i10 == 2) {
            return false;
        }
        if (this.f16064a == null) {
            this.f16064a = (AbstractC1567a) findViewById(R.id.drag_bar);
        }
        if (actionMasked == 0) {
            e("onDown " + actionMasked);
            if (i() && j(getModeSelectLayout(), motionEvent.getRawX(), motionEvent.getRawY())) {
                Log.w("DragLayout", "dispatchTouchEvent: touch event is not in the mode select layout!", new Object[0]);
                return false;
            }
            p(motionEvent, false);
        } else {
            if (actionMasked == 1) {
                return r(motionEvent, false) || super.dispatchTouchEvent(motionEvent);
            }
            if (actionMasked == 2) {
                return q(motionEvent, false) || super.dispatchTouchEvent(motionEvent);
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void f() {
        d("disableAllMode");
        setPromptMode(false);
        setDragMode(false);
        AbstractC1567a abstractC1567a = this.f16064a;
        if (abstractC1567a != null) {
            abstractC1567a.setVisibility(8);
            this.f16064a = null;
        }
    }

    public FrameLayout getDragChildren() {
        if (this.f16075o == null) {
            FrameLayout frameLayout = (FrameLayout) findViewById(R.id.drag_layout_children);
            this.f16075o = frameLayout;
            frameLayout.setOnTouchListener(new View.OnTouchListener() { // from class: com.android.camera.ui.o
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return this.f16975a.f16072l;
                }
            });
        }
        return this.f16075o;
    }

    public final boolean h() {
        return this.f16074n == 4;
    }

    public final boolean i() {
        int i10 = this.f16074n;
        return i10 == 3 || i10 == 0;
    }

    public final void k(boolean z4) {
        e("onDone dragUp : " + z4);
        if (!z4) {
            getDragChildren().setTranslationY(0.0f);
        }
        this.f16077q = getDragChildren().getTranslationY();
        g(new C0704l(z4, 1));
        u(0);
    }

    public final void l(int i10, final boolean z4) {
        final float f10 = this.f16077q + i10;
        getDragChildren().setTranslationY(f10);
        g(new Consumer() { // from class: com.android.camera.ui.m
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                boolean z7 = DragLayout.f16062r;
                ((g5.d) obj).Z((int) f10, z4);
            }
        });
    }

    public final void m(boolean z4) {
        e("onStart dragUp : " + z4);
        g(new A3.X(z4, 4));
        u(z4 ? 1 : -1);
    }

    public final void n() {
        if (this.f16074n != 4) {
            return;
        }
        Folme.useAt(getDragChildren()).state().setTo("child").to(new AnimState("child").add(ViewProperty.TRANSLATION_Y, -C3290b.s()), new AnimConfig().setEase(6, 500.0f));
        getDragChildren().getLayoutParams().height = C3294f.f28105k;
        requestLayout();
        g(new P.a(26));
        setState(5);
        setDragMode(false);
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z4, int i10, int i11, int i12, int i13) {
        super.onLayout(z4, i10, i11, i12, i13);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        v(false);
        if (this.f16074n == 0) {
            setState(3);
        }
        super.onMeasure(i10, i11);
    }

    public final boolean p(MotionEvent motionEvent, boolean z4) {
        if (motionEvent == null) {
            Log.w("DragLayout", "processDownEvent: event is null!", new Object[0]);
            return false;
        }
        this.d = motionEvent.getRawX();
        this.e = motionEvent.getRawY();
        if (z4 && j(getDragChildren(), motionEvent.getRawX(), motionEvent.getRawY())) {
            Log.w("DragLayout", "processDownEvent: down event is out of drag area! event = " + motionEvent, new Object[0]);
            this.d = 0.0f;
            this.e = 0.0f;
            return false;
        }
        e("processDownEvent: event = " + motionEvent);
        VelocityTracker velocityTracker = this.f16067g;
        if (velocityTracker != null) {
            velocityTracker.clear();
        } else {
            this.f16067g = VelocityTracker.obtain();
        }
        this.f16067g.addMovement(motionEvent);
        this.f16070j = false;
        boolean zBooleanValue = ((Boolean) g.a.f8386a.d(InterfaceC2632a.class).map(new H0(14)).map(new C0729t1(this, 1)).orElse(Boolean.FALSE)).booleanValue();
        this.f16071k = zBooleanValue;
        if (zBooleanValue) {
            e("dependency wanna catch drag event.");
        }
        Log.d("DragLayout", "processDownEvent: mState = " + this.f16074n + " mCatchDrag = " + this.f16071k, new Object[0]);
        return h() || !this.f16071k;
    }

    public final boolean q(MotionEvent motionEvent, boolean z4) {
        if (motionEvent == null) {
            Log.w("DragLayout", "processMoveEvent: event is null!", new Object[0]);
            return false;
        }
        if (z4 && j(getDragChildren(), this.d, this.e)) {
            Log.w("DragLayout", "processMoveEvent: down event is out of drag area! x = " + this.d + " y = " + this.e, new Object[0]);
            return false;
        }
        e("processMoveEvent:  event = " + motionEvent);
        VelocityTracker velocityTracker = this.f16067g;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
        }
        if (this.f16070j) {
            e("skip drag.");
            return false;
        }
        if (this.f16071k) {
            if (((Boolean) g.a.f8386a.d(InterfaceC2632a.class).map(new H0(14)).map(new A3.H(13)).orElse(Boolean.FALSE)).booleanValue()) {
                e("skip drag caz dependency intercept.");
                this.f16070j = true;
                return false;
            }
        }
        float rawX = motionEvent.getRawX() - this.d;
        float rawY = motionEvent.getRawY() - this.e;
        e("onMove distanceX = " + rawX + " distanceY = " + rawY);
        if (i() || h()) {
            if (!this.f16072l) {
                return true;
            }
            if (Math.abs(rawX) < getAnimationConfig().getDragThreshold() && Math.abs(rawY) < getAnimationConfig().getDragThreshold()) {
                return true;
            }
        }
        if (i()) {
            if (Math.abs(rawX) > Math.abs(rawY) || rawY > 0.0f) {
                this.f16070j = true;
                d("skip drag up.");
                u(0);
                return false;
            }
            if (Math.abs(rawY) < getAnimationConfig().getDragThreshold()) {
                e("distanceY < DragThreshold distanceY = " + rawY);
                u(0);
                return true;
            }
            u(1);
        } else if (h()) {
            if (rawY == 0.0f) {
                d("skip drag down.");
                return false;
            }
            if (rawY < 0.0f) {
                this.f16070j = true;
                d("skip drag down.");
                return false;
            }
            u(-1);
        }
        e("onDrag skip = " + this.f16070j + ", mState = " + this.f16074n);
        if (this.f16073m) {
            int i10 = this.f16074n;
            if (i10 == 3) {
                e("promptExpand");
                if (this.f16074n != 3) {
                    d("expand fail, state error. now state :" + this.f16074n);
                } else {
                    getDragChildren().setTranslationY(-getAnimationConfig().getTotalDragDistance());
                    setState(2);
                    g(new K0(this, 19));
                }
            } else if (i10 != 4) {
                d("onDrag fail in prompt mode.");
            } else {
                e("promptShrink");
                if (this.f16074n != 4) {
                    d("shrink fail, state error. now state :" + this.f16074n);
                } else {
                    getDragChildren().setTranslationY(0.0f);
                    setState(2);
                    g(new C0713o(this, 16));
                }
            }
        } else {
            int i11 = this.f16074n;
            if (i11 != 3 && i11 != 4) {
                if (i11 == 1) {
                    boolean z7 = this.f16069i;
                    float rawY2 = motionEvent.getRawY() - this.e;
                    if (z7) {
                        if (rawY2 > 0.0f) {
                            return true;
                        }
                    } else if (rawY2 < 0.0f) {
                        return true;
                    }
                    float rawY3 = motionEvent.getRawY() - this.e;
                    if (Math.abs(this.f16066f) < getAnimationConfig().getTotalDragDistance()) {
                        float interpolation = this.b.getInterpolation(Math.max(Math.min(Math.abs(rawY3), getAnimationConfig().getTotalDragDistance()), 0.0f));
                        if (rawY3 < 0.0f) {
                            interpolation = -interpolation;
                        }
                        float f10 = this.f16066f;
                        if (interpolation != f10) {
                            this.f16068h = interpolation < f10;
                        }
                        this.f16066f = interpolation;
                        l((int) interpolation, this.f16068h);
                    }
                }
                return z;
            }
            z = i11 == 3;
            this.f16069i = z;
            this.f16068h = z;
            m(z);
            setState(1);
            this.f16066f = 0.0f;
            this.e = motionEvent.getRawY();
            this.d = motionEvent.getRawX();
        }
        z = true;
        return z;
    }

    public final boolean r(MotionEvent motionEvent, boolean z4) {
        float f10;
        if (motionEvent == null) {
            Log.w("DragLayout", "processUpEvent: event is null!", new Object[0]);
            return false;
        }
        if (z4 && j(getDragChildren(), this.d, this.e)) {
            Log.w("DragLayout", "processUpEvent: down event is out of drag area! x = " + this.d + " y = " + this.e, new Object[0]);
            return false;
        }
        float totalDragDistance = 0.0f;
        this.d = 0.0f;
        this.e = 0.0f;
        e("processUpEvent: event = " + motionEvent);
        VelocityTracker velocityTracker = this.f16067g;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
        }
        u(0);
        if (this.f16074n != 1) {
            return false;
        }
        e("onUp " + this.f16069i + " " + this.f16068h + ", mOffset = " + this.f16066f);
        if (Math.abs(this.f16066f) < getAnimationConfig().getTotalDragDistance()) {
            boolean z7 = this.f16069i;
            boolean z10 = this.f16068h;
            if (z7 == z10) {
                f10 = this.f16066f;
                totalDragDistance = z10 ? -getAnimationConfig().getTotalDragDistance() : getAnimationConfig().getTotalDragDistance();
            } else {
                f10 = this.f16066f;
            }
            VelocityTracker velocityTracker2 = this.f16067g;
            if (velocityTracker2 != null) {
                velocityTracker2.computeCurrentVelocity(1000);
                this.f16067g.getYVelocity();
            }
            o(f10, totalDragDistance, this.f16065c);
            setState(2);
        } else {
            setState(this.f16068h ? 4 : 3);
            k(this.f16068h);
        }
        Log.d("DragLayout", "processUpEvent: mState = " + this.f16074n + " mCatchDrag = " + this.f16071k, new Object[0]);
        return !this.f16071k;
    }

    public final void s() {
        int i10 = this.f16074n;
        if (i10 == 0 || i10 == 3) {
            return;
        }
        Folme.useAt(getDragChildren()).state().setTo("child").to(new AnimState("child").add(ViewProperty.TRANSLATION_Y, 0.0d), new AnimConfig().setEase(6, 500.0f).addListeners(new a()));
        m(false);
        l(0, false);
        k(false);
        setState(0);
    }

    public void setDragMode(boolean z4) {
        boolean z7 = !com.android.camera.data.data.h.B0() ? false : z4;
        if (!Z.a.f().O()) {
            z7 = false;
        }
        if (!((e0.p) Z.a.f().v(e0.p.class)).v(com.android.camera.module.L.f15593a)) {
            z7 = false;
        }
        d("setDragEnable mDragMode : " + this.f16072l + ", enable " + z4 + ", force : " + z7);
        if (this.f16072l != z7) {
            this.f16072l = z7;
            if (z7) {
                this.f16073m = false;
            }
            v(true);
        }
    }

    @JacocoIgnore(ignore = false, key = "isPadOrFoldingPhone", type = 0)
    public void setPromptMode(boolean z4) {
        if (this.f16073m != z4) {
            this.f16073m = z4;
            if (z4) {
                this.f16072l = false;
            }
            v(true);
        }
    }

    public final boolean t(boolean z4) {
        int i10 = this.f16074n;
        if (i10 != 4 && i10 != 2) {
            Log.w("DragLayout", "shrink fail, state error. now state :" + this.f16074n, new Object[0]);
            return false;
        }
        if (z4) {
            o(0.0f, getAnimationConfig().getTotalDragDistance(), new i.d(this.f16065c));
            return true;
        }
        setState(3);
        m(false);
        l(0, false);
        k(false);
        return true;
    }

    public final void u(@DragLayoutBar.UiState int i10) {
        if (this.f16064a != null) {
            StringBuilder sbG = Mf.f.g(i10, "startDragBar targetState = ", " callers = ");
            sbG.append(DumpTrace.getCallers(3));
            d(sbG.toString());
            this.f16064a.start(i10);
        }
    }

    public final void v(boolean z4) {
        if (this.f16073m && this.f16072l) {
            throw new IllegalArgumentException("Only set one mode enable.");
        }
        if (this.f16064a == null) {
            this.f16064a = (AbstractC1567a) findViewById(R.id.drag_bar);
        }
        d("setDragEnable mDragMode : " + this.f16072l + ", mPromptMode : " + this.f16073m + ",mBar : " + this.f16064a + ",withAnim : " + z4);
        AbstractC1567a abstractC1567a = this.f16064a;
        if (abstractC1567a != null) {
            if (this.f16072l || this.f16073m) {
                abstractC1567a.showWithAnim(z4);
            } else {
                abstractC1567a.setVisibility(8);
            }
        }
    }
}
