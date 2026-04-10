package d6;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import java.util.function.Supplier;
import w7.C3594c;

/* JADX INFO: renamed from: d6.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2210c implements Supplier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20874a;

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.f20874a) {
            case 0:
                J<CameraCharacteristics.Key<Byte>> j10 = C2215h.f21004a;
                return "xiaomi.superResolution.isHdsrZSLSupported";
            case 1:
                J<CameraCharacteristics.Key<Byte>> j11 = C2215h.f21004a;
                return "com.xiaomi.camera.supportedfeatures.remosaicyuvlpnr";
            case 2:
                J<CameraCharacteristics.Key<Byte>> j12 = C2215h.f21004a;
                return "com.xiaomi.stats_struct_size.ADRCOffsetInAECFrameControl";
            case 3:
                J<CameraCharacteristics.Key<Byte>> j13 = C2215h.f21004a;
                return "com.xiaomi.device.capabilities.3AFeaturesMask";
            case 4:
                J<CameraCharacteristics.Key<Byte>> j14 = C2215h.f21004a;
                return "xiaomi.supernight.capture.processRaw.enable";
            case 5:
                return C3594c.f29863i ? "com.xiaomi.capturefusion.supportCPFusion" : "xiaomi.capturefusion.supportCPFusion";
            case 6:
                return C3594c.f29863i ? "com.xiaomi.flash.screenLight.brightness" : "xiaomi.flash.screenLight.brightness";
            case 7:
                J<CameraCharacteristics.Key<Byte>> j15 = C2215h.f21004a;
                return "com.xiaomi.capabilities.replaceSessionSupported";
            case 8:
                J<CameraCharacteristics.Key<Byte>> j16 = C2215h.f21004a;
                return "xiaomi.imageQuality.available";
            case 9:
                J<CameraCharacteristics.Key<Byte>> j17 = C2215h.f21004a;
                return "xiaomi.scaler.availableHeicStreamConfigurations";
            case 10:
                J<CameraCharacteristics.Key<Byte>> j18 = C2215h.f21004a;
                return "com.xiaomi.camera.bokehinfo.bokehZoomRatioMap";
            case 11:
                J<CameraCharacteristics.Key<Byte>> j19 = C2215h.f21004a;
                return "xiaomi.camera.bokehinfo.masterOptimalRawSize1X";
            case 12:
                return C3594c.f29863i ? "com.xiaomi.capabilities.quick_view_mask" : "xiaomi.capabilities.quick_view_mask";
            case 13:
                J<CameraCharacteristics.Key<Byte>> j20 = C2215h.f21004a;
                return "com.xiaomi.fakesat.FakeSatJpegSize";
            case 14:
                J<CaptureRequest.Key<Integer>> j21 = C2217j.f21170a;
                return "com.xiaomi.control.qcfa.isSuperRemosaic";
            case 15:
                J<CaptureRequest.Key<Integer>> j22 = C2217j.f21170a;
                return "xiaomi.app.module";
            case 16:
                J<CaptureRequest.Key<Integer>> j23 = s.f21326a;
                return "com.xiaomi.camera.asd.FlashDuration";
            case 17:
                J<CaptureRequest.Key<Integer>> j24 = s.f21326a;
                return "xiaomi.snapshot.isParallelSnapshot";
            case 18:
                J<CaptureRequest.Key<Integer>> j25 = s.f21326a;
                return "xiaomi.ai.asd.asdAlgorithmEnable";
            case 19:
                J<CaptureRequest.Key<Integer>> j26 = s.f21326a;
                return "com.xiaomi.qcfa.expectSize";
            case 20:
                J<CaptureRequest.Key<Integer>> j27 = s.f21326a;
                return "com.xiaomi.objectTrackingConfig.RegisterROI";
            case 21:
                J<CaptureRequest.Key<Integer>> j28 = s.f21326a;
                return "xiaomi.softlightMode.enabled";
            case 22:
                J<CaptureRequest.Key<Integer>> j29 = s.f21326a;
                return "xiaomi.colorRetention.frontValue";
            case 23:
                J<CaptureRequest.Key<Integer>> j30 = s.f21326a;
                return "xiaomi.beauty.noseTipRatio";
            case 24:
                J<CaptureRequest.Key<Integer>> j31 = s.f21326a;
                return "xiaomi.burst.captureHint";
            case 25:
                J<CaptureRequest.Key<Integer>> j32 = s.f21326a;
                return "xiaomi.mivi.supernight.mode";
            case 26:
                J<CaptureRequest.Key<Integer>> j33 = s.f21326a;
                return "xiaomi.ai.asd.previewenabled";
            case 27:
                J<CaptureRequest.Key<Integer>> j34 = s.f21326a;
                return "com.mediatek.control.capture.remosaicenable";
            case 28:
                J<CaptureRequest.Key<Integer>> j35 = s.f21326a;
                return "com.mediatek.control.capture.ispTuningRequest";
            default:
                J<CaptureRequest.Key<Integer>> j36 = s.f21326a;
                return "xiaomi.beauty.legSlimRatio";
        }
    }
}
