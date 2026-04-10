package com.android.camera.ui;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import com.android.camera.R;

/* JADX INFO: renamed from: com.android.camera.ui.c0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1572c0 extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Paint f16845a;
    public Paint b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Rect f16846c;
    public boolean d;
    public float e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f16847f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f16848g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f16849h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Path f16850i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Path f16851j;

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.d) {
            RectF rectF = new RectF(this.f16846c);
            float f10 = this.f16849h;
            canvas.drawRoundRect(rectF, f10, f10, this.f16845a);
            return;
        }
        Rect rect = this.f16846c;
        if (this.f16849h > 0.0f) {
            return;
        }
        float f11 = rect.top + 2.0f;
        float f12 = rect.bottom - 2.0f;
        float f13 = rect.right;
        float f14 = rect.left;
        canvas.drawLine(f14, f11, f14 + this.e, f11, this.b);
        float f15 = this.f16847f;
        float f16 = f14 + f15;
        canvas.drawLine(f16, f11 + f15, f16, f11 + this.e, this.b);
        canvas.drawLine(f13, f12, f13 - this.e, f12, this.b);
        float f17 = this.f16847f;
        float f18 = f13 - f17;
        canvas.drawLine(f18, f12 - f17, f18, f12 - this.e, this.b);
        canvas.drawLine(f14, f12, f14 + this.e, f12, this.b);
        float f19 = this.f16847f;
        float f20 = f14 + f19;
        canvas.drawLine(f20, f12 - f19, f20, f12 - this.e, this.b);
        canvas.drawLine(f13, f11, f13 - this.e, f11, this.b);
        float f21 = this.f16847f;
        float f22 = f13 - f21;
        canvas.drawLine(f22, f11 + f21, f22, f11 + this.e, this.b);
    }

    public void setChangeColor(boolean z4) {
        this.f16848g = z4;
        this.b.setColor(Y.d.f10231c.a(R.color.recording_time_denominator, this.f16848g));
        invalidate();
    }
}
