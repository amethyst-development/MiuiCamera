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
public final /* synthetic */ class h implements Supplier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20671a;

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.f20671a) {
            case 0:
                J<CaptureResult.Key<Rect>> j10 = l.f20675a;
                return "com.xiaomi.objectTrackingResults.TrackerClass";
            case 1:
                J<CameraCharacteristics.Key<Byte>> j11 = C2215h.f21004a;
                return "xiaomi.superResolution.zoomRatioThresholdToStartSr";
            case 2:
                J<CameraCharacteristics.Key<Byte>> j12 = C2215h.f21004a;
                return "com.xiaomi.scaler.availableMinDigitalZoom";
            case 3:
                J<CameraCharacteristics.Key<Byte>> j13 = C2215h.f21004a;
                return "com.xiaomi.capabilities.videoDuration.unlimitedMask";
            case 4:
                J<CameraCharacteristics.Key<Byte>> j14 = C2215h.f21004a;
                return "com.xiaomi.camera.supportedfeatures.ultraPixelCaptureDuration";
            case 5:
                J<CameraCharacteristics.Key<Byte>> j15 = C2215h.f21004a;
                return "com.xiaomi.HDRVideoDisplayMode.availableconfigurations";
            case 6:
                J<CameraCharacteristics.Key<Byte>> j16 = C2215h.f21004a;
                return "com.xiaomi.camera.supportedfeatures.supportVideoLofic";
            case 7:
                J<CameraCharacteristics.Key<Byte>> j17 = C2215h.f21004a;
                return "com.xiaomi.camera.videosat.zoomRange";
            case 8:
                J<CameraCharacteristics.Key<Byte>> j18 = C2215h.f21004a;
                return "com.xiaomi.beauty.availableOptions";
            case 9:
                J<CameraCharacteristics.Key<Byte>> j19 = C2215h.f21004a;
                return "com.xiaomi.cameraid.role.cameraIds";
            case 10:
                J<CameraCharacteristics.Key<Byte>> j20 = C2215h.f21004a;
                return "com.xiaomi.camera.supportedfeatures.uwSpecshot";
            case 11:
                return C3594c.f29863i ? "com.xiaomi.camera.bokehinfo.AvailableTargetFpsRanges" : "xiaomi.camera.bokehinfo.AvailableTargetFpsRanges";
            case 12:
                J<CameraCharacteristics.Key<Byte>> j21 = C2215h.f21004a;
                return "com.xiaomi.supernight.se.zoomRatio";
            case 13:
                J<CameraCharacteristics.Key<Byte>> j22 = C2215h.f21004a;
                return "com.xiaomi.fakesat.FakeSatYuvSize";
            case 14:
                J<CameraCharacteristics.Key<Byte>> j23 = C2215h.f21004a;
                return "com.xiaomi.streamingfeature.availablehFrontMaxResolutions";
            case 15:
                J<CaptureRequest.Key<Integer>> j24 = C2217j.f21170a;
                return "xiaomi.pro.video.movie.enabled";
            case 16:
                J<CaptureRequest.Key<Integer>> j25 = C2217j.f21170a;
                return "com.mediatek.control.capture.raw10.convertfmt";
            case 17:
                J<CaptureRequest.Key<Integer>> j26 = s.f21326a;
                return "xiaomi.ambilight.mode";
            case 18:
                J<CaptureRequest.Key<Integer>> j27 = s.f21326a;
                return "xiaomi.ai.asd.SunriseTime";
            case 19:
                J<CaptureRequest.Key<Integer>> j28 = s.f21326a;
                return "com.xiaomi.camera.streetCropRatio";
            case 20:
                J<CaptureRequest.Key<Integer>> j29 = s.f21326a;
                return "com.xiaomi.lens.apertureExposureMode";
            case 21:
                J<CaptureRequest.Key<Integer>> j30 = s.f21326a;
                return "xiaomi.snapshot.front.ScreenLighting.level";
            case 22:
                J<CaptureRequest.Key<Integer>> j31 = s.f21326a;
                return "xiaomi.videoBokehParam.back";
            case 23:
                J<CaptureRequest.Key<Integer>> j32 = s.f21326a;
                return "xiaomi.beauty.aiSceneDetected";
            case 24:
                J<CaptureRequest.Key<Integer>> j33 = s.f21326a;
                return "xiaomi.beauty.chinRatio";
            case 25:
                J<CaptureRequest.Key<Integer>> j34 = s.f21326a;
                return "xiaomi.beauty.skinColorType";
            case 26:
                return C3594c.f29863i ? "com.mediatek.ispfeature.controlTextureLevel" : "com.xiaomi.sharpness.strength";
            case 27:
                J<CaptureRequest.Key<Integer>> j35 = s.f21326a;
                return "xiaomi.multiframe.inputNum";
            case 28:
                J<CaptureRequest.Key<Integer>> j36 = s.f21326a;
                return "com.mediatek.3afeature.aeMeteringMode";
            default:
                J<CaptureRequest.Key<Integer>> j37 = s.f21326a;
                return "xiaomi.beauty.shoulderSlimRatio";
        }
    }
}
