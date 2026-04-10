package com.android.camera2.compat;

import A.C0644w3;
import A.O;
import P5.C0996g;
import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.params.StreamConfiguration;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import d6.C2215h;
import d6.I;
import d6.J;
import d6.K;
import d6.s;

/* JADX INFO: loaded from: classes2.dex */
class MiCameraCompatMtkImpl extends MiCameraCompatBaseImpl {
    @Override // com.android.camera2.compat.MiCameraCompatBaseImpl
    @JacocoIgnore(ignore = false, key = "isAbfFeatureSupported", type = 2)
    public void applyAbfFeatureEnable(CaptureRequest.Builder builder, int i10) {
        Log.d("MiCameraCompat", C0644w3.i("applyAbfFeatureEnable: ", i10), new Object[0]);
        K.d(builder, s.f21311W3, Integer.valueOf(i10));
    }

    @Override // com.android.camera2.compat.MiCameraCompatBaseImpl
    public void applyAiShutterExistMotion(CaptureRequest.Builder builder, boolean z4) {
        K.e(builder, s.f21382k2, Integer.valueOf(z4 ? 1 : 0));
    }

    @Override // com.android.camera2.compat.MiCameraCompatBaseImpl
    public void applyAmbilightAeMode(CaptureRequest.Builder builder, int i10) {
        K.d(builder, s.f21296T2, Integer.valueOf(i10));
    }

    @Override // com.android.camera2.compat.MiCameraCompatBaseImpl
    public void applyAmbilightAeTarget(CaptureRequest.Builder builder, int i10) {
        K.d(builder, s.U2, Integer.valueOf(i10));
    }

    @Override // com.android.camera2.compat.MiCameraCompatBaseImpl
    public void applyCShotFeatureCapture(CaptureRequest.Builder builder, boolean z4) {
        K.e(builder, s.f21393m2, Integer.valueOf(z4 ? 1 : 0));
    }

    @Override // com.android.camera2.compat.MiCameraCompatBaseImpl
    @JacocoIgnore(ignore = false, key = "isSupportCaptureInSensorZoomMode", type = 2)
    public void applyCaptureInSensorZoomMode(CaptureRequest.Builder builder, int i10) {
        K.e(builder, s.f21211C, Integer.valueOf(i10));
    }

    @Override // com.android.camera2.compat.MiCameraCompatBaseImpl
    @JacocoIgnore(ignore = false, key = "isSupportContrast", type = 2)
    public void applyContrast(CaptureRequest.Builder builder, int i10) {
        K.d(builder, s.f21255L1, Integer.valueOf(i10));
    }

    @Override // com.android.camera2.compat.MiCameraCompatBaseImpl
    public void applyCustomAWB(CaptureRequest.Builder builder, int i10, C0996g c0996g) {
        K.e(builder, s.f21415q1, Integer.valueOf(i10));
    }

    @Override // com.android.camera2.compat.MiCameraCompatBaseImpl
    @JacocoIgnore(ignore = false, key = "isSupportDoZipWithBss", type = 2)
    public void applyDoZipWithBss(CaptureRequest.Builder builder, int i10) {
        Log.d("MiCameraCompat", C0644w3.i("applyDoZipWithBss: ", i10), new Object[0]);
        K.d(builder, s.f21446w3, Integer.valueOf(i10));
    }

    @Override // com.android.camera2.compat.MiCameraCompatBaseImpl
    public void applyExposureMeteringMode(CaptureRequest.Builder builder, int i10) {
        if (i10 == 1) {
            K.c(builder, s.f21364h2, (byte) 0, false);
        } else if (i10 == 2) {
            K.c(builder, s.f21364h2, (byte) 1, false);
        } else if (i10 == 0) {
            K.c(builder, s.f21364h2, (byte) 2, false);
        }
    }

    @Override // com.android.camera2.compat.MiCameraCompatBaseImpl
    public void applyExposureTime(CaptureRequest.Builder builder, long j10, boolean z4) {
        if (j10 > 0) {
            K.b(builder, CaptureRequest.SENSOR_EXPOSURE_TIME, Long.valueOf(j10), false);
            K.b(builder, CaptureRequest.CONTROL_AE_MODE, 0, false);
        } else {
            K.b(builder, CaptureRequest.SENSOR_EXPOSURE_TIME, 0L, false);
            CaptureRequest.Key key = CaptureRequest.CONTROL_AE_MODE;
            K.b(builder, key, (Integer) builder.get(key), false);
        }
    }

    @Override // com.android.camera2.compat.MiCameraCompatBaseImpl
    public void applyFaceDetection(CaptureRequest.Builder builder, boolean z4, boolean z7) {
        super.applyFaceDetection(builder, z4, z7);
        if (z4) {
            K.b(builder, CaptureRequest.CONTROL_SCENE_MODE, 1, false);
        } else {
            CaptureRequest.Key key = CaptureRequest.CONTROL_SCENE_MODE;
            K.b(builder, key, (Integer) builder.get(key), false);
        }
    }

