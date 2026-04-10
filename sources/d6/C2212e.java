package d6;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import java.util.function.Supplier;
import w7.C3594c;

/* JADX INFO: renamed from: d6.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2212e implements Supplier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20876a;

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.f20876a) {
            case 0:
                J<CameraCharacteristics.Key<Byte>> j10 = C2215h.f21004a;
                return "org.codeaurora.qcamera3.sessionParameters.enableStatsVisualizer";
            case 1:
                J<CameraCharacteristics.Key<Byte>> j11 = C2215h.f21004a;
                return "com.xiaomi.camera.supportedfeatures.captureNoPreview";
            case 2:
                J<CameraCharacteristics.Key<Byte>> j12 = C2215h.f21004a;
                return "com.xiaomi.lens.info.availableApertures";
            case 3:
                J<CameraCharacteristics.Key<Byte>> j13 = C2215h.f21004a;
                return "com.xiaomi.capabilities.idcg.quality";
            case 4:
                J<CameraCharacteristics.Key<Byte>> j14 = C2215h.f21004a;
                return "com.xiaomi.capabilities.closeFocusSupported";
            case 5:
                J<CameraCharacteristics.Key<Byte>> j15 = C2215h.f21004a;
                return "com.xiaomi.camera.videoMode.unSupportVideoSnapshot";
            case 6:
                J<CameraCharacteristics.Key<Byte>> j16 = C2215h.f21004a;
                return "xiaomi.adjustSoftlightMode.setting.support";
            case 7:
                J<CameraCharacteristics.Key<Byte>> j17 = C2215h.f21004a;
                return "com.xiaomi.camera.supportedfeatures.videobeautyscreenshot";
            case 8:
                J<CameraCharacteristics.Key<Byte>> j18 = C2215h.f21004a;
                return "com.mediatek.control.capture.ispMetaSizeForRaw";
            case 9:
                J<CameraCharacteristics.Key<Byte>> j19 = C2215h.f21004a;
                return "com.xiaomi.camera.supportedfeatures.videoBokeh.sizeInfo";
            case 10:
                J<CameraCharacteristics.Key<Byte>> j20 = C2215h.f21004a;
                return "com.xiaomi.camera.bokehinfo.multiZoomMask";
            case 11:
                J<CameraCharacteristics.Key<Byte>> j21 = C2215h.f21004a;
                return "com.xiaomi.camera.supportedfeatures.supportedAlgoEngineHdr";
            case 12:
                J<CameraCharacteristics.Key<Byte>> j22 = C2215h.f21004a;
                return "com.xiaomi.fakesat.FakeSatYuvSizeV2";
            case 13:
                J<CameraCharacteristics.Key<Byte>> j23 = C2215h.f21004a;
                return "com.xiaomi.camera.supportedfeatures.isVideoNightNeedCloseCamera";
            case 14:
                J<CaptureRequest.Key<Integer>> j24 = C2217j.f21170a;
                return "com.mediatek.hdrfeature.hdrMode";
            case 15:
                J<CaptureRequest.Key<Integer>> j25 = C2217j.f21170a;
                return "org.codeaurora.qcamera3.sessionParameters.EnableInsensorZoom";
            case 16:
                J<CaptureRequest.Key<Integer>> j26 = s.f21326a;
                return "xiaomi.statistics.faceRectangles";
            case 17:
                J<CaptureRequest.Key<Integer>> j27 = s.f21326a;
                return "xiaomi.snapshot.exif.dateTime";
            case 18:
                J<CaptureRequest.Key<Integer>> j28 = s.f21326a;
                return "com.xiaomi.timelapse.value";
            case 19:
                J<CaptureRequest.Key<Integer>> j29 = s.f21326a;
                return "com.xiaomi.snapshot.isPureSnapshot";
            case 20:
                J<CaptureRequest.Key<Integer>> j30 = s.f21326a;
                return "com.xiaomi.camera.captureSat.isFilterApplied";
            case 21:
                J<CaptureRequest.Key<Integer>> j31 = s.f21326a;
                return "com.xiaomi.mivi2.renderType";
            case 22:
                return C3594c.f29865k ? "com.xiaomi.miCam.isoExpPriority.selectPriority" : "org.codeaurora.qcamera3.iso_exp_priority.select_priority";
            case 23:
                J<CaptureRequest.Key<Integer>> j32 = s.f21326a;
                return "xiaomi.beauty.cheekBoneRatio";
            case 24:
                J<CaptureRequest.Key<Integer>> j33 = s.f21326a;
                return "xiaomi.burst.shootFPS";
            case 25:
                J<CaptureRequest.Key<Integer>> j34 = s.f21326a;
                return "com.xiaomi.satFastzoom.isZoomSlowDown";
            case 26:
                J<CaptureRequest.Key<Integer>> j35 = s.f21326a;
                return "xiaomi.hdr.raw.enabled";
            case 27:
                J<CaptureRequest.Key<Integer>> j36 = s.f21326a;
                return "xiaomi.remosaic.enabled";
            case 28:
                J<CaptureRequest.Key<Integer>> j37 = s.f21326a;
                return "com.mediatek.control.capture.packedRaw.support";
            default:
                J<CaptureResult.Key<Float>> j38 = I.f20774a;
                return "com.xiaomi.camera.catchlog.catchlogValue";
        }
    }
}
