package d6;

import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import java.util.function.Supplier;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class p implements Supplier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21198a;

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.f21198a) {
            case 0:
                J<CaptureRequest.Key<Integer>> j10 = s.f21326a;
                return "xiaomi.pro.video.histogram.stats.enabled";
            case 1:
                J<CaptureResult.Key<Float>> j11 = I.f20774a;
                return "xiaomi.distortion.ultraWideDistortionLevel";
            case 2:
                J<CaptureResult.Key<Float>> j12 = I.f20774a;
                return "xiaomi.ai.asd.sceneDetected";
            case 3:
                J<CaptureResult.Key<Float>> j13 = I.f20774a;
                return "xiaomi.debugInfo.info";
            case 4:
                J<CaptureResult.Key<Float>> j14 = I.f20774a;
                return "xiaomi.thermal.IsOnTripod";
            case 5:
                J<CaptureResult.Key<Float>> j15 = I.f20774a;
                return "xiaomi.ai.asd.asdExifInfo";
            case 6:
                J<CaptureResult.Key<Float>> j16 = I.f20774a;
                return "xiaomi.ai.asd.extremeDarkSeResult";
            case 7:
                J<CaptureResult.Key<Float>> j17 = I.f20774a;
                return "xiaomi.performance.dump.enabled";
            case 8:
                J<CaptureResult.Key<Float>> j18 = I.f20774a;
                return "xiaomi.snapshot.imageName";
            default:
                J<CaptureResult.Key<Float>> j19 = I.f20774a;
                return "com.xiaomi.depthExpand.mode";
        }
    }
}
