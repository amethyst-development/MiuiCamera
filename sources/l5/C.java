package l5;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.Point;
import android.graphics.RectF;
import h5.AbstractC2686c;

/* JADX INFO: loaded from: classes2.dex */
public final class C extends AbstractC2686c {

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public Path f23625I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public Path f23626J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public int f23627K;
    public int L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public int f23628M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public int f23629N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public float f23630O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public Path f23631P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public PathMeasure f23632Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public RectF f23633R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public final float[] f23634S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final float[] f23635T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public boolean f23636U;

    public C(Context context) {
        super(context);
        this.f23634S = new float[2];
        this.f23635T = new float[2];
    }

    @Override // h5.AbstractC2686c
    public final void a(Canvas canvas) {
        Path path = this.f23625I;
        if (path == null || this.f23626J == null) {
            return;
        }
        Paint paint = this.f22347f;
        canvas.drawPath(path, paint);
        canvas.drawPath(this.f23626J, paint);
    }

    @Override // h5.AbstractC2686c
    public final void c(Context context) {
        this.f23631P = new Path();
        this.f23633R = new RectF();
        this.f23632Q = new PathMeasure();
        Paint paint = this.f22347f;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setStrokeWidth(2.0f);
    }

    @Override // h5.AbstractC2686c
    public final void h() {
        this.f23627K = this.f23628M;
        this.L = this.f23629N;
        super.h();
    }

    @Override // h5.AbstractC2686c
    public final void n(float f10) {
        this.f23627K = (int) ((this.f23628M - this.f23627K) * f10);
        this.L = (int) ((this.f23629N - this.L) * f10);
        p();
        super.n(f10);
    }

    public final Path o(We.j<Point, Point> jVar, boolean z4) {
        float f10;
        float f11;
        float f12;
        float f13;
        float f14;
        float f15;
        Point point;
        Point point2;
        float f16;
        float f17;
        float f18;
        float f19;
        float f20;
        if (z4) {
            float f21 = this.f22366y;
            int i10 = this.f23627K;
            f10 = f21 + i10;
            float f22 = this.f22367z;
            int i11 = this.L;
            float f23 = f22 + i11;
            float f24 = -i10;
            f11 = -i11;
            if (this.f23636U) {
                f12 = this.f23630O;
                f13 = this.f22337A * this.f22354m;
            } else {
                f12 = this.f22337A * this.f22354m;
                f13 = this.f23630O;
            }
            f14 = f24;
            f15 = f23;
        } else {
            f10 = this.f22366y;
            f15 = this.f22367z;
            f14 = this.f23627K;
            f11 = this.L;
            if (this.f23636U) {
                f12 = this.f22337A * this.f22354m;
                f13 = this.f23630O;
            } else {
                f12 = this.f23630O;
                f13 = this.f22337A * this.f22354m;
            }
        }
        float f25 = ((f10 + f14) + f10) / 2.0f;
        float f26 = ((f15 + f11) + f15) / 2.0f;
        float fSqrt = (float) Math.sqrt((f11 * f11) + (f14 * f14));
        double dAtan2 = (float) Math.atan2(f11, f14);
        float fCos = (float) Math.cos(dAtan2);
        float fSin = (float) Math.sin(dAtan2);
        if (jVar != null) {
            Point point3 = jVar.f9910a;
            Point point4 = jVar.b;
            Point point5 = z4 ? point4 : point3;
            point2 = z4 ? point3 : point4;
            point = point5;
        } else {
            point = null;
            point2 = null;
        }
        Point point6 = point2;
        Point point7 = point;
        this.f23633R.set(f10 - f12, f15 - f12, f10 + f12, f15 + f12);
        this.f23631P.rewind();
        this.f23631P.addArc(this.f23633R, (float) (((dAtan2 / 3.141592653589793d) * 180.0d) + 90.0d), 359.999f);
        this.f23631P.close();
        this.f23632Q.setPath(this.f23631P, false);
        PathMeasure pathMeasure = this.f23632Q;
        float length = pathMeasure.getLength() / 2.0f;
        float[] fArr = this.f23634S;
        pathMeasure.getPosTan(length, fArr, null);
        PathMeasure pathMeasure2 = this.f23632Q;
        float[] fArr2 = this.f23635T;
        pathMeasure2.getPosTan(0.0f, fArr2, null);
        float f27 = (fSqrt / 2.0f) * 0.552f;
        float f28 = f27 * fCos;
        float f29 = f27 * fSin;
        float fMax = Math.max(f12, f13);
        float f30 = fSin * fMax;
        float f31 = f25 + f30;
        float f32 = fMax * fCos;
        float f33 = f26 - f32;
        float f34 = f25 - f30;
        float f35 = f32 + f26;
        if (jVar != null) {
            f17 = (point7.x + f31) / 2.0f;
            f18 = (point6.x + f34) / 2.0f;
            f19 = (point6.y + f35) / 2.0f;
            f20 = (point7.y + f33) / 2.0f;
            f16 = f29;
        } else {
            f16 = f29;
            float fMax2 = (float) Math.max(1.0f - (((fSqrt - f12) - f13) * ((0.5f / (f12 + f13)) / 2.0f)), 0.5d);
            float f36 = (f34 + f25) / 2.0f;
            float f37 = (f35 + f26) / 2.0f;
            float f38 = ((f31 + f25) / 2.0f) * fMax2;
            float f39 = 1.0f - fMax2;
            float f40 = f25 * f39;
            f17 = f38 + f40;
            float f41 = ((f33 + f26) / 2.0f) * fMax2;
            float f42 = f26 * f39;
            f18 = f40 + (f36 * fMax2);
            f19 = (f37 * fMax2) + f42;
            f20 = f41 + f42;
        }
        float f43 = f17;
        Path path = new Path(this.f23631P);
        path.moveTo(fArr[0], fArr[1]);
        float f44 = f28 / 2.0f;
        float f45 = f16 / 2.0f;
        path.cubicTo(fArr[0] + f28, fArr[1] + f16, f43 - f44, f20 - f45, f43, f20);
        path.lineTo(f18, f19);
        float f46 = fArr2[0];
        float f47 = fArr2[1];
        path.cubicTo(f18 - f44, f19 - f45, f46 + f28, f47 + f16, f46, f47);
        path.close();
        return path;
    }

    public final void p() {
        float f10 = this.f22337A * this.f22354m;
        float f11 = this.f23630O;
        float f12 = this.f22366y;
        float f13 = f12 + this.f23627K;
        float f14 = this.f22367z;
        float f15 = f14 + this.L;
        We.j<Point, Point> jVarK = this.f23636U ? Ag.d.k(f12, f14, f10, f13, f15, f11) : Ag.d.k(f12, f14, f11, f13, f15, f10);
        Path pathO = o(jVarK, false);
        Path pathO2 = o(jVarK, true);
        this.f23625I = pathO;
        this.f23626J = pathO2;
    }
}
