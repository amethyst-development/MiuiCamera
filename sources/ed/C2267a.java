package ed;

import android.opengl.Matrix;
import com.android.camera.jacoco.JacocoForceIgnore;

/* JADX INFO: renamed from: ed.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C2267a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float[] f21677a = {0.0f, -1.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.75f, 0.0f, 1.0f};
    public static final float[] b = {0.0f, -1.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 1.0f, 0.75f, 0.0f, 1.0f};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float[] f21678c = {1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.25f, 0.0f, 0.0f, 1.0f};

    @JacocoForceIgnore
    public static float[] a(int i10, int i11, int i12, int i13) {
        if (i11 == 0 || i10 == 0) {
            return Ud.a.f8791a;
        }
        if (i10 == i11 || i11 / i10 == i13 / i12) {
            return Ud.a.f8791a;
        }
        float[] fArr = Ud.a.f8791a;
        float f10 = i13 / i11;
        float[] fArr2 = new float[16];
        float[] fArr3 = new float[16];
        Matrix.setIdentityM(fArr3, 0);
        Matrix.scaleM(fArr3, 0, i12 / i10, f10, 1.0f);
        Matrix.multiplyMM(fArr2, 0, fArr3, 0, fArr, 0);
        return fArr2;
    }

    @JacocoForceIgnore
    public static float[] b(int i10, int i11, int i12, int i13) {
        float[] fArr = new float[16];
        if (i11 == 0 || i10 == 0) {
            return Ud.a.f8791a;
        }
        if (i10 != i11) {
            return i11 / i10 == i13 / i12 ? Ud.a.f8791a : Ud.a.f8791a;
        }
        float f10 = i13;
        float f11 = i12;
        float f12 = f10 / (f11 * 1.0f);
        float f13 = f12 > 1.0f ? f12 : 1.0f / f12;
        Matrix.orthoM(fArr, 0, -1.0f, 1.0f, -f13, f13, -1.0f, 1.0f);
        c(fArr, f11, f10, i10, i11);
        return fArr;
    }

    @JacocoForceIgnore
    public static void c(float[] fArr, float f10, float f11, float f12, float f13) {
        float f14;
        float f15;
        float f16;
        float f17;
        float f18 = f12 / f13;
        if (f10 / f11 < f18) {
            float f19 = f10 / f18;
            float f20 = (f11 - f19) / (2.0f * f11);
            f17 = f19 / f11;
            f16 = f20;
            f14 = 0.0f;
            f15 = 1.0f;
        } else {
            float f21 = f11 * f18;
            f14 = (f10 - f21) / (2.0f * f10);
            f15 = f21 / f10;
            f16 = 0.0f;
            f17 = 1.0f;
        }
        fArr[0] = f15;
        fArr[1] = 0.0f;
        fArr[2] = 0.0f;
        fArr[3] = 0.0f;
        fArr[4] = 0.0f;
        fArr[5] = f17;
        fArr[6] = 0.0f;
        fArr[7] = 0.0f;
        fArr[8] = 0.0f;
        fArr[9] = 0.0f;
        fArr[10] = 1.0f;
        fArr[11] = 0.0f;
        fArr[12] = f14;
        fArr[13] = f16;
        fArr[14] = 0.0f;
        fArr[15] = 1.0f;
    }
}
