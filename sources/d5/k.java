package d5;

import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import d6.C2215h;
import d6.C2217j;
import d6.J;
import d6.s;
import java.util.function.Supplier;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class k implements Supplier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20674a;

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.f20674a) {
            case 0:
                J<CaptureResult.Key<Rect>> j10 = l.f20675a;
                return "com.xiaomi.objectTrackingResults.TrackerMode";
            case 1:
                J<CameraCharacteristics.Key<Byte>> j11 = C2215h.f21004a;
                return "xiaomi.smoothTransition.xiaomiSatMaxZoom";
            case 2:
                J<CameraCharacteristics.Key<Byte>> j12 = C2215h.f21004a;
                return "xiaomi.capabilities.ui_related_metas";
            case 3:
                J<CameraCharacteristics.Key<Byte>> j13 = C2215h.f21004a;
                return "com.xiaomi.camera.supportedfeatures.zoomRatios.focalLength35mm";
            case 4:
                J<CameraCharacteristics.Key<Byte>> j14 = C2215h.f21004a;
                return "com.xiaomi.camera.supportedfeatures.autoMoonSupported";
            case 5:
                J<CameraCharacteristics.Key<Byte>> j15 = C2215h.f21004a;
                return "com.xiaomi.mivi.supportStreaming";
            case 6:
                J<CameraCharacteristics.Key<Byte>> j16 = C2215h.f21004a;
                return "com.xiaomi.camera.supportedfeatures.videofilter";
            case 7:
                J<CameraCharacteristics.Key<Byte>> j17 = C2215h.f21004a;
                return "com.xiaomi.camera.supportedfeatures.beautyVersion";
            case 8:
                J<CameraCharacteristics.Key<Byte>> j18 = C2215h.f21004a;
                return "com.xiaomi.camera.supportedfeatures.bokehDepthBufferSize";
            case 9:
                J<CameraCharacteristics.Key<Byte>> j19 = C2215h.f21004a;
                return "com.xiaomi.capabilities.isp_version";
            case 10:
                J<CameraCharacteristics.Key<Byte>> j20 = C2215h.f21004a;
                return "com.xiaomi.camera.supportedfeatures.videoColorRetentionFront";
            case 11:
                J<CameraCharacteristics.Key<Byte>> j21 = C2215h.f21004a;
                return "com.xiaomi.camera.bokehinfo.isSupportSquareSize";
            case 12:
                J<CameraCharacteristics.Key<Byte>> j22 = C2215h.f21004a;
                return "xiaomi.capabilities.nightSnapFullFovSupport";
            case 13:
                J<CameraCharacteristics.Key<Byte>> j23 = C2215h.f21004a;
                return "com.xiaomi.camera.supportedfeatures.videoHdrSupported";
            case 14:
                return C3594c.f29865k ? "com.xiaomi.miCam.sessionParameters.dynamicFpsConfig" : "org.codeaurora.qcamera3.sessionParameters.dynamicFPSConfig";
            case 15:
                J<CaptureRequest.Key<Integer>> j24 = C2217j.f21170a;
                return "com.xiaomi.objectTrackingConfig.FeatureEnable";
            case 16:
                J<CaptureRequest.Key<Integer>> j25 = C2217j.f21170a;
                return "com.mediatek.multicamfeature.multiCamConfigScalerCropRegion";
            case 17:
                J<CaptureRequest.Key<Integer>> j26 = s.f21326a;
                return "xiaomi.ai.asd.sceneDetectedExt";
            case 18:
                J<CaptureRequest.Key<Integer>> j27 = s.f21326a;
                return "xiaomi.parallelpostsnapshot.masterCameraID";
            case 19:
                J<CaptureRequest.Key<Integer>> j28 = s.f21326a;
                return "xiaomi.FakeSat.enabled";
            case 20:
                J<CaptureRequest.Key<Integer>> j29 = s.f21326a;
                return "com.xiaomi.closeFocus.enable";
            case 21:
                J<CaptureRequest.Key<Integer>> j30 = s.f21326a;
                return "com.xiaomi.camera.rotationMatrix";
            case 22:
                J<CaptureRequest.Key<Integer>> j31 = s.f21326a;
                return "com.xiaomi.mivi2.render";
            case 23:
                J<CaptureRequest.Key<Integer>> j32 = s.f21326a;
                return "xiaomi.beauty.skinColorRatio";
            case 24:
                return C3594c.f29865k ? "com.xiaomi.miCam.isoExpPriority.useIsoValue" : "org.codeaurora.qcamera3.iso_exp_priority.use_iso_value";
            case 25:
                J<CaptureRequest.Key<Integer>> j33 = s.f21326a;
                return "xiaomi.beauty.beautyStyle";
            case 26:
                return C3594c.f29865k ? "com.xiaomi.miCam.exposureMetering.exposureMeteringMode" : "org.codeaurora.qcamera3.exposure_metering.exposure_metering_mode";
            case 27:
                J<CaptureRequest.Key<Integer>> j34 = s.f21326a;
                return "xiaomi.hdr.hdrChecker.enabled";
            case 28:
                J<CaptureRequest.Key<Integer>> j35 = s.f21326a;
                return "com.mediatek.3afeature.aishutCapture";
            default:
                J<CaptureRequest.Key<Integer>> j36 = s.f21326a;
                return "xiaomi.bokeh.hdrEnabled";
        }
    }
}
