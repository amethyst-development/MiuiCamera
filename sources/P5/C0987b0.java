package P5;

import A.W2;
import P5.AbstractC0984a;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.util.Size;
import androidx.annotation.NonNull;
import com.android.camera.effect.EffectController;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogC;
import com.xiaomi.camera.mivi.MIVICaptureManager;
import com.xiaomi.camera.mivi.util.LogPrefixUtil;
import com.xiaomi.camera.rx.CameraSchedulers;
import com.xiaomi.engine.BufferFormat;
import f0.C2292E;
import java.util.Arrays;
import w7.C3593b;

/* JADX INFO: renamed from: P5.b0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0987b0 extends CameraCaptureSession.CaptureCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0989c0 f7041a;

    public C0987b0(C0989c0 c0989c0) {
        this.f7041a = c0989c0;
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureCompleted(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull CaptureRequest captureRequest, @NonNull TotalCaptureResult totalCaptureResult) {
        C0989c0 c0989c0 = this.f7041a;
        Log.i(c0989c0.f7441a, LogPrefixUtil.getPrefix("CAPTURE", 3, c0989c0.f6979N) + "onCaptureCompleted: mPictureName: " + c0989c0.f6979N + ", timestamp: " + totalCaptureResult.get(TotalCaptureResult.SENSOR_TIMESTAMP), new Object[0]);
        G g2 = c0989c0.b.f6871F;
        if (g2.f6521a.f6734r1) {
            g2.i(false);
        }
        c0989c0.f6969C = totalCaptureResult;
        P9.o oVar = c0989c0.f6972F;
        if (oVar == null || !oVar.f7788r.f7829a) {
            return;
        }
        oVar.f7768h = totalCaptureResult;
        if (oVar.f7772j != null) {
            Bg.l.u(CameraSchedulers.sImageProcessScheduler, new W2(this, 7));
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    @JacocoForceIgnore
    public final void onCaptureFailed(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull CaptureRequest captureRequest, @NonNull CaptureFailure captureFailure) {
        super.onCaptureFailed(cameraCaptureSession, captureRequest, captureFailure);
        C0989c0 c0989c0 = this.f7041a;
        Log.e(c0989c0.f7441a, c0989c0.f6983R + "onCaptureFailed: reason: " + captureFailure.getReason() + ", mPictureName: " + c0989c0.f6979N + ", timestamp: " + c0989c0.B() + ", frameNumber=" + captureFailure.getFrameNumber(), new Object[0]);
        G g2 = c0989c0.b.f6871F;
        if (g2.f6521a.f6734r1) {
            g2.i(false);
        }
        if (c0989c0.f6980O) {
            return;
        }
        c0989c0.f6980O = true;
        c0989c0.b.z2(c0989c0, false);
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureStarted(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull CaptureRequest captureRequest, long j10, long j11) {
        super.onCaptureStarted(cameraCaptureSession, captureRequest, j10, j11);
        Log.i(this.f7041a.f7441a, LogPrefixUtil.getPrefix("CAPTURE", 2, this.f7041a.f6979N) + "onCaptureStarted: timestamp: " + j10 + ", frameNumber: " + j11 + ", mCaptureFinishCallbackState: " + this.f7041a.L, new Object[0]);
        C0989c0 c0989c0 = this.f7041a;
        AbstractC0984a.i iVar = c0989c0.f7444g;
        if (iVar != null) {
            Z z4 = c0989c0.b;
            int i10 = z4.f6950a;
            H h10 = z4.f6871F.f6521a;
            c0989c0.f6968B = new P9.o(c0989c0.f7449l, j10, h10.f6650Z0, i10, h10.f6635V0);
            P9.o oVar = this.f7041a.f6968B;
            C0989c0 c0989c02 = this.f7041a;
            oVar.f7753W = c0989c02.f6979N;
            c0989c02.w(1);
            C0989c0 c0989c03 = this.f7041a;
            Size size = c0989c03.b.f6871F.f6521a.f6688i;
            N n5 = new N();
            n5.b = size;
            n5.f6806c = 0;
            W0 w02 = new W0(c0989c03.f7443f, false, false, false, c0989c03.f7455r);
            a1 a1Var = c0989c03.f6982Q;
            w02.f6857f = a1Var.f6990c;
            n5.f6805a = w02;
            n5.f6806c = c0989c03.f7457t;
            n5.d = a1Var.b().f7026m;
            this.f7041a.f6968B.f7791s0 = Eg.E0.e();
            this.f7041a.f6968B.l(EffectController.q().c());
            this.f7041a.f6968B.m(EffectController.q().w());
            iVar.onCaptureStart(this.f7041a.f6968B, n5);
            iVar.onAllHalFrameReceived();
            this.f7041a.f6968B.f7759b0 = j11;
            P9.o oVar2 = this.f7041a.f6968B;
            C0989c0 c0989c04 = this.f7041a;
            oVar2.f7758a0 = c0989c04.f7489x;
            P9.o oVar3 = c0989c04.f6968B;
            BufferFormat bufferFormat = this.f7041a.f7485A;
            oVar3.getClass();
            C2292E c2292e = (C2292E) Z.a.i().v(C2292E.class);
            if (c2292e.f21757f) {
                this.f7041a.f6968B.f7785p0 = c2292e.b;
                LogC.v(this.f7041a.f7441a, "onCaptureStarted setDefaultFNumbersList " + Arrays.toString(c2292e.b), new Object[0]);
            }
            Log.d(this.f7041a.f7441a, this.f7041a.f6983R + "onCaptureStarted: parallelTaskData: " + this.f7041a.f6968B, new Object[0]);
            C0989c0 c0989c05 = this.f7041a;
            String str = c0989c05.f6979N;
            P9.o oVar4 = c0989c05.f6968B;
            C0989c0 c0989c06 = this.f7041a;
            MIVICaptureManager.addAll(j11, str, oVar4, c0989c06.f6985T, c0989c06.f6983R);
            if (C3593b.C0436b.f29857a.u1()) {
                Boolean bool = (Boolean) captureRequest.get(d6.s.f21411p3.a());
                this.f7041a.f6968B.f7777l0 = bool != null && bool.booleanValue();
            }
            synchronized (this.f7041a.f6971E) {
                this.f7041a.x(j10);
                this.f7041a.D();
            }
            if (this.f7041a.f6976J) {
                MIVICaptureManager.releaseData(this.f7041a.f6979N, j11);
            }
        }
    }
}
