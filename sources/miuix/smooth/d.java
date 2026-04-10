package miuix.smooth;

import android.graphics.PointF;
import android.graphics.RectF;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class d {

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public RectF f26497a;
        public float b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public double f26498c;
        public double d;
        public double e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public double f26499f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f26500g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final PointF[] f26501h = new PointF[4];

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final PointF[] f26502i = new PointF[4];

        public final void a(float f10, RectF rectF, float f11, float f12, double d, int i10) {
            double dCos;
            double dMax = d;
            this.b = f10;
            float fWidth = rectF.width();
            float fHeight = rectF.height();
            float f13 = rectF.left;
            float f14 = rectF.top;
            float f15 = rectF.right;
            float f16 = rectF.bottom;
            float f17 = this.b;
            this.f26498c = d.c(fWidth, f17, f17, dMax) ? Math.max(Math.min(((fWidth / (f17 * 2.0f)) - 1.0f) / 0.46f, 1.0f), 0.0f) : dMax;
            float f18 = this.b;
            if (d.b(fHeight, f18, f18, dMax)) {
                dMax = Math.max(Math.min(((fHeight / (f18 * 2.0f)) - 1.0f) / 0.46f, 1.0f), 0.0f);
            }
            this.d = dMax;
            double d10 = this.f26498c;
            double d11 = (d10 * 3.141592653589793d) / 4.0d;
            this.e = d11;
            double d12 = (dMax * 3.141592653589793d) / 4.0d;
            this.f26499f = d12;
            this.f26500g = (float) ((((1.5707963267948966d - d12) - d11) * 180.0d) / 3.141592653589793d);
            double d13 = 0.46f;
            double d14 = d10 * d13;
            double dCos2 = 0.0d;
            if (d11 == 0.0d) {
                dCos = 0.0d;
            } else {
                double d15 = d11 / 2.0d;
                dCos = (((Math.cos(d11) + 1.0d) * ((Math.tan(d15) + (d14 * 0.46000000834465027d)) * 2.0d)) / (Math.tan(d15) * 3.0d)) - 1.0d;
            }
            double dSin = (1.0d - Math.sin(this.e)) * ((double) this.b);
            double dCos3 = (1.0d - Math.cos(this.e)) * ((double) this.b);
            double dTan = (1.0d - Math.tan(this.e / 2.0d)) * ((double) this.b);
            float f19 = this.b;
            double d16 = this.e;
            double dTan2 = (Math.tan(d16 / 2.0d) * (((double) f19) * 1.5d)) / (Math.cos(d16) + 1.0d);
            double d17 = dCos * dTan2;
            double d18 = this.d * d13;
            double d19 = this.f26499f;
            if (d19 != 0.0d) {
                double d20 = d19 / 2.0d;
                dCos2 = (((Math.cos(d19) + 1.0d) * ((Math.tan(d20) + (d18 * 0.46000000834465027d)) * 2.0d)) / (Math.tan(d20) * 3.0d)) - 1.0d;
            }
            double dCos4 = (1.0d - Math.cos(this.f26499f)) * ((double) this.b);
            double dSin2 = (1.0d - Math.sin(this.f26499f)) * ((double) this.b);
            double dTan3 = (1.0d - Math.tan(this.f26499f / 2.0d)) * ((double) this.b);
            float f20 = this.b;
            double d21 = this.f26499f;
            double dTan4 = (Math.tan(d21 / 2.0d) * (((double) f20) * 1.5d)) / (Math.cos(d21) + 1.0d);
            double d22 = dCos2 * dTan4;
            PointF[] pointFArr = this.f26502i;
            PointF[] pointFArr2 = this.f26501h;
            if (i10 == 0) {
                float f21 = f13 + f11;
                float f22 = f14 + f12;
                float f23 = this.b * 2.0f;
                this.f26497a = new RectF(f21, f22, f23 + f21, f23 + f22);
                double d23 = f21;
                double d24 = f22;
                pointFArr2[0] = new PointF((float) (dSin + d23), (float) (dCos3 + d24));
                pointFArr2[1] = new PointF((float) (dTan + d23), f22);
                double d25 = dTan + dTan2;
                pointFArr2[2] = new PointF((float) (d25 + d23), f22);
                pointFArr2[3] = new PointF((float) (d25 + d17 + d23), f22);
                double d26 = dTan3 + dTan4;
                pointFArr[0] = new PointF(f21, (float) (d26 + d22 + d24));
                pointFArr[1] = new PointF(f21, (float) (d26 + d24));
                pointFArr[2] = new PointF(f21, (float) (dTan3 + d24));
                pointFArr[3] = new PointF((float) (dCos4 + d23), (float) (dSin2 + d24));
                return;
            }
            if (i10 == 1) {
                float f24 = f14 + f12;
                float f25 = this.b * 2.0f;
                float f26 = f15 - f11;
                this.f26497a = new RectF((f15 - f25) - f11, f24, f26, f25 + f24);
                double d27 = f15;
                double d28 = d27 - dTan;
                double d29 = d28 - dTan2;
                double d30 = f11;
                pointFArr2[0] = new PointF((float) ((d29 - d17) - d30), f24);
                pointFArr2[1] = new PointF((float) (d29 - d30), f24);
                pointFArr2[2] = new PointF((float) (d28 - d30), f24);
                float f27 = (float) ((d27 - dSin) - d30);
                double d31 = f24;
                pointFArr2[3] = new PointF(f27, (float) (dCos3 + d31));
                pointFArr[0] = new PointF((float) ((d27 - dCos4) - d30), (float) (dSin2 + d31));
                pointFArr[1] = new PointF(f26, (float) (dTan3 + d31));
                double d32 = dTan3 + dTan4;
                pointFArr[2] = new PointF(f26, (float) (d32 + d31));
                pointFArr[3] = new PointF(f26, (float) (d32 + d22 + d31));
                return;
            }
            if (i10 == 2) {
                float f28 = this.b * 2.0f;
                float f29 = f15 - f11;
                float f30 = f16 - f12;
                this.f26497a = new RectF((f15 - f28) - f11, (f16 - f28) - f12, f29, f30);
                double d33 = f15;
                double d34 = f11;
                double d35 = f16;
                double d36 = f12;
                pointFArr2[0] = new PointF((float) ((d33 - dSin) - d34), (float) ((d35 - dCos3) - d36));
                double d37 = d33 - dTan;
                pointFArr2[1] = new PointF((float) (d37 - d34), f30);
                double d38 = d37 - dTan2;
                pointFArr2[2] = new PointF((float) (d38 - d34), f30);
                pointFArr2[3] = new PointF((float) ((d38 - d17) - d34), f30);
                double d39 = d35 - dTan3;
                double d40 = d39 - dTan4;
                pointFArr[0] = new PointF(f29, (float) ((d40 - d22) - d36));
                pointFArr[1] = new PointF(f29, (float) (d40 - d36));
                pointFArr[2] = new PointF(f29, (float) (d39 - d36));
                pointFArr[3] = new PointF((float) ((d33 - dCos4) - d34), (float) ((d35 - dSin2) - d36));
                return;
            }
            if (i10 == 3) {
                float f31 = f13 + f11;
                float f32 = this.b * 2.0f;
                float f33 = f16 - f12;
                this.f26497a = new RectF(f31, (f16 - f32) - f12, f32 + f31, f33);
                double d41 = dTan + dTan2;
                double d42 = f31;
                pointFArr2[0] = new PointF((float) (d41 + d17 + d42), f33);
                pointFArr2[1] = new PointF((float) (d41 + d42), f33);
                pointFArr2[2] = new PointF((float) (dTan + d42), f33);
                double d43 = f16;
                double d44 = f12;
                pointFArr2[3] = new PointF((float) (dSin + d42), (float) ((d43 - dCos3) - d44));
                pointFArr[0] = new PointF((float) (dCos4 + d42), (float) ((d43 - dSin2) - d44));
                double d45 = d43 - dTan3;
                pointFArr[1] = new PointF(f31, (float) (d45 - d44));
                double d46 = d45 - dTan4;
                pointFArr[2] = new PointF(f31, (float) (d46 - d44));
                pointFArr[3] = new PointF(f31, (float) ((d46 - d22) - d44));
            }
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f26503a;
        public float b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public double f26504c;
        public a d;
        public a e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public a f26505f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public a f26506g;
    }

    @Nullable
    public static b a(RectF rectF, float[] fArr, float f10, float f11) {
        if (fArr == null) {
            return null;
        }
        float fWidth = rectF.width();
        float fHeight = rectF.height();
        double d = 0.8f;
        b bVar = new b();
        bVar.f26503a = fWidth;
        bVar.b = fHeight;
        bVar.f26504c = d;
        bVar.d = null;
        bVar.e = null;
        bVar.f26505f = null;
        bVar.f26506g = null;
        float[] fArr2 = new float[8];
        fArr2[0] = 0.0f;
        fArr2[1] = 0.0f;
        fArr2[2] = 0.0f;
        fArr2[3] = 0.0f;
        fArr2[4] = 0.0f;
        fArr2[5] = 0.0f;
        fArr2[6] = 0.0f;
        fArr2[7] = 0.0f;
        for (int i10 = 0; i10 < Math.min(8, fArr.length); i10++) {
            if (!Float.isNaN(fArr[i10])) {
                fArr2[i10] = fArr[i10];
            }
        }
        float f12 = fArr2[0];
        float f13 = fArr2[1];
        float f14 = fArr2[2];
        float f15 = fArr2[3];
        float f16 = fArr2[4];
        float f17 = fArr2[5];
        float f18 = fArr2[6];
        float f19 = fArr2[7];
        float f20 = f12 + f14;
        if (f20 > fWidth) {
            f12 = (f12 * fWidth) / f20;
            f14 = (f14 * fWidth) / f20;
        }
        float f21 = f14;
        float f22 = f15 + f17;
        if (f22 > fHeight) {
            f15 = (f15 * fHeight) / f22;
            f17 = (f17 * fHeight) / f22;
        }
        float f23 = f15;
        float f24 = f17;
        float f25 = f16 + f18;
        if (f25 > fWidth) {
            f16 = (f16 * fWidth) / f25;
            f18 = (fWidth * f18) / f25;
        }
        float f26 = f16;
        float f27 = f19 + f13;
        if (f27 > fHeight) {
            f19 = (f19 * fHeight) / f27;
            f13 = (fHeight * f13) / f27;
        }
        if (bVar.d == null) {
            bVar.d = new a();
        }
        if (bVar.e == null) {
            bVar.e = new a();
        }
        if (bVar.f26505f == null) {
            bVar.f26505f = new a();
        }
        if (bVar.f26506g == null) {
            bVar.f26506g = new a();
        }
        bVar.d.a(Math.min(f12, f13), rectF, f10, f11, d, 0);
        bVar.e.a(Math.min(f21, f23), rectF, f10, f11, d, 1);
        bVar.f26505f.a(Math.min(f26, f24), rectF, f10, f11, d, 2);
        bVar.f26506g.a(Math.min(f18, f19), rectF, f10, f11, d, 3);
        return bVar;
    }

    public static boolean b(float f10, float f11, float f12, double d) {
        return ((double) f10) <= ((d * ((double) 0.46f)) + 1.0d) * ((double) (f11 + f12));
    }

    public static boolean c(float f10, float f11, float f12, double d) {
        return ((double) f10) <= ((d * ((double) 0.46f)) + 1.0d) * ((double) (f11 + f12));
    }
}
