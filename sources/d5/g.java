package d5;

import P5.M;
import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import d6.C2215h;
import d6.I;
import d6.J;
import d6.s;
import java.util.function.Supplier;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class g implements Supplier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20670a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [d6.I.<clinit>():void, d6.h.<clinit>():void, d6.j.<clinit>():void] */
    public /* synthetic */ g(int i10) {
        this.f20670a = i10;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.f20670a) {
            case 0:
                J<CaptureResult.Key<Rect>> j10 = l.f20675a;
                return "com.xiaomi.objectEyeResults.EyePosition";
            case 1:
                J<CameraCharacteristics.Key<Byte>> j11 = C2215h.f21004a;
                return "com.xiaomi.camera.supportedfeatures.makeupGender";
            case 2:
                J<CameraCharacteristics.Key<Byte>> j12 = C2215h.f21004a;
                return "com.xiaomi.camera.supportedfeatures.raw10.convertfmt";
            case 3:
                J<CameraCharacteristics.Key<Byte>> j13 = C2215h.f21004a;
                return "com.xiaomi.HDRVideoDisplayMode.allLensDolbyConfig";
            case 4:
                J<CameraCharacteristics.Key<Byte>> j14 = C2215h.f21004a;
                return "com.xiaomi.camera.supportedfeatures.RepeatingShootHdr";
            case 5:
                J<CameraCharacteristics.Key<Byte>> j15 = C2215h.f21004a;
                return "com.xiaomi.camera.supportedfeatures.videobeautyeis";
            case 6:
                J<CameraCharacteristics.Key<Byte>> j16 = C2215h.f21004a;
                return "com.xiaomi.ext.capabilities.enableUfsForm";
            case 7:
                J<CameraCharacteristics.Key<Byte>> j17 = C2215h.f21004a;
                return "com.xiaomi.camera.videomultisat.videoSatQualities";
            case 8:
                J<CameraCharacteristics.Key<Byte>> j18 = C2215h.f21004a;
                return "com.mediatek.smvrfeature.availableSmvrV2Modes";
            case 9:
                J<CameraCharacteristics.Key<Byte>> j19 = C2215h.f21004a;
                return "com.xiaomi.sensor.info.binningFactor";
            case 10:
                J<CameraCharacteristics.Key<Byte>> j20 = C2215h.f21004a;
                return "com.xiaomi.camera.supportedfeatures.QuickCameraSupported";
            case 11:
                J<CameraCharacteristics.Key<Byte>> j21 = C2215h.f21004a;
                return "xiaomi.camera.bokehinfo.slaveCameraId1X";
            case 12:
                J<CameraCharacteristics.Key<Byte>> j22 = C2215h.f21004a;
                return "com.xiaomi.camera.satmap.zoomRatioStarted";
            case 13:
                J<CameraCharacteristics.Key<Byte>> j23 = C2215h.f21004a;
                return "com.xiaomi.camera.supportedfeatures.aiportraitdeblur";
            case 14:
                J<CameraCharacteristics.Key<Byte>> j24 = C2215h.f21004a;
                return "com.xiaomi.camera.supportedfeatures.ispheifAvailable";
            case 15:
                return C3594c.f29863i ? "xiaomi.aishutter.enabled" : "xiaomi.ai.misd.motionCaptureEnabled";
            case 16:
                J<CaptureRequest.Key<Integer>> j25 = s.f21326a;
                return "xiaomi.burst.captureType";
            case 17:
                J<CaptureRequest.Key<Integer>> j26 = s.f21326a;
                return "xiaomi.shootingtime.timestamp";
            case 18:
                J<CaptureRequest.Key<Integer>> j27 = s.f21326a;
                return "com.xiaomi.objectTrackFacsPoss.FacePoseEnable";
            case 19:
                J<CaptureRequest.Key<Integer>> j28 = s.f21326a;
                return "xiaomi.distortion.ultraWideDistortionEnable";
            case 20:
                J<CaptureRequest.Key<Integer>> j29 = s.f21326a;
                return "com.xiaomi.camera.bokehConfig.request";
            case 21:
                J<CaptureRequest.Key<Integer>> j30 = s.f21326a;
                return "xiaomi.bokeh.fNumberApplied";
            case 22:
                J<CaptureRequest.Key<Integer>> j31 = s.f21326a;
                return "xiaomi.beauty.aiBeauty";
            case 23:
                J<CaptureRequest.Key<Integer>> j32 = s.f21326a;
                return "xiaomi.beauty.lipsRatio";
            case 24:
                J<CaptureRequest.Key<Integer>> j33 = s.f21326a;
                return "xiaomi.beauty.blushRatio";
            case 25:
                return C3594c.f29863i ? "com.mediatek.ispfeature.controlShadowLevel" : "org.codeaurora.qcamera3.contrast.level";
            case 26:
                return M.n() ? "com.qti.stats.internal.perFrame.AEBracketMode" : "org.codeaurora.qcamera3.ae_bracket.mode";
            case 27:
                J<CaptureRequest.Key<Integer>> j34 = s.f21326a;
                return "xiaomi.beauty.headSlimRatio";
            case 28:
                J<CaptureRequest.Key<Integer>> j35 = s.f21326a;
                return "xiaomi.thermal.thermalLevel";
            default:
                J<CaptureResult.Key<Float>> j36 = I.f20774a;
                return "xiaomi.specshot.mode.detected";
        }
    }
}