    @Override // com.android.camera2.compat.MiCameraCompatBaseImpl
    public void applyFaceRectangles(CaptureRequest.Builder builder, Rect[] rectArr) {
        K.e(builder, s.f21266N2, rectArr);
    }

    @Override // com.android.camera2.compat.MiCameraCompatBaseImpl
    @JacocoIgnore(ignore = false, key = "isSupportPreviewInSensorZoom", type = 2)
    public void applyFakeSatEnable(CaptureRequest.Builder builder, int i10) {
        K.d(builder, s.f21225E3, Integer.valueOf(i10));
    }

    @Override // com.android.camera2.compat.MiCameraCompatBaseImpl
    public void applyFrontMirror(CaptureRequest.Builder builder, boolean z4) {
        K.c(builder, s.f21207B0, Boolean.valueOf(z4), false);
        K.e(builder, s.f21309W1, Integer.valueOf(z4 ? 1 : 0));
    }

    @Override // com.android.camera2.compat.MiCameraCompatBaseImpl
    @JacocoIgnore(ignore = false, key = "!isSupportMIVI2", type = 0)
    public void applyHdrBracketMode(CaptureRequest.Builder builder, byte b) {
    }

    @Override // com.android.camera2.compat.MiCameraCompatBaseImpl
    @JacocoIgnore(ignore = false, key = "supportMtkIspHidl", type = 0)
    public void applyHighQualityReprocess(CaptureRequest.Builder builder, boolean z4) {
        K.d(builder, s.f21404o2, Integer.valueOf(z4 ? 1 : 0));
    }

    @Override // com.android.camera2.compat.MiCameraCompatBaseImpl
    @JacocoIgnore(ignore = false, key = "isSupportedHistogramStats", type = 2)
    public void applyHistogramStats(CaptureRequest.Builder builder, byte b) {
        K.d(builder, s.f21454y2, Byte.valueOf(b));
    }

    @Override // com.android.camera2.compat.MiCameraCompatBaseImpl
    public void applyISO(CaptureRequest.Builder builder, int i10) {
        if (i10 > 0) {
            K.b(builder, CaptureRequest.SENSOR_SENSITIVITY, Integer.valueOf(i10), false);
            K.b(builder, CaptureRequest.CONTROL_AE_MODE, 0, false);
        } else {
            K.b(builder, CaptureRequest.SENSOR_SENSITIVITY, 0, false);
            CaptureRequest.Key key = CaptureRequest.CONTROL_AE_MODE;
            K.b(builder, key, (Integer) builder.get(key), false);
        }
    }

    @Override // com.android.camera2.compat.MiCameraCompatBaseImpl
    public void applyIspFrameCount(CaptureRequest.Builder builder, int i10) {
        Log.d("MiCameraCompat", C0644w3.i("applyIspFrameCount: ", i10), new Object[0]);
        K.e(builder, s.f21436u2, Integer.valueOf(i10));
    }

    @Override // com.android.camera2.compat.MiCameraCompatBaseImpl
    public void applyIspFrameIndex(CaptureRequest.Builder builder, int i10) {
        Log.d("MiCameraCompat", C0644w3.i("applyIspFrameIndex: ", i10), new Object[0]);
        K.e(builder, s.f21431t2, Integer.valueOf(i10));
    }

    @Override // com.android.camera2.compat.MiCameraCompatBaseImpl
    @JacocoIgnore(ignore = false, key = "supportMtkIspHidl", type = 0)
    public void applyIspMetaType(CaptureRequest.Builder builder, byte b) {
        K.d(builder, s.f21410p2, Byte.valueOf(b));
    }

    @Override // com.android.camera2.compat.MiCameraCompatBaseImpl
    public void applyIspPackedRawEnable(CaptureRequest.Builder builder, int i10) {
        Log.d("MiCameraCompat", C0644w3.i("applyIspPackedRawEnable: ", i10), new Object[0]);
        K.e(builder, s.f21416q2, Integer.valueOf(i10));
    }

    @Override // com.android.camera2.compat.MiCameraCompatBaseImpl
    public void applyIspPackedRawSupport(CaptureRequest.Builder builder, int i10) {
        Log.d("MiCameraCompat", C0644w3.i("applyIspPackedRawSupport: ", i10), new Object[0]);
        K.e(builder, s.f21422r2, Integer.valueOf(i10));
    }

    @Override // com.android.camera2.compat.MiCameraCompatBaseImpl
    public void applyIspTuningHint(CaptureRequest.Builder builder, int i10) {
        K.e(builder, s.f21329a2, Integer.valueOf(i10));
    }

