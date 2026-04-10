package d6;

import P5.M;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import java.util.function.Supplier;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class q implements Supplier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21199a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [d6.I.<clinit>():void] */
    public /* synthetic */ q(int i10) {
        this.f21199a = i10;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.f21199a) {
            case 0:
                J<CaptureRequest.Key<Integer>> j10 = s.f21326a;
                return "xiaomi.softlightMode.current";
            case 1:
                J<CaptureResult.Key<Float>> j11 = I.f20774a;
                return "xiaomi.swmf.disabled";
            case 2:
                return C3594c.f29863i ? "xiaomi.camera.awb.colorTemperature" : C3594c.f29865k ? "com.xiaomi.miCam.dfx.awbScreenDisplay" : M.n() ? "com.qti.stats.internal.perFrame.frameControl.AWBFrameControl" : "org.quic.camera2.statsconfigs.AWBFrameControl";
            case 3:
                J<CaptureResult.Key<Float>> j12 = I.f20774a;
                return "xiaomi.beauty.bodySlimCnt";
            case 4:
                J<CaptureResult.Key<Float>> j13 = I.f20774a;
                return "xiaomi.distortion.distortioFpcData";
            case 5:
                J<CaptureResult.Key<Float>> j14 = I.f20774a;
                return "com.xiaomi.mivi2.luxIndex";
            case 6:
                J<CaptureResult.Key<Float>> j15 = I.f20774a;
                return "xiaomi.ai.misd.motionCaptureFlicker";
            case 7:
                J<CaptureResult.Key<Float>> j16 = I.f20774a;
                return "xiaomi.motiondetection.status";
            case 8:
                J<CaptureResult.Key<Float>> j17 = I.f20774a;
                return "com.xiaomi.facefeatures.RightEye";
            default:
                J<CaptureResult.Key<Float>> j18 = I.f20774a;
                return "xiaomi.ai.asd.SmartAE";
        }
    }
}
