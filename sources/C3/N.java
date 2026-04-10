package C3;

import A.C0644w3;
import P5.C0996g;
import P5.C0998h;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureResult;
import androidx.annotation.NonNull;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogC;
import com.android.camera.module.Camera2Module;
import d6.C2215h;
import java.util.Arrays;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final class N extends B3.j<Camera2Module> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Integer f1381g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f1382h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1383i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int[] f1384j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Integer[] f1385k;

    /* JADX WARN: Removed duplicated region for block: B:19:0x0063  */
    @Override // B3.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() {
        boolean z4 = false;
        if (this.f1381g == null) {
            LogC.v("ISOMultipleASD", "checkQuickshotISORight4HWMFNR: ISO NULL!", new Object[0]);
            ((Camera2Module) this.f1067a).updateQuickshotISORight4HWMFNR(false, false, false);
            return;
        }
        LogC.v("ISOMultipleASD", "checkQuickshotISORight4HWMFNR: iso = " + this.f1381g, new Object[0]);
        boolean z7 = true;
        boolean z10 = this.f1381g.intValue() < 1200;
        if (this.f1382h) {
            LogC.v("ISOMultipleASD", V1.A.g(new StringBuilder("quickShotIsoThresholdValue:"), this.f1384j), new Object[0]);
            int[] iArr = this.f1384j;
            if (iArr == null || iArr.length <= 1 || this.f1381g.intValue() < this.f1384j[1]) {
                z7 = false;
            }
        } else {
            boolean z11 = C3593b.f29847h;
            if (!C3593b.C0436b.f29857a.e.j2() || ((Camera2Module) this.f1067a).getZoomManager().l0() != 1.0f) {
                C0996g c0996g = this.b;
                int iZ = c0996g == null ? 0 : C0998h.z(c0996g);
                LogC.v("ISOMultipleASD", C0644w3.i("checkQuickshotISORight4HWMFNR:  minIso = ", iZ), new Object[0]);
                if (iZ != 0 ? this.f1381g.intValue() < iZ * 8 : this.f1381g.intValue() < 800) {
                }
            } else if (this.f1381g.intValue() < 800) {
            }
        }
        boolean z12 = C3593b.f29847h;
        if (!C3593b.C0436b.f29857a.e.Q1() && ((Camera2Module) this.f1067a).getCameraManager().x0()) {
            z4 = z7;
        }
        ((Camera2Module) this.f1067a).updateQuickshotISORight4HWMFNR(z7, z10, z4);
    }

    @Override // B3.d
    public final void b() {
    }

    @Override // B3.d
    public final boolean c() {
        return true;
    }

    @Override // B3.d
    public final int d() {
        return 30;
    }

    @Override // B3.d
    @NonNull
    @JacocoForceIgnore
    public final String f() {
        return "ISOMultipleASD";
    }

    @Override // B3.d
    public final boolean g() {
        C0996g c0996g = this.b;
        this.f1382h = c0996g != null && c0996g.B0(C2215h.f21018c3.b());
        this.f1383i = C0998h.z(this.b);
        C0996g c0996g2 = this.b;
        if (c0996g2.f7413w4 == null) {
            d6.J<CameraCharacteristics.Key<Integer[]>> j10 = C2215h.f21018c3;
            if (c0996g2.B0(j10.b())) {
                Integer[] numArr = (Integer[]) d6.K.g(c0996g2.d, j10, 47806);
                if (numArr == null) {
                    numArr = new Integer[0];
                }
                c0996g2.f7413w4 = numArr;
            } else {
                c0996g2.f7413w4 = new Integer[0];
            }
        }
        this.f1385k = c0996g2.f7413w4;
        return true;
    }

    @Override // B3.d
    public final boolean h() {
        return false;
    }

    @Override // B3.d
    public final void j(CaptureResult captureResult) {
        if (this.f1382h) {
            int iQ = F3.f.T().Q(((Camera2Module) this.f1067a).getActualCameraId());
            Integer[] numArr = this.f1385k;
            int[] iArr = new int[2];
            iArr[0] = iQ;
            int i10 = this.f1383i;
            iArr[1] = i10 == 0 ? 800 : i10 * 8;
            LogC.v("ISOMultipleASD", "getSupportQuickshotSensitivity:" + Arrays.toString(numArr), new Object[0]);
            if (numArr != null && numArr.length != 0) {
                if (numArr.length % 2 == 0) {
                    int i11 = 0;
                    while (true) {
                        if (i11 >= numArr.length) {
                            break;
                        }
                        Integer num = numArr[i11];
                        Integer num2 = numArr[i11 + 1];
                        if (num != null && num.intValue() == iQ && num2 != null) {
                            iArr[0] = num.intValue();
                            iArr[1] = num2.intValue();
                            break;
                        }
                        i11 += 2;
                    }
                } else {
                    Log.w("ISOMultipleASD", "Warning ：HAL return role id and ISOThreshold format error!!!", new Object[0]);
                }
            }
            this.f1384j = iArr;
        }
    }

    @Override // B3.j
    public final void q() {
        n(CaptureResult.SENSOR_SENSITIVITY);
    }

    @Override // B3.j
    public final void s() {
        this.f1381g = (Integer) r(0, null);
    }
}