    @Override // com.android.camera2.compat.MiCameraCompatBaseImpl
    public void applyIspTuningIndex(CaptureRequest.Builder builder, long j10) {
        Log.d("MiCameraCompat", "applyIspTuningIndex: 0x" + Long.toHexString(j10), new Object[0]);
        K.e(builder, s.f21427s2, Long.valueOf(j10));
    }

    @Override // com.android.camera2.compat.MiCameraCompatBaseImpl
    public void applyMtkProcessRaw(CaptureRequest.Builder builder, int i10) {
        K.e(builder, s.f21344d2, Integer.valueOf(i10));
    }

    @Override // com.android.camera2.compat.MiCameraCompatBaseImpl
    @JacocoIgnore(ignore = false, key = "supportMtkIspHidl", type = 0)
    public void applyNoiseReduction(CaptureRequest.Builder builder, boolean z4) {
        K.d(builder, s.f21398n2, Integer.valueOf(z4 ? 1 : 0));
    }

    @Override // com.android.camera2.compat.MiCameraCompatBaseImpl
    public void applyNotificationTrigger(CaptureRequest.Builder builder, boolean z4) {
        Log.d("MiCameraCompat", O.b("applyNotificationTrigger: ", z4), new Object[0]);
        K.e(builder, s.f21387l2, Integer.valueOf(z4 ? 1 : 0));
    }

    @Override // com.android.camera2.compat.MiCameraCompatBaseImpl
    public void applyPanoramaP2SEnabled(CaptureRequest.Builder builder, boolean z4) {
        K.d(builder, s.f21271O2, Boolean.valueOf(z4));
    }

    @Override // com.android.camera2.compat.MiCameraCompatBaseImpl
    @JacocoIgnore(ignore = false, key = "isSupportParallelImageName", type = 2)
    public void applyParallelImageName(CaptureRequest.Builder builder, String str) {
        K.e(builder, s.f21340c3, str);
    }

    @Override // com.android.camera2.compat.MiCameraCompatBaseImpl
    public void applyPostProcessCropRegion(CaptureRequest.Builder builder, Rect rect) {
        K.e(builder, s.g2, rect);
    }

    @Override // com.android.camera2.compat.MiCameraCompatBaseImpl
    public void applyRemosaicHint(CaptureRequest.Builder builder, boolean z4) {
        K.e(builder, s.f21323Z1, z4 ? s.f21314X1 : s.f21319Y1);
    }

    @Override // com.android.camera2.compat.MiCameraCompatBaseImpl
    public void applySaturation(CaptureRequest.Builder builder, int i10) {
        K.d(builder, s.f21453y1, Integer.valueOf(i10));
    }

    @Override // com.android.camera2.compat.MiCameraCompatBaseImpl
    public void applySharpness(CaptureRequest.Builder builder, int i10) {
        K.d(builder, s.f21458z1, Integer.valueOf(i10));
    }

    @Override // com.android.camera2.compat.MiCameraCompatBaseImpl
    @JacocoIgnore(ignore = false, key = "isSpecshotModeSupported", type = 2)
    public void applySpecshotMode(CaptureRequest.Builder builder, int i10) {
        K.e(builder, s.e2, Integer.valueOf(i10));
    }

    @Override // com.android.camera2.compat.MiCameraCompatBaseImpl
    public void applySuperNightRawEnabled(CaptureRequest.Builder builder, boolean z4) {
        K.e(builder, s.f21315X2, Boolean.valueOf(z4));
    }

    @Override // com.android.camera2.compat.MiCameraCompatBaseImpl
    @JacocoIgnore(ignore = false, key = "isSupportMiTuningMode", type = 2)
    public void applyTuningMode(CaptureRequest.Builder builder, byte b) {
        Log.d("MiCameraCompat", C0644w3.i("applyTuningMode: ", b), new Object[0]);
        K.e(builder, s.Y2, Byte.valueOf(b));
    }

    @Override // com.android.camera2.compat.MiCameraCompatBaseImpl
    public void copyAiSceneFromCaptureResultToRequest(CaptureResult captureResult, CaptureRequest.Builder builder) {
        Integer num = (Integer) K.j(captureResult, I.f20741P, 47806);
        if (num != null) {
            K.e(builder, s.v2, num);
        }
    }

    @Override // com.android.camera2.compat.MiCameraCompatBaseImpl
    public void copyFpcDataFromCaptureResultToRequest(CaptureResult captureResult, CaptureRequest.Builder builder) {
        byte[] bArr = (byte[]) K.j(captureResult, I.f20694A0, 47806);
        if (bArr == null || bArr.length / 8 != 23) {
            return;
        }
        K.e(builder, s.f21353f2, bArr);
    }

    @Override // com.android.camera2.compat.MiCameraCompatBaseImpl
    @JacocoForceIgnore
    public J<CameraCharacteristics.Key<StreamConfiguration[]>> getDefaultSteamConfigurationsTag() {
        return C2215h.f21109t;
    }
}
