package l5;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import h5.AbstractC2686c;
import s0.C3294f;

/* JADX INFO: loaded from: classes2.dex */
public final class y extends AbstractC2686c {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final float f23811b0 = C3294f.b(2.2f);

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final float f23812c0 = C3294f.b(1.2f);

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public float f23813I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public float f23814J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public float f23815K;
    public float L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public float f23816M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public float f23817N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public float f23818O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public float f23819P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public float f23820Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public float f23821R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public float f23822S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public float f23823T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public float f23824U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public float f23825V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public boolean f23826W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public float f23827X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public D f23828Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public float f23829Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public float f23830a0;

    @Override // h5.AbstractC2686c
    public final void a(Canvas canvas) {
        D d = this.f23828Y;
        if (d != null && d.d()) {
            this.f23828Y.c(canvas);
            return;
        }
        float f10 = this.f22337A * this.f22354m;
        float f11 = this.f23829Z - this.f23830a0;
        this.f23829Z = f11;
        if (this.f22345a - this.f23827X < 0.0f) {
            this.f23826W = !this.f23826W;
        }
        int i10 = 0;
        while (i10 < 60) {
            canvas.save();
            f11 += i10 == 0 ? 0.0f : (i10 <= 52 || i10 >= 60) ? this.f23821R : this.f23818O;
            canvas.rotate(f11, this.f22366y, this.f22367z);
            int i11 = this.f22356o;
            if (this.b) {
                i11 = (f11 == 0.0f && this.d) ? 255 : f11 < this.f22345a ? 102 : 102;
            }
            Paint paint = this.f22347f;
            paint.setAlpha(i11);
            float f12 = this.L;
            if (i10 == 15 || i10 == 30 || i10 == 45 || i10 == 0) {
                f12 = this.f23824U;
            }
            float f13 = this.f22366y;
            float f14 = this.f22367z - f10;
            canvas.drawLine(f13, f14, f13, f14 + f12, paint);
            canvas.restore();
            i10++;
        }
        this.f23827X = this.f22345a;
    }

    @Override // h5.AbstractC2686c
    public final void c(Context context) {
        Paint paint = this.f22347f;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(3.0f);
        this.f23813I = 6.0f;
        this.f23814J = f23811b0;
        o();
    }

    @Override // h5.AbstractC2686c
    public final void d() {
        super.d();
        this.f23826W = true;
        this.f23827X = 0.0f;
        this.f23829Z = 0.0f;
        this.f23830a0 = 0.0f;
    }

    @Override // h5.AbstractC2686c
    public final void h() {
        super.h();
        D d = this.f23828Y;
        if (d != null) {
            d.b();
        }
    }

    @Override // h5.AbstractC2686c
    public final void n(float f10) {
        super.n(f10);
        D d = this.f23828Y;
        if (d != null) {
            d.f(f10);
        }
    }

    public final void o() {
        this.f23828Y = null;
        float f10 = this.f23813I;
        this.f23818O = f10;
        this.f23821R = f10;
        float f11 = this.f23814J;
        this.L = f11;
        this.f23824U = f11;
    }

    public final void p() {
        this.f23828Y = new C2879A(this);
    }
}
