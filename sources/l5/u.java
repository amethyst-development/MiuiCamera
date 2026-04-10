package l5;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;

/* JADX INFO: loaded from: classes2.dex */
public final class u extends D<q> {
    public float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f23769c;
    public RectF d;
    public RectF e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f23770f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f23771g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f23772h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f23773i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Paint f23774j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f23775k;

    @Override // l5.D
    public final void b() {
        float f10 = this.f23770f;
        this.f23771g = f10;
        this.f23772h = f10;
        this.f23773i = f10;
    }

    @Override // l5.D
    public final void c(Canvas canvas) {
        P p10 = this.f23637a;
        float f10 = ((q) p10).f22337A * this.f23769c * this.f23773i;
        boolean z4 = ((q) p10).b;
        Paint paint = this.f23774j;
        RectF rectF = this.d;
        if (!z4) {
            rectF.set(((q) p10).f22366y - f10, ((q) p10).f22367z - f10, ((q) p10).f22366y + f10, ((q) p10).f22367z + f10);
            float f11 = this.b;
            canvas.drawRoundRect(rectF, f10 * f11, f10 * f11, paint);
            return;
        }
        float f12 = f10 * 2.0f;
        float f13 = f12 / 2.0f;
        float f14 = ((q) p10).f22366y - f13;
        float f15 = ((q) p10).f22366y + f13;
        float f16 = (1.19f * f12) / 2.0f;
        float f17 = ((q) p10).f22367z - f16;
        float f18 = ((q) p10).f22367z + f16;
        rectF.set(f14, f17, (f12 / 3.0f) + f14, f18);
        RectF rectF2 = this.e;
        rectF2.set(((f12 * 2.0f) / 3.0f) + f14, f17, f15, f18);
        float f19 = this.f23775k;
        canvas.drawRoundRect(rectF, f19, f19, paint);
        canvas.drawRoundRect(rectF2, f19, f19, paint);
    }

    @Override // l5.D
    public final boolean d() {
        return true;
    }

    @Override // l5.D
    public final void e() {
        float f10 = this.f23770f;
        this.f23771g = f10;
        this.f23772h = f10;
        this.f23773i = f10;
    }

    @Override // l5.D
    public final void f(float f10) {
        float f11 = this.f23771g;
        float f12 = this.f23772h;
        if (f11 != f12) {
            this.f23773i = D.a(f12, f11, f10);
        }
    }
}
