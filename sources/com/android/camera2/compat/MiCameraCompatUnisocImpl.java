package com.android.camera2.compat;

import P5.C0996g;
import android.hardware.camera2.CaptureRequest;
import android.util.Range;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import d6.K;

/* JADX INFO: loaded from: classes2.dex */
public class MiCameraCompatUnisocImpl extends MiCameraCompatQcomImpl {
    @Override // com.android.camera2.compat.MiCameraCompatQcomImpl, com.android.camera2.compat.MiCameraCompatBaseImpl
    public /* bridge */ /* synthetic */ void applyAmbilightAeMode(CaptureRequest.Builder builder, int i10) {
        super.applyAmbilightAeMode(builder, i10);
    }

    @Override // com.android.camera2.compat.MiCameraCompatQcomImpl, com.android.camera2.compat.MiCameraCompatBaseImpl
    public /* bridge */ /* synthetic */ void applyAmbilightAeTarget(CaptureRequest.Builder builder, int i10) {
        super.applyAmbilightAeTarget(builder, i10);
    }

    @Override // com.android.camera2.compat.MiCameraCompatQcomImpl, com.android.camera2.compat.MiCameraCompatBaseImpl
    @JacocoIgnore(ignore = false, key = "isSupportCaptureInSensorZoomMode", type = 2)
    public /* bridge */ /* synthetic */ void applyCaptureInSensorZoomMode(CaptureRequest.Builder builder, int i10) {
        super.applyCaptureInSensorZoomMode(builder, i10);
    }

    @Override // com.android.camera2.compat.MiCameraCompatQcomImpl, com.android.camera2.compat.MiCameraCompatBaseImpl
    @JacocoIgnore(ignore = false, key = "isCloseFocusSupport", type = 2)
    public /* bridge */ /* synthetic */ void applyCloseFocusEnable(CaptureRequest.Builder builder, boolean z4) {
        super.applyCloseFocusEnable(builder, z4);
    }

    @Override // com.android.camera2.compat.MiCameraCompatQcomImpl, com.android.camera2.compat.MiCameraCompatBaseImpl
    @JacocoIgnore(ignore = false, key = "isSupportContrast", type = 2)
    public /* bridge */ /* synthetic */ void applyContrast(CaptureRequest.Builder builder, int i10) {
        super.applyContrast(builder, i10);
    }

    @Override // com.android.camera2.compat.MiCameraCompatQcomImpl, com.android.camera2.compat.MiCameraCompatBaseImpl
    public /* bridge */ /* synthetic */ void applyCustomAWB(CaptureRequest.Builder builder, int i10, C0996g c0996g) {
        super.applyCustomAWB(builder, i10, c0996g);
    }

    @Override // com.android.camera2.compat.MiCameraCompatQcomImpl, com.android.camera2.compat.MiCameraCompatBaseImpl
    public /* bridge */ /* synthetic */ void applyExposureMeteringMode(CaptureRequest.Builder builder, int i10) {
        super.applyExposureMeteringMode(builder, i10);
    }

    @Override // com.android.camera2.compat.MiCameraCompatQcomImpl, com.android.camera2.compat.MiCameraCompatBaseImpl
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

    @Override // com.android.camera2.compat.MiCameraCompatQcomImpl, com.android.camera2.compat.MiCameraCompatBaseImpl
    public /* bridge */ /* synthetic */ void applyFaceDetection(CaptureRequest.Builder builder, boolean z4, boolean z7) {
        super.applyFaceDetection(builder, z4, z7);
    }

    @Override // com.android.camera2.compat.MiCameraCompatQcomImpl, com.android.camera2.compat.MiCameraCompatBaseImpl
    @JacocoIgnore(ignore = false, key = "isForceDisableLLS", type = 2)
    public /* bridge */ /* synthetic */ void applyForceDisableLLS(CaptureRequest.Builder builder, int i10) {
        super.applyForceDisableLLS(builder, i10);
    }

