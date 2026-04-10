package d6;

import android.hardware.camera2.CaptureResult;
import java.util.ArrayList;
import java.util.function.Supplier;

/* JADX INFO: renamed from: d6.A, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2203A implements Supplier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20685a;

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.f20685a) {
            case 0:
                J<CaptureResult.Key<Float>> j10 = I.f20774a;
                return "xiaomi.mfnr.enabled";
            case 1:
                J<CaptureResult.Key<Float>> j11 = I.f20774a;
                return "xiaomi.ai.asd.SDSRTrigger";
            case 2:
                J<CaptureResult.Key<Float>> j12 = I.f20774a;
                return "xiaomi.exifInfo.videoinfo";
            case 3:
                J<CaptureResult.Key<Float>> j13 = I.f20774a;
                return "xiaomi.smoothTransition.mapInnerRect";
            case 4:
                J<CaptureResult.Key<Float>> j14 = I.f20774a;
                return "xiaomi.snapshot.XDREnable";
            case 5:
                J<CaptureResult.Key<Float>> j15 = I.f20774a;
                return "xiaomi.ai.misd.motionCaptureOrigExp";
            case 6:
                J<CaptureResult.Key<Float>> j16 = I.f20774a;
                return "xiaomi.ai.misd.isMotionScene";
            case 7:
                J<CaptureResult.Key<Float>> j17 = I.f20774a;
                return "com.xiaomi.sysState.memPressureLevel";
            case 8:
                J<CaptureResult.Key<Float>> j18 = I.f20774a;
                return "xiaomi.battery.CapacityRemindMask";
            default:
                return new ArrayList();
        }
    }
}
