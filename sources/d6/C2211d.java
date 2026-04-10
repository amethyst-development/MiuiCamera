package d6;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import java.util.function.Supplier;

/* JADX INFO: renamed from: d6.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2211d implements Supplier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20875a;

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.f20875a) {
            case 0:
                J<CameraCharacteristics.Key<Byte>> j10 = C2215h.f21004a;
                return "xiaomi.superResolution.isZSLSupported";
            case 1:
                J<CameraCharacteristics.Key<Byte>> j11 = C2215h.f21004a;
                return "com.xiaomi.camera.supportedfeatures.hdrMsnrType";
            case 2:
                J<CameraCharacteristics.Key<Byte>> j12 = C2215h.f21004a;
                return "com.xiaomi.scaler.realAvailableMinDigitalZoom";
            case 3:
                J<CameraCharacteristics.Key<Byte>> j13 = C2215h.f21004a;
                return "xiaomi.capabilities.idcgSupported";
            case 4:
                J<CameraCharacteristics.Key<Byte>> j14 = C2215h.f21004a;
                return "com.xiaomi.docMode.macroDisable";
            case 5:
                J<CameraCharacteristics.Key<Byte>> j15 = C2215h.f21004a;
                return "com.xiaomi.ext.capabilities.filter.version";
            case 6:
                J<CameraCharacteristics.Key<Byte>> j16 = C2215h.f21004a;
                return "android.jpeg.maxSize";
            case 7:
                J<CameraCharacteristics.Key<Byte>> j17 = C2215h.f21004a;
                return "com.xiaomi.gpu.enableGPURotation";
            case 8:
                J<CameraCharacteristics.Key<Byte>> j18 = C2215h.f21004a;
                return "com.mediatek.control.capture.early.notification.support";
            case 9:
                J<CameraCharacteristics.Key<Byte>> j19 = C2215h.f21004a;
                return "xiaomi.yuv.format";
            case 10:
                J<CameraCharacteristics.Key<Byte>> j20 = C2215h.f21004a;
                return "com.xiaomi.camera.supportedfeatures.videoBeauty";
            case 11:
                J<CameraCharacteristics.Key<Byte>> j21 = C2215h.f21004a;
                return "xiaomi.camera.bokehinfo.slaveOptimalRawSize1X";
            case 12:
                J<CameraCharacteristics.Key<Byte>> j22 = C2215h.f21004a;
                return "org.codeaurora.qcamera3.platformCapabilities.ExtendedMaxZoom";
            case 13:
                J<CameraCharacteristics.Key<Byte>> j23 = C2215h.f21004a;
                return "com.xiaomi.capabilities.videoNight.quality";
            case 14:
                J<CaptureRequest.Key<Integer>> j24 = C2217j.f21170a;
                return "com.xiaomi.panshotTruck.FeatureEnable";
            case 15:
                J<CaptureRequest.Key<Integer>> j25 = C2217j.f21170a;
                return "com.xiaomi.sessionparams.enableLofic";
            case 16:
                J<CaptureRequest.Key<Integer>> j26 = s.f21326a;
                return "xiaomi.app.presentation.display";
            case 17:
                J<CaptureRequest.Key<Integer>> j27 = s.f21326a;
                return "xiaomi.snapshot.imageName";
            case 18:
                J<CaptureRequest.Key<Integer>> j28 = s.f21326a;
                return "xiaomi.motiondetection.enabled";
            case 19:
                J<CaptureRequest.Key<Integer>> j29 = s.f21326a;
                return "com.xiaomi.capture.hint";
            case 20:
                J<CaptureRequest.Key<Integer>> j30 = s.f21326a;
                return "com.xiaomi.objectTrackingConfig.cropRegion";
            case 21:
                J<CaptureRequest.Key<Integer>> j31 = s.f21326a;
                return "xiaomi.nightmotioncapture.mode";
            case 22:
                J<CaptureRequest.Key<Integer>> j32 = s.f21326a;
                return "xiaomi.smoothTransition.enabled";
            case 23:
                J<CaptureRequest.Key<Integer>> j33 = s.f21326a;
                return "xiaomi.beauty.templeRatio";
            case 24:
                J<CaptureRequest.Key<Integer>> j34 = s.f21326a;
                return "com.addParameters.capMode";
            case 25:
                J<CaptureRequest.Key<Integer>> j35 = s.f21326a;
                return "com.xiaomi.supernight.icon.mode";
            case 26:
                J<CaptureRequest.Key<Integer>> j36 = s.f21326a;
                return "xiaomi.ai.asd.sceneApplied";
            case 27:
                J<CaptureRequest.Key<Integer>> j37 = s.f21326a;
                return "com.mediatek.control.capture.hintForIspTuning";
            case 28:
                J<CaptureRequest.Key<Integer>> j38 = s.f21326a;
                return "com.mediatek.control.capture.packedRaw.enable";
            default:
                J<CaptureResult.Key<Float>> j39 = I.f20774a;
                return "com.xiaomi.sensor.info.focalLength35mm";
        }
    }
}
