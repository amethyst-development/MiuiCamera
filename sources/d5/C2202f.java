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

/* JADX INFO: renamed from: d5.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2202f implements Supplier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20669a;

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.f20669a) {
            case 0:
                J<CaptureResult.Key<Rect>> j10 = l.f20675a;
                return "com.xiaomi.objectEyeResults.ResultROI";
            case 1:
                J<CameraCharacteristics.Key<Byte>> j11 = C2215h.f21004a;
                return "com.xiaomi.camera.supportedfeatures.removeNevus";
            case 2:
                J<CameraCharacteristics.Key<Byte>> j12 = C2215h.f21004a;
                return "com.xiaomi.qcfa.customSizes";
            case 3:
                J<CameraCharacteristics.Key<Byte>> j13 = C2215h.f21004a;
                return "xiaomi.capabilities.videoStabilization.DolbyHDREISSupported";
            case 4:
                J<CameraCharacteristics.Key<Byte>> j14 = C2215h.f21004a;
                return "com.xiaomi.teleFallback.isSupported";
            case 5:
                J<CameraCharacteristics.Key<Byte>> j15 = C2215h.f21004a;
                return "xiaomi.videohdrmode.value";
            case 6:
                J<CameraCharacteristics.Key<Byte>> j16 = C2215h.f21004a;
                return "com.xiaomi.ext.capabilities.support.smallPicCheck";
            case 7:
                J<CameraCharacteristics.Key<Byte>> j17 = C2215h.f21004a;
                return "com.xiaomi.camera.videomultisat.enable";
            case 8:
                J<CameraCharacteristics.Key<Byte>> j18 = C2215h.f21004a;
                return "com.xiaomi.camera.supportedfeatures.portraitrepair";
            case 9:
                J<CameraCharacteristics.Key<Byte>> j19 = C2215h.f21004a;
                return "com.xiaomi.cameraid.role.cameraId";
            case 10:
                J<CameraCharacteristics.Key<Byte>> j20 = C2215h.f21004a;
                return "com.xiaomi.camera.supportedfeatures.specshot";
            case 11:
                J<CameraCharacteristics.Key<Byte>> j21 = C2215h.f21004a;
                return "com.xiaomi.camera.satmap.supportSize";
            case 12:
                J<CameraCharacteristics.Key<Byte>> j22 = C2215h.f21004a;
                return "com.xiaomi.videosat.supportedRange";
            case 13:
                J<CameraCharacteristics.Key<Byte>> j23 = C2215h.f21004a;
                return "xiaomi.capabilities.isNightYuvReprocSupported";
            case 14:
                J<CameraCharacteristics.Key<Byte>> j24 = C2215h.f21004a;
                return "xiaomi.superResolution.InputCropInfo";
            case 15:
                J<CaptureRequest.Key<Integer>> j25 = C2217j.f21170a;
                return "com.xiaomi.sessionparams.stylizationType";
            case 16:
                J<CaptureRequest.Key<Integer>> j26 = C2217j.f21170a;
                return "com.mediatek.streamingfeature.pipDevices";
            case 17:
                J<CaptureRequest.Key<Integer>> j27 = s.f21326a;
                return "com.xiaomi.mivi2.watermark";
            case 18:
                J<CaptureRequest.Key<Integer>> j28 = s.f21326a;
                return "xiaomi.ai.asd.SnapshotReqInfo";
            case 19:
                J<CaptureRequest.Key<Integer>> j29 = s.f21326a;
                return "xiaomi.correction.edgeEnable";
            case 20:
                J<CaptureRequest.Key<Integer>> j30 = s.f21326a;
                return "com.xiaomi.lens.apertureLock";
            case 21:
                J<CaptureRequest.Key<Integer>> j31 = s.f21326a;
                return "com.xiaomi.cinematicIntellTruck.TouchROI";
            case 22:
                J<CaptureRequest.Key<Integer>> j32 = s.f21326a;
                return "com.xiaomi.sessionparams.bokehMDmode";
            case 23:
                J<CaptureRequest.Key<Integer>> j33 = s.f21326a;
                return "xiaomi.faceGenderAndAge.enabled";
            case 24:
                J<CaptureRequest.Key<Integer>> j34 = s.f21326a;
                return "com.xiaomi.saliency.origin.afRegions";
            case 25:
                J<CaptureRequest.Key<Integer>> j35 = s.f21326a;
                return "xiaomi.beauty.lipGlossRatio";
            case 26:
                return C3594c.f29863i ? "com.mediatek.ispfeature.controlTemperatureLevel" : "com.xiaomi.customcolortemperature.customtemperatureLevel";
            case 27:
                J<CaptureRequest.Key<Integer>> j36 = s.f21326a;
                return "xiaomi.ai.asd.sdsrui";
            case 28:
                J<CaptureRequest.Key<Integer>> j37 = s.f21326a;
                return "xiaomi.superResolution.cropRegionMtk";
            default:
                J<CaptureRequest.Key<Integer>> j38 = s.f21326a;
                return "xiaomi.hdr.hdrChecker.adrc";
        }
    }
}
