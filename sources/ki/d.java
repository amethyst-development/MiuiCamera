package ki;

import A.C0542c0;
import A.X;
import android.content.Context;
import android.view.animation.Interpolator;
import miuix.animation.internal.AnimData;
import miuix.animation.physics.SpringOperator;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f23393a;
    public final ki.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ki.b f23394c;
    public final Interpolator d;
    public final boolean e;

    public static class a {

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public static final float[] f23395n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public static final float[] f23396o;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public double f23397a;
        public double b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public double f23398c;
        public double d;
        public long e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f23399f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f23400g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f23401h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public SpringOperator f23402i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public double[] f23403j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public AnimData f23404k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public boolean f23405l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public double[] f23406m;

        static {
            float fE;
            float f10;
            float f11;
            float f12;
            float fE2;
            float f13;
            float f14;
            float f15;
            Math.log(0.78d);
            Math.log(0.9d);
            f23395n = new float[101];
            f23396o = new float[101];
            float f16 = 0.0f;
            int i10 = 0;
            float f17 = 0.0f;
            while (true) {
                float f18 = 1.0f;
                if (i10 >= 100) {
                    float[] fArr = f23395n;
                    f23396o[100] = 1.0f;
                    fArr[100] = 1.0f;
                    return;
                }
                float f19 = i10 / 100.0f;
                float f20 = 1.0f;
                while (true) {
                    fE = X.e(f20, f16, 2.0f, f16);
                    f10 = f18 - fE;
                    f11 = fE * 3.0f * f10;
                    f12 = fE * fE * fE;
                    float f21 = (((fE * 0.35000002f) + (f10 * 0.175f)) * f11) + f12;
                    if (Math.abs(f21 - f19) < 1.0E-5d) {
                        break;
                    }
                    float f22 = f19;
                    if (f21 > f22) {
                        f20 = fE;
                    } else {
                        f16 = fE;
                    }
                    f19 = f22;
                    f18 = 1.0f;
                }
                f23395n[i10] = (((f10 * 0.5f) + fE) * f11) + f12;
                float f23 = f18;
                while (true) {
                    fE2 = X.e(f23, f17, 2.0f, f17);
                    f13 = f18 - fE2;
                    f14 = fE2 * 3.0f * f13;
                    f15 = fE2 * fE2 * fE2;
                    float f24 = (((f13 * 0.5f) + fE2) * f14) + f15;
                    float f25 = f19;
                    if (Math.abs(f24 - f19) < 1.0E-5d) {
                        break;
                    }
                    if (f24 > f25) {
                        f23 = fE2;
                    } else {
                        f17 = fE2;
                    }
                    f19 = f25;
                    f18 = 1.0f;
                }
                f23396o[i10] = (((fE2 * 0.35000002f) + (f13 * 0.175f)) * f14) + f15;
                i10++;
            }
        }

        public final boolean a() {
            if (this.f23402i == null || this.f23400g) {
                return false;
            }
            if (this.f23405l) {
                this.f23400g = true;
                this.b = this.f23398c;
                return true;
            }
            long jA = Ui.a.a();
            double dMin = Math.min((jA - this.e) / 1.0E9d, 0.01600000075995922d);
            double d = dMin == 0.0d ? 0.01600000075995922d : dMin;
            this.e = jA;
            AnimData animData = this.f23404k;
            animData.startValue = this.f23397a;
            animData.targetValue = this.f23398c;
            animData.value = this.b;
            double d10 = this.f23403j[0];
            double[] dArr = this.f23406m;
            SpringOperator.updateValues(animData, d10, dArr[1], dArr[2], d, false);
            AnimData animData2 = this.f23404k;
            double d11 = animData2.value;
            this.b = d11;
            this.d = animData2.velocity;
            if (Math.abs(d11 - this.f23398c) < 1.0d) {
                this.f23405l = true;
            } else {
                this.f23397a = this.b;
            }
            return true;
        }

        public final void b(float f10, int i10, int i11) {
            this.f23400g = false;
            this.f23405l = false;
            this.f23401h = 0;
            double d = f10;
            this.f23397a = d;
            this.b = d;
            this.f23398c = f10 + i10;
            this.e = Ui.a.a();
            this.d = i11;
            this.f23402i = new SpringOperator();
            this.f23403j = new double[]{0.99d, 0.4d};
            AnimData animData = new AnimData();
            this.f23404k = animData;
            animData.startValue = this.f23397a;
            animData.targetValue = this.f23398c;
            animData.value = this.b;
            animData.velocity = this.d;
            double[] dArr = new double[3];
            this.f23406m = dArr;
            this.f23402i.getParameters(this.f23403j, dArr);
        }
    }

    public static class b implements Interpolator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final float f23407a;
        public static final float b;

        static {
            float fA = 1.0f / a(1.0f);
            f23407a = fA;
            b = 1.0f - (a(1.0f) * fA);
        }

        public static float a(float f10) {
            float f11 = f10 * 8.0f;
            return f11 < 1.0f ? f11 - (1.0f - ((float) Math.exp(-f11))) : C0542c0.d(1.0f, (float) Math.exp(1.0f - f11), 0.63212055f, 0.36787945f);
        }

        @Override // android.animation.TimeInterpolator
        public final float getInterpolation(float f10) {
            float fA = a(f10) * f23407a;
            return fA > 0.0f ? fA + b : fA;
        }
    }

    public d(Context context, Interpolator interpolator) {
        if (interpolator == null) {
            this.d = new b();
        } else {
            this.d = interpolator;
        }
        this.e = true;
        this.b = new ki.b(context);
        this.f23394c = new ki.b(context);
    }

    public final boolean a() {
        if (c()) {
            return false;
        }
        int i10 = this.f23393a;
        ki.b bVar = this.b;
        ki.b bVar2 = this.f23394c;
        if (i10 == 0) {
            long jA = Ui.a.a() - bVar.e;
            int i11 = bVar.f23399f;
            if (jA < i11) {
                float interpolation = this.d.getInterpolation(jA / i11);
                double d = interpolation;
                bVar.b = bVar.f23397a + Math.round((bVar.f23398c - r0) * d);
                bVar2.b = bVar2.f23397a + Math.round((bVar2.f23398c - r0) * d);
            } else {
                bVar.f();
                bVar2.f();
            }
        } else if (i10 == 1) {
            if (!bVar.f23400g && !bVar.k() && !bVar.c()) {
                bVar.f();
            }
            if (!bVar2.f23400g && !bVar2.k() && !bVar2.c()) {
                bVar2.f();
            }
        } else if (i10 == 2) {
            return bVar2.a() || bVar.a();
        }
        return true;
    }

    public final void b(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19) {
        int i20;
        int i21;
        int i22;
        boolean z4 = this.e;
        ki.b bVar = this.f23394c;
        ki.b bVar2 = this.b;
        if (z4 && !c()) {
            float f10 = (float) bVar2.d;
            float f11 = (float) bVar.d;
            i20 = i12;
            float f12 = i20;
            if (Math.signum(f12) == Math.signum(f10)) {
                i21 = i13;
                float f13 = i21;
                if (Math.signum(f13) == Math.signum(f11)) {
                    i20 = (int) (f12 + f10);
                    i22 = (int) (f13 + f11);
                }
                this.f23393a = 1;
                bVar2.g(i10, i20, i14, i15, i18);
                bVar.g(i11, i22, i16, i17, i19);
            }
            i22 = i21;
            this.f23393a = 1;
            bVar2.g(i10, i20, i14, i15, i18);
            bVar.g(i11, i22, i16, i17, i19);
        }
        i20 = i12;
        i21 = i13;
        i22 = i21;
        this.f23393a = 1;
        bVar2.g(i10, i20, i14, i15, i18);
        bVar.g(i11, i22, i16, i17, i19);
    }

    public final boolean c() {
        return this.b.f23400g && this.f23394c.f23400g;
    }

    public final boolean d(int i10, int i11, int i12, int i13, int i14, int i15) {
        this.f23393a = 1;
        return this.b.i(i10, i12, i13) || this.f23394c.i(i11, i14, i15);
    }
}
