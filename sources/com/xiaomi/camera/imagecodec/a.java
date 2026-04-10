package com.xiaomi.camera.imagecodec;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import d6.C2215h;
import d6.C2217j;
import d6.J;
import d6.s;
import java.util.function.Supplier;
import w7.C3594c;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class a implements Supplier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18471a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.xiaomi.camera.imagecodec.CaptureRequestVendorTags.<clinit>():void] */
    public /* synthetic */ a(int i10) {
        this.f18471a = i10;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.f18471a) {
            case 0:
                return CaptureRequestVendorTags.lambda$static$0();
            case 1:
                J<CameraCharacteristics.Key<Byte>> j10 = C2215h.f21004a;
                return "com.xiaomi.camera.supportedfeatures.isVideoHDRSupportSetFreq";
            case 2:
                J<CameraCharacteristics.Key<Byte>> j11 = C2215h.f21004a;
                return "com.xiaomi.camera.supportedfeatures.LiveshotUsePreview";
            case 3:
                J<CameraCharacteristics.Key<Byte>> j12 = C2215h.f21004a;
                return "xiaomi.camera.bokehinfo.MDEvList";
            case 4:
                J<CameraCharacteristics.Key<Byte>> j13 = C2215h.f21004a;
                return "com.xiaomi.delayRecordAfControl.value";
            case 5:
                J<CameraCharacteristics.Key<Byte>> j14 = C2215h.f21004a;
                return "com.xiaomi.camera.supportedfeatures.stableDiffusionSRVersion";
            case 6:
                J<CameraCharacteristics.Key<Byte>> j15 = C2215h.f21004a;
                return "com.xiaomi.camera.supportedfeatures.panShotSupported";
            case 7:
                J<CameraCharacteristics.Key<Byte>> j16 = C2215h.f21004a;
                return "com.xiaomi.camera.algoup.dualCalibrationData";
            case 8:
                J<CameraCharacteristics.Key<Byte>> j17 = C2215h.f21004a;
                return "com.xiaomi.capabilities.videoBokeh.supportedQuality";
            case 9:
                J<CameraCharacteristics.Key<Byte>> j18 = C2215h.f21004a;
                return "com.xiaomi.ext.capabilities.support.band.downcapture";
            case 10:
                J<CameraCharacteristics.Key<Byte>> j19 = C2215h.f21004a;
                return "xiaomi.capabilities.stylizationTypeMask";
            case 11:
                J<CameraCharacteristics.Key<Byte>> j20 = C2215h.f21004a;
                return "xiaomi.camera.bokehinfo.masterCameraId";
            case 12:
                J<CameraCharacteristics.Key<Byte>> j21 = C2215h.f21004a;
                return "xiaomi.camera.bokehinfo.optimalPictureSize1X";
            case 13:
                J<CameraCharacteristics.Key<Byte>> j22 = C2215h.f21004a;
                return "com.xiaomi.camera.supportedfeatures.HighQualityQuickShotSupportMask";
            case 14:
                J<CameraCharacteristics.Key<Byte>> j23 = C2215h.f21004a;
                return "com.xiaomi.capabilities.MasterFilter.quality";
            case 15:
                J<CaptureRequest.Key<Integer>> j24 = C2217j.f21170a;
                return "xiaomi.hdr.performancemode.isHdrPerformanceMode";
            case 16:
                J<CaptureRequest.Key<Integer>> j25 = C2217j.f21170a;
                return "org.codeaurora.qcamera3.sessionParameters.ExtendedMaxZoom";
            case 17:
                J<CaptureRequest.Key<Integer>> j26 = s.f21326a;
                return "xiaomi.adjustSoftlightMode.brightness";
            case 18:
                J<CaptureRequest.Key<Integer>> j27 = s.f21326a;
                return "xiaomi.imageQuality.isHighQualityPreferred";
            case 19:
                J<CaptureRequest.Key<Integer>> j28 = s.f21326a;
                return "xiaomi.quicksnapshot.isQuickSnapshot";
            case 20:
                J<CaptureRequest.Key<Integer>> j29 = s.f21326a;
                return "xiaomi.offlinelog.flush.enabled";
            case 21:
                J<CaptureRequest.Key<Integer>> j30 = s.f21326a;
                return "com.xiaomi.objectTrackingConfig.zoom";
            case 22:
                J<CaptureRequest.Key<Integer>> j31 = s.f21326a;
                return "com.xiaomi.ext.control.liteGallery.status";
            case 23:
                J<CaptureRequest.Key<Integer>> j32 = s.f21326a;
                return "xiaomi.colorRetention.enable";
            case 24:
                J<CaptureRequest.Key<Integer>> j33 = s.f21326a;
                return "xiaomi.dyvideo.afRegion";
            case 25:
                J<CaptureRequest.Key<Integer>> j34 = s.f21326a;
                return "xiaomi.beauty.removeNevus";
            case 26:
                J<CaptureRequest.Key<Integer>> j35 = s.f21326a;
                return "xiaomi.beauty.beautyStyleLevel";
            case 27:
                J<CaptureRequest.Key<Integer>> j36 = s.f21326a;
                return "xiaomi.ai.asd.enabled";
            case 28:
                return C3594c.f29863i ? "com.xiaomi.burst.curReqIndex" : "xiaomi.burst.curReqIndex";
            default:
                J<CaptureRequest.Key<Integer>> j37 = s.f21326a;
                return "xiaomi.hdr.hdrChecker.sceneType";
        }
    }
}