    @Override // com.android.camera2.compat.MiCameraCompatQcomImpl, com.android.camera2.compat.MiCameraCompatBaseImpl
    public /* bridge */ /* synthetic */ void applyFrameDurationByVideoFps(CaptureRequest.Builder builder, Range range) {
        super.applyFrameDurationByVideoFps(builder, range);
    }

    @Override // com.android.camera2.compat.MiCameraCompatQcomImpl, com.android.camera2.compat.MiCameraCompatBaseImpl
    @JacocoIgnore(ignore = false, key = "isSupportHdr10Video", type = 2)
    public /* bridge */ /* synthetic */ void applyHDR10Video(CaptureRequest.Builder builder, int i10) {
        super.applyHDR10Video(builder, i10);
    }

    @Override // com.android.camera2.compat.MiCameraCompatQcomImpl, com.android.camera2.compat.MiCameraCompatBaseImpl
    @JacocoIgnore(ignore = false, key = "!isSupportMIVI2", type = 0)
    public /* bridge */ /* synthetic */ void applyHdrBracketMode(CaptureRequest.Builder builder, byte b) {
        super.applyHdrBracketMode(builder, b);
    }

    @Override // com.android.camera2.compat.MiCameraCompatQcomImpl, com.android.camera2.compat.MiCameraCompatBaseImpl
    @JacocoIgnore(ignore = false, key = "isSupportHighQualityPreferred", type = 2)
    public /* bridge */ /* synthetic */ void applyHighQualityPreferred(CaptureRequest.Builder builder, boolean z4) {
        super.applyHighQualityPreferred(builder, z4);
    }

    @Override // com.android.camera2.compat.MiCameraCompatQcomImpl, com.android.camera2.compat.MiCameraCompatBaseImpl
    @JacocoIgnore(ignore = false, key = "!isSupportMIVI2", type = 0)
    public /* bridge */ /* synthetic */ void applyHighQualityQuickShot(CaptureRequest.Builder builder, byte b) {
        super.applyHighQualityQuickShot(builder, b);
    }

    @Override // com.android.camera2.compat.MiCameraCompatQcomImpl, com.android.camera2.compat.MiCameraCompatBaseImpl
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

    @Override // com.android.camera2.compat.MiCameraCompatQcomImpl, com.android.camera2.compat.MiCameraCompatBaseImpl
    @JacocoForceIgnore
    public /* bridge */ /* synthetic */ void applyLLS(CaptureRequest.Builder builder, int i10) {
        super.applyLLS(builder, i10);
    }

    @Override // com.android.camera2.compat.MiCameraCompatQcomImpl, com.android.camera2.compat.MiCameraCompatBaseImpl
    @JacocoIgnore(ignore = false, key = "!isSupportMIVI2", type = 0)
    public /* bridge */ /* synthetic */ void applyLimitMfnrNumFrames(CaptureRequest.Builder builder, byte b) {
        super.applyLimitMfnrNumFrames(builder, b);
    }

    @Override // com.android.camera2.compat.MiCameraCompatQcomImpl, com.android.camera2.compat.MiCameraCompatBaseImpl
    @JacocoIgnore(ignore = false, key = "!isSupportHighQualityPreferred", type = 2)
    public /* bridge */ /* synthetic */ void applyMfnrFrameNum(CaptureRequest.Builder builder, int i10) {
        super.applyMfnrFrameNum(builder, i10);
    }

    @Override // com.android.camera2.compat.MiCameraCompatQcomImpl, com.android.camera2.compat.MiCameraCompatBaseImpl
    @JacocoIgnore(ignore = false, key = "isSupportParallelImageName", type = 2)
    public /* bridge */ /* synthetic */ void applyParallelImageName(CaptureRequest.Builder builder, String str) {
        super.applyParallelImageName(builder, str);
    }

    @Override // com.android.camera2.compat.MiCameraCompatQcomImpl, com.android.camera2.compat.MiCameraCompatBaseImpl
    @JacocoIgnore(ignore = false, key = "!isSupportMIVI2", type = 0)
    public /* bridge */ /* synthetic */ void applyParallelSnapshot(CaptureRequest.Builder builder, boolean z4) {
        super.applyParallelSnapshot(builder, z4);
    }

