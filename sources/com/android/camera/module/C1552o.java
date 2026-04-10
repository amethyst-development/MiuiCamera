package com.android.camera.module;

import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import d6.C2215h;
import d6.C2217j;
import java.util.function.Supplier;
import w7.C3594c;

/* JADX INFO: renamed from: com.android.camera.module.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1552o implements Supplier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15671a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera.module.Camera2Module.getHandGestureDecoderFactory():aa.c] */
    public /* synthetic */ C1552o(int i10) {
        this.f15671a = i10;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.f15671a) {
            case 0:
                return Camera2Module.lambda$getHandGestureDecoderFactory$0();
            case 1:
                d6.J<CaptureResult.Key<Rect>> j10 = d5.l.f20675a;
                return "com.xiaomi.objectTrackingResults.ResultROI";
            case 2:
                d6.J<CameraCharacteristics.Key<Byte>> j11 = C2215h.f21004a;
                return "com.xiaomi.camera.supportedfeatures.faceAnimationFront";
            case 3:
                d6.J<CameraCharacteristics.Key<Byte>> j12 = C2215h.f21004a;
                return "com.xiaomi.camera.supportedfeatures.cshotrepeating";
            case 4:
                d6.J<CameraCharacteristics.Key<Byte>> j13 = C2215h.f21004a;
                return "com.xiaomi.lens.info.availableApertureModes";
            case 5:
                d6.J<CameraCharacteristics.Key<Byte>> j14 = C2215h.f21004a;
                return "com.xiaomi.scaler.availableManualRawStreamConfigurations";
            case 6:
                d6.J<CameraCharacteristics.Key<Byte>> j15 = C2215h.f21004a;
                return "com.xiaomi.camera.supportedfeatures.enableVideoExif";
            case 7:
                d6.J<CameraCharacteristics.Key<Byte>> j16 = C2215h.f21004a;
                return "com.xiaomi.miCam.capabilities.videoZoom.maxDigitalZoom";
            case 8:
                return C3594c.f29863i ? "com.xiaomi.capabilities.mfnr_bokeh_supported" : "xiaomi.capabilities.mfnr_bokeh_supported";
            case 9:
                return (C3594c.f29863i ? "com." : "").concat("xiaomi.capabilities.videoStabilization.30fpsDynamicSupported");
            case 10:
                d6.J<CameraCharacteristics.Key<Byte>> j17 = C2215h.f21004a;
                return "com.mediatek.camerapreviewcompression.CameraPreviewCompressionModes";
            case 11:
                d6.J<CameraCharacteristics.Key<Byte>> j18 = C2215h.f21004a;
                return "com.xiaomi.camera.supportedfeatures.exposuredelayfps";
            case 12:
                d6.J<CameraCharacteristics.Key<Byte>> j19 = C2215h.f21004a;
                return "xiaomi.camera.bokehinfo.masterOptimalSize";
            case 13:
                d6.J<CameraCharacteristics.Key<Byte>> j20 = C2215h.f21004a;
                return "com.xiaomi.camera.supportedfeatures.dualVideo";
            case 14:
                d6.J<CameraCharacteristics.Key<Byte>> j21 = C2215h.f21004a;
                return "com.xiaomi.camera.satZoomSpeed.satZoomSpeed";
            case 15:
                d6.J<CameraCharacteristics.Key<Byte>> j22 = C2215h.f21004a;
                return "com.xiaomi.camera.supportedfeatures.isVideoNightNeedCloseEV";
            case 16:
                d6.J<CaptureRequest.Key<Integer>> j23 = C2217j.f21170a;
                return "com.xiaomi.sessionParams.enableVideoSuperEis";
            case 17:
                d6.J<CaptureRequest.Key<Integer>> j24 = C2217j.f21170a;
                return "org.codeaurora.qcamera3.sessionParameters.enableStatsVisualizer";
            case 18:
                d6.J<CaptureRequest.Key<Integer>> j25 = d6.s.f21326a;
                return "xiaomi.capturefusion.isFusionOn";
            case 19:
                d6.J<CaptureRequest.Key<Integer>> j26 = d6.s.f21326a;
                return "xiaomi.aiportraitdeblur.enabled";
            case 20:
                d6.J<CaptureRequest.Key<Integer>> j27 = d6.s.f21326a;
                return "xiaomi.bokeh.superNightEnabled";
            case 21:
                d6.J<CaptureRequest.Key<Integer>> j28 = d6.s.f21326a;
                return "xiaomi.mfnr.enabled";
            case 22:
                d6.J<CaptureRequest.Key<Integer>> j29 = d6.s.f21326a;
                return "com.xiaomi.objectTrackingConfig.CancelTouchTrackAF";
            case 23:
                d6.J<CaptureRequest.Key<Integer>> j30 = d6.s.f21326a;
                return "com.xiaomi.sessionparams.BokehMode";
            case 24:
                d6.J<CaptureRequest.Key<Integer>> j31 = d6.s.f21326a;
                return "xiaomi.smoothTransition.disablefallback";
            case 25:
                d6.J<CaptureRequest.Key<Integer>> j32 = d6.s.f21326a;
                return "xiaomi.beauty.jawRatio";
            case 26:
                return C3594c.f29863i ? "xiaomi.camera.awb.cct" : C3594c.f29865k ? "com.xiaomi.miCam.awbWrapper.awbCct" : "com.qti.stats.awbwrapper.AWBCCT";
            case 27:
                return C3594c.f29865k ? "com.xiaomi.miCam.manualWb.partialMwbMode" : "org.codeaurora.qcamera3.manualWB.partial_mwb_mode";
            case 28:
                d6.J<CaptureRequest.Key<Integer>> j33 = d6.s.f21326a;
                return "com.xiaomi.supermoon.enabled";
            default:
                d6.J<CaptureRequest.Key<Integer>> j34 = d6.s.f21326a;
                return "com.mediatek.control.capture.processRaw.enable";
        }
    }
}
