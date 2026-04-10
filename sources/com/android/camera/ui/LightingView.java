package com.android.camera.ui;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.PathInterpolator;
import androidx.annotation.Nullable;
import com.android.camera.jacoco.JacocoIgnore;
import java.util.Objects;
import k5.C2837a;
import s0.C3290b;
import s0.C3294f;

/* JADX INFO: loaded from: classes2.dex */
public class LightingView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f16412a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k5.h f16413c;
    public final RectF d;
    public final RectF e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f16414f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f16415g;

    public LightingView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        k5.h hVar = new k5.h();
        hVar.f23271n = 1.0f;
        hVar.f23272o = 1.0f;
        hVar.f23274q = false;
        hVar.f23261a = new k5.j(context);
        hVar.b = new k5.i(context);
        hVar.f23266i = C3290b.p(1).top;
        this.f16413c = hVar;
        hVar.setCallback(this);
        this.d = new RectF();
        this.e = new RectF();
    }

    public final void a() {
        k5.h hVar = this.f16413c;
        hVar.a();
        hVar.f23273p = -1;
        hVar.f23262c = true;
        hVar.b.e = 8;
        k5.j jVar = hVar.f23261a;
        jVar.f22354m = 1.0f;
        jVar.m(0.548f);
        jVar.i(114);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        hVar.f23267j = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(380L);
        hVar.f23267j.setInterpolator(new PathInterpolator(0.25f, 0.1f, 0.25f, 1.0f));
        hVar.f23267j.addUpdateListener(new C2837a(hVar));
        hVar.f23267j.addListener(new k5.b(hVar));
        hVar.f23267j.start();
    }

    public RectF getFaceViewRectF() {
        return this.d;
    }

    public RectF getFocusRectF() {
        return this.e;
    }

    public boolean getIsFocusingSuccess() {
        k5.h hVar = this.f16413c;
        return hVar != null && hVar.f23273p == 2;
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        invalidate();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f16413c.setCallback(null);
        k5.h hVar = this.f16413c;
        hVar.f23273p = -1;
        hVar.f23262c = false;
        hVar.a();
        hVar.invalidateSelf();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        this.f16413c.draw(canvas);
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        if (View.MeasureSpec.getMode(i10) != 1073741824) {
            super.onMeasure(i10, i11);
            return;
        }
        this.f16412a = View.MeasureSpec.getSize(i10);
        int size = View.MeasureSpec.getSize(i11);
        this.b = size;
        setMeasuredDimension(this.f16412a, size);
        k5.h hVar = this.f16413c;
        if (hVar != null) {
            if (this.f16415g) {
                hVar.f23271n = 0.8f;
            } else {
                hVar.f23271n = 1.0f;
            }
            int i12 = this.f16412a;
            int i13 = this.b;
            int i14 = this.f16414f;
            hVar.f23264g = i12;
            hVar.f23265h = i13;
            float f10 = i12;
            hVar.d = f10 / 2.0f;
            hVar.e = (((f10 * 1.33f) / 2.0f) * 0.8f) + C3294f.b(24.0f);
            float f11 = hVar.e;
            float f12 = hVar.f23272o;
            hVar.e = f11 * f12;
            hVar.f23263f = ((Math.min(hVar.f23264g, hVar.f23265h) * 1.33f) / 2.0f) * f12;
            f0.u0 u0Var = (f0.u0) Z.a.i().v(f0.u0.class);
            Objects.requireNonNull(u0Var);
            int iB = u0Var.b();
            if (iB == 3) {
                float f13 = hVar.e;
                float f14 = hVar.f23266i;
                hVar.e = f13 + f14;
                hVar.f23263f += f14;
            } else if (iB == 4) {
                hVar.f23263f = Math.min(hVar.f23264g, hVar.f23265h) / 2.0f;
                hVar.e = Math.min(hVar.f23264g, hVar.f23265h) / 2.0f;
            }
            int i15 = hVar.f23264g;
            int i16 = hVar.f23265h;
            k5.j jVar = hVar.f23261a;
            jVar.f23275I = i15;
            jVar.f23276J = i16;
            k5.i iVar = hVar.b;
            if (i14 == 90 || i14 == 270) {
                jVar.g(hVar.d, hVar.f23263f, (((Math.min(i15, i16) * hVar.f23271n) * 1.33f) / 2.0f) / 1.15f);
                iVar.g(hVar.d, hVar.f23263f, (((Math.min(hVar.f23264g, hVar.f23265h) * hVar.f23271n) * 1.33f) / 2.0f) / 1.15f);
            } else {
                jVar.g(hVar.d, hVar.e, ((Math.min(i15, i16) * hVar.f23271n) * 1.33f) / 2.0f);
                iVar.g(hVar.d, hVar.e, ((Math.min(hVar.f23264g, hVar.f23265h) * hVar.f23271n) * 1.33f) / 2.0f);
            }
            float fMax = (Math.max(this.f16412a, this.b) / 2.0f) * 0.576f;
            float f15 = this.f16412a / 2.0f;
            float f16 = (this.b / 2.0f) * 0.8f;
            this.e.set(f15 - fMax, f16 - fMax, f15 + fMax, f16 + fMax);
        }
    }

    @JacocoIgnore(ignore = false, key = "isLightingVersion1", type = 2)
    public void setCinematicAspectRatio(boolean z4) {
        this.f16415g = z4;
        requestLayout();
    }

    public void setCircleHeightRatio(float f10) {
        this.f16413c.f23272o = f10;
    }

    public void setCircleRatio(float f10) {
        this.f16413c.f23271n = f10;
    }

    @JacocoIgnore(ignore = false, key = "isLightingVersion1", type = 2)
    public void setRotation(int i10) {
        this.f16414f = i10;
    }
}