    @Override // com.android.camera2.compat.MiCameraCompatQcomImpl, com.android.camera2.compat.MiCameraCompatBaseImpl
    @JacocoIgnore(ignore = false, key = "isSupportQcomAWBCCT", type = 2)
    public /* bridge */ /* synthetic */ void applyPartialWBMode(CaptureRequest.Builder builder, int i10, C0996g c0996g) {
        super.applyPartialWBMode(builder, i10, c0996g);
    }

    @Override // com.android.camera2.compat.MiCameraCompatQcomImpl, com.android.camera2.compat.MiCameraCompatBaseImpl
    @JacocoIgnore(ignore = false, key = "isSatFallbackEnable", type = 2)
    public /* bridge */ /* synthetic */ void applySatFallback(CaptureRequest.Builder builder, boolean z4) {
        super.applySatFallback(builder, z4);
    }

    @Override // com.android.camera2.compat.MiCameraCompatQcomImpl, com.android.camera2.compat.MiCameraCompatBaseImpl
    @JacocoIgnore(ignore = false, key = "isSatFallbackDisable", type = 2)
    public /* bridge */ /* synthetic */ void applySatFallbackDisable(CaptureRequest.Builder builder, boolean z4) {
        super.applySatFallbackDisable(builder, z4);
    }

    @Override // com.android.camera2.compat.MiCameraCompatQcomImpl, com.android.camera2.compat.MiCameraCompatBaseImpl
    @JacocoIgnore(ignore = false, key = "!isSupportCustomQuality", type = 2)
    public /* bridge */ /* synthetic */ void applySaturation(CaptureRequest.Builder builder, int i10) {
        super.applySaturation(builder, i10);
    }

    @Override // com.android.camera2.compat.MiCameraCompatQcomImpl, com.android.camera2.compat.MiCameraCompatBaseImpl
    public /* bridge */ /* synthetic */ void applySharpness(CaptureRequest.Builder builder, int i10) {
        super.applySharpness(builder, i10);
    }

    @Override // com.android.camera2.compat.MiCameraCompatQcomImpl, com.android.camera2.compat.MiCameraCompatBaseImpl
    @JacocoIgnore(ignore = false, key = "isSmoothTransitionEnabled", type = 2)
    public /* bridge */ /* synthetic */ void applySmoothTransition(CaptureRequest.Builder builder, boolean z4) {
        super.applySmoothTransition(builder, z4);
    }

    @Override // com.android.camera2.compat.MiCameraCompatQcomImpl, com.android.camera2.compat.MiCameraCompatBaseImpl
    @JacocoIgnore(ignore = false, key = "isSupportMiTuningMode", type = 2)
    public /* bridge */ /* synthetic */ void applyTuningMode(CaptureRequest.Builder builder, byte b) {
        super.applyTuningMode(builder, b);
    }

    @Override // com.android.camera2.compat.MiCameraCompatQcomImpl, com.android.camera2.compat.MiCameraCompatBaseImpl
    @JacocoIgnore(ignore = false, key = "isSupportVideoBokehColorRetentionBack", type = 2)
    public /* bridge */ /* synthetic */ void applyVideoBokehColorRetentionBack(CaptureRequest.Builder builder, int i10) {
        super.applyVideoBokehColorRetentionBack(builder, i10);
    }

    @Override // com.android.camera2.compat.MiCameraCompatQcomImpl, com.android.camera2.compat.MiCameraCompatBaseImpl
    @JacocoIgnore(ignore = false, key = "isSupportVideoBokehColorRetentionFront", type = 2)
    public /* bridge */ /* synthetic */ void applyVideoBokehColorRetentionFront(CaptureRequest.Builder builder, int i10) {
        super.applyVideoBokehColorRetentionFront(builder, i10);
    }

    @Override // com.android.camera2.compat.MiCameraCompatQcomImpl, com.android.camera2.compat.MiCameraCompatBaseImpl
    public /* bridge */ /* synthetic */ void applyVideoStreamState(CaptureRequest.Builder builder, boolean z4) {
        super.applyVideoStreamState(builder, z4);
    }
}
