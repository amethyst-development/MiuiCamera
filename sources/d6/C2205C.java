package d6;

import android.hardware.camera2.CaptureResult;
import com.android.camera.log.Log;
import java.util.function.Supplier;

/* JADX INFO: renamed from: d6.C, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2205C implements Supplier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20687a;

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.f20687a) {
            case 0:
                J<CaptureResult.Key<Float>> j10 = I.f20774a;
                return "xiaomi.faceAnalyzeResult.gender";
            case 1:
                J<CaptureResult.Key<Float>> j11 = I.f20774a;
                return "com.mediatek.3afeature.aishutCapture";
            case 2:
                J<CaptureResult.Key<Float>> j12 = I.f20774a;
                return "xiaomi.bokeh.hdrEnabled";
            case 3:
                J<CaptureResult.Key<Float>> j13 = I.f20774a;
                return "xiaomi.bokeh.triggerFallback";
            case 4:
                J<CaptureResult.Key<Float>> j14 = I.f20774a;
                return "xiaomi.thermal.controlBrightness";
            case 5:
                J<CaptureResult.Key<Float>> j15 = I.f20774a;
                return "xiaomi.ai.misd.miaitof";
            case 6:
                J<CaptureResult.Key<Float>> j16 = I.f20774a;
                return "com.xiaomi.afinfo.FocusedROIID";
            case 7:
                J<CaptureResult.Key<Float>> j17 = I.f20774a;
                return "xiaomi.beauty.shoulderSlimRatio";
            case 8:
                J<CaptureResult.Key<Float>> j18 = I.f20774a;
                return "com.xiaomi.camera.fd.miFdBeautyData";
            default:
                Log.w("ImageSaver", "onParallelProcessFinish: interceptorChain null in parallelTaskData", new Object[0]);
                return new Bb.a();
        }
    }
}
