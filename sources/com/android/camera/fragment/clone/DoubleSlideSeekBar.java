package com.android.camera.fragment.clone;

import A3.F;
import Sb.c;
import Sb.i;
import V3.A;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import com.android.camera.fragment.clone.a;
import com.android.camera.log.Log;
import com.android.camera.module.TimeFreezeModule;
import com.xiaomi.fenshen.FenShenCam;

/* JADX INFO: loaded from: classes2.dex */
public class DoubleSlideSeekBar extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f13841a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f13842c;
    public int d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f13843f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f13844g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f13845h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f13846i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f13847j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f13848k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f13849l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Paint f13850m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final com.android.camera.fragment.clone.a f13851n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f13852o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f13853p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f13854q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public a f13855r;

    public interface a {
    }

    public DoubleSlideSeekBar(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.d = 400;
        this.e = 0;
        this.f13844g = 400;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, i.DoubleSlideSeekBar, 0, 0);
        this.f13842c = typedArrayObtainStyledAttributes.getColor(i.DoubleSlideSeekBar_BoxColor, ViewCompat.MEASURED_STATE_MASK);
        this.b = (int) typedArrayObtainStyledAttributes.getDimension(i.DoubleSlideSeekBar_imageHeight, (int) ((20.0f * getContext().getResources().getDisplayMetrics().density) + 0.5f));
        Resources resources = context.getResources();
        int color = typedArrayObtainStyledAttributes.getColor(i.DoubleSlideSeekBar_backgroundColor, resources.getColor(Sb.b.double_slide_seek_bar_background_color, null));
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(i.DoubleSlideSeekBar_lineWidth, resources.getDimensionPixelSize(c.double_slide_seek_bar_line_width));
        int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(i.DoubleSlideSeekBar_axisWidth, resources.getDimensionPixelSize(c.double_slide_seek_bar_axis_width));
        int dimensionPixelSize3 = typedArrayObtainStyledAttributes.getDimensionPixelSize(i.DoubleSlideSeekBar_axisTouchWidth, resources.getDimensionPixelSize(c.double_slide_seek_bar_axis_touch_width));
        int dimensionPixelSize4 = typedArrayObtainStyledAttributes.getDimensionPixelSize(i.DoubleSlideSeekBar_selectedStrokeWidth, resources.getDimensionPixelSize(c.double_slide_seek_bar_selected_stroke_width));
        int dimensionPixelSize5 = typedArrayObtainStyledAttributes.getDimensionPixelSize(i.DoubleSlideSeekBar_innerCornerRatio, resources.getDimensionPixelSize(c.double_slide_seek_bar_inner_corner_ratio));
        int dimensionPixelSize6 = typedArrayObtainStyledAttributes.getDimensionPixelSize(i.DoubleSlideSeekBar_cornerRatio, resources.getDimensionPixelSize(c.double_slide_seek_bar_corner_ratio));
        int dimensionPixelSize7 = typedArrayObtainStyledAttributes.getDimensionPixelSize(i.DoubleSlideSeekBar_pointRatio, resources.getDimensionPixelSize(c.double_slide_seek_bar_point_ratio));
        int dimensionPixelSize8 = typedArrayObtainStyledAttributes.getDimensionPixelSize(i.DoubleSlideSeekBar_textWidth, resources.getDimensionPixelSize(c.double_slide_seek_bar_text_width));
        int dimensionPixelSize9 = typedArrayObtainStyledAttributes.getDimensionPixelSize(i.DoubleSlideSeekBar_textMargin, resources.getDimensionPixelSize(c.double_slide_seek_bar_text_margin));
        String string = typedArrayObtainStyledAttributes.getString(i.DoubleSlideSeekBar_tintText);
        a.C0210a c0210a = new a.C0210a();
        c0210a.f13942a = color;
        c0210a.b = dimensionPixelSize;
        c0210a.f13943c = dimensionPixelSize2;
        c0210a.d = dimensionPixelSize3;
        c0210a.e = dimensionPixelSize4;
        c0210a.f13944f = dimensionPixelSize5;
        c0210a.f13945g = dimensionPixelSize6;
        c0210a.f13946h = dimensionPixelSize7;
        c0210a.f13947i = dimensionPixelSize8;
        c0210a.f13948j = dimensionPixelSize9;
        c0210a.f13949k = string;
        typedArrayObtainStyledAttributes.recycle();
        com.android.camera.fragment.clone.a aVar = new com.android.camera.fragment.clone.a(c0210a);
        this.f13851n = aVar;
        this.f13841a = aVar.d;
        this.f13849l = aVar.f13928g;
        this.f13847j = this.e;
        this.f13848k = this.f13844g;
    }

    public final void a() {
        a aVar = this.f13855r;
        if (aVar != null) {
            int i10 = this.f13847j;
            int i11 = this.e;
            float f10 = this.d;
            TimeFreezeModule timeFreezeModule = TimeFreezeModule.this;
            timeFreezeModule.minFreezeRatio = ((i10 - i11) * 1.0f) / f10;
            timeFreezeModule.maxFreezeRatio = ((this.f13848k - i11) * 1.0f) / f10;
            Log.i("TimeFreezeModule", "double slide low: " + timeFreezeModule.minFreezeRatio + ", max:" + timeFreezeModule.maxFreezeRatio, new Object[0]);
            FenShenCam.onMoveDoubleSeekBar(timeFreezeModule.minFreezeRatio, timeFreezeModule.maxFreezeRatio);
        }
    }

    public final void b(float f10, float f11) {
        if (f10 > f11) {
            Log.e("DoubleSlideSeekBar", "setFreezeValue mix " + f10 + " > max " + f11 + " !!!", new Object[0]);
            return;
        }
        if (f10 < 0.0f) {
            f10 = 0.0f;
        }
        this.f13852o = f10;
        if (f11 < 0.0f) {
            this.f13853p = 0.0f;
        } else if (f11 > 1.0f) {
            this.f13853p = 1.0f;
        } else {
            this.f13853p = f11;
        }
        float f12 = this.d;
        int i10 = this.e;
        int i11 = ((int) (f10 * f12)) + i10;
        this.f13847j = i11;
        int i12 = ((int) (this.f13853p * f12)) + i10;
        this.f13848k = i12;
        this.f13851n.a(i11, i12);
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.f13843f = getHeight();
        if (this.f13850m == null) {
            this.f13850m = new Paint();
        }
        this.f13850m.setAntiAlias(true);
        Paint paint = this.f13850m;
        float f10 = this.f13841a;
        paint.setStrokeWidth(f10 / 2.0f);
        this.f13850m.setColor(this.f13842c);
        int i10 = this.f13854q;
        if (i10 > 0) {
            canvas.drawRoundRect(i10, f10, i10 + r2, this.f13843f - r2, f10, f10, this.f13850m);
        }
        com.android.camera.fragment.clone.a aVar = this.f13851n;
        aVar.getClass();
        canvas.save();
        canvas.clipRect(0, 0, aVar.f13934m, aVar.f13941t);
        Paint paint2 = new Paint();
        paint2.setColor(aVar.f13926c);
        float f11 = aVar.d;
        paint2.setStrokeWidth(f11);
        paint2.setStyle(Paint.Style.FILL_AND_STROKE);
        canvas.drawRect(aVar.f13939r, aVar.f13935n, aVar.f13940s, aVar.f13936o, paint2);
        paint2.setColor(-1);
        int i11 = aVar.f13937p;
        int i12 = aVar.f13930i;
        float f12 = aVar.f13935n;
        float f13 = aVar.f13939r;
        float f14 = aVar.f13936o;
        float f15 = aVar.f13931j;
        canvas.drawRoundRect(i11 + i12, f12, f13, f14, f15, f15, paint2);
        canvas.drawRect(r0 - r6, aVar.f13935n, aVar.f13939r, aVar.f13936o, paint2);
        canvas.drawRoundRect(aVar.f13940s, aVar.f13935n, aVar.f13938q - i12, aVar.f13936o, f15, f15, paint2);
        canvas.drawRect(aVar.f13940s, aVar.f13935n, r0 + r6, aVar.f13936o, paint2);
        paint2.setColor(Integer.MIN_VALUE);
        paint2.setStrokeWidth(0.0f);
        int i13 = aVar.f13941t >> 1;
        int i14 = aVar.f13937p + i12;
        int i15 = aVar.f13927f;
        int i16 = i15 >> 1;
        float f16 = i13;
        float f17 = aVar.f13932k;
        canvas.drawCircle(i14 + i16, f16, f17, paint2);
        canvas.drawCircle(aVar.f13940s + i16, f16, f17, paint2);
        canvas.restore();
        canvas.save();
        if (aVar.f13940s - aVar.f13939r > aVar.f13933l) {
            Paint paint3 = aVar.f13925a;
            Paint.FontMetrics fontMetrics = paint3.getFontMetrics();
            float f18 = fontMetrics.bottom;
            float f19 = ((aVar.f13936o - aVar.f13935n) >> 1) + (((f18 - fontMetrics.top) / 2.0f) - f18);
            int i17 = aVar.f13937p;
            canvas.drawText(aVar.b, i17 + ((aVar.f13938q - i17) >> 1), f19, paint3);
        }
        canvas.clipRect(i15, 0, aVar.f13934m - i15, aVar.f13941t);
        paint2.setColor(-1);
        paint2.setStrokeWidth(f11);
        paint2.setStyle(Paint.Style.STROKE);
        float f20 = aVar.f13939r;
        float f21 = aVar.f13935n;
        float f22 = aVar.f13940s;
        float f23 = aVar.f13936o;
        float f24 = aVar.f13929h;
        canvas.drawRoundRect(f20, f21, f22, f23, f24, f24, paint2);
        canvas.drawRect(aVar.f13939r, aVar.f13935n, aVar.f13940s, aVar.f13936o, paint2);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        int iMax = mode == 1073741824 ? Math.max(size, this.f13849l * 2) : Math.min(size, this.f13849l * 2);
        int i12 = this.f13849l;
        int i13 = iMax - (i12 * 2);
        this.d = i13;
        this.f13844g = i13 + i12;
        this.e = i12;
        b(this.f13852o, this.f13853p);
        setMeasuredDimension(iMax, Math.max(View.MeasureSpec.getSize(i11), this.b));
    }

    @Override // android.view.View
    public final void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        int width = getWidth();
        int height = getHeight();
        com.android.camera.fragment.clone.a aVar = this.f13851n;
        aVar.getClass();
        aVar.f13934m = width;
        aVar.f13941t = height;
        int i14 = aVar.e;
        aVar.f13935n = i14;
        aVar.f13936o = height - i14;
        aVar.a(0, width);
        aVar.a(this.f13847j, this.f13848k);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        float x2 = motionEvent.getX();
        float y10 = motionEvent.getY();
        int action = motionEvent.getAction();
        boolean z4 = false;
        if (action == 0) {
            boolean z7 = Math.abs(y10 - 0.0f) < ((float) this.f13843f);
            float f10 = this.f13847j;
            boolean z10 = x2 < f10 && Math.abs(x2 - f10) < ((float) this.f13849l);
            float f11 = this.f13848k;
            if (x2 > f11 && Math.abs(x2 - f11) < this.f13849l) {
                z4 = true;
            }
            if (z7 && z10) {
                this.f13845h = true;
                a aVar = this.f13855r;
                if (aVar != null) {
                    TimeFreezeModule.this.pausePlayEffect();
                    FenShenCam.editMultiCopy();
                }
            } else if (z7 && z4) {
                this.f13846i = true;
                a aVar2 = this.f13855r;
                if (aVar2 != null) {
                    TimeFreezeModule.this.pausePlayEffect();
                    FenShenCam.editMultiCopy();
                }
            }
        } else if (action != 1) {
            if (action == 2) {
                int i10 = (int) x2;
                if (this.f13845h) {
                    int i11 = this.e;
                    int i12 = this.f13848k;
                    if (i11 >= i10 || i10 > i12) {
                        i10 = i10 > i12 ? i12 : i11;
                    }
                    this.f13847j = i10;
                    a();
                } else if (this.f13846i) {
                    int i13 = this.f13847j;
                    int i14 = this.f13844g;
                    if (i13 >= i10 || i10 > i14) {
                        i10 = i10 > i14 ? i14 : i13;
                    }
                    this.f13848k = i10;
                    a();
                }
                postInvalidate();
            }
        } else if (this.f13846i || this.f13845h) {
            this.f13846i = false;
            this.f13845h = false;
            if (this.f13855r != null) {
                FenShenCam.saveDraft();
                A.a().H8(-1.0f);
            }
        }
        this.f13851n.a(this.f13847j, this.f13848k);
        return true;
    }

    public void setOnRangeListener(a aVar) {
        this.f13855r = aVar;
    }

    public void setPlayPos(float f10) {
        if (f10 > 0.0f) {
            this.f13854q = ((int) (f10 * this.d)) + this.e;
        } else {
            this.f13854q = -1;
        }
        post(new F(this, 13));
    }
}
