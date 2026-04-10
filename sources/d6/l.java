package d6;

import P5.M;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import java.util.function.Supplier;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class l implements Supplier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21194a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [d6.I.<clinit>():void] */
    public /* synthetic */ l(int i10) {
        this.f21194a = i10;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.f21194a) {
            case 0:
                J<CaptureRequest.Key<Integer>> j10 = s.f21326a;
                return "com.mediatek.control.capture.singleYuvNr";
            case 1:
                J<CaptureRequest.Key<Integer>> j11 = s.f21326a;
                return "xiaomi.adjustSoftlightMode.enabled";
            case 2:
                J<CaptureResult.Key<Float>> j12 = I.f20774a;
                return "xiaomi.beauty.skinColorRatio";
            case 3:
                return C3594c.f29865k ? "com.xiaomi.miCam.dfx.aeScreenDisplay" : M.n() ? "com.qti.stats.internal.perFrame.frameControl.AECFrameControl" : "org.quic.camera2.statsconfigs.AECFrameControl";
            case 4:
                J<CaptureResult.Key<Float>> j13 = I.f20774a;
                return "xiaomi.beauty.aiSceneDetected";
            case 5:
                J<CaptureResult.Key<Float>> j14 = I.f20774a;
                return "xiaomi.smoothTransition.masterCameraId";
            case 6:
                J<CaptureResult.Key<Float>> j15 = I.f20774a;
                return "xiaomi.snapshot.shotType";
            case 7:
                J<CaptureResult.Key<Float>> j16 = I.f20774a;
                return "xiaomi.ai.misd.bandingSceneType";
            case 8:
                J<CaptureResult.Key<Float>> j17 = I.f20774a;
                return "xiaomi.ai.misd.isSingleHDR";
            case 9:
                J<CaptureResult.Key<Float>> j18 = I.f20774a;
                return "com.xiaomi.facefeatures.Mouth";
            default:
                J<CaptureResult.Key<Float>> j19 = I.f20774a;
                return "com.mi.node.miaihighlight.isFrameShake";
        }
    }
}
