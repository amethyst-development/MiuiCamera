package d6;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import java.util.function.Supplier;
import w7.C3594c;

/* JADX INFO: renamed from: d6.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2208a implements Supplier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20872a;

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.f20872a) {
            case 0:
                return C3594c.f29863i ? "com.xiaomi.ai.asd.availableSceneMode" : "xiaomi.ai.asd.availableSceneMode";
            case 1:
                J<CameraCharacteristics.Key<Byte>> j10 = C2215h.f21004a;
                return "com.xiaomi.dng.postprocsupported";
            case 2:
                J<CameraCharacteristics.Key<Byte>> j11 = C2215h.f21004a;
                return "com.xiaomi.snapshot.qvstream_need_mask";
            case 3:
                J<CameraCharacteristics.Key<Byte>> j12 = C2215h.f21004a;
                return "com.xiaomi.frontsat.supported";
            case 4:
                J<CameraCharacteristics.Key<Byte>> j13 = C2215h.f21004a;
                return "com.xiaomi.camera.supportedfeatures.stableDiffusionSR";
            case 5:
                J<CameraCharacteristics.Key<Byte>> j14 = C2215h.f21004a;
                return "com.xiaomi.camera.bokehCaps.info";
            case 6:
                J<CameraCharacteristics.Key<Byte>> j15 = C2215h.f21004a;
                return "xiaomi.fovcrop.operationModes";
            case 7:
                return C3594c.f29863i ? "com.xiaomi.capabilities.satAdaptiveSnapshotSizeSupported" : "xiaomi.capabilities.satAdaptiveSnapshotSizeSupported";
            case 8:
                J<CameraCharacteristics.Key<Byte>> j16 = C2215h.f21004a;
                return "com.mediatek.hdrfeature.availableHdrModesVideo";
            case 9:
                J<CameraCharacteristics.Key<Byte>> j17 = C2215h.f21004a;
                return "com.xiaomi.camera.supportedfeatures.videologformat";
            case 10:
                J<CameraCharacteristics.Key<Byte>> j18 = C2215h.f21004a;
                return "com.xiaomi.camera.supportedfeatures.timelapsevideofps";
            case 11:
                J<CameraCharacteristics.Key<Byte>> j19 = C2215h.f21004a;
                return "xiaomi.camera.bokehinfo.masterOptimalSize1X";
            case 12:
                return C3594c.f29863i ? "com.xiaomi.capabilities.videoStabilization.endOfStreamType" : "xiaomi.capabilities.videoStabilization.endOfStreamType";
            case 13:
                J<CameraCharacteristics.Key<Byte>> j20 = C2215h.f21004a;
                return "com.xiaomi.capabilities.videoHdr.quality";
            case 14:
                J<CaptureRequest.Key<Integer>> j21 = C2217j.f21170a;
                return "com.xiaomi.camera.dynamicFpsEnable";
            case 15:
                J<CaptureRequest.Key<Integer>> j22 = C2217j.f21170a;
                return "com.xiaomi.sessionparams.selfieUnfold";
            case 16:
                J<CaptureRequest.Key<Integer>> j23 = C2217j.f21170a;
                return "com.mediatek.camerapreviewcompression.CameraPreviewCompression";
            case 17:
                J<CaptureRequest.Key<Integer>> j24 = s.f21326a;
                return "xiaomi.supernight.raw.enabled";
            case 18:
                J<CaptureRequest.Key<Integer>> j25 = s.f21326a;
                return "xiaomi.highqualityquickshot.isHQQuickshot";
            case 19:
                J<CaptureRequest.Key<Integer>> j26 = s.f21326a;
                return "com.mediatek.control.capture.preCollectEnable";
            case 20:
                J<CaptureRequest.Key<Integer>> j27 = s.f21326a;
                return "com.xiaomi.objectTrackingConfig.Enable";
            case 21:
                J<CaptureRequest.Key<Integer>> j28 = s.f21326a;
                return "com.xiaomi.camera.fd.miFdBeautyData";
            case 22:
                J<CaptureRequest.Key<Integer>> j29 = s.f21326a;
                return "xiaomi.videofilter.filterCloudState";
            case 23:
                J<CaptureRequest.Key<Integer>> j30 = s.f21326a;
                return "xiaomi.beauty.slimFaceRatio";
            case 24:
                J<CaptureRequest.Key<Integer>> j31 = s.f21326a;
                return "xiaomi.beauty.hairlineRatio";
            case 25:
                return C3594c.f29865k ? "com.xiaomi.miCam.manualWb.colorTemperature" : "org.codeaurora.qcamera3.manualWB.color_temperature";
            case 26:
                J<CaptureRequest.Key<Integer>> j32 = s.f21326a;
                return "org.quic.camera.recording.endOfStream";
            case 27:
                J<CaptureRequest.Key<Integer>> j33 = s.f21326a;
                return "xiaomi.isZooming.isZooming";
            case 28:
                J<CaptureRequest.Key<Integer>> j34 = s.f21326a;
                return "com.mediatek.control.capture.early.notification.trigger";
            default:
                J<CaptureRequest.Key<Integer>> j35 = s.f21326a;
                return "xiaomi.sat.targetzoom";
        }
    }
}
