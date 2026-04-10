package d6;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import java.util.function.Supplier;
import w7.C3594c;

/* JADX INFO: renamed from: d6.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2209b implements Supplier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20873a;

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.f20873a) {
            case 0:
                J<CameraCharacteristics.Key<Byte>> j10 = C2215h.f21004a;
                return "com.xiaomi.capabilities.addScanIn3ALockStatus";
            case 1:
                J<CameraCharacteristics.Key<Byte>> j11 = C2215h.f21004a;
                return "com.xiaomi.camera.supportedfeatures.videoColorRetentionBack";
            case 2:
                J<CameraCharacteristics.Key<Byte>> j12 = C2215h.f21004a;
                return "com.xiaomi.camera.supportedfeatures.ultraRawSupported";
            case 3:
                J<CameraCharacteristics.Key<Byte>> j13 = C2215h.f21004a;
                return "com.xiaomi.camera.expfeedback.thresholds";
            case 4:
                J<CameraCharacteristics.Key<Byte>> j14 = C2215h.f21004a;
                return "org.codeaurora.qcamera3.quadra_cfa.activeArraySize";
            case 5:
                J<CameraCharacteristics.Key<Byte>> j15 = C2215h.f21004a;
                return "xiaomi.capabilities.videoStabilization.isLivePhotoEISSupported";
            case 6:
                return C3594c.f29863i ? "com.xiaomi.scaler.availableSuperResolutionStreamConfigurations" : "xiaomi.scaler.availableSuperResolutionStreamConfigurations";
            case 7:
                J<CameraCharacteristics.Key<Byte>> j16 = C2215h.f21004a;
                return "org.codeaurora.qcamera3.additional_hfr_video_sizes.valid_number";
            case 8:
                return C3594c.f29863i ? "com.xiaomi.aishutter.supported" : "com.xiaomi.camera.supportedfeatures.MotionCaptureSupported";
            case 9:
                J<CameraCharacteristics.Key<Byte>> j17 = C2215h.f21004a;
                return "com.xiaomi.camera.supportedfeatures.cinelook";
            case 10:
                J<CameraCharacteristics.Key<Byte>> j18 = C2215h.f21004a;
                return "xiaomi.camera.bokehinfo.slaveOptimalSize1X";
            case 11:
                J<CameraCharacteristics.Key<Byte>> j19 = C2215h.f21004a;
                return "com.xiaomi.camera.supportedfeatures.beautyMakeup";
            case 12:
                J<CameraCharacteristics.Key<Byte>> j20 = C2215h.f21004a;
                return "com.xiaomi.camera.supportedFeatures.videoSuperEisQuality";
            case 13:
                J<CaptureRequest.Key<Integer>> j21 = C2217j.f21170a;
                return "xiaomi.3mic.control.3micEnable";
            case 14:
                J<CaptureRequest.Key<Integer>> j22 = C2217j.f21170a;
                return "com.xiaomi.sessionparams.deviceFoldState";
            case 15:
                J<CaptureRequest.Key<Integer>> j23 = s.f21326a;
                return "com.xiaomi.mivi2.watermarkType";
            case 16:
                J<CaptureRequest.Key<Integer>> j24 = s.f21326a;
                return "xiaomi.movie.shot.mode";
            case 17:
                J<CaptureRequest.Key<Integer>> j25 = s.f21326a;
                return "xiaomi.highqualityquickshot.needlimitMfnrNumFrames";
            case 18:
                J<CaptureRequest.Key<Integer>> j26 = s.f21326a;
                return "xiaomi.capturefusion.fusionType";
            case 19:
                J<CaptureRequest.Key<Integer>> j27 = s.f21326a;
                return "xiaomi.mfnr.frameNum";
            case 20:
                J<CaptureRequest.Key<Integer>> j28 = s.f21326a;
                return "com.xiaomi.camera.asd.smartScene";
            case 21:
                J<CaptureRequest.Key<Integer>> j29 = s.f21326a;
                return "xiaomi.cinematicflare.flareApplied";
            case 22:
                J<CaptureRequest.Key<Integer>> j30 = s.f21326a;
                return "xiaomi.beauty.skinSmoothRatio";
            case 23:
                J<CaptureRequest.Key<Integer>> j31 = s.f21326a;
                return "xiaomi.beauty.makeupGender";
            case 24:
                J<CaptureRequest.Key<Integer>> j32 = s.f21326a;
                return "xiaomi.beauty.portraitStarMode";
            case 25:
                return C3594c.f29865k ? "com.xiaomi.miCam.streamConfigs.hdrVideoMode" : "org.quic.camera2.streamconfigs.HDRVideoMode";
            case 26:
                J<CaptureRequest.Key<Integer>> j33 = s.f21326a;
                return "com.xiaomi.params.windowsFocus";
            case 27:
                J<CaptureRequest.Key<Integer>> j34 = s.f21326a;
                return "com.mediatek.cshotfeature.capture";
            case 28:
                J<CaptureRequest.Key<Integer>> j35 = s.f21326a;
                return "com.xiaomi.camera.userZoomRatio.userZoomRatio";
            default:
                J<CaptureResult.Key<Float>> j36 = I.f20774a;
                return "xiaomi.swmf.enabled";
        }
    }
}
