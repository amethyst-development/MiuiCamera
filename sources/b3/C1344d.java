package b3;

import A.C0594m2;
import P5.C0996g;
import P5.C0998h;
import android.hardware.camera2.CameraCharacteristics;

/* JADX INFO: renamed from: b3.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1344d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f11347a;
    public static float b;

    /* JADX INFO: renamed from: b3.d$a */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f11348a;
        public final float b;

        public a(int i10, float f10) {
            this.f11348a = i10;
            this.b = f10;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f11348a == aVar.f11348a && Float.compare(this.b, aVar.b) == 0;
        }

        public final int hashCode() {
            return ((Integer.hashCode(200) + ((Float.hashCode(this.b) + (Integer.hashCode(this.f11348a) * 31)) * 31)) * 31) + 1447741309;
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("CameraParams(focal=");
            sb2.append(this.f11348a);
            sb2.append(", aperture=");
            return C0594m2.g(sb2, ", iso=200, speed=1/1000)", this.b);
        }
    }

    public static a a() {
        C0996g c0996gO = F3.f.T().O(F3.f.T().x());
        if (c0996gO == null) {
            return new a(23, 1.44f);
        }
        int iRound = Math.round(C0998h.o(c0996gO));
        if (iRound > 0) {
            f11347a = iRound;
        } else {
            f11347a = 23;
        }
        CameraCharacteristics cameraCharacteristics = c0996gO.d;
        if (cameraCharacteristics == null) {
            b = 1.44f;
        }
        float[] fArr = (float[]) cameraCharacteristics.get(CameraCharacteristics.LENS_INFO_AVAILABLE_APERTURES);
        if (fArr == null || fArr.length == 0) {
            b = 1.44f;
        } else {
            b = fArr[0];
        }
        float f10 = b;
        float f11 = f10 > 0.0f ? f10 : 1.44f;
        b = f11;
        return new a(f11347a, f11);
    }
}
