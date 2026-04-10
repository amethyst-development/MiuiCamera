package l5;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import h5.AbstractC2686c;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class r extends AbstractC2686c {

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public float f23736I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public boolean f23737J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public RectF f23738K;
    public ArrayList L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public ArrayList f23739M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public Paint f23740N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public int f23741O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public RectF f23742P;

    public r(Context context) {
        super(context);
        this.f23736I = 3.0f;
        this.f23741O = 102;
    }

    @Override // h5.AbstractC2686c
    public final void a(Canvas canvas) {
        float f10;
        if (this.f23737J) {
            this.b = false;
        }
        boolean z4 = this.b;
        Paint paint = this.f22347f;
        if (!z4) {
            float f11 = this.f22337A * this.f22354m;
            float f12 = this.f22366y;
            float f13 = this.f22367z;
            this.f23742P.set(f12 - f11, f13 - f11, f12 + f11, f13 + f11);
            canvas.drawCircle(this.f23742P.centerX(), this.f23742P.centerY(), f11, paint);
            return;
        }
        float f14 = this.f22337A * this.f22354m;
        float f15 = this.f22366y;
        float f16 = this.f22367z;
        paint.setAlpha(this.f23741O);
        this.f23738K.set(f15 - f14, f16 - f14, f15 + f14, f16 + f14);
        boolean z7 = this.f22346c;
        float f17 = (z7 ? 0.0f : this.f22345a) - 90.0f;
        float fMax = Math.max(0.0f, z7 ? this.f22345a : 360.0f - this.f22345a);
        paint.setAlpha(255);
        ArrayList arrayList = this.L;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            f10 = f17;
            while (it.hasNext()) {
                float fFloatValue = ((Float) it.next()).floatValue() - 90.0f;
                float f18 = this.f23736I;
                float f19 = (fFloatValue - f10) - f18;
                canvas.drawArc(this.f23738K, f10 + f18, f19 > 0.0f ? f19 : 0.0f, false, this.f22347f);
                f10 = fFloatValue;
            }
        } else {
            f10 = f17;
        }
        float f20 = f17 + fMax;
        if (f10 != f20) {
            float f21 = this.f23736I;
            float f22 = (f20 - f10) - f21;
            canvas.drawArc(this.f23738K, f10 + f21, f22 > 0.0f ? f22 : 0.0f, false, this.f22347f);
        }
        paint.setColor(this.f22355n);
    }

    @Override // h5.AbstractC2686c
    public final void c(Context context) {
        Paint paint = this.f22347f;
        paint.setAntiAlias(true);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        this.f23738K = new RectF();
        Paint paint2 = new Paint();
        this.f23740N = paint2;
        paint2.setAntiAlias(true);
        this.f23740N.setStyle(style);
        this.f23740N.setColor(-1);
        this.f23740N.setAlpha(20);
        this.f23742P = new RectF();
    }

    @Override // h5.AbstractC2686c
    public final void d() {
        super.d();
        p(false);
        this.f22347f.setShader(null);
        this.f23741O = 102;
    }

    public final void o() {
        ArrayList arrayList = this.L;
        if (arrayList != null) {
            arrayList.clear();
        }
    }

    public final void p(boolean z4) {
        this.f23737J = !z4;
        this.f23736I = z4 ? 3.0f : 0.0f;
    }
}
