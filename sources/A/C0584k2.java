package A;

import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import com.android.camera.Camera;
import d6.C2215h;
import d6.C2217j;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Supplier;
import w7.C3594c;

/* JADX INFO: renamed from: A.k2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0584k2 implements Supplier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f330a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera.Camera.ac(com.android.camera.module.loader.base.StartControl):void, d6.h.<clinit>():void, d6.j.<clinit>():void, d6.s.<clinit>():void] */
    public /* synthetic */ C0584k2(int i10) {
        this.f330a = i10;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.f330a) {
            case 0:
                AtomicBoolean atomicBoolean = Camera.f12073b2;
                return Boolean.valueOf(((b0.D) Z.a.a().v(b0.D.class)).G());
            case 1:
                d6.J<CaptureResult.Key<Rect>> j10 = d5.l.f20675a;
                return "com.xiaomi.objectTrackingResults.ResultMultipleROI";
            case 2:
                d6.J<CameraCharacteristics.Key<Byte>> j11 = C2215h.f21004a;
                return "org.quic.camera2.customhfrfps.info.NumberOfStructureParameters";
            case 3:
                d6.J<CameraCharacteristics.Key<Byte>> j12 = C2215h.f21004a;
                return "com.xiaomi.camera.supportedfeatures.bokehRelightModes";
            case 4:
                d6.J<CameraCharacteristics.Key<Byte>> j13 = C2215h.f21004a;
                return "com.xiaomi.camera.supportedfeatures.CamSupportedSlowMotion";
            case 5:
                d6.J<CameraCharacteristics.Key<Byte>> j14 = C2215h.f21004a;
                return "com.xiaomi.camera.supportedfeatures.litecinematic";
            case 6:
                d6.J<CameraCharacteristics.Key<Byte>> j15 = C2215h.f21004a;
                return "com.xiaomi.camera.supportedfeatures.portraitStarModeVersion";
            case 7:
                d6.J<CameraCharacteristics.Key<Byte>> j16 = C2215h.f21004a;
                return "com.xiaomi.capabilities.videoStabilization.livePhotoEISCropFactor";
            case 8:
                d6.J<CameraCharacteristics.Key<Byte>> j17 = C2215h.f21004a;
                return "xiaomi.capabilities.macro_zoom_feature";
            case 9:
                return (C3594c.f29863i ? "com." : "").concat("xiaomi.capabilities.videoStabilization.dynamicFpsSupported");
            case 10:
                return C3594c.f29863i ? "com.xiaomi.sensorDepurple.disable" : "xiaomi.sensorDepurple.disable";
            case 11:
                d6.J<CameraCharacteristics.Key<Byte>> j18 = C2215h.f21004a;
                return "com.xiaomi.camera.supportedfeatures.colorenhancement";
            case 12:
                d6.J<CameraCharacteristics.Key<Byte>> j19 = C2215h.f21004a;
                return "xiaomi.camera.bokehinfo.optimalPictureSize";
            case 13:
                d6.J<CameraCharacteristics.Key<Byte>> j20 = C2215h.f21004a;
                return "org.codeaurora.qcamera3.sharpness.strength";
            case 14:
                d6.J<CameraCharacteristics.Key<Byte>> j21 = C2215h.f21004a;
                return "com.xiaomi.camera.smoothTransition.satZoomSlowDown";
            case 15:
                d6.J<CameraCharacteristics.Key<Byte>> j22 = C2215h.f21004a;
                return "xiaomi.capabilities.bokehBeautyLensSupported";
            case 16:
                d6.J<CaptureRequest.Key<Integer>> j23 = C2217j.f21170a;
                return "com.xiaomi.sessionparams.zoomratio";
            case 17:
                d6.J<CaptureRequest.Key<Integer>> j24 = C2217j.f21170a;
                return "com.mediatek.smvrfeature.smvrV2Mode";
            case 18:
                d6.J<CaptureRequest.Key<Integer>> j25 = d6.s.f21326a;
                return "xiaomi.beauty.oneKeySlimRatio";
            case 19:
                d6.J<CaptureRequest.Key<Integer>> j26 = d6.s.f21326a;
                return "xiaomi.ai.asd.isZSLHDR";
            case 20:
                d6.J<CaptureRequest.Key<Integer>> j27 = d6.s.f21326a;
                return "com.xiaomi.camera.flatSelfie.foldState";
            case 21:
                d6.J<CaptureRequest.Key<Integer>> j28 = d6.s.f21326a;
                return "com.xiaomi.lens.aperture";
            case 22:
                d6.J<CaptureRequest.Key<Integer>> j29 = d6.s.f21326a;
                return "com.xiaomi.cinematicIntellFocus.RegisterType";
            case 23:
                d6.J<CaptureRequest.Key<Integer>> j30 = d6.s.f21326a;
                return "xiaomi.bokehBeautyLens.mode";
            case 24:
                d6.J<CaptureRequest.Key<Integer>> j31 = d6.s.f21326a;
                return "xiaomi.portrait.lighting";
            case 25:
                d6.J<CaptureRequest.Key<Integer>> j32 = d6.s.f21326a;
                return "xiaomi.beauty.noseRatio";
            case 26:
                d6.J<CaptureRequest.Key<Integer>> j33 = d6.s.f21326a;
                return "xiaomi.beauty.eyeBrowDyeRatio";
            case 27:
                return C3594c.f29863i ? "com.mediatek.ispfeature.controlHueLevel" : "com.xiaomi.customcolortune.customtuneLevel";
            case 28:
                return C3594c.f29863i ? "com.mediatek.ispfeature.controlContrastLevel" : "org.codeaurora.qcamera3.contrast.level";
            default:
                d6.J<CaptureRequest.Key<Integer>> j34 = d6.s.f21326a;
                return "xiaomi.specshot.mode.enabled";
        }
    }
}
