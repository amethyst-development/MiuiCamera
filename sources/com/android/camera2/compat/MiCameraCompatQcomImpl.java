package com.android.camera2.compat;

import A.C0644w3;
import A.O;
import P5.C0996g;
import android.hardware.camera2.CaptureRequest;
import android.util.Range;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import d6.J;
import d6.K;
import d6.s;

/* JADX INFO: loaded from: classes2.dex */
class MiCameraCompatQcomImpl extends MiCameraCompatBaseImpl {
    @Override // com.android.camera2.compat.MiCameraCompatBaseImpl
    public void applyAmbilightAeMode(CaptureRequest.Builder builder, int i10) {
        K.d(builder, s.f21296T2, Integer.valueOf(i10));
    }

    @Override // com.android.camera2.compat.MiCameraCompatBaseImpl
    public void applyAmbilightAeTarget(CaptureRequest.Builder builder, int i10) {
        K.d(builder, s.U2, Integer.valueOf(i10));
    }

    @Override // com.android.camera2.compat.MiCameraCompatBaseImpl
    @JacocoIgnore(ignore = false, key = "isSupportCaptureInSensorZoomMode", type = 2)
    public void applyCaptureInSensorZoomMode(CaptureRequest.Builder builder, int i10) {
        K.e(builder, s.f21211C, Integer.valueOf(i10));
    }

    @Override // com.android.camera2.compat.MiCameraCompatBaseImpl
    @JacocoIgnore(ignore = false, key = "isCloseFocusSupport", type = 2)
    public void applyCloseFocusEnable(CaptureRequest.Builder builder, boolean z4) {
        K.e(builder, s.f21316X3, Integer.valueOf(z4 ? 1 : 0));
    }

    @Override // com.android.camera2.compat.MiCameraCompatBaseImpl
    @JacocoIgnore(ignore = false, key = "isSupportContrast", type = 2)
    public void applyContrast(CaptureRequest.Builder builder, int i10) {
        K.e(builder, s.f21255L1, Integer.valueOf(i10 + 1));
    }

    @Override // com.android.camera2.compat.MiCameraCompatBaseImpl
    public void applyCustomAWB(CaptureRequest.Builder builder, int i10, C0996g c0996g) {
        J<CaptureRequest.Key<Integer>> j10 = s.f21415q1;
        if (c0996g == null || !c0996g.B0(j10.b())) {
            j10 = s.f21421r1;
        }
        Log.d("MiCameraCompat", C0644w3.i("applyCustomWB: ", i10), new Object[0]);
        K.e(builder, j10, Integer.valueOf(i10));
    }

    @Override // com.android.camera2.compat.MiCameraCompatBaseImpl
    public void applyExposureMeteringMode(CaptureRequest.Builder builder, int i10) {
        K.e(builder, s.f21203A1, Integer.valueOf(i10));
    }

    @Override // com.android.camera2.compat.MiCameraCompatBaseImpl
    public void applyExposureTime(CaptureRequest.Builder builder, long j10, boolean z4) {
        J<CaptureRequest.Key<Long>> j11 = s.f21403o1;
        Long l8 = (Long) K.h(builder, j11, K.f20871a);
        if ((l8 == null || l8.longValue() == 0) && j10 > 0) {
            K.e(builder, s.f21397n1, 1);
            K.e(builder, j11, Long.valueOf(j10));
            K.b(builder, CaptureRequest.SENSOR_SENSITIVITY, null, false);
        }
        if (j10 <= 0) {
            K.b(builder, CaptureRequest.CONTROL_MODE, 1, false);
            return;
        }
        if (!z4 || ((Integer) K.h(builder, s.f21397n1, 47806)).intValue() == 0) {
            K.b(builder, CaptureRequest.CONTROL_MODE, 0, false);
        } else {
            K.b(builder, CaptureRequest.CONTROL_MODE, 1, false);
        }
        K.b(builder, CaptureRequest.SENSOR_EXPOSURE_TIME, Long.valueOf(j10), false);
    }

    @Override // com.android.camera2.compat.MiCameraCompatBaseImpl
    public void applyFaceDetection(CaptureRequest.Builder builder, boolean z4, boolean z7) {
        int i10 = z4 ? z7 ? 2 : 1 : 0;
        Log.d("MiCameraCompat", "applyFaceDetection: " + z4 + ", faceDetectMode: " + i10, new Object[0]);
        K.b(builder, CaptureRequest.STATISTICS_FACE_DETECT_MODE, Integer.valueOf(i10), false);
    }

    @Override // com.android.camera2.compat.MiCameraCompatBaseImpl
    @JacocoIgnore(ignore = false, key = "isForceDisableLLS", type = 2)
    public void applyForceDisableLLS(CaptureRequest.Builder builder, int i10) {
        Log.d("MiCameraCompat", C0644w3.i("applyForceDisableLLS: value = ", i10), new Object[0]);
        K.e(builder, s.f21330a3, Integer.valueOf(i10));
    }

