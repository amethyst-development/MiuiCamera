package Ji;

import Ii.f;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.CompoundButton;
import androidx.appcompat.widget.ViewUtils;
import miuix.animation.physics.DynamicAnimation;
import miuix.animation.physics.SpringAnimation;
import miuix.animation.property.FloatProperty;
import miuix.smooth.SmoothContainerDrawable2;
import miuix.view.HapticCompat;
import miuix.view.g;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public SpringAnimation f4128A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public SpringAnimation f4129B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public SpringAnimation f4130C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public SpringAnimation f4131D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public SpringAnimation f4132E;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public float f4134G;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public int f4142P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public int f4143Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public int f4144R;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public int f4147U;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Drawable f4148a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Drawable f4149c;
    public int d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4150f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4151g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4152h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4153i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f4154j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f4155k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f4156l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f4157m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f4158n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f4159o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f4160p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public CompoundButton.OnCheckedChangeListener f4161q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public StateListDrawable f4163s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public SmoothContainerDrawable2 f4166v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public SmoothContainerDrawable2 f4167w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public SmoothContainerDrawable2 f4168x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final CompoundButton f4169y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f4170z;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Rect f4162r = new Rect();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f4164t = false;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final a f4165u = new a();

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public float f4133F = 1.0f;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public boolean f4135H = false;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public int f4136I = -1;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public int f4137J = -1;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public boolean f4138K = false;
    public float L = -1.0f;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final C0057b f4139M = new C0057b();

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public final Ji.a f4140N = new DynamicAnimation.OnAnimationUpdateListener() { // from class: Ji.a
        @Override // miuix.animation.physics.DynamicAnimation.OnAnimationUpdateListener
        public final void onAnimationUpdate(DynamicAnimation dynamicAnimation, float f10, float f11) {
            this.f4127a.f4169y.invalidate();
        }
    };

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public final c f4141O = new c();

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public float f4145S = 1.0f;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public float[] f4146T = {0.0f, 0.0f};

    public class a extends FloatProperty<CompoundButton> {
        public a() {
            super("SliderOffset");
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // miuix.animation.property.FloatProperty
        public final float getValue(CompoundButton compoundButton) {
            return b.this.f4155k;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, float] */
        @Override // miuix.animation.property.FloatProperty
        public final void setValue(CompoundButton compoundButton, float f10) {
            b bVar = b.this;
            bVar.f4155k = (int) f10;
            bVar.f4169y.invalidate();
        }
    }

    /* JADX INFO: renamed from: Ji.b$b, reason: collision with other inner class name */
    public class C0057b extends FloatProperty<CompoundButton> {
        public C0057b() {
            super("SliderScale");
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // miuix.animation.property.FloatProperty
        public final float getValue(CompoundButton compoundButton) {
            return b.this.f4133F;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, float] */
        @Override // miuix.animation.property.FloatProperty
        public final void setValue(CompoundButton compoundButton, float f10) {
            b.this.f4133F = f10;
        }
    }

    public class c extends FloatProperty<CompoundButton> {
        public c() {
            super("MaskCheckedSlideBarAlpha");
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // miuix.animation.property.FloatProperty
        public final float getValue(CompoundButton compoundButton) {
            return b.this.f4134G;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, float] */
        @Override // miuix.animation.property.FloatProperty
        public final void setValue(CompoundButton compoundButton, float f10) {
            b.this.f4134G = f10;
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            b bVar = b.this;
            bVar.f4170z = bVar.f4155k >= bVar.f4154j;
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [Ji.a] */
    public b(CompoundButton compoundButton) {
        this.f4134G = 1.0f;
        this.f4169y = compoundButton;
        this.f4170z = compoundButton.isChecked();
        if (compoundButton.isChecked()) {
            return;
        }
        this.f4134G = 0.0f;
    }

    public final void a(boolean z4) {
        CompoundButton compoundButton = this.f4169y;
        if (z4 != compoundButton.isChecked()) {
            compoundButton.setChecked(z4);
            SpringAnimation springAnimation = this.f4132E;
            if (springAnimation == null || !springAnimation.isRunning()) {
                boolean z7 = this.f4170z;
                this.f4155k = z7 ? this.f4154j : 0;
                this.b = z7 ? 255 : 0;
            }
            if (this.f4135H) {
                this.f4155k = this.f4136I;
                this.b = this.f4137J;
                this.f4134G = this.L;
                this.f4170z = this.f4138K;
                this.f4135H = false;
                this.f4136I = -1;
                this.f4137J = -1;
                this.L = -1.0f;
            }
            if (this.f4170z) {
                if (this.f4131D.isRunning()) {
                    this.f4131D.cancel();
                }
                if (!this.f4130C.isRunning() && !z4) {
                    this.f4134G = 1.0f;
                }
            }
            if (!this.f4170z) {
                if (this.f4130C.isRunning()) {
                    this.f4130C.cancel();
                }
                if (!this.f4131D.isRunning() && z4) {
                    this.f4134G = 0.0f;
                }
            }
            e();
        }
        int i10 = z4 ? this.f4154j : 0;
        d dVar = new d();
        SpringAnimation springAnimation2 = this.f4132E;
        if (springAnimation2 != null && springAnimation2.isRunning()) {
            this.f4132E.cancel();
        }
        if (z4 != compoundButton.isChecked()) {
            return;
        }
        SpringAnimation springAnimation3 = new SpringAnimation(compoundButton, this.f4165u, i10);
        this.f4132E = springAnimation3;
        springAnimation3.getSpring().setStiffness(986.96f);
        this.f4132E.getSpring().setDampingRatio(0.7f);
        this.f4132E.addUpdateListener(this.f4140N);
        this.f4132E.addEndListener(new Ji.c(dVar));
        this.f4132E.start();
        if (z4) {
            if (!this.f4130C.isRunning()) {
                this.f4130C.start();
            }
            if (this.f4131D.isRunning()) {
                this.f4131D.cancel();
                return;
            }
            return;
        }
        if (!this.f4131D.isRunning()) {
            this.f4131D.start();
        }
        if (this.f4130C.isRunning()) {
            this.f4130C.cancel();
        }
    }

    public final SmoothContainerDrawable2 b(Drawable drawable) {
        SmoothContainerDrawable2 smoothContainerDrawable2 = new SmoothContainerDrawable2();
        smoothContainerDrawable2.e(this.f4169y.getLayerType());
        smoothContainerDrawable2.d(this.f4142P);
        smoothContainerDrawable2.c(drawable);
        int i10 = this.f4144R;
        int i11 = this.f4143Q;
        smoothContainerDrawable2.setBounds(new Rect(i10, i11, this.e - i10, this.f4150f - i11));
        return smoothContainerDrawable2;
    }

    public final void c() {
        CompoundButton compoundButton = this.f4169y;
        C0057b c0057b = this.f4139M;
        SpringAnimation springAnimation = new SpringAnimation(compoundButton, c0057b, 1.127f);
        this.f4128A = springAnimation;
        springAnimation.getSpring().setStiffness(986.96f);
        this.f4128A.getSpring().setDampingRatio(0.6f);
        this.f4128A.setMinimumVisibleChange(0.002f);
        SpringAnimation springAnimation2 = this.f4128A;
        Ji.a aVar = this.f4140N;
        springAnimation2.addUpdateListener(aVar);
        SpringAnimation springAnimation3 = new SpringAnimation(compoundButton, c0057b, 1.0f);
        this.f4129B = springAnimation3;
        springAnimation3.getSpring().setStiffness(986.96f);
        this.f4129B.getSpring().setDampingRatio(0.6f);
        this.f4129B.setMinimumVisibleChange(0.002f);
        this.f4129B.addUpdateListener(aVar);
        c cVar = this.f4141O;
        SpringAnimation springAnimation4 = new SpringAnimation(compoundButton, cVar, 1.0f);
        this.f4130C = springAnimation4;
        springAnimation4.getSpring().setStiffness(438.64f);
        this.f4130C.getSpring().setDampingRatio(0.99f);
        this.f4130C.setMinimumVisibleChange(0.00390625f);
        this.f4130C.addUpdateListener(aVar);
        SpringAnimation springAnimation5 = new SpringAnimation(compoundButton, cVar, 0.0f);
        this.f4131D = springAnimation5;
        springAnimation5.getSpring().setStiffness(986.96f);
        this.f4131D.getSpring().setDampingRatio(0.99f);
        this.f4131D.setMinimumVisibleChange(0.00390625f);
        this.f4131D.addUpdateListener(aVar);
    }

    public final void d(Context context, TypedArray typedArray) {
        CompoundButton compoundButton = this.f4169y;
        this.f4142P = compoundButton.getResources().getDimensionPixelSize(Ii.c.miuix_appcompat_sliding_button_frame_corner_radius);
        this.f4143Q = compoundButton.getResources().getDimensionPixelSize(Ii.c.miuix_appcompat_sliding_button_mask_vertical_padding);
        this.f4144R = compoundButton.getResources().getDimensionPixelSize(Ii.c.miuix_appcompat_sliding_button_mask_horizontal_padding);
        compoundButton.setDrawingCacheEnabled(false);
        this.f4160p = ViewConfiguration.get(context).getScaledTouchSlop() / 2;
        this.f4148a = typedArray.getDrawable(f.SlidingButton_sliderOn);
        this.f4149c = typedArray.getDrawable(f.SlidingButton_sliderOff);
        compoundButton.setBackground(typedArray.getDrawable(f.SlidingButton_android_background));
        Color.parseColor("#FF3482FF");
        this.d = typedArray.getColor(f.SlidingButton_slidingBarColor, context.getColor(Ii.b.miuix_appcompat_sliding_button_bar_on_light));
        int dimensionPixelSize = compoundButton.getResources().getDimensionPixelSize(Ii.c.miuix_appcompat_sliding_button_frame_vertical_padding);
        int dimensionPixelSize2 = compoundButton.getResources().getDimensionPixelSize(Ii.c.miuix_appcompat_sliding_button_frame_horizontal_padding);
        int dimensionPixelSize3 = compoundButton.getResources().getDimensionPixelSize(Ii.c.miuix_appcompat_sliding_button_height);
        this.e = (dimensionPixelSize2 * 2) + compoundButton.getResources().getDimensionPixelSize(Ii.c.miuix_appcompat_sliding_button_width);
        this.f4150f = (dimensionPixelSize * 2) + dimensionPixelSize3;
        int dimensionPixelSize4 = compoundButton.getResources().getDimensionPixelSize(Ii.c.miuix_appcompat_sliding_button_slider_size);
        int dimensionPixelSize5 = compoundButton.getResources().getDimensionPixelSize(Ii.c.miuix_appcompat_sliding_button_slider_horizontal_padding);
        this.f4153i = dimensionPixelSize5;
        this.f4151g = dimensionPixelSize4;
        this.f4152h = dimensionPixelSize4;
        this.f4154j = (this.e - dimensionPixelSize4) - (dimensionPixelSize5 * 2);
        this.f4155k = 0;
        TypedValue typedValue = new TypedValue();
        int i10 = f.SlidingButton_barOff;
        typedArray.getValue(i10, typedValue);
        TypedValue typedValue2 = new TypedValue();
        int i11 = f.SlidingButton_barOn;
        typedArray.getValue(i11, typedValue2);
        Drawable drawable = typedArray.getDrawable(i10);
        Drawable drawable2 = typedArray.getDrawable(i11);
        if (typedValue.type == typedValue2.type && typedValue.data == typedValue2.data && typedValue.resourceId == typedValue2.resourceId) {
            drawable2 = drawable;
        }
        if (drawable2 != null && drawable != null) {
            drawable2.setTint(this.d);
            SmoothContainerDrawable2 smoothContainerDrawable2B = b(drawable2);
            SmoothContainerDrawable2 smoothContainerDrawable2B2 = b(drawable);
            SmoothContainerDrawable2 smoothContainerDrawable2B3 = b(drawable2);
            this.f4166v = smoothContainerDrawable2B;
            this.f4167w = smoothContainerDrawable2B2;
            this.f4168x = smoothContainerDrawable2B3;
            StateListDrawable stateListDrawable = new StateListDrawable();
            stateListDrawable.setBounds(0, 0, this.e, this.f4150f);
            stateListDrawable.setCallback(compoundButton);
            this.f4163s = stateListDrawable;
        }
        l();
        if (compoundButton.isChecked()) {
            this.f4155k = this.f4154j;
            this.f4169y.invalidate();
        }
        this.f4147U = compoundButton.getResources().getDimensionPixelOffset(Ii.c.miuix_appcompat_sliding_button_slider_max_offset);
    }

    public final void e() {
        if (this.f4161q != null) {
            CompoundButton compoundButton = this.f4169y;
            this.f4161q.onCheckedChanged(compoundButton, compoundButton.isChecked());
        }
    }

    public final void f(Canvas canvas) {
        l();
        int i10 = (int) ((1.0f - this.f4134G) * 255.0f);
        if (i10 > 0) {
            this.f4167w.setAlpha(i10);
            this.f4167w.draw(canvas);
        }
        int i11 = (int) (this.f4134G * 255.0f);
        if (i11 > 0) {
            this.f4166v.setAlpha(i11);
            this.f4166v.draw(canvas);
        }
        boolean zIsLayoutRtl = ViewUtils.isLayoutRtl(this.f4169y);
        int i12 = this.f4153i;
        if (zIsLayoutRtl) {
            i12 = -i12;
        }
        int i13 = zIsLayoutRtl ? (this.e - this.f4155k) - this.f4151g : this.f4155k;
        float[] fArr = this.f4146T;
        int i14 = (int) fArr[0];
        int i15 = i13 + i12 + i14;
        int i16 = (zIsLayoutRtl ? this.e - this.f4155k : this.f4151g + this.f4155k) + i12 + i14;
        int i17 = this.f4150f;
        int i18 = this.f4152h;
        int i19 = ((i17 - i18) / 2) + ((int) fArr[1]);
        int i20 = i18 + i19;
        canvas.save();
        float f10 = this.f4133F;
        canvas.scale(f10, f10, (i16 + i15) / 2, (i20 + i19) / 2);
        if (this.f4170z) {
            this.f4148a.setBounds(i15, i19, i16, i20);
            this.f4148a.draw(canvas);
        } else {
            this.f4149c.setBounds(i15, i19, i16, i20);
            this.f4149c.draw(canvas);
        }
        canvas.restore();
    }

    public final void g(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 7) {
            if (actionMasked == 9) {
                if (this.f4129B.isRunning()) {
                    this.f4129B.cancel();
                }
                this.f4128A.start();
                return;
            } else {
                if (actionMasked != 10) {
                    return;
                }
                float[] fArr = this.f4146T;
                fArr[0] = 0.0f;
                fArr[1] = 0.0f;
                if (this.f4128A.isRunning()) {
                    this.f4128A.cancel();
                }
                this.f4129B.start();
                return;
            }
        }
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        CompoundButton compoundButton = this.f4169y;
        compoundButton.getLocationOnScreen(new int[2]);
        float height = (compoundButton.getHeight() * 0.5f) + r4[1];
        float width = compoundButton.getWidth() == 0 ? 0.0f : (rawX - ((compoundButton.getWidth() * 0.5f) + r4[0])) / compoundButton.getWidth();
        float height2 = compoundButton.getHeight() != 0 ? (rawY - height) / compoundButton.getHeight() : 0.0f;
        float fMax = Math.max(-1.0f, Math.min(1.0f, width));
        float fMax2 = Math.max(-1.0f, Math.min(1.0f, height2));
        float f10 = this.f4147U;
        this.f4146T = new float[]{fMax * f10, fMax2 * f10};
        compoundButton.invalidate();
    }

    public final void h(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        int x2 = (int) motionEvent.getX();
        int y10 = (int) motionEvent.getY();
        CompoundButton compoundButton = this.f4169y;
        boolean zIsLayoutRtl = ViewUtils.isLayoutRtl(compoundButton);
        int i10 = zIsLayoutRtl ? (this.e - this.f4155k) - this.f4151g : this.f4155k;
        int i11 = zIsLayoutRtl ? this.e - this.f4155k : this.f4155k + this.f4151g;
        int i12 = this.f4150f;
        Rect rect = this.f4162r;
        rect.set(i10, 0, i11, i12);
        if (action == 0) {
            if (rect.contains(x2, y10)) {
                this.f4158n = true;
                compoundButton.setPressed(true);
                if (this.f4129B.isRunning()) {
                    this.f4129B.cancel();
                }
                if (!this.f4128A.isRunning()) {
                    this.f4128A.start();
                }
                int i13 = this.f4155k;
                if (i13 > 0 && i13 < this.f4154j) {
                    z = false;
                }
                this.f4164t = z;
            } else {
                this.f4158n = false;
            }
            this.f4156l = x2;
            this.f4157m = x2;
            this.f4159o = false;
            return;
        }
        if (action == 1) {
            compoundButton.playSoundEffect(0);
            if (this.f4128A.isRunning()) {
                this.f4128A.cancel();
            }
            if (!this.f4129B.isRunning()) {
                this.f4129B.start();
            }
            if (!this.f4158n) {
                CompoundButton compoundButton2 = this.f4169y;
                a(!compoundButton2.isChecked());
                HapticCompat.d(g.f26602F, compoundButton2, g.f26608i);
            } else if (this.f4159o) {
                z = this.f4155k >= this.f4154j / 2;
                this.f4170z = z;
                a(z);
                if (rect.contains(x2, y10)) {
                    HapticCompat.d(g.f26602F, compoundButton, g.f26608i);
                }
            } else {
                CompoundButton compoundButton3 = this.f4169y;
                a(!compoundButton3.isChecked());
                HapticCompat.d(g.f26602F, compoundButton3, g.f26608i);
            }
            this.f4158n = false;
            this.f4159o = false;
            compoundButton.setPressed(false);
            return;
        }
        if (action != 2) {
            if (action != 3) {
                return;
            }
            if (this.f4128A.isRunning()) {
                this.f4128A.cancel();
            }
            if (!this.f4129B.isRunning()) {
                this.f4129B.start();
            }
            if (this.f4158n) {
                z = this.f4155k >= this.f4154j / 2;
                this.f4170z = z;
                a(z);
            }
            this.f4158n = false;
            this.f4159o = false;
            compoundButton.setPressed(false);
            return;
        }
        if (this.f4158n) {
            int i14 = x2 - this.f4156l;
            if (ViewUtils.isLayoutRtl(compoundButton)) {
                i14 = -i14;
            }
            int i15 = this.f4155k + i14;
            this.f4155k = i15;
            if (i15 < 0) {
                this.f4155k = 0;
            } else {
                int i16 = this.f4154j;
                if (i15 > i16) {
                    this.f4155k = i16;
                }
            }
            int i17 = this.f4155k;
            boolean z4 = i17 == 0 || i17 == this.f4154j;
            if (z4 && !this.f4164t) {
                HapticCompat.d(g.f26602F, compoundButton, g.f26608i);
            }
            this.f4164t = z4;
            this.f4155k = this.f4155k;
            this.f4169y.invalidate();
            this.f4156l = x2;
            if (Math.abs(x2 - this.f4157m) >= this.f4160p) {
                this.f4159o = true;
                compoundButton.getParent().requestDisallowInterceptTouchEvent(true);
            }
        }
    }

    public final void i(boolean z4) {
        this.f4136I = this.f4155k;
        this.f4137J = this.b;
        this.L = this.f4134G;
        this.f4138K = this.f4170z;
        this.f4135H = true;
        this.f4170z = z4;
        this.f4155k = z4 ? this.f4154j : 0;
        this.b = z4 ? 255 : 0;
        this.f4134G = z4 ? 1.0f : 0.0f;
        SpringAnimation springAnimation = this.f4132E;
        if (springAnimation != null && springAnimation.isRunning()) {
            this.f4132E.cancel();
        }
        if (this.f4131D.isRunning()) {
            this.f4131D.cancel();
        }
        if (this.f4130C.isRunning()) {
            this.f4130C.cancel();
        }
        this.f4169y.invalidate();
    }

    public final void j(int i10) {
        SmoothContainerDrawable2 smoothContainerDrawable2 = this.f4166v;
        if (smoothContainerDrawable2 != null) {
            smoothContainerDrawable2.e(i10);
        }
        SmoothContainerDrawable2 smoothContainerDrawable22 = this.f4167w;
        if (smoothContainerDrawable22 != null) {
            smoothContainerDrawable22.e(i10);
        }
        SmoothContainerDrawable2 smoothContainerDrawable23 = this.f4168x;
        if (smoothContainerDrawable23 != null) {
            smoothContainerDrawable23.e(i10);
        }
    }

    public final void k() {
        ViewParent parent = this.f4169y.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).setClipChildren(false);
        }
    }

    public final void l() {
        Drawable drawable = this.f4148a;
        if (drawable != null) {
            CompoundButton compoundButton = this.f4169y;
            drawable.setState(compoundButton.getDrawableState());
            this.f4149c.setState(compoundButton.getDrawableState());
            this.f4163s.setState(compoundButton.getDrawableState());
            this.f4166v.setState(compoundButton.getDrawableState());
            this.f4167w.setState(compoundButton.getDrawableState());
        }
    }
}
