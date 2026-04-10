package com.android.camera.ui;

import A.B2;
import A.C0542c0;
import A.C0644w3;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.annotation.ColorInt;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera2.compat.theme.MiThemeCompat;
import io.reactivex.Completable;
import java.util.List;
import s0.C3290b;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class ShapeBackGroundView extends FrameLayout {

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public int f16560V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public int f16561W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f16562a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public int f16563a0;
    public int b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public int f16564b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f16565c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public boolean f16566c0;
    public int d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public boolean f16567d0;
    public Paint e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public boolean f16568e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Paint f16569f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public boolean f16570f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Paint f16571g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Paint f16572h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Paint f16573i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f16574j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f16575k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f16576l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f16577m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f16578n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f16579o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ValueAnimator f16580p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @ColorInt
    public int f16581q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public ValueAnimator f16582r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f16583s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f16584t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f16585u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f16586w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f16587x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f16588y;

    public class a implements ValueAnimator.AnimatorUpdateListener {
        public a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            ShapeBackGroundView shapeBackGroundView = ShapeBackGroundView.this;
            shapeBackGroundView.e.setColor(iIntValue);
            shapeBackGroundView.f16573i.setColor(iIntValue);
            shapeBackGroundView.invalidate();
        }
    }

    public class b extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f16590a;

        public b(int i10) {
            this.f16590a = i10;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            int i10 = this.f16590a;
            if (i10 >= 0) {
                ShapeBackGroundView.this.e.setAlpha(i10);
            }
        }
    }

    public class c implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f16591a;
        public final /* synthetic */ int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f16592c;
        public final /* synthetic */ int d;
        public final /* synthetic */ int e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ int f16593f;

        /* JADX DEBUG: Incorrect args count in method signature: ()V */
        public c(int i10, int i11, int i12, int i13, int i14, int i15) {
            this.f16591a = i10;
            this.b = i11;
            this.f16592c = i12;
            this.d = i13;
            this.e = i14;
            this.f16593f = i15;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            int i10 = (int) (((this.b - r0) * fFloatValue) + this.f16591a);
            ShapeBackGroundView shapeBackGroundView = ShapeBackGroundView.this;
            shapeBackGroundView.d = i10;
            shapeBackGroundView.b = (int) (((this.d - r2) * fFloatValue) + this.f16592c);
            if (this.e == 255) {
                shapeBackGroundView.f16576l = i10;
            } else {
                shapeBackGroundView.e.setAlpha((int) (((r3 - r5) * fFloatValue) + this.f16593f));
                shapeBackGroundView.f16576l = 0;
            }
            shapeBackGroundView.invalidate();
        }
    }

    public class d implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f16595a;
        public final /* synthetic */ int b;

        /* JADX DEBUG: Incorrect args count in method signature: ()V */
        public d(int i10, int i11) {
            this.f16595a = i10;
            this.b = i11;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            int i10 = (int) (((this.b - r0) * fFloatValue) + this.f16595a);
            ShapeBackGroundView shapeBackGroundView = ShapeBackGroundView.this;
            shapeBackGroundView.f16576l = i10;
            shapeBackGroundView.invalidate();
        }
    }

    public class e implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f16597a;
        public final /* synthetic */ int b;

        /* JADX DEBUG: Incorrect args count in method signature: ()V */
        public e(int i10, int i11) {
            this.f16597a = i10;
            this.b = i11;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            int i10 = (int) (((this.b - r0) * fFloatValue) + this.f16597a);
            ShapeBackGroundView shapeBackGroundView = ShapeBackGroundView.this;
            shapeBackGroundView.f16565c = i10;
            shapeBackGroundView.invalidate();
        }
    }

    public ShapeBackGroundView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, -1, -1);
        this.f16562a = "ShapeBackGroundView@" + hashCode();
        this.f16569f = new Paint(1);
        this.f16571g = new Paint(1);
        this.f16572h = new Paint(1);
        this.f16577m = 48;
        this.f16566c0 = true;
        d();
        d();
    }

    public final void a() {
        ValueAnimator valueAnimator = this.f16580p;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            return;
        }
        this.f16580p.cancel();
        this.f16580p = null;
    }

    public final void b(Canvas canvas, int i10, int i11, int i12, int i13, int i14) {
        if (i14 == 0) {
            return;
        }
        int i15 = i13 / i14;
        int i16 = this.f16570f0 ? (this.f16561W - 1) - this.f16563a0 : this.f16563a0;
        boolean z4 = this.f16586w;
        Paint paint = this.f16569f;
        if (!z4 || !C3290b.Z()) {
            for (int i17 = 1; i17 < i15; i17++) {
                float f10 = (i17 * i14) + i12;
                canvas.drawRect(i10, f10 - 1.0f, i11, f10 + 1.0f, paint);
            }
            return;
        }
        int i18 = this.f16564b0;
        int i19 = (i16 * i18) + i10;
        int i20 = ((i16 + 1) * i18) + i10;
        for (int i21 = 0; i21 < i15; i21++) {
            float f11 = (i21 * i14) + i12;
            float f12 = f11 - 1.0f;
            float f13 = f11 + 1.0f;
            canvas.drawRect(i10, f12, i19, f13, paint);
            canvas.drawRect(i20, f12, i11, f13, paint);
        }
    }

    public final void c(Canvas canvas, int i10, int i11, int i12, int i13, int i14, int i15, boolean z4) {
        int i16 = (i12 - (i13 * 2)) / this.f16561W;
        Paint paint = this.f16569f;
        if (!z4 || this.f16567d0) {
            for (int i17 = 1; i17 < this.f16561W; i17++) {
                float f10 = (i17 * i16) + i13;
                canvas.drawRect(f10 - 1.0f, i10, f10 + 1.0f, i11, paint);
            }
            return;
        }
        for (int i18 = 1; i18 < this.f16561W; i18++) {
            float f11 = (i18 * i16) + i13;
            float f12 = f11 - 1.0f;
            float f13 = f11 + 1.0f;
            canvas.drawRect(f12, i10, f13, (i14 * i15) + i10, paint);
            canvas.drawRect(f12, ((i14 + 1) * i15) + i10, f13, i11, paint);
        }
    }

    public final void d() {
        this.f16576l = 0;
        this.f16570f0 = Xb.I.b(getContext());
        int iA = Y.d.f10231c.a(R.color.foreground_normal, this.f16566c0);
        setWillNotDraw(false);
        Paint paint = new Paint(1);
        this.e = paint;
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        this.e.setColor(iA);
        Paint paint2 = new Paint(1);
        this.f16573i = paint2;
        paint2.setStyle(style);
        this.f16573i.setColor(iA);
        e0.q qVarF = Z.a.f();
        if (qVarF.B(qVarF.f21573r) == 229) {
            this.f16561W = getResources().getInteger(R.integer.e3u);
        } else {
            this.f16561W = C3290b.Z() ? getResources().getInteger(R.integer.e2w) : getResources().getInteger(R.integer.e2s);
        }
        this.f16581q = iA;
    }

    public final void e(int i10, int i11) {
        this.f16574j = i10;
        this.f16575k = i11;
        if (this.f16578n) {
            Log.d(this.f16562a, B2.e(i10, i11, "initWidthHeight ", "x"), new Object[0]);
        }
    }

    public final void f(int i10, List<Completable> list, boolean z4) {
        if (this.f16578n) {
            StringBuilder sb2 = new StringBuilder("setMaskSpecificHeight ");
            androidx.concurrent.futures.a.h(sb2, this.f16576l, "->", i10, ", animation =");
            sb2.append(z4);
            Log.d(this.f16562a, sb2.toString(), new Object[0]);
        }
        a();
        int i11 = this.f16576l;
        if (i11 == i10) {
            return;
        }
        if (!z4) {
            this.f16576l = i10;
            invalidate();
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f16580p = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(300L);
        C0542c0.p(this.f16580p);
        this.f16580p.addUpdateListener(new d(i11, i10));
        if (list != null) {
            list.add(Completable.create(new M.h(this.f16580p)));
        } else {
            this.f16580p.start();
        }
    }

    public final void g(int i10, List<Completable> list, boolean z4) {
        if (this.f16578n) {
            StringBuilder sb2 = new StringBuilder("setMaskSpecificWidth ");
            androidx.concurrent.futures.a.h(sb2, this.f16565c, "->", i10, ", animation =");
            sb2.append(z4);
            Log.d(this.f16562a, sb2.toString(), new Object[0]);
        }
        a();
        if (!z4) {
            this.f16565c = i10;
            invalidate();
            return;
        }
        int i11 = this.f16565c;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f16580p = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(300L);
        C0542c0.p(this.f16580p);
        this.f16580p.addUpdateListener(new e(i11, i10));
        if (list != null) {
            list.add(Completable.create(new M.h(this.f16580p)));
        } else {
            this.f16580p.start();
        }
    }

    public int getBlackOriginHeight() {
        return this.f16579o;
    }

    public int getCurrentHeight() {
        return this.d;
    }

    public int getCurrentMaskHeight() {
        return this.f16576l;
    }

    public int getCurrentRadius() {
        return this.b;
    }

    @JacocoIgnore(ignore = false, key = "isPadOrFoldingPhone", type = 0)
    public int getCurrentTopVerticalOffset() {
        return this.f16584t;
    }

    public int getCurrentWidth() {
        return this.f16565c;
    }

    @JacocoForceIgnore
    public int getGravity() {
        return this.f16577m;
    }

    public int getTopVerticalOffset() {
        return this.f16584t;
    }

    public final void h(int i10, int i11, int i12, int i13, int i14, int i15, int i16, Animator.AnimatorListener animatorListener) {
        a();
        if (this.d == i13) {
            this.f16576l = i13;
            return;
        }
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.K()) {
            this.d = i13;
            this.b = i15;
            if (i11 == 255) {
                this.f16576l = i13;
            } else {
                this.e.setAlpha(i11);
                this.f16576l = 0;
            }
            invalidate();
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f16580p = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(i16);
        C0542c0.p(this.f16580p);
        if (animatorListener != null) {
            this.f16580p.addListener(animatorListener);
        }
        this.f16580p.addUpdateListener(new c(i12, i13, i14, i15, i11, i10));
        this.f16580p.start();
    }

    public void i(int i10, int i11) {
        if (Z.a.f().S() && (i11 == 4 || i11 == 2)) {
            int color = getResources().getColor(R.color.foreground_normal, null);
            this.e.setAlpha(0);
            this.e.setColor(color);
            this.f16581q = color;
            this.f16573i.setColor(color);
            invalidate();
            return;
        }
        int iA = Y.d.f10231c.a(R.color.foreground_normal, this.f16566c0);
        if (iA == this.f16581q) {
            if (i10 >= 0) {
                this.e.setAlpha(i10);
                return;
            }
            return;
        }
        this.e.setAlpha(255);
        ValueAnimator valueAnimator = this.f16582r;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        int color2 = this.e.getColor();
        this.f16581q = iA;
        if (color2 != iA) {
            ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(color2), Integer.valueOf(this.f16581q));
            this.f16582r = valueAnimatorOfObject;
            valueAnimatorOfObject.setInterpolator(new Ui.u());
            this.f16582r.addUpdateListener(new a());
            this.f16582r.addListener(new b(i10));
            if (this.f16581q == getResources().getColor(R.color.foreground_normal, null)) {
                this.f16582r.setDuration(200L);
            } else {
                this.f16582r.setDuration(500L);
            }
            this.f16582r.start();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01a9  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onDraw(Canvas canvas) {
        Paint paint;
        int i10 = this.f16577m;
        if (i10 == 3) {
            canvas.drawRect(0.0f, 0.0f, this.f16565c, this.f16575k, this.f16573i);
        } else if (i10 == 5) {
            canvas.drawRect(r0 - this.f16565c, 0.0f, this.f16574j, this.f16575k, this.f16573i);
        } else if (i10 == 17) {
            this.f16569f.setColor(Y.d.f10231c.a(R.color.top_menu_background_withe_line, this.f16566c0));
            this.f16569f.setStyle(Paint.Style.FILL);
            if (C3290b.P() || C3290b.L()) {
                paint = this.f16571g;
                paint.setColor(Y.d.f10231c.a(R.color.top_menu_laptop_background, this.f16566c0));
            } else {
                paint = this.e;
                if (this.f16568e0) {
                    paint.setColor(0);
                }
            }
            Paint paint2 = paint;
            canvas.drawRoundRect(this.f16585u, this.f16584t, this.f16574j - r0, this.d, this.b, C3290b.Y() ? 0.0f : this.b, paint2);
            if (!C3290b.Y()) {
                boolean z4 = this.f16586w;
                Paint paint3 = this.f16572h;
                if (z4) {
                    c(canvas, this.f16584t, this.d, this.f16574j, this.f16585u, this.f16588y, this.f16560V, true);
                    int i11 = this.f16585u;
                    int i12 = this.f16574j - i11;
                    int i13 = this.f16584t;
                    b(canvas, i11, i12, i13, this.d - i13, this.f16560V);
                } else if (this.f16587x) {
                    c(canvas, this.f16584t, this.d, this.f16574j, this.f16585u, this.f16588y, this.f16560V, false);
                    int i14 = this.f16585u;
                    int i15 = this.f16574j - i14;
                    int i16 = this.f16584t;
                    b(canvas, i14, i15, i16, this.d - i16, this.f16560V);
                    paint3.setStyle(Paint.Style.STROKE);
                    paint3.setStrokeWidth(2.0f);
                }
                paint3.setColor(MiThemeCompat.getImpl().getOperationNewTopMenu().getMenuBgColor(this.f16566c0));
                int i17 = this.f16585u;
                float f10 = this.b;
                canvas.drawRoundRect(i17 + 1, this.f16584t + 1, (this.f16574j - i17) - 1, this.d - 1, f10, f10, paint3);
            }
        } else if (i10 == 48) {
            boolean z7 = this.f16583s;
            int i18 = this.b;
            if (!z7) {
                i18 = -i18;
            }
            int i19 = z7 ? this.d - (this.b / 2) : this.d;
            int i20 = i18 + this.f16584t;
            int i21 = this.f16585u;
            float f11 = this.f16574j - i21;
            float f12 = i19;
            float f13 = this.b;
            canvas.drawRoundRect(i21, i20, f11, f12, f13, f13, this.e);
            int i22 = this.f16583s ? this.f16576l - (this.b / 2) : this.f16576l;
            float f14 = i22;
            float f15 = this.b;
            canvas.drawRoundRect(0.0f, -r1, this.f16574j, f14, f15, f15, this.f16573i);
        } else if (i10 == 80) {
            int i23 = this.f16575k;
            float f16 = i23 - this.f16576l;
            float f17 = this.f16574j;
            float f18 = i23;
            float f19 = this.b;
            canvas.drawRoundRect(0.0f, f16, f17, f18, f19, f19, this.f16573i);
        } else if (i10 != 8388611) {
            if (i10 == 8388613) {
            }
        }
        super.onDraw(canvas);
    }

    public void setBackGroundTransparent(boolean z4) {
        this.f16568e0 = z4;
    }

    public void setBackgroundAlpha(int i10) {
        this.e.setAlpha(i10);
    }

    @JacocoForceIgnore
    public void setBlackMaskHeight(int i10) {
        this.f16576l = i10;
    }

    public void setBlackOriginHeight(int i10) {
        this.f16579o = i10;
    }

    public void setChangeColor(boolean z4) {
        this.f16566c0 = z4;
        int iA = Y.d.f10231c.a(R.color.foreground_normal, this.f16566c0);
        this.e.setColor(iA);
        this.f16573i.setColor(iA);
        this.f16581q = iA;
        invalidate();
    }

    public void setCurrentHeight(int i10) {
        this.d = i10;
    }

    public void setCurrentRadius(int i10) {
        this.b = i10;
    }

    public void setCurrentWidth(int i10) {
        this.f16565c = i10;
        if (this.f16578n) {
            Log.d(this.f16562a, C0644w3.i("setCurrentWidth ", i10), new Object[0]);
        }
    }

    public void setDebugEnable(boolean z4) {
        this.f16578n = z4;
    }

    public void setGravity(int i10) {
        this.f16577m = i10;
        if (this.f16578n) {
            Log.d(this.f16562a, C0644w3.i("setGravity ", i10), new Object[0]);
        }
    }

    public void setIsNeedDividingLine(boolean z4) {
        this.f16587x = z4;
    }

    public void setItemRowHeight(int i10) {
        this.f16560V = i10;
    }

    public void setItemWidth(int i10) {
        this.f16564b0 = i10;
    }

    public void setTopVerticalOffset(int i10) {
        this.f16584t = i10;
    }
}