    @Override // com.android.camera2.compat.MiCameraCompatBaseImpl
    public void applyFrameDurationByVideoFps(CaptureRequest.Builder builder, Range<Integer> range) {
        Integer num;
        if (range == null || ((Integer) range.getUpper()).intValue() == 0 || (num = (Integer) builder.get(CaptureRequest.CONTROL_MODE)) == null || num.intValue() != 0) {
            return;
        }
        long jIntValue = 1000000000 / ((long) ((Integer) range.getUpper()).intValue());
        Log.d("MiCameraCompat", "applyFrameDurationByVideoFps: VideoFpsRange = " + range + ", frameDuration = " + jIntValue, new Object[0]);
        K.b(builder, CaptureRequest.SENSOR_FRAME_DURATION, Long.valueOf(jIntValue), false);
    }

    @Override // com.android.camera2.compat.MiCameraCompatBaseImpl
    @JacocoIgnore(ignore = false, key = "isSupportHdr10Video", type = 2)
    public void applyHDR10Video(CaptureRequest.Builder builder, int i10) {
        Log.d("MiCameraCompat", C0644w3.i("HDR10VideoMode: ", i10), new Object[0]);
        K.e(builder, s.f21213C1, Byte.valueOf((byte) i10));
    }

    @Override // com.android.camera2.compat.MiCameraCompatBaseImpl
    @JacocoIgnore(ignore = false, key = "!isSupportMIVI2", type = 0)
    public void applyHdrBracketMode(CaptureRequest.Builder builder, byte b) {
        Log.d("MiCameraCompat", C0644w3.i("applyHdrBracketMode: ", b), new Object[0]);
        K.e(builder, s.f21265N1, Byte.valueOf(b));
    }

    @Override // com.android.camera2.compat.MiCameraCompatBaseImpl
    @JacocoIgnore(ignore = false, key = "isSupportHighQualityPreferred", type = 2)
    public void applyHighQualityPreferred(CaptureRequest.Builder builder, boolean z4) {
        K.e(builder, s.f21379k, Byte.valueOf(z4 ? (byte) 1 : (byte) 0));
    }

    @Override // com.android.camera2.compat.MiCameraCompatBaseImpl
    @JacocoIgnore(ignore = false, key = "!isSupportMIVI2", type = 0)
    public void applyHighQualityQuickShot(CaptureRequest.Builder builder, byte b) {
        K.e(builder, s.f21399n3, Byte.valueOf(b));
    }

    @Override // com.android.camera2.compat.MiCameraCompatBaseImpl
    public void applyISO(CaptureRequest.Builder builder, int i10) {
        K.e(builder, s.f21397n1, 0);
        if (i10 == 0) {
            K.e(builder, s.f21403o1, 0L);
            return;
        }
        if (i10 == 100) {
            K.e(builder, s.f21403o1, 2L);
            return;
        }
        if (i10 == 200) {
            K.e(builder, s.f21403o1, 3L);
            return;
        }
        if (i10 == 400) {
            K.e(builder, s.f21403o1, 4L);
            return;
        }
        if (i10 == 800) {
            K.e(builder, s.f21403o1, 5L);
            return;
        }
        if (i10 == 1600) {
            K.e(builder, s.f21403o1, 6L);
        } else {
            if (i10 == 3200) {
                K.e(builder, s.f21403o1, 7L);
                return;
            }
            Log.d("MiCameraCompat", C0644w3.i("applyISO(): set manual absolute iso value to ", i10), new Object[0]);
            K.e(builder, s.f21403o1, 8L);
            K.e(builder, s.f21409p1, Integer.valueOf(i10));
        }
    }

    @Override // com.android.camera2.compat.MiCameraCompatBaseImpl
    @JacocoForceIgnore
    public void applyLLS(CaptureRequest.Builder builder, int i10) {
        Log.d("MiCameraCompat", C0644w3.i("applyLLS: value = ", i10), new Object[0]);
        K.e(builder, s.f21324Z2, Integer.valueOf(i10));
    }

    @Override // com.android.camera2.compat.MiCameraCompatBaseImpl
    @JacocoIgnore(ignore = false, key = "!isSupportMIVI2", type = 0)
    public void applyLimitMfnrNumFrames(CaptureRequest.Builder builder, byte b) {
        K.e(builder, s.f21405o3, Byte.valueOf(b));
    }

    @Override // com.android.camera2.compat.MiCameraCompatBaseImpl
    @JacocoIgnore(ignore = false, key = "!isSupportHighQualityPreferred", type = 2)
    public void applyMfnrFrameNum(CaptureRequest.Builder builder, int i10) {
        K.d(builder, s.f21456z, Integer.valueOf(i10));
    }

    @Override // com.android.camera2.compat.MiCameraCompatBaseImpl
    @JacocoIgnore(ignore = false, key = "isSupportParallelImageName", type = 2)
    public void applyParallelImageName(CaptureRequest.Builder builder, String str) {
        K.e(builder, s.f21340c3, str);
    }

