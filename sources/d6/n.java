package d6;

import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import java.util.function.Supplier;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class n implements Supplier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21196a;

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.f21196a) {
            case 0:
                J<CaptureRequest.Key<Integer>> j10 = s.f21326a;
                return "com.mediatek.control.capture.hintForIspFrameIndex";
            case 1:
                J<CaptureResult.Key<Float>> j11 = I.f20774a;
                return "xiaomi.ai.asd.algoSceneDetectedAIResult";
            case 2:
                J<CaptureResult.Key<Float>> j12 = I.f20774a;
                return "xiaomi.faceAnalyzeResult.prop";
            case 3:
                J<CaptureResult.Key<Float>> j13 = I.f20774a;
                return "com.addParameters.sprdNotifyNextCapture";
            case 4:
                J<CaptureResult.Key<Float>> j14 = I.f20774a;
                return "xiaomi.smoothTransition.mapROI";
            case 5:
                J<CaptureResult.Key<Float>> j15 = I.f20774a;
                return "xiaomi.ai.asd.ScreenInfo";
            case 6:
                J<CaptureResult.Key<Float>> j16 = I.f20774a;
                return "xiaomi.beauty.slimNoseRatio";
            case 7:
                J<CaptureResult.Key<Float>> j17 = I.f20774a;
                return "xiaomi.ai.asd.SnapshotReqInfo";
            case 8:
                J<CaptureResult.Key<Float>> j18 = I.f20774a;
                return "com.xiaomi.qcomCam.statsaec.previewGainOverflowRatio";
            case 9:
                J<CaptureResult.Key<Float>> j19 = I.f20774a;
                return "xiaomi.thermal.AlgoDisableMask";
            default:
                J<CaptureResult.Key<Float>> j20 = I.f20774a;
                return "xiaomi.beauty.oneKeySlimRatio";
        }
    }
}
