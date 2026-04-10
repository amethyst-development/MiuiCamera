package i5;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import androidx.core.view.ViewCompat;
import h5.AbstractC2687d;
import s0.C3294f;

/* JADX INFO: loaded from: classes2.dex */
public final class w extends AbstractC2687d {

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public Paint f22689Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(Context context) {
        super(context);
        kotlin.jvm.internal.l.f(context, "context");
        this.f22372N = 33;
    }

    @Override // h5.AbstractC2686c
    public final void a(Canvas canvas) {
        if (this.e != 0) {
            return;
        }
        this.f22689Y.setAlpha(this.f22372N);
        p(canvas, this.f22689Y, this.L + 2.0f, this.f22371M + 2.0f, this.f22368I);
        Paint paint = this.f22347f;
        paint.setColor(this.f22355n);
        paint.setAlpha(this.f22356o);
        p(canvas, paint, this.L, this.f22371M, this.f22368I);
    }

    @Override // h5.AbstractC2686c
    public final void c(Context context) {
        q();
    }

    public final void p(Canvas canvas, Paint paint, float f10, float f11, float f12) {
        float f13 = this.f22367z;
        float f14 = this.f22370K;
        float f15 = this.f22354m;
        float f16 = f14 * f15;
        float f17 = f13 - f16;
        float f18 = this.f22366y;
        float f19 = this.f22369J * f15;
        float f20 = f19 + f18;
        float f21 = f16 + f13;
        float f22 = f18 - f19;
        float f23 = f17 + f11;
        float f24 = (f17 + f12) - 1.0f;
        float f25 = (f22 + f12) - 1.0f;
        float f26 = f22 + f10;
        float f27 = 2.0f * f12;
        float f28 = f22 + f27;
        float f29 = f17 + f27;
        RectF rectF = new RectF(f22, f17, f28, f29);
        canvas.drawLines(new float[]{f22, f23, f22, f24, f25, f17, f26, f17}, paint);
        canvas.drawArc(rectF, 180.0f, 90.0f, false, paint);
        float f30 = f21 - f11;
        float f31 = (f20 + 1.0f) - f12;
        float f32 = f20 - f10;
        float f33 = f20 - f27;
        float f34 = f21 - f27;
        RectF rectF2 = new RectF(f33, f34, f20, f21);
        canvas.drawLines(new float[]{f20, f30, f20, (f21 - f12) + 1.0f, f31, f21, f32, f21}, paint);
        canvas.drawArc(rectF2, 0.0f, 90.0f, false, paint);
        RectF rectF3 = new RectF(f22, f34, f28, f21);
        canvas.drawLines(new float[]{f22, f30, f22, (f21 + 1.0f) - f12, f25, f21, f26, f21}, paint);
        canvas.drawArc(rectF3, 90.0f, 90.0f, false, paint);
        RectF rectF4 = new RectF(f33, f17, f20, f29);
        canvas.drawLines(new float[]{f20, f23, f20, f24, f31, f17, f32, f17}, paint);
        canvas.drawArc(rectF4, 270.0f, 90.0f, false, paint);
    }

    public final void q() {
        Paint paint = this.f22347f;
        paint.setAntiAlias(true);
        paint.setStrokeWidth(this.f22357p);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setAlpha(this.f22356o);
        Paint paint2 = new Paint();
        this.f22689Y = paint2;
        paint2.setAntiAlias(true);
        this.f22689Y.setStrokeWidth(this.f22357p + 4.0f);
        this.f22689Y.setStyle(style);
        this.f22689Y.setColor(ViewCompat.MEASURED_STATE_MASK);
        this.f22689Y.setAlpha(this.f22372N);
    }

    public final void r(float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17) {
        this.f22338B = f10;
        this.f22339C = f11;
        this.f22340D = f12;
        this.f22341E = this.f22366y;
        this.f22342F = this.f22367z;
        this.f22343G = this.f22337A;
        this.f22375Q = f12;
        this.f22376R = f13;
        this.f22381W = f14;
        this.f22382X = f15;
        this.f22361t = f16;
        this.f22374P = f17;
        this.f22375Q = Math.max(f12, C3294f.b(5.0f));
        this.f22376R = Math.max(f13, C3294f.b(5.0f));
        if (this.f22375Q < C3294f.b(24.0f)) {
            float fB = this.f22375Q / C3294f.b(24.0f);
            this.f22374P = fB * f17;
            this.f22381W = fB * f14;
        }
        if (this.f22376R < C3294f.b(24.0f)) {
            float fB2 = this.f22376R / C3294f.b(24.0f);
            this.f22374P = f17 * fB2;
            this.f22382X = fB2 * f14;
        }
    }
}
