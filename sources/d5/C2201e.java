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

/* JADX INFO: renamed from: d5.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2201e implements Supplier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20668a;

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.f20668a) {
            case 0:
                J<CaptureResult.Key<Rect>> j10 = l.f20675a;
                return "com.xiaomi.objectTrackingResults.UseNewCoordinate";
            case 1:
                return C3594c.f29863i ? "com.xiaomi.qcfa.supported" : C3594c.f29865k ? "com.xiaomi.miCam.sensorInfo.qcfaSupported" : "org.codeaurora.qcamera3.quadra_cfa.is_qcfa_sensor";
            case 2:
                J<CameraCharacteristics.Key<Byte>> j11 = C2215h.f21004a;
                return "com.xiaomi.camera.supportedfeatures.MfnrSupernight";
            case 3:
                J<CameraCharacteristics.Key<Byte>> j12 = C2215h.f21004a;
                return "xiaomi.smoothTransition.nearRangeMode";
            case 4:
                J<CameraCharacteristics.Key<Byte>> j13 = C2215h.f21004a;
                return "com.xiaomi.camera.supportedfeatures.RepeatingShootFormat";
            case 5:
                J<CameraCharacteristics.Key<Byte>> j14 = C2215h.f21004a;
                return "org.codeaurora.qcamera3.quadra_cfa.availableStreamConfigurations";
            case 6:
                J<CameraCharacteristics.Key<Byte>> j15 = C2215h.f21004a;
                return "com.xiaomi.ext.capabilities.support.quickviewPlus";
            case 7:
                J<CameraCharacteristics.Key<Byte>> j16 = C2215h.f21004a;
                return "com.xiaomi.camera.supportedfeatures.fovcEnable";
            case 8:
                J<CameraCharacteristics.Key<Byte>> j17 = C2215h.f21004a;
                return "com.mediatek.smvrfeature.availableSmvrModes";
            case 9:
                J<CameraCharacteristics.Key<Byte>> j18 = C2215h.f21004a;
                return "com.xiaomi.camera.supportedfeatures.TeleOisSupported";
            case 10:
                J<CameraCharacteristics.Key<Byte>> j19 = C2215h.f21004a;
                return "com.xiaomi.flash.info.bitDisable";
            case 11:
                J<CameraCharacteristics.Key<Byte>> j20 = C2215h.f21004a;
                return "xiaomi.camera.bokehinfo.masterCameraId1X";
            case 12:
                J<CameraCharacteristics.Key<Byte>> j21 = C2215h.f21004a;
                return "com.xiaomi.camera.supportedfeatures.AIEnhancementVideoSupportVersion";
            case 13:
                J<CameraCharacteristics.Key<Byte>> j22 = C2215h.f21004a;
                return "org.codeaurora.qcamera3.additional_hfr_video_sizes.hfr_video_size";
            case 14:
                J<CameraCharacteristics.Key<Byte>> j23 = C2215h.f21004a;
                return "xiaomi.capabilities.bokehMDmodeSupported";
            case 15:
                J<CaptureRequest.Key<Integer>> j24 = C2217j.f21170a;
                return "com.xiaomi.sessionparams.previewFullSize";
            case 16:
                J<CaptureRequest.Key<Integer>> j25 = C2217j.f21170a;
                return "com.mediatek.smvrfeature.smvrMode";
            case 17:
                J<CaptureRequest.Key<Integer>> j26 = s.f21326a;
                return "xiaomi.hht.enabled";
            case 18:
                J<CaptureRequest.Key<Integer>> j27 = s.f21326a;
                return "xiaomi.beauty.stereoPerceptionRatio";
            case 19:
                J<CaptureRequest.Key<Integer>> j28 = s.f21326a;
                return "com.xiaomi.sessionparams.initAperture";
            case 20:
                J<CaptureRequest.Key<Integer>> j29 = s.f21326a;
                return "com.xiaomi.lens.apertureMode";
            case 21:
                J<CaptureRequest.Key<Integer>> j30 = s.f21326a;
                return "xiaomi.swmf.enabled";
            case 22:
                J<CaptureRequest.Key<Integer>> j31 = s.f21326a;
                return "xiaomi.bokeh.MDMode";
            case 23:
                J<CaptureRequest.Key<Integer>> j32 = s.f21326a;
                return "xiaomi.ai.segment.enabled";
            case 24:
                J<CaptureRequest.Key<Integer>> j33 = s.f21326a;
                return "xiaomi.beauty.risoriusRatio";
            case 25:
                J<CaptureRequest.Key<Integer>> j34 = s.f21326a;
                return "xiaomi.beauty.pupilLineRatio";
            case 26:
                J<CaptureRequest.Key<Integer>> j35 = s.f21326a;
                return "com.xiaomi.depthExpand.mode";
            case 27:
                J<CaptureRequest.Key<Integer>> j36 = s.f21326a;
                return "xiaomi.hfrPreview.isHFRPreview";
            case 28:
                J<CaptureRequest.Key<Integer>> j37 = s.f21326a;
                return "xiaomi.distortion.distortioFpcData";
            default:
                J<CaptureRequest.Key<Integer>> j38 = s.f21326a;
                return "xiaomi.ai.misd.StateScene";
        }
    }
}
