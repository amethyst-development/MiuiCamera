package Xb;

/* JADX INFO: loaded from: classes5.dex */
public abstract class x {

    public static class a extends x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float[] f10140a;
        public float[] b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float[] f10141c;

        public final float b(float f10) {
            float[] fArr = this.f10140a;
            int length = fArr.length;
            if (Float.isNaN(f10)) {
                return f10;
            }
            int i10 = 0;
            float f11 = fArr[0];
            float[] fArr2 = this.b;
            if (f10 <= f11) {
                return fArr2[0];
            }
            int i11 = length - 1;
            if (f10 >= fArr[i11]) {
                return fArr2[i11];
            }
            while (true) {
                int i12 = i10 + 1;
                float f12 = fArr[i12];
                if (f10 < f12) {
                    float f13 = fArr[i10];
                    float f14 = f12 - f13;
                    float f15 = (f10 - f13) / f14;
                    float f16 = 2.0f * f15;
                    float f17 = (f16 + 1.0f) * fArr2[i10];
                    float[] fArr3 = this.f10141c;
                    float f18 = (fArr3[i10] * f14 * f15) + f17;
                    float f19 = 1.0f - f15;
                    return ((((f15 - 1.0f) * f14 * fArr3[i12]) + ((3.0f - f16) * fArr2[i12])) * f15 * f15) + (f18 * f19 * f19);
                }
                if (f10 == f12) {
                    return fArr2[i12];
                }
                i10 = i12;
            }
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("MonotoneCubicSpline{[");
            float[] fArr = this.f10140a;
            int length = fArr.length;
            for (int i10 = 0; i10 < length; i10++) {
                if (i10 != 0) {
                    sb2.append(", ");
                }
                sb2.append("(");
                sb2.append(fArr[i10]);
                sb2.append(", ");
                sb2.append(this.b[i10]);
                sb2.append(": ");
                sb2.append(this.f10141c[i10]);
                sb2.append(")");
            }
            sb2.append("]}");
            return sb2.toString();
        }
    }

    public static a a(float[] fArr, float[] fArr2) {
        a aVar = new a();
        if (fArr == null || fArr2 == null || fArr.length != fArr2.length || fArr.length < 2) {
            throw new IllegalArgumentException("There must be at least two control points and the arrays must be of equal length.");
        }
        int length = fArr.length;
        int i10 = length - 1;
        float[] fArr3 = new float[i10];
        float[] fArr4 = new float[length];
        int i11 = 0;
        while (i11 < i10) {
            int i12 = i11 + 1;
            float f10 = fArr[i12] - fArr[i11];
            if (f10 <= 0.0f) {
                throw new IllegalArgumentException("The control points must all have strictly increasing X values.");
            }
            fArr3[i11] = (fArr2[i12] - fArr2[i11]) / f10;
            i11 = i12;
        }
        fArr4[0] = fArr3[0];
        for (int i13 = 1; i13 < i10; i13++) {
            fArr4[i13] = (fArr3[i13 - 1] + fArr3[i13]) * 0.5f;
        }
        fArr4[i10] = fArr3[length - 2];
        for (int i14 = 0; i14 < i10; i14++) {
            float f11 = fArr3[i14];
            if (f11 == 0.0f) {
                fArr4[i14] = 0.0f;
                fArr4[i14 + 1] = 0.0f;
            } else {
                float f12 = fArr4[i14] / f11;
                int i15 = i14 + 1;
                float f13 = fArr4[i15] / f11;
                if (f12 < 0.0f || f13 < 0.0f) {
                    throw new IllegalArgumentException("The control points must have monotonic Y values.");
                }
                float fHypot = (float) Math.hypot(f12, f13);
                if (fHypot > 3.0f) {
                    float f14 = 3.0f / fHypot;
                    fArr4[i14] = fArr4[i14] * f14;
                    fArr4[i15] = fArr4[i15] * f14;
                }
            }
        }
        aVar.f10140a = fArr;
        aVar.b = fArr2;
        aVar.f10141c = fArr4;
        return aVar;
    }
}
