package d6;

import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import java.util.function.Supplier;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class r implements Supplier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21200a;

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.f21200a) {
            case 0:
                J<CaptureRequest.Key<Integer>> j10 = s.f21326a;
                return "xiaomi.hdr.hdrMode";
            case 1:
                J<CaptureResult.Key<Float>> j11 = I.f20774a;
                return "xiaomi.hht.disabled";
            case 2:
                return C3594c.f29863i ? "xiaomi.histogram.stats" : "org.codeaurora.qcamera3.histogram.stats";
            case 3:
                J<CaptureResult.Key<Float>> j12 = I.f20774a;
                return "xiaomi.superResolution.cropRegionMtk";
            case 4:
                J<CaptureResult.Key<Float>> j13 = I.f20774a;
                return "xiaomi.FakeSat.enabled";
            case 5:
                return C3594c.f29863i ? "xiaomi.camera.awb.cct" : "com.qti.stats.awbwrapper.AWBCCT";
            case 6:
                J<CaptureResult.Key<Float>> j14 = I.f20774a;
                return "com.xiaomi.objectTrackFacsPoss.FacePose";
            case 7:
                J<CaptureResult.Key<Float>> j15 = I.f20774a;
                return "com.xiaomi.lens.apertureLock";
            default:
                J<CaptureResult.Key<Float>> j16 = I.f20774a;
                return "com.xiaomi.camera.bugHunter.errorCode";
        }
    }
}
