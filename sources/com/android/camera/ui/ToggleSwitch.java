package com.android.camera.ui;

import A.E3;
import V3.R0;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Checkable;
import android.widget.CompoundButton;
import c3.C1420d;
import java.util.Optional;

/* JADX INFO: loaded from: classes2.dex */
public class ToggleSwitch extends CompoundButton implements Checkable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f16661a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f16662c;
    public final int d;
    public final int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f16663f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f16664g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f16665h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f16666i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f16667j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f16668k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f16669l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final float f16670m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f16671n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f16672o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f16673p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f16674q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f16675r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public ValueAnimator f16676s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f16677t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f16678u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public b f16679w;

    public interface a {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f16680a;
        public static final b b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final b f16681c;
        public static final b d;
        public static final /* synthetic */ b[] e;

        static {
            b bVar = new b("SWITCHING_ANIM_OFF", 0);
            f16680a = bVar;
            b bVar2 = new b("SWITCHING_ANIM_ON", 1);
            b = bVar2;
            b bVar3 = new b("SWITCH_ON", 2);
            f16681c = bVar3;
            b bVar4 = new b("SWITCH_OFF", 3);
            d = bVar4;
            e = new b[]{bVar, bVar2, bVar3, bVar4};
        }

        public b() {
            throw null;
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) e.clone();
        }
    }

    public ToggleSwitch(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f16665h = com.android.camera.data.data.c.VALUE_ON;
        this.f16666i = com.android.camera.data.data.c.VALUE_OFF;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, E3.ToggleSwitch);
        this.f16661a = typedArrayObtainStyledAttributes.getColor(0, -2013265920);
        this.b = typedArrayObtainStyledAttributes.getColor(1, -1275068417);
        this.f16662c = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, c(1.0f));
        this.d = typedArrayObtainStyledAttributes.getColor(11, -13391105);
        this.e = typedArrayObtainStyledAttributes.getColor(13, 1291845632);
        this.f16663f = typedArrayObtainStyledAttributes.getDimension(14, (getResources().getDisplayMetrics().density * 1.33f) + 0.5f);
        this.f16664g = typedArrayObtainStyledAttributes.getDimensionPixelSize(12, c(2.0f));
        String str = (String) typedArrayObtainStyledAttributes.getText(8);
        this.f16665h = str;
        String str2 = (String) typedArrayObtainStyledAttributes.getText(4);
        this.f16666i = str2;
        this.f16667j = typedArrayObtainStyledAttributes.getInteger(9, -1);
        this.f16668k = typedArrayObtainStyledAttributes.getInteger(5, -1275068417);
        this.f16669l = typedArrayObtainStyledAttributes.getColor(6, -1090519040);
        this.f16670m = typedArrayObtainStyledAttributes.getDimension(7, (1.33f * getResources().getDisplayMetrics().density) + 0.5f);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(10, 48);
        this.f16671n = dimensionPixelSize;
        this.f16673p = typedArrayObtainStyledAttributes.getBoolean(3, false);
        typedArrayObtainStyledAttributes.recycle();
        this.f16672o = 200;
        Rect rect = new Rect();
        Rect rect2 = new Rect();
        Paint paint = new Paint();
        paint.setTextSize(dimensionPixelSize);
        paint.getTextBounds(str, 0, str.length(), rect);
        paint.getTextBounds(str2, 0, str2.length(), rect2);
        this.f16677t = rect.width();
        this.f16678u = rect2.width();
        this.f16679w = this.f16673p ? b.f16681c : b.d;
        setClickable(true);
    }

    public final float[] a() {
        int width = getWidth();
        float height = getHeight() - 0.0f;
        return new float[]{0.0f, 0.0f, width - 0.0f, height, (height - 0.0f) * 0.5f};
    }

    public final float[] b(float f10) {
        int width = getWidth();
        int height = getHeight();
        int i10 = this.f16664g;
        int i11 = this.f16662c;
        float f11 = width / 2.0f;
        float f12 = (((i10 / 2.0f) + f11) * f10) + ((1.0f - f10) * (i10 + i11));
        float f13 = i10 + i11;
        float f14 = ((height - (i10 * 2)) + f13) - (i11 * 2);
        return new float[]{f12, f13, ((f11 - i11) - ((i10 * 3.0f) / 2.0f)) + f12, f14, (f14 - f13) * 0.5f};
    }

    public final int c(float f10) {
        return (int) ((f10 * getResources().getDisplayMetrics().density) + 0.5f);
    }

    public final void d(Canvas canvas, int i10, float[] fArr, boolean z4) {
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        paint.setStrokeCap(Paint.Cap.SQUARE);
        RectF rectF = new RectF();
        paint.setColor(i10);
        if (z4) {
            paint.setShadowLayer(this.f16663f, 0.0f, 0.0f, this.e);
        }
        rectF.set(fArr[0], fArr[1], fArr[2], fArr[3]);
        float f10 = fArr[4];
        canvas.drawRoundRect(rectF, f10, f10, paint);
    }

    public final void e(Canvas canvas, int i10) {
        int i11 = this.f16662c;
        if (i11 <= 0) {
            return;
        }
        int width = getWidth();
        float f10 = i11 / 2.0f;
        float f11 = i11 / 2.0f;
        float height = getHeight() - f11;
        float f12 = (height - f11) * 0.5f;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(i10);
        paint.setStrokeWidth(i11);
        RectF rectF = new RectF();
        rectF.set(f10, f11, width - f10, height);
        canvas.drawRoundRect(rectF, f12, f12, paint);
    }

    public final void f(Canvas canvas) {
        int i10 = this.f16662c;
        int i11 = this.f16664g;
        int i12 = this.f16667j;
        int i13 = this.f16669l;
        float f10 = this.f16670m;
        int i14 = this.f16668k;
        int i15 = this.f16671n;
        String str = this.f16666i;
        if (str != null) {
            Paint paint = new Paint(1);
            paint.setTextAlign(Paint.Align.LEFT);
            paint.setTextSize(i15);
            Paint.FontMetricsInt fontMetricsInt = paint.getFontMetricsInt();
            int measuredHeight = getMeasuredHeight() - fontMetricsInt.bottom;
            int i16 = fontMetricsInt.top;
            int i17 = ((measuredHeight + i16) / 2) - i16;
            if (this.f16673p) {
                paint.setColor(i14);
                paint.setShadowLayer(f10, 0.0f, 0.0f, i13);
            } else {
                paint.setColor(i12);
            }
            canvas.drawText(str, ((((i11 / 2.0f) + (getWidth() * 0.5f)) + i10) - this.f16678u) * 0.5f, i17, paint);
        }
        String str2 = this.f16665h;
        if (str2 != null) {
            Paint paint2 = new Paint(1);
            paint2.setTextAlign(Paint.Align.LEFT);
            paint2.setTextSize(i15);
            Paint.FontMetricsInt fontMetricsInt2 = paint2.getFontMetricsInt();
            int measuredHeight2 = getMeasuredHeight() - fontMetricsInt2.bottom;
            int i18 = fontMetricsInt2.top;
            int i19 = ((measuredHeight2 + i18) / 2) - i18;
            if (this.f16673p) {
                paint2.setColor(i12);
            } else {
                paint2.setColor(i14);
                paint2.setShadowLayer(f10, 0.0f, 0.0f, i13);
            }
            canvas.drawText(str2, (((((getWidth() * 3.0f) / 2.0f) - (i11 / 2.0f)) - i10) - this.f16677t) * 0.5f, i19, paint2);
        }
    }

    public String getTextOff() {
        return this.f16666i;
    }

    public String getTextOn() {
        return this.f16665h;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public final boolean isChecked() {
        return this.f16673p;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        setLayerType(1, null);
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = (width - paddingLeft) - getPaddingRight();
        int paddingBottom = (height - paddingTop) - getPaddingBottom();
        int width2 = getWidth();
        int height2 = getHeight();
        canvas.translate(androidx.appcompat.widget.a.b(paddingRight, width2, 2, paddingLeft), androidx.appcompat.widget.a.b(paddingBottom, height2, 2, paddingTop));
        int iOrdinal = this.f16679w.ordinal();
        int i10 = this.d;
        int i11 = this.b;
        int i12 = this.f16661a;
        if (iOrdinal == 0) {
            d(canvas, i12, a(), false);
            e(canvas, i11);
            d(canvas, i10, b(1.0f - this.f16675r), true);
            f(canvas);
            return;
        }
        if (iOrdinal == 1) {
            d(canvas, i12, a(), false);
            e(canvas, i11);
            d(canvas, i10, b(this.f16675r), true);
            f(canvas);
            return;
        }
        if (iOrdinal == 2) {
            d(canvas, i12, a(), false);
            d(canvas, i10, b(1.0f), true);
            e(canvas, i11);
            f(canvas);
            return;
        }
        if (iOrdinal != 3) {
            return;
        }
        d(canvas, i12, a(), false);
        d(canvas, i10, b(0.0f), true);
        e(canvas, i11);
        f(canvas);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i10, int i11) {
        super.onMeasure(i11, i10);
        int size = View.MeasureSpec.getSize(i10);
        int size2 = View.MeasureSpec.getSize(i11);
        int mode = View.MeasureSpec.getMode(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int paddingRight = getPaddingRight() + getPaddingLeft() + c(54.0f) + this.f16677t + this.f16678u;
        int paddingBottom = getPaddingBottom() + getPaddingTop() + c(28.0f);
        if (mode != Integer.MIN_VALUE) {
            paddingRight = Math.max(paddingRight, size);
        }
        if (mode2 != Integer.MIN_VALUE) {
            paddingBottom = Math.max(paddingBottom, size2);
        }
        setMeasuredDimension(paddingRight, paddingBottom);
    }

    public void setAnimDuration(int i10) {
        this.f16672o = i10;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z4) {
        int i10 = 2;
        if (this.f16674q || this.f16673p == z4) {
            return;
        }
        this.f16673p = z4;
        if (z4) {
            this.f16679w = b.b;
        } else {
            this.f16679w = b.f16680a;
        }
        if (!isAttachedToWindow() || !isLaidOut()) {
            ValueAnimator valueAnimator = this.f16676s;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.f16675r = 0.0f;
            if (this.f16673p) {
                this.f16679w = b.f16681c;
                return;
            } else {
                this.f16679w = b.d;
                return;
            }
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f16676s = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(this.f16672o);
        this.f16676s.setInterpolator(new Ui.o());
        this.f16676s.addUpdateListener(new t0(this));
        this.f16676s.addListener(new C1420d(this, i10));
        if (this.f16676s.isRunning()) {
            return;
        }
        this.f16676s.start();
        this.f16675r = 0.0f;
    }

    public void setOnCheckedChangeListener(a aVar) {
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public final void toggle() {
        Optional<R0> optionalImpl = R0.impl();
        if (optionalImpl.isPresent() && optionalImpl.get().isDoingAction()) {
            return;
        }
        setChecked(!this.f16673p);
    }
}
