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
public final /* synthetic */ class i implements Supplier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20672a;

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.f20672a) {
            case 0:
                J<CaptureResult.Key<Rect>> j10 = l.f20675a;
                return "com.xiaomi.cinematicIntellFocus.Results";
            case 1:
                J<CameraCharacteristics.Key<Byte>> j11 = C2215h.f21004a;
                return "xiaomi.superResolution.zoomRatioThresholdQuickshotByMfnr";
            case 2:
                J<CameraCharacteristics.Key<Byte>> j12 = C2215h.f21004a;
                return "com.addParameters.sprdCamFeatureList";
            case 3:
                J<CameraCharacteristics.Key<Byte>> j13 = C2215h.f21004a;
                return "com.xiaomi.scaler.availableCaptureMaxZoomRatio";
            case 4:
                J<CameraCharacteristics.Key<Byte>> j14 = C2215h.f21004a;
                return "com.xiaomi.sensor.info.depthOfField";
            case 5:
                J<CameraCharacteristics.Key<Byte>> j15 = C2215h.f21004a;
                return "com.xiaomi.camera.supportedfeatures.TrackAFSupported";
            case 6:
                J<CameraCharacteristics.Key<Byte>> j16 = C2215h.f21004a;
                return "xiaomi.sensor.info.physicalSize";
            case 7:
                J<CameraCharacteristics.Key<Byte>> j17 = C2215h.f21004a;
                return "com.xiaomi.camera.supportedfeatures.colorBokehVersion";
            case 8:
                J<CameraCharacteristics.Key<Byte>> j18 = C2215h.f21004a;
                return "com.mediatek.control.capture.ispMetaSizeForYuv";
            case 9:
                J<CameraCharacteristics.Key<Byte>> j19 = C2215h.f21004a;
                return "xiaomi.capabilities.bokehFallbackSupported";
            case 10:
                J<CameraCharacteristics.Key<Byte>> j20 = C2215h.f21004a;
                return "com.xiaomi.camera.supportedfeatures.supportedBokehHdr";
            case 11:
                J<CameraCharacteristics.Key<Byte>> j21 = C2215h.f21004a;
                return "com.xiaomi.camera.preview.reduceSize";
            case 12:
                J<CameraCharacteristics.Key<Byte>> j22 = C2215h.f21004a;
                return "com.xiaomi.camera.smoothTransition.optUiZoomRange";
            case 13:
                J<CameraCharacteristics.Key<Byte>> j23 = C2215h.f21004a;
                return "com.xiaomi.camera.supportedfeatures.hdrSupported";
            case 14:
                return C3594c.f29863i ? "com.mediatek.streamingfeature.hdr10" : C3594c.f29865k ? "com.xiaomi.miCam.sessionParameters.hdrVideoMode" : "org.codeaurora.qcamera3.sessionParameters.HDRVideoMode";
            case 15:
                J<CaptureRequest.Key<Integer>> j24 = C2217j.f21170a;
                return "com.xiaomi.camera.thirdPartyCalled";
            case 16:
                J<CaptureRequest.Key<Integer>> j25 = C2217j.f21170a;
                return "com.mediatek.configure.setting.initrequest";
            case 17:
                J<CaptureRequest.Key<Integer>> j26 = s.f21326a;
                return "xiaomi.super.night.target";
            case 18:
                J<CaptureRequest.Key<Integer>> j27 = s.f21326a;
                return "xiaomi.ai.asd.SunsetTime";
            case 19:
                J<CaptureRequest.Key<Integer>> j28 = s.f21326a;
                return "com.xiaomi.mivi2.fgFrameNumber";
            case 20:
                J<CaptureRequest.Key<Integer>> j29 = s.f21326a;
                return "com.xiaomi.faceAECstrategy.value";
            case 21:
                J<CaptureRequest.Key<Integer>> j30 = s.f21326a;
                return "com.xiaomi.camera.longExposureControl";
            case 22:
                J<CaptureRequest.Key<Integer>> j31 = s.f21326a;
                return "xiaomi.snapshot.backwardfetchframe.enabled";
            case 23:
                J<CaptureRequest.Key<Integer>> j32 = s.f21326a;
                return "xiaomi.beauty.beautyLevelApplied";
            case 24:
                J<CaptureRequest.Key<Integer>> j33 = s.f21326a;
                return "xiaomi.beauty.smileRatio";
            case 25:
                J<CaptureRequest.Key<Integer>> j34 = s.f21326a;
                return "xiaomi.beauty.skinColorStrength";
            case 26:
                return C3594c.f29863i ? "com.mediatek.ispfeature.controlSaturationLevel" : "org.codeaurora.qcamera3.saturation.use_saturation";
            case 27:
                J<CaptureRequest.Key<Integer>> j35 = s.f21326a;
                return "xiaomi.MacroMode.enabled";
            case 28:
                J<CaptureRequest.Key<Integer>> j36 = s.f21326a;
                return "xiaomi.mfnr.anchorTimeStamp";
            default:
                J<CaptureRequest.Key<Integer>> j37 = s.f21326a;
                return "xiaomi.asd.enabled";
        }
    }
}
