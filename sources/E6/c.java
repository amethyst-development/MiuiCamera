package E6;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import d6.C2215h;
import d6.C2217j;
import d6.J;
import d6.s;
import java.util.function.Supplier;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c implements Supplier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2203a;

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.f2203a) {
            case 0:
                return new d();
            case 1:
                J<CameraCharacteristics.Key<Byte>> j10 = C2215h.f21004a;
                return "xiaomi.superResolution.disableRTStream";
            case 2:
                J<CameraCharacteristics.Key<Byte>> j11 = C2215h.f21004a;
                return "com.xiaomi.camera.supportedfeatures.dozipwithbss";
            case 3:
                J<CameraCharacteristics.Key<Byte>> j12 = C2215h.f21004a;
                return "com.xiaomi.stats_struct_size.AECExposureDataSize";
            case 4:
                J<CameraCharacteristics.Key<Byte>> j13 = C2215h.f21004a;
                return "com.xiaomi.camera.supportedfeatures.VideoHDRSupportFeature";
            case 5:
                J<CameraCharacteristics.Key<Byte>> j14 = C2215h.f21004a;
                return "com.xiaomi.ciqlutconfig.mask";
            case 6:
                J<CameraCharacteristics.Key<Byte>> j15 = C2215h.f21004a;
                return "com.xiaomi.camera.supportedfeatures.aiBeauty";
            case 7:
                J<CameraCharacteristics.Key<Byte>> j16 = C2215h.f21004a;
                return "com.xiaomi.camera.supportedfeatures.hdhdr";
            case 8:
                return C3594c.f29863i ? "com.xiaomi.capabilities.videoStabilization.quality" : "xiaomi.capabilities.videoStabilization.quality";
            case 9:
                J<CameraCharacteristics.Key<Byte>> j17 = C2215h.f21004a;
                return "com.xiaomi.camera.supportedfeatures.videoBokeh";
            case 10:
                J<CameraCharacteristics.Key<Byte>> j18 = C2215h.f21004a;
                return "com.xiaomi.camera.supportedfeatures.isMacroMutexWithHdr";
            case 11:
                J<CameraCharacteristics.Key<Byte>> j19 = C2215h.f21004a;
                return "com.xiaomi.camera.bokehinfo.bokehZoomRatio";
            case 12:
                J<CameraCharacteristics.Key<Byte>> j20 = C2215h.f21004a;
                return "xiaomi.camera.bokehinfo.slaveOptimalRawSize";
            case 13:
                J<CameraCharacteristics.Key<Byte>> j21 = C2215h.f21004a;
                return "com.xiaomi.camera.dualcal.info.dataInfo";
            case 14:
                J<CameraCharacteristics.Key<Byte>> j22 = C2215h.f21004a;
                return "com.xiaomi.capabilities.Cinelook.quality";
            case 15:
                J<CaptureRequest.Key<Integer>> j23 = C2217j.f21170a;
                return "com.xiaomi.sessionparams.bokehFallback";
            case 16:
                J<CaptureRequest.Key<Integer>> j24 = C2217j.f21170a;
                return "xiaomi.pro.video.log.enabled";
            case 17:
                J<CaptureRequest.Key<Integer>> j25 = s.f21326a;
                return "xiaomi.flash.mode";
            case 18:
                J<CaptureRequest.Key<Integer>> j26 = s.f21326a;
                return "xiaomi.superResolution.enabled";
            case 19:
                J<CaptureRequest.Key<Integer>> j27 = s.f21326a;
                return "xiaomi.pureView.enabled";
            case 20:
                J<CaptureRequest.Key<Integer>> j28 = s.f21326a;
                return "com.xiaomi.mivi2.supportDownCapture";
            case 21:
                J<CaptureRequest.Key<Integer>> j29 = s.f21326a;
                return "xiaomi.snapshot.front.ScreenLighting.enabled";
            case 22:
                J<CaptureRequest.Key<Integer>> j30 = s.f21326a;
                return "xiaomi.bokeh.fallback";
            case 23:
                J<CaptureRequest.Key<Integer>> j31 = s.f21326a;
                return "xiaomi.colorRetention.value";
            case 24:
                J<CaptureRequest.Key<Integer>> j32 = s.f21326a;
                return "xiaomi.beauty.teethWhitenRatio";
            case 25:
                J<CaptureRequest.Key<Integer>> j33 = s.f21326a;
                return "com.xiaomi.saliency.afDetected";
            case 26:
                J<CaptureRequest.Key<Integer>> j34 = s.f21326a;
                return "xiaomi.supernight.mfnr.enabled";
            case 27:
                J<CaptureRequest.Key<Integer>> j35 = s.f21326a;
                return "xiaomi.ai.asd.AiMoonEffectEnabled";
            case 28:
                J<CaptureRequest.Key<Integer>> j36 = s.f21326a;
                return "com.mediatek.control.capture.flipmode";
            default:
                J<CaptureRequest.Key<Integer>> j37 = s.f21326a;
                return "xiaomi.beauty.bodySlimRatio";
        }
    }
}
