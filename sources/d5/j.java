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
public final /* synthetic */ class j implements Supplier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20673a;

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.f20673a) {
            case 0:
                J<CaptureResult.Key<Rect>> j10 = l.f20675a;
                return "com.xiaomi.cinematicIntellTruck.Results";
            case 1:
                J<CameraCharacteristics.Key<Byte>> j11 = C2215h.f21004a;
                return "xiaomi.capabilities.SupernightManualEVMask";
            case 2:
                J<CameraCharacteristics.Key<Byte>> j12 = C2215h.f21004a;
                return "com.xiaomi.ciqsupport.supported";
            case 3:
                return C3594c.f29863i ? "com.xiaomi.scaler.availableLimitStreamConfigurations" : "xiaomi.scaler.availableLimitStreamConfigurations";
            case 4:
                J<CameraCharacteristics.Key<Byte>> j13 = C2215h.f21004a;
                return "com.xiaomi.camera.supportedfeatures.depthExpand";
            case 5:
                J<CameraCharacteristics.Key<Byte>> j14 = C2215h.f21004a;
                return "xiaomi.capabilities.videoMiTrackAF.quality";
            case 6:
                J<CameraCharacteristics.Key<Byte>> j15 = C2215h.f21004a;
                return "com.xiaomi.camera.supportedfeatures.fovCrop";
            case 7:
                return C3594c.f29865k ? "com.xiaomi.miCam.exposureMetering.availableModes" : "org.codeaurora.qcamera3.exposure_metering.available_modes";
            case 8:
                return C3594c.f29863i ? "com.xiaomi.capabilities.isZoomRatioSupported" : "xiaomi.capabilities.isZoomRatioSupported";
            case 9:
                J<CameraCharacteristics.Key<Byte>> j16 = C2215h.f21004a;
                return "com.xiaomi.camera.supportedfeatures.videomimovie";
            case 10:
                J<CameraCharacteristics.Key<Byte>> j17 = C2215h.f21004a;
                return "com.xiaomi.camera.supportedfeatures.bokehVendorID";
            case 11:
                J<CameraCharacteristics.Key<Byte>> j18 = C2215h.f21004a;
                return "com.xiaomi.camera.supportedfeatures.videoBeauty10bit";
            case 12:
                return C3594c.f29863i ? "com.xiaomi.capabilities.MIVISuperNightSupportMask" : "xiaomi.capabilities.MIVISuperNightSupportMask";
            case 13:
                J<CameraCharacteristics.Key<Byte>> j19 = C2215h.f21004a;
                return "com.xiaomi.camera.supportedfeatures.edgeWideLDCSupported";
            case 14:
                J<CaptureRequest.Key<Integer>> j20 = C2217j.f21170a;
                return "com.xiaomi.camera.teleFallback.enable";
            case 15:
                J<CaptureRequest.Key<Integer>> j21 = C2217j.f21170a;
                return "com.mediatek.multicamfeature.multiCamFeatureMode";
            case 16:
                J<CaptureRequest.Key<Integer>> j22 = C2217j.f21170a;
                return "com.mediatek.configure.setting.proprietaryRequest";
            case 17:
                J<CaptureRequest.Key<Integer>> j23 = s.f21326a;
                return "xiaomi.hdr.sr.enabled";
            case 18:
                J<CaptureRequest.Key<Integer>> j24 = s.f21326a;
                return "com.xiaomi.mivi2.shootingtime";
            case 19:
                J<CaptureRequest.Key<Integer>> j25 = s.f21326a;
                return "xiaomi.superResolution.hdsrEvValueArray";
            case 20:
                J<CaptureRequest.Key<Integer>> j26 = s.f21326a;
                return "com.mediatek.abffeature.abfMode";
            case 21:
                J<CaptureRequest.Key<Integer>> j27 = s.f21326a;
                return "com.xiaomi.camera.longExposureMode";
            case 22:
                J<CaptureRequest.Key<Integer>> j28 = s.f21326a;
                return "xiaomi.videofilter.filterApplied";
            case 23:
                J<CaptureRequest.Key<Integer>> j29 = s.f21326a;
                return "xiaomi.video.recordControl";
            case 24:
                J<CaptureRequest.Key<Integer>> j30 = s.f21326a;
                return "xiaomi.beauty.slimNoseRatio";
            case 25:
                J<CaptureRequest.Key<Integer>> j31 = s.f21326a;
                return "xiaomi.beauty.ambientLightingType";
            case 26:
                return C3594c.f29863i ? "com.mediatek.ispfeature.controlEdgeLevel" : "org.codeaurora.qcamera3.sharpness.strength";
            case 27:
                J<CaptureRequest.Key<Integer>> j32 = s.f21326a;
                return "xiaomi.satIsZooming.satIsZooming";
            case 28:
                J<CaptureRequest.Key<Integer>> j33 = s.f21326a;
                return "xiaomi.aishutter.existmotion";
            default:
                J<CaptureRequest.Key<Integer>> j34 = s.f21326a;
                return "xiaomi.colorenhancement.enabled";
        }
    }
}
