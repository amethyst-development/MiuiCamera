package d6;

import P5.M;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import java.util.function.Supplier;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class m implements Supplier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21195a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [d6.I.<clinit>():void] */
    public /* synthetic */ m(int i10) {
        this.f21195a = i10;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.f21195a) {
            case 0:
                J<CaptureRequest.Key<Integer>> j10 = s.f21326a;
                return "com.mediatek.control.capture.highQualityYuv";
            case 1:
                J<CaptureRequest.Key<Integer>> j11 = s.f21326a;
                return "xiaomi.adjustSoftlightMode.color";
            case 2:
                J<CaptureResult.Key<Float>> j12 = I.f20774a;
                return "xiaomi.hht.frameNumber";
            case 3:
                return C3594c.f29865k ? "com.xiaomi.miCam.dfx.afScreenDisplay" : M.n() ? "com.qti.stats.internal.perFrame.frameControl.AFFrameControl" : "org.quic.camera2.statsconfigs.AFFrameControl";
            case 4:
                J<CaptureResult.Key<Float>> j13 = I.f20774a;
                return "xiaomi.superResolution.enabled";
            case 5:
                J<CaptureResult.Key<Float>> j14 = I.f20774a;
                return "xiaomi.smoothTransition.physicalCameraId";
            case 6:
                J<CaptureResult.Key<Float>> j15 = I.f20774a;
                return "xiaomi.beauty.chinRatio";
            case 7:
                J<CaptureResult.Key<Float>> j16 = I.f20774a;
                return "xiaomi.ai.misd.motionCaptureGain";
            case 8:
                J<CaptureResult.Key<Float>> j17 = I.f20774a;
                return "xiaomi.beauty.headSlimRatio";
            case 9:
                J<CaptureResult.Key<Float>> j18 = I.f20774a;
                return "com.xiaomi.lens.apertureMode";
            default:
                J<CaptureResult.Key<Float>> j19 = I.f20774a;
                return "com.xiaomi.sessionparams.stylizationType";
        }
    }
}
