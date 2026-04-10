package androidx.emoji2.text.flatbuffer;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import com.xiaomi.camera.imagecodec.CaptureRequestVendorTags;
import d6.C2215h;
import d6.C2217j;
import d6.J;
import d6.s;
import java.util.function.Supplier;
import w7.C3594c;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Supplier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11097a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [androidx.emoji2.text.flatbuffer.Utf8Old.<clinit>():void, com.xiaomi.camera.imagecodec.CaptureRequestVendorTags.<clinit>():void] */
    public /* synthetic */ a(int i10) {
        this.f11097a = i10;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.xiaomi.camera.imagecodec.CaptureRequestVendorTags.b():java.lang.String */
    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.f11097a) {
            case 0:
                return Utf8Old.lambda$static$0();
            case 1:
                return CaptureRequestVendorTags.lambda$static$1();
            case 2:
                J<CameraCharacteristics.Key<Byte>> j10 = C2215h.f21004a;
                return "com.xiaomi.capturefusion.auxsensorId";
            case 3:
                J<CameraCharacteristics.Key<Byte>> j11 = C2215h.f21004a;
                return "com.xiaomi.mfnr.algoup";
            case 4:
                J<CameraCharacteristics.Key<Byte>> j12 = C2215h.f21004a;
                return "com.xiaomi.camera.supportedfeatures.UltraRawFeatureMask";
            case 5:
                J<CameraCharacteristics.Key<Byte>> j13 = C2215h.f21004a;
                return "xiaomi.smoothTransition.enableSatZoomingButton";
            case 6:
                J<CameraCharacteristics.Key<Byte>> j14 = C2215h.f21004a;
                return "com.xiaomi.camera.supportedfeatures.attachPreview";
            case 7:
                J<CameraCharacteristics.Key<Byte>> j15 = C2215h.f21004a;
                return "com.xiaomi.ext.capabilities.watermark.version";
            case 8:
                return C3594c.f29863i ? "com.xiaomi.capabilities.videoStabilization.previewSupported" : "xiaomi.capabilities.videoStabilization.previewSupported";
            case 9:
                J<CameraCharacteristics.Key<Byte>> j16 = C2215h.f21004a;
                return "xiaomi.capabilities.videoStabilization.60fpsSupported";
            case 10:
                return C3594c.f29863i ? "com.xiaomi.aishutter.misc" : "com.xiaomi.camera.supportedfeatures.snscForceUILimited";
            case 11:
                J<CameraCharacteristics.Key<Byte>> j17 = C2215h.f21004a;
                return "com.xiaomi.camera.supportedfeatures.videologBitformat";
            case 12:
                J<CameraCharacteristics.Key<Byte>> j18 = C2215h.f21004a;
                return "com.xiaomi.camera.supportedfeatures.satPip";
            case 13:
                J<CameraCharacteristics.Key<Byte>> j19 = C2215h.f21004a;
                return "xiaomi.camera.bokehinfo.masterOptimalRawSize";
            case 14:
                J<CameraCharacteristics.Key<Byte>> j20 = C2215h.f21004a;
                return "com.xiaomi.camera.supportedfeatures.QuickShotDelayTimeMask";
            case 15:
                J<CameraCharacteristics.Key<Byte>> j21 = C2215h.f21004a;
                return "com.xiaomi.capabilities.videologformat.quality";
            case 16:
                J<CaptureRequest.Key<Integer>> j22 = C2217j.f21170a;
                return "com.xiaomi.cinematicIntellTruck.FeatureEnable";
            case 17:
                J<CaptureRequest.Key<Integer>> j23 = C2217j.f21170a;
                return "xiaomi.videofilter.enabled";
            case 18:
                J<CaptureRequest.Key<Integer>> j24 = s.f21326a;
                return "xiaomi.adjustSoftlightMode.lightmode";
            case 19:
                J<CaptureRequest.Key<Integer>> j25 = s.f21326a;
                return "com.qti.stats_control.is_lls_needed";
            case 20:
                J<CaptureRequest.Key<Integer>> j26 = s.f21326a;
                return "xiaomi.beauty.whitenRatio";
            case 21:
                J<CaptureRequest.Key<Integer>> j27 = s.f21326a;
                return "xiaomi.2mic.control.Audio2micStatus";
            case 22:
                J<CaptureRequest.Key<Integer>> j28 = s.f21326a;
                return "com.xiaomi.cinematicIntellTruck.Enable";
            case 23:
                J<CaptureRequest.Key<Integer>> j29 = s.f21326a;
                return "xiaomi.bokeh.enabled";
            case 24:
                J<CaptureRequest.Key<Integer>> j30 = s.f21326a;
                return "xiaomi.colorRetention.frontEnable";
            case 25:
                J<CaptureRequest.Key<Integer>> j31 = s.f21326a;
                return "xiaomi.beauty.headNarrowRatio";
            case 26:
                J<CaptureRequest.Key<Integer>> j32 = s.f21326a;
                return "xiaomi.snapshotTorch.enabled";
            case 27:
                J<CaptureRequest.Key<Integer>> j33 = s.f21326a;
                return "xiaomi.beauty.filterAlphaRatio";
            case 28:
                J<CaptureRequest.Key<Integer>> j34 = s.f21326a;
                return "com.xiaomi.stableDiffusionSR.mode";
            default:
                return C3594c.f29863i ? "com.xiaomi.burst.totalReqNum" : "xiaomi.burst.totalReqNum";
        }
    }
}
