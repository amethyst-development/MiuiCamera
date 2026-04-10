package P5;

import A.C0644w3;
import android.hardware.camera2.CaptureResult;
import android.util.Log;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.LogC;
import e6.i;
import java.util.Locale;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final class L {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f6802a = Log.isLoggable("CaptureResultParser", 3);

    public static int a(CaptureResult captureResult) {
        i.a[] aVarArrA;
        int i10;
        if (captureResult == null || (aVarArrA = e6.i.a(captureResult)) == null || aVarArrA.length <= 0) {
            return 0;
        }
        int length = aVarArrA.length;
        int i11 = 0;
        while (true) {
            if (i11 >= length) {
                i10 = 0;
                break;
            }
            i.a aVar = aVarArrA[i11];
            if (aVar.f21620a == 3) {
                i10 = aVar.b >> 8;
                break;
            }
            i11++;
        }
        com.android.camera.log.Log.d("CaptureResultParser", C0644w3.i("getAsdNightResult : ", i10), new Object[0]);
        return i10;
    }

    public static int b(CaptureResult captureResult) {
        Integer num = (Integer) captureResult.get(CaptureResult.SENSOR_SENSITIVITY);
        Integer num2 = (Integer) captureResult.get(CaptureResult.CONTROL_POST_RAW_SENSITIVITY_BOOST);
        int iIntValue = num != null ? num.intValue() : 0;
        if (num2 != null && num2.intValue() > 100) {
            iIntValue = (num2.intValue() * num.intValue()) / 100;
        }
        return Hg.g.n(iIntValue);
    }

    @JacocoIgnore(ignore = false, key = "isSupportHHTFrameNumber", type = 2)
    public static int c(C0996g c0996g, CaptureResult captureResult) {
        if (captureResult == null || c0996g == null) {
            com.android.camera.log.Log.w("CaptureResultParser", "getHHTFrameNumber, capture result is null", new Object[0]);
            return 0;
        }
        d6.J<CaptureResult.Key<Integer>> j10 = d6.I.f20709E;
        if (!c0996g.B0(j10.b())) {
            com.android.camera.log.Log.w("CaptureResultParser", "getHHTFrameNumber, tag not define", new Object[0]);
            return 0;
        }
        Integer num = (Integer) d6.K.j(captureResult, j10, 47806);
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public static int d(CaptureResult captureResult) {
        Integer num;
        Integer num2 = 2;
        boolean z4 = f6802a;
        if (captureResult != null) {
            boolean z7 = C3593b.f29847h;
            if (!C3593b.C0436b.f29857a.e.C2() || (num = (Integer) d6.K.j(captureResult, d6.I.f20702C0, 57005)) == null) {
                num = (Integer) d6.K.j(captureResult, d6.I.f20698B0, 57005);
                if (num != null && z4) {
                    com.android.camera.log.Log.d("CaptureResultParser", A.W.e("getSatMasterCameraId: ", num), new Object[0]);
                }
            } else {
                int iQ = F3.f.T().Q(num.intValue());
                if (z4) {
                    Locale locale = Locale.US;
                    com.android.camera.log.Log.d("CaptureResultParser", "getSatMasterPhysicalCameraId: " + num + " -> role(" + iQ + ")", new Object[0]);
                }
                if (iQ == 21) {
                    num = 1;
                } else if (iQ == 0) {
                    num = num2;
                } else if (iQ == 20) {
                    num = 3;
                } else if (iQ == 23) {
                    num = 4;
                }
            }
        } else {
            num = null;
        }
        if (num != null) {
            num2 = num;
        } else if (z4) {
            com.android.camera.log.Log.w("CaptureResultParser", "getSatMasterCameraId: not found, default to WIDE", new Object[0]);
        }
        return num2.intValue();
    }

    @JacocoIgnore(ignore = false, key = "isSupportSnapshotReqInfoResult", type = 2)
    public static byte[] e(C0996g c0996g, CaptureResult captureResult) {
        if (c0996g != null) {
            d6.J<CaptureResult.Key<byte[]>> j10 = d6.I.f20707D1;
            if (c0996g.B0(j10.b())) {
                if (captureResult == null) {
                    LogC.v("CaptureResultParser", "getSnapshotReqInfo, capture result is null", new Object[0]);
                    return new byte[0];
                }
                byte[] bArr = (byte[]) d6.K.j(captureResult, j10, 57005);
                return bArr == null ? new byte[0] : bArr;
            }
        }
        return new byte[0];
    }

    @JacocoIgnore(ignore = false, key = "isSupportDepthFocus", type = 2)
    public static boolean f(C0996g c0996g, CaptureResult captureResult) {
        Integer num;
        if (captureResult == null || c0996g == null) {
            return false;
        }
        d6.J<CaptureResult.Key<Integer>> j10 = d6.I.f20778b0;
        return c0996g.B0(j10.b()) && (num = (Integer) d6.K.j(captureResult, j10, 57005)) != null && num.intValue() == 1;
    }

    @JacocoIgnore(ignore = false, key = "isDisableMfnrForMfnrHDR", type = 2)
    public static boolean g(C0996g c0996g, CaptureResult captureResult) {
        if (captureResult == null || c0996g == null) {
            return false;
        }
        d6.J<CaptureResult.Key<Integer>> j10 = d6.I.f20740O1;
        if (!c0996g.B0(j10.b())) {
            return false;
        }
        Integer num = (Integer) d6.K.j(captureResult, j10, 47806);
        if (num == null) {
            com.android.camera.log.Log.d("CaptureResultParser", "DisableMfnrForMfnrHDR:NULL", new Object[0]);
            return false;
        }
        com.android.camera.log.Log.d("CaptureResultParser", A.W.e("DisableMfnrForMfnrHDR:", num), new Object[0]);
        return num.intValue() == 1;
    }
}
