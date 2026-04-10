package E6;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import com.xiaomi.camera.imagecodec.CaptureRequestVendorTags;
import d6.C2215h;
import d6.C2217j;
import d6.J;
import d6.s;
import java.util.function.Supplier;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a implements Supplier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2200a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.xiaomi.camera.imagecodec.CaptureRequestVendorTags.<clinit>():void] */
    public /* synthetic */ a(int i10) {
        this.f2200a = i10;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.f2200a) {
            case 0:
                return new b();
            case 1:
                return CaptureRequestVendorTags.lambda$static$2();
            case 2:
                J<CameraCharacteristics.Key<Byte>> j10 = C2215h.f21004a;
                return "com.xiaomi.camera.realSquare.supported";
            case 3:
                return C3594c.f29863i ? "com.xiaomi.scaler.availableStreamConfigurations" : "xiaomi.scaler.availableStreamConfigurations";
            case 4:
                J<CameraCharacteristics.Key<Byte>> j11 = C2215h.f21004a;
                return "com.xiaomi.camera.supportedfeatures.insensorzoom";
            case 5:
                J<CameraCharacteristics.Key<Byte>> j12 = C2215h.f21004a;
                return "com.xiaomi.scaler.availableSlowMotionMaxZoomRatio";
            case 6:
                return C3594c.f29863i ? "com.xiaomi.capabilities.quick_view_support" : "xiaomi.capabilities.quick_view_support";
            case 7:
                J<CameraCharacteristics.Key<Byte>> j13 = C2215h.f21004a;
                return "xiaomi.sensor.info.activeArraySize";
            case 8:
                return C3594c.f29863i ? "com.xiaomi.capabilities.videoStabilization.VHdrSupported" : "xiaomi.capabilities.videoStabilization.VHdrSupported";
            case 9:
                J<CameraCharacteristics.Key<Byte>> j14 = C2215h.f21004a;
                return "xiaomi.capabilities.videoStabilization.1080p60fpsSupported";
            case 10:
                J<CameraCharacteristics.Key<Byte>> j15 = C2215h.f21004a;
                return "com.xiaomi.precaptureaf.supported";
            case 11:
                J<CameraCharacteristics.Key<Byte>> j16 = C2215h.f21004a;
                return "com.xiaomi.camera.supportedfeatures.3rdLightWeightSupported";
            case 12:
                J<CameraCharacteristics.Key<Byte>> j17 = C2215h.f21004a;
                return "xiaomi.camera.bokehinfo.slaveCameraId";
            case 13:
                J<CameraCharacteristics.Key<Byte>> j18 = C2215h.f21004a;
                return "xiaomi.capabilities.videoStabilization.isZoomEISPipSupported";
            case 14:
                J<CameraCharacteristics.Key<Byte>> j19 = C2215h.f21004a;
                return "com.xiaomi.camera.supportedfeatures.QuickShotDelayTimeFactor";
            case 15:
                return C3594c.f29863i ? "com.mediatek.streamingfeature.availableHfpsMaxResolutions" : C3594c.f29865k ? "com.xiaomi.miCam.customHfrFps.info.customHfrFpsTable" : "org.quic.camera2.customhfrfps.info.CustomHFRFpsTable";
            case 16:
                J<CaptureRequest.Key<Integer>> j20 = C2217j.f21170a;
                return "com.xiaomi.camera.bokehConfig.stream";
            case 17:
                J<CaptureRequest.Key<Integer>> j21 = C2217j.f21170a;
                return "xiaomi.video.cinelook.enabled";
            case 18:
                J<CaptureRequest.Key<Integer>> j22 = s.f21326a;
                return "xiaomi.watermark.debug";
            case 19:
                J<CaptureRequest.Key<Integer>> j23 = s.f21326a;
                return "xiaomi.imageQuality.forceDisableLLS";
            case 20:
                J<CaptureRequest.Key<Integer>> j24 = s.f21326a;
                return "xiaomi.ai.misd.motionCaptureType";
            case 21:
                J<CaptureRequest.Key<Integer>> j25 = s.f21326a;
                return "xiaomi.distortion.ultraWideDistortionLevel";
            case 22:
                J<CaptureRequest.Key<Integer>> j26 = s.f21326a;
                return "com.xiaomi.objectTrackingConfig.eyeEnable";
            case 23:
                return C3594c.f29863i ? "com.mediatek.control.capture.inSensorZoom.mode" : "xiaomi.insensorzoom.mode";
            case 24:
                J<CaptureRequest.Key<Integer>> j27 = s.f21326a;
                return "com.xiaomi.camera.videoFilter.intensity";
            case 25:
                J<CaptureRequest.Key<Integer>> j28 = s.f21326a;
                return "xiaomi.beauty.hairPuffyRatio";
            case 26:
                J<CaptureRequest.Key<Integer>> j29 = s.f21326a;
                return "xiaomi.flip.enabled";
            case 27:
                J<CaptureRequest.Key<Integer>> j30 = s.f21326a;
                return "xiaomi.supernight.enabled";
            case 28:
                J<CaptureRequest.Key<Integer>> j31 = s.f21326a;
                return "xiaomi.ai.asd.aiieEnable";
            default:
                J<CaptureRequest.Key<Integer>> j32 = s.f21326a;
                return "xiaomi.mimovie.enabled";
        }
    }
}