    @Override // com.android.camera2.compat.MiCameraCompatBaseImpl
    @JacocoIgnore(ignore = false, key = "!isSupportMIVI2", type = 0)
    public void applyParallelSnapshot(CaptureRequest.Builder builder, boolean z4) {
        K.e(builder, s.f21335b3, Boolean.valueOf(z4));
    }

    @Override // com.android.camera2.compat.MiCameraCompatBaseImpl
    @JacocoIgnore(ignore = false, key = "isSupportQcomAWBCCT", type = 2)
    public void applyPartialWBMode(CaptureRequest.Builder builder, int i10, C0996g c0996g) {
        if (c0996g == null || !c0996g.B0(s.f21415q1.b())) {
            K.e(builder, s.f21426s1, Integer.valueOf(i10));
        }
    }

    @Override // com.android.camera2.compat.MiCameraCompatBaseImpl
    @JacocoIgnore(ignore = false, key = "isSatFallbackEnable", type = 2)
    public void applySatFallback(CaptureRequest.Builder builder, boolean z4) {
        Log.d("MiCameraCompat", O.b("applySatFallback: ", z4), new Object[0]);
        K.e(builder, s.f21307W, Boolean.valueOf(z4));
    }

    @Override // com.android.camera2.compat.MiCameraCompatBaseImpl
    @JacocoIgnore(ignore = false, key = "isSatFallbackDisable", type = 2)
    public void applySatFallbackDisable(CaptureRequest.Builder builder, boolean z4) {
        Log.d("MiCameraCompat", C0644w3.i("applySatFallbackDisable: ", z4 ? 1 : 0), new Object[0]);
        K.e(builder, s.f21312X, Byte.valueOf(z4 ? (byte) 1 : (byte) 0));
    }

    @Override // com.android.camera2.compat.MiCameraCompatBaseImpl
    @JacocoIgnore(ignore = false, key = "!isSupportCustomQuality", type = 2)
    public void applySaturation(CaptureRequest.Builder builder, int i10) {
        int i11;
        switch (i10) {
            case 1:
                i11 = 2;
                break;
            case 2:
                i11 = 4;
                break;
            case 3:
                i11 = 5;
                break;
            case 4:
                i11 = 6;
                break;
            case 5:
                i11 = 7;
                break;
            case 6:
                i11 = 8;
                break;
            default:
                i11 = 0;
                break;
        }
        K.e(builder, s.f21453y1, Integer.valueOf(i11));
    }

    @Override // com.android.camera2.compat.MiCameraCompatBaseImpl
    public void applySharpness(CaptureRequest.Builder builder, int i10) {
        J<CaptureRequest.Key<Integer>> j10 = s.f21458z1;
        if (i10 > 6) {
            i10 = 0;
        }
        K.e(builder, j10, Integer.valueOf(i10));
    }

    @Override // com.android.camera2.compat.MiCameraCompatBaseImpl
    @JacocoIgnore(ignore = false, key = "isSmoothTransitionEnabled", type = 2)
    public void applySmoothTransition(CaptureRequest.Builder builder, boolean z4) {
        Log.d("MiCameraCompat", O.b("applySmoothTransition: ", z4), new Object[0]);
        K.e(builder, s.f21302V, Boolean.valueOf(z4));
    }

    @Override // com.android.camera2.compat.MiCameraCompatBaseImpl
    @JacocoIgnore(ignore = false, key = "isSupportMiTuningMode", type = 2)
    public void applyTuningMode(CaptureRequest.Builder builder, byte b) {
        Log.d("MiCameraCompat", C0644w3.i("applyTuningMode: ", b), new Object[0]);
        K.e(builder, s.Y2, Byte.valueOf(b));
    }

    @Override // com.android.camera2.compat.MiCameraCompatBaseImpl
    @JacocoIgnore(ignore = false, key = "isSupportVideoBokehColorRetentionBack", type = 2)
    public void applyVideoBokehColorRetentionBack(CaptureRequest.Builder builder, int i10) {
        Log.d("MiCameraCompat", C0644w3.i("applyVideoBokehColorRetentionBack: ", i10), new Object[0]);
        K.e(builder, s.f21293T, Integer.valueOf(i10));
    }

    @Override // com.android.camera2.compat.MiCameraCompatBaseImpl
    @JacocoIgnore(ignore = false, key = "isSupportVideoBokehColorRetentionFront", type = 2)
    public void applyVideoBokehColorRetentionFront(CaptureRequest.Builder builder, int i10) {
        Log.d("MiCameraCompat", C0644w3.i("applyVideoBokehColorRetentionFront: ", i10), new Object[0]);
        K.e(builder, s.f21298U, Integer.valueOf(i10));
    }

    @Override // com.android.camera2.compat.MiCameraCompatBaseImpl
    public void applyVideoStreamState(CaptureRequest.Builder builder, boolean z4) {
        Log.d("MiCameraCompat", "recordingEndOfStream: ".concat(z4 ? "0x0" : "0x1"), new Object[0]);
        K.e(builder, s.f21208B1, Byte.valueOf(!z4 ? (byte) 1 : (byte) 0));
    }
}
