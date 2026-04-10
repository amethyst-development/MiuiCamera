package com.android.camera.fragment.presentation;

import F0.g;
import Y.d;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.PathInterpolator;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import com.android.camera.R;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public class LinearGradientSlideView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f14518a;
    public float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f14519c;
    public int d;
    public final Paint e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f14520f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public LinearGradient f14521g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Matrix f14522h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f14523i;

    public class a extends PathInterpolator {
        public a() {
            super(0.33f, 1.0f, 0.68f, 1.0f);
        }

        @Override // android.view.animation.PathInterpolator, android.animation.TimeInterpolator
        public final float getInterpolation(float f10) {
            float interpolation = super.getInterpolation(f10);
            LinearGradientSlideView linearGradientSlideView = LinearGradientSlideView.this;
            linearGradientSlideView.b = (1.0f - interpolation) * linearGradientSlideView.b;
            linearGradientSlideView.invalidate();
            return interpolation;
        }
    }

    public LinearGradientSlideView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet, -1, 0);
        Paint paint = new Paint();
        this.f14518a = paint;
        paint.setAntiAlias(true);
        Paint paint2 = this.f14518a;
        Paint.Style style = Paint.Style.FILL;
        paint2.setStyle(style);
        this.f14518a.setColor(ViewCompat.MEASURED_STATE_MASK);
        Paint paint3 = new Paint();
        this.e = paint3;
        paint3.setAntiAlias(true);
        this.e.setStyle(style);
        this.f14520f = context.getResources().getDimensionPixelSize(R.dimen.bvz);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0080  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(MotionEvent motionEvent, boolean z4, boolean z7, boolean z10) {
        float x2;
        float x6;
        int i10;
        int action;
        int i11 = g.c().b;
        boolean z11 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if (C3594c.c() || i11 == 0) {
            x2 = motionEvent.getX();
        } else if (i11 != 90) {
            if (i11 == 180) {
                x6 = motionEvent.getX();
            } else {
                if (i11 != 270) {
                    i10 = 0;
                    action = motionEvent.getAction();
                    if (action == 0) {
                        if (z4) {
                            this.d = i10;
                            return;
                        }
                        return;
                    }
                    if (action != 2) {
                        return;
                    }
                    if (!z10 || !z7) {
                        this.d = i10;
                        return;
                    }
                    float f10 = this.b + (i10 - this.d);
                    this.b = f10;
                    if (f10 <= 0.0f) {
                        this.b = 0.0f;
                        invalidate();
                        this.d = i10;
                        return;
                    }
                    float f11 = this.f14523i;
                    if (f10 < f11 || f11 == 0.0f) {
                        invalidate();
                        this.d = i10;
                        return;
                    } else {
                        this.b = f11;
                        invalidate();
                        this.d = i10;
                        return;
                    }
                }
                x6 = motionEvent.getY();
            }
            i10 = -((int) x6);
            action = motionEvent.getAction();
            if (action == 0) {
            }
        } else {
            x2 = motionEvent.getY();
        }
        i10 = (int) x2;
        action = motionEvent.getAction();
        if (action == 0) {
        }
    }

    public final void b() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.setDuration(200L);
        valueAnimatorOfFloat.setInterpolator(new a());
        valueAnimatorOfFloat.start();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        canvas.drawRect(0.0f, 0.0f, this.b, this.f14519c, this.f14518a);
        canvas.restore();
        canvas.save();
        float f10 = this.b;
        canvas.drawRect(f10, 0.0f, f10 + this.f14520f, this.f14519c, this.e);
        this.f14522h.setTranslate(this.b, 0.0f);
        this.f14521g.setLocalMatrix(this.f14522h);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, i10, 0.0f, d.f10231c.a(R.color.black, true), d.f10231c.a(R.color.transparent, true), Shader.TileMode.CLAMP);
        this.f14521g = linearGradient;
        this.e.setShader(linearGradient);
        this.f14522h = new Matrix();
        this.f14519c = i11;
    }
}
