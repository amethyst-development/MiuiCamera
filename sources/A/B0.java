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

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class B0 implements Supplier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera.Camera.ac(com.android.camera.module.loader.base.StartControl):void, d6.h.<clinit>():void, d6.j.<clinit>():void, d6.s.<clinit>():void] */
    public /* synthetic */ B0(int i10) {
        this.f8a = i10;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.f8a) {
            case 0:
                AtomicBoolean atomicBoolean = Camera.f12073b2;
                return Boolean.valueOf(((b0.U) Z.a.a().v(b0.U.class)).n());
            case 1:
                d6.J<CaptureResult.Key<Rect>> j10 = d5.l.f20675a;
                return "com.xiaomi.cinematicIntellFocus.LockFocus";
            case 2:
                d6.J<CameraCharacteristics.Key<Byte>> j11 = C2215h.f21004a;
                return "xiaomi.capabilities.MIVISuperNightTele2WideFallbackMask";
            case 3:
                d6.J<CameraCharacteristics.Key<Byte>> j12 = C2215h.f21004a;
                return "com.xiaomi.camera.supportedfeatures.QuickShotNextCaptureMask";
            case 4:
                d6.J<CameraCharacteristics.Key<Byte>> j13 = C2215h.f21004a;
                return "com.xiaomi.sensor.info.focalLength35mm";
            case 5:
                d6.J<CameraCharacteristics.Key<Byte>> j14 = C2215h.f21004a;
                return "com.xiaomi.camera.supportedfeatures.streetFeatureMask";
            case 6:
                d6.J<CameraCharacteristics.Key<Byte>> j15 = C2215h.f21004a;
                return "com.xiaomi.camera.supportedfeatures.videoSuperEisSupportFeature";
            case 7:
                d6.J<CameraCharacteristics.Key<Byte>> j16 = C2215h.f21004a;
                return "com.xiaomi.camera.supportedfeatures.isDualVideoPreviewBypassFlushReq";
            case 8:
                d6.J<CameraCharacteristics.Key<Byte>> j17 = C2215h.f21004a;
                return "com.xiaomi.camera.videosat.secondScreenZoomRange";
            case 9:
                d6.J<CameraCharacteristics.Key<Byte>> j18 = C2215h.f21004a;
                return "com.xiaomi.beauty.optionconfig.supported";
            case 10:
                d6.J<CameraCharacteristics.Key<Byte>> j19 = C2215h.f21004a;
                return "com.xiaomi.camera.supportedfeatures.videoBokehFront";
            case 11:
                d6.J<CameraCharacteristics.Key<Byte>> j20 = C2215h.f21004a;
                return "xiaomi.hdr.supportedFlashHdr";
            case 12:
                d6.J<CameraCharacteristics.Key<Byte>> j21 = C2215h.f21004a;
                return "com.xiaomi.camera.bokehinfo.reducepreviewsize";
            case 13:
                d6.J<CameraCharacteristics.Key<Byte>> j22 = C2215h.f21004a;
                return "com.xiaomi.camera.smoothTransition.enableOptZoomratio";
            case 14:
                d6.J<CameraCharacteristics.Key<Byte>> j23 = C2215h.f21004a;
                return "com.xiaomi.camera.soundTimeWhenAnchor";
            case 15:
                d6.J<CameraCharacteristics.Key<Byte>> j24 = C2215h.f21004a;
                return "xiaomi.videosize.CustomSizes";
            case 16:
                d6.J<CaptureRequest.Key<Integer>> j25 = C2217j.f21170a;
                return "com.xiaomi.sessionparams.processId";
            case 17:
                d6.J<CaptureRequest.Key<Integer>> j26 = C2217j.f21170a;
                return "com.mediatek.control.capture.ispMetaEnable";
            case 18:
                d6.J<CaptureRequest.Key<Integer>> j27 = d6.s.f21326a;
                return "xiaomi.super.night.mode";
            case 19:
                d6.J<CaptureRequest.Key<Integer>> j28 = d6.s.f21326a;
                return "com.xiaomi.liveshot.enabled";
            case 20:
                d6.J<CaptureRequest.Key<Integer>> j29 = d6.s.f21326a;
                return "com.xiaomi.mivi2.sessionId";
            case 21:
                d6.J<CaptureRequest.Key<Integer>> j30 = d6.s.f21326a;
                return "com.xiaomi.streetshoot.enabled";
            case 22:
                d6.J<CaptureRequest.Key<Integer>> j31 = d6.s.f21326a;
                return "com.xiaomi.panshotTruck.Enable";
            case 23:
                d6.J<CaptureRequest.Key<Integer>> j32 = d6.s.f21326a;
                return "xiaomi.videoBokehParam.front";
            case 24:
                d6.J<CaptureRequest.Key<Integer>> j33 = d6.s.f21326a;
                return "xiaomi.device.orientation";
            case 25:
                d6.J<CaptureRequest.Key<Integer>> j34 = d6.s.f21326a;
                return "xiaomi.beauty.neckRatio";
            case 26:
                d6.J<CaptureRequest.Key<Integer>> j35 = d6.s.f21326a;
                return "com.xiaomi.satFastzoom.isZoomSpeedUp";
            case 27:
                d6.J<CaptureRequest.Key<Integer>> j36 = d6.s.f21326a;
                return "xiaomi.hdr.enabled";
            case 28:
                d6.J<CaptureRequest.Key<Integer>> j37 = d6.s.f21326a;
                return "xiaomi.depurple.enabled";
            default:
                d6.J<CaptureRequest.Key<Integer>> j38 = d6.s.f21326a;
                return "xiaomi.ai.misd.motionCaptureEnabledIcon";
        }
    }
}
