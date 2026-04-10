package d6;

import P5.M;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import java.util.function.Supplier;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class o implements Supplier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21197a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [d6.I.<clinit>():void] */
    public /* synthetic */ o(int i10) {
        this.f21197a = i10;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.f21197a) {
            case 0:
                J<CaptureRequest.Key<Integer>> j10 = s.f21326a;
                return "xiaomi.ai.asd.sceneDetected";
            case 1:
                J<CaptureResult.Key<Float>> j11 = I.f20774a;
                return "xiaomi.beauty.beautyLevelApplied";
            case 2:
                return (C3594c.f29863i || C3594c.f29865k) ? "com.xiaomi.statsconfigs.AecLux" : M.n() ? "com.qti.stats.internal.perFrame.AecLux" : "com.qti.chi.statsaec.AecLux";
            case 3:
                J<CaptureResult.Key<Float>> j12 = I.f20774a;
                return "xiaomi.hdr.hdrChecker";
            case 4:
                J<CaptureResult.Key<Float>> j13 = I.f20774a;
                return "xiaomi.remosaic.detected";
            case 5:
                J<CaptureResult.Key<Float>> j14 = I.f20774a;
                return "com.xiaomi.afinfo.afScreenDebugInfo";
            case 6:
                J<CaptureResult.Key<Float>> j15 = I.f20774a;
                return "xiaomi.super.night.exposure";
            case 7:
                J<CaptureResult.Key<Float>> j16 = I.f20774a;
                return "xiaomi.hdr.hdrFrameReq";
            case 8:
                J<CaptureResult.Key<Float>> j17 = I.f20774a;
                return "xiaomi.sat.afSceneResult.afDistanceInfo";
            default:
                J<CaptureResult.Key<Float>> j18 = I.f20774a;
                return "com.xiaomi.maxexp.timeout.ms";
        }
    }
}
