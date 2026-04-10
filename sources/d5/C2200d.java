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

/* JADX INFO: renamed from: d5.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2200d implements Supplier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20667a;

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.f20667a) {
            case 0:
                J<CaptureResult.Key<Rect>> j10 = l.f20675a;
                return "com.xiaomi.objectTrackingResults.FilterHumanFace";
            case 1:
                J<CameraCharacteristics.Key<Byte>> j11 = C2215h.f21004a;
                return "com.xiaomi.camera.supportedfeatures.bokehRelightVerion";
            case 2:
                J<CameraCharacteristics.Key<Byte>> j12 = C2215h.f21004a;
                return "xiaomi.hdr.disableRTStream";
            case 3:
                J<CameraCharacteristics.Key<Byte>> j13 = C2215h.f21004a;
                return "com.xiaomi.lens.info.availableApertureExposureModes";
            case 4:
                J<CameraCharacteristics.Key<Byte>> j14 = C2215h.f21004a;
                return "com.xiaomi.camera.supportedfeatures.cinematic";
            case 5:
                J<CameraCharacteristics.Key<Byte>> j15 = C2215h.f21004a;
                return "com.xiaomi.camera.supportedfeatures.portraitStarMode";
            case 6:
                J<CameraCharacteristics.Key<Byte>> j16 = C2215h.f21004a;
                return "com.xiaomi.mtkCam.videoSat.supportedHdr10plus";
            case 7:
                J<CameraCharacteristics.Key<Byte>> j17 = C2215h.f21004a;
                return "com.xiaomi.camera.supportedfeatures.superVideoFilterVersion";
            case 8:
                J<CameraCharacteristics.Key<Byte>> j18 = C2215h.f21004a;
                return "com.xiaomi.camera.dynamicFps.dynamicFps";
            case 9:
                return C3594c.f29863i ? "com.xiaomi.ai.misd.MiAlgoAsdVersion" : "xiaomi.ai.misd.MiAlgoAsdVersion";
            case 10:
                J<CameraCharacteristics.Key<Byte>> j19 = C2215h.f21004a;
                return "xiaomi.sensor.info.sensitivityRange";
            case 11:
                J<CameraCharacteristics.Key<Byte>> j20 = C2215h.f21004a;
                return "xiaomi.camera.bokehinfo.slaveOptimalSize";
            case 12:
                J<CameraCharacteristics.Key<Byte>> j21 = C2215h.f21004a;
                return "org.codeaurora.qcamera3.sharpness.range";
            case 13:
                J<CameraCharacteristics.Key<Byte>> j22 = C2215h.f21004a;
                return "com.xiaomi.camera.smoothTransition.satZoomSpeedUp";
            case 14:
                J<CameraCharacteristics.Key<Byte>> j23 = C2215h.f21004a;
                return "com.xiaomi.camera.supportedfeatures.cloneStreamOptimization";
            case 15:
                J<CaptureRequest.Key<Integer>> j24 = C2217j.f21170a;
                return "org.codeaurora.qcamera3.sessionParameters.EnableMFHDR";
            case 16:
                J<CaptureRequest.Key<Integer>> j25 = C2217j.f21170a;
                return "com.mediatek.streamingfeature.hfpsMode";
            case 17:
                J<CaptureRequest.Key<Integer>> j26 = s.f21326a;
                return "xiaomi.HeicSnapshot.enabled";
            case 18:
                J<CaptureRequest.Key<Integer>> j27 = s.f21326a;
                return "xiaomi.protraitrepair.enabled";
            case 19:
                J<CaptureRequest.Key<Integer>> j28 = s.f21326a;
                return "com.mediatek.mfnrfeature.dozipwithbss";
            case 20:
                J<CaptureRequest.Key<Integer>> j29 = s.f21326a;
                return "com.xiaomi.mivi2.miui3rd";
            case 21:
                J<CaptureRequest.Key<Integer>> j30 = s.f21326a;
                return "com.xiaomi.cinematicIntellFocus.TouchROI";
            case 22:
                J<CaptureRequest.Key<Integer>> j31 = s.f21326a;
                return "xiaomi.bokehrear.enabled";
            case 23:
                J<CaptureRequest.Key<Integer>> j32 = s.f21326a;
                return "xiaomi.dyvideo.aeRegion";
            case 24:
                J<CaptureRequest.Key<Integer>> j33 = s.f21326a;
                return "xiaomi.beauty.enlargeEyeRatio";
            case 25:
                J<CaptureRequest.Key<Integer>> j34 = s.f21326a;
                return "xiaomi.beauty.compareMode";
            case 26:
                J<CaptureRequest.Key<Integer>> j35 = s.f21326a;
                return "com.xiaomi.customquality.enable";
            case 27:
                J<CaptureRequest.Key<Integer>> j36 = s.f21326a;
                return "com.xiaomi.camera.asd.autoMoonEnable";
            case 28:
                J<CaptureRequest.Key<Integer>> j37 = s.f21326a;
                return "xiaomi.hdr.hdrChecker.status";
            default:
                J<CaptureRequest.Key<Integer>> j38 = s.f21326a;
                return "com.mediatek.control.capture.hintForIspFrameCount";
        }
    }
}
