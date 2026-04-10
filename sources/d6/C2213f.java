package d6;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import java.util.function.Supplier;
import w7.C3594c;

/* JADX INFO: renamed from: d6.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2213f implements Supplier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20877a;

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.f20877a) {
            case 0:
                J<CameraCharacteristics.Key<Byte>> j10 = C2215h.f21004a;
                return "com.xiaomi.smartFOV.zoomRatioMap";
            case 1:
                J<CameraCharacteristics.Key<Byte>> j11 = C2215h.f21004a;
                return "com.xiaomi.camera.supportedfeatures.quickshotSensitivity";
            case 2:
                J<CameraCharacteristics.Key<Byte>> j12 = C2215h.f21004a;
                return "com.xiaomi.lens.info.lowResAvailableApertures";
            case 3:
                J<CameraCharacteristics.Key<Byte>> j13 = C2215h.f21004a;
                return "com.xiaomi.camera.supportedfeatures.videologformatForEncodec";
            case 4:
                J<CameraCharacteristics.Key<Byte>> j14 = C2215h.f21004a;
                return "com.xiaomi.capabilities.backSingleBokehSupported";
            case 5:
                J<CameraCharacteristics.Key<Byte>> j15 = C2215h.f21004a;
                return "com.xiaomi.camera.supportedfeatures.asd.aiComposition";
            case 6:
                J<CameraCharacteristics.Key<Byte>> j16 = C2215h.f21004a;
                return "xiaomi.adjustSoftlight.colorawb.value";
            case 7:
                return (C3594c.f29863i ? "com." : "").concat("xiaomi.capabilities.videoStabilization.60fpsDynamicSupported");
            case 8:
                return C3594c.f29863i ? "com.xiaomi.capabilities.isPhyicalMultiCameraSupported" : "xiaomi.capabilities.isPhyicalMultiCameraSupported";
            case 9:
                J<CameraCharacteristics.Key<Byte>> j17 = C2215h.f21004a;
                return "com.xiaomi.camera.supportedfeatures.AIEnhancementVersion";
            case 10:
                J<CameraCharacteristics.Key<Byte>> j18 = C2215h.f21004a;
                return "com.xiaomi.camera.bokehinfo.bokehApertureAbilityMap";
            case 11:
                J<CameraCharacteristics.Key<Byte>> j19 = C2215h.f21004a;
                return "xiaomi.sensor.info.exposureTimeRange";
            case 12:
                J<CameraCharacteristics.Key<Byte>> j20 = C2215h.f21004a;
                return "xiaomi.jpeg.capbilities.availableThumbnailSizes";
            case 13:
                J<CameraCharacteristics.Key<Byte>> j21 = C2215h.f21004a;
                return "com.xiaomi.camera.supportedfeatures.isEISNeedCloseCamera";
            case 14:
                J<CaptureRequest.Key<Integer>> j22 = C2217j.f21170a;
                return "com.xiaomi.sessionparams.EnableVideoHDR";
            case 15:
                J<CaptureRequest.Key<Integer>> j23 = C2217j.f21170a;
                return "com.mediatek.control.capture.zsl.mode";
            case 16:
                J<CaptureRequest.Key<Integer>> j24 = s.f21326a;
                return "xiaomi.panorama.p2s.enabled";
            case 17:
                J<CaptureRequest.Key<Integer>> j25 = s.f21326a;
                return "com.xiaomi.params.captureRatio";
            case 18:
                J<CaptureRequest.Key<Integer>> j26 = s.f21326a;
                return "xiaomi.motiondetection.area";
            case 19:
                J<CaptureRequest.Key<Integer>> j27 = s.f21326a;
                return "com.xiaomi.teleFallback.isDisable";
            case 20:
                J<CaptureRequest.Key<Integer>> j28 = s.f21326a;
                return "com.xiaomi.camera.captureSat.isTimedContinuousCapture";
            case 21:
                J<CaptureRequest.Key<Integer>> j29 = s.f21326a;
                return "com.xiaomi.sessionparams.bokehRole";
            case 22:
                J<CaptureRequest.Key<Integer>> j30 = s.f21326a;
                return "xiaomi.smoothTransition.fallback";
            case 23:
                return C3594c.f29865k ? "com.xiaomi.miCam.isoExpPriority.useIsoExpPriority" : "org.codeaurora.qcamera3.iso_exp_priority.use_iso_exp_priority";
            case 24:
                J<CaptureRequest.Key<Integer>> j31 = s.f21326a;
                return "xiaomi.beauty.beautyMode";
            case 25:
                J<CaptureRequest.Key<Integer>> j32 = s.f21326a;
                return "xiaomi.ai.asd.period";
            case 26:
                J<CaptureRequest.Key<Integer>> j33 = s.f21326a;
                return "xiaomi.remosaic.enabledMode";
            case 27:
                J<CaptureRequest.Key<Integer>> j34 = s.f21326a;
                return "com.mediatek.control.capture.hintForIspFrameTuningIndex";
            case 28:
                return C3594c.f29865k ? "com.xiaomi.camera.dfxScreenDisplay" : "com.xiaomi.camera.3AAlgo.screenInfo";
            default:
                J<CaptureResult.Key<Float>> j35 = I.f20774a;
                return "xiaomi.faceAnalyzeResult.score";
        }
    }
}
