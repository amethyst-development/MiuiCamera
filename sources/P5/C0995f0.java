package P5;

import A.RunnableC0616r0;
import P5.AbstractC0984a;
import android.graphics.RectF;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.util.Size;
import androidx.annotation.NonNull;
import b0.C1305j0;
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
import s0.C3290b;
import w7.C3593b;

/* JADX INFO: renamed from: P5.f0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0995f0 extends CameraCaptureSession.CaptureCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0997g0 f7051a;

    public C0995f0(C0997g0 c0997g0) {
        this.f7051a = c0997g0;
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureCompleted(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull CaptureRequest captureRequest, @NonNull TotalCaptureResult totalCaptureResult) {
        C0997g0 c0997g0 = this.f7051a;
        Log.i(c0997g0.f7441a, LogPrefixUtil.getPrefix("CAPTURE", 3, c0997g0.f6979N) + "onCaptureCompleted: timestamp: " + totalCaptureResult.get(TotalCaptureResult.SENSOR_TIMESTAMP), new Object[0]);
        G g2 = c0997g0.b.f6871F;
        if (g2.f6521a.f6734r1) {
            g2.i(false);
        }
        c0997g0.f6969C = totalCaptureResult;
        O0.a.b("startSessionCapture: shotstill for camera " + c0997g0.b.f6950a, totalCaptureResult);
        P9.o oVar = c0997g0.f6972F;
        if (oVar != null && oVar.f7788r.f7829a) {
            TotalCaptureResult totalCaptureResult2 = c0997g0.f6969C;
            oVar.f7768h = totalCaptureResult2;
            if (oVar.f7772j != null && totalCaptureResult2 != null) {
                Bg.l.u(CameraSchedulers.sImageProcessScheduler, new RunnableC0616r0(this, 8));
            }
        }
        c0997g0.T();
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    @JacocoForceIgnore
    public final void onCaptureFailed(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull CaptureRequest captureRequest, @NonNull CaptureFailure captureFailure) {
        super.onCaptureFailed(cameraCaptureSession, captureRequest, captureFailure);
        C0997g0 c0997g0 = this.f7051a;
        Log.e(c0997g0.f7441a, c0997g0.f6983R + " onCaptureFailed: reason: " + captureFailure.getReason() + ", timestamp: " + c0997g0.B() + ", frameNumber=" + captureFailure.getFrameNumber(), new Object[0]);
        G g2 = c0997g0.b.f6871F;
        if (g2.f6521a.f6734r1) {
            g2.i(false);
        }
        if (c0997g0.f6980O) {
            return;
        }
        c0997g0.f6980O = true;
        c0997g0.b.z2(c0997g0, false);
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureStarted(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull CaptureRequest captureRequest, long j10, long j11) {
        super.onCaptureStarted(cameraCaptureSession, captureRequest, j10, j11);
        Log.i(this.f7051a.f7441a, LogPrefixUtil.getPrefix("CAPTURE", 2, this.f7051a.f6979N) + "onCaptureStarted:timestamp: " + j10 + ", frameNumber: " + j11 + ", mCaptureFinishCallbackState: " + this.f7051a.L, new Object[0]);
        C0997g0 c0997g0 = this.f7051a;
        AbstractC0984a.i iVar = c0997g0.f7444g;
        if (iVar != null) {
            Z z4 = c0997g0.b;
            int i10 = z4.f6950a;
            H h10 = z4.f6871F.f6521a;
            c0997g0.f6968B = new P9.o(c0997g0.f7449l, j10, h10.f6650Z0, i10, h10.f6635V0);
            C0997g0 c0997g02 = this.f7051a;
            Z z7 = c0997g02.b;
            if (z7.f6871F.f6521a.f6638W == 1212500294 && c0997g02.f7438b0 > 0 && C0998h.s2(z7.f6870E)) {
                this.f7051a.f6968B.f7740I = this.f7051a.f7438b0;
            }
            P9.o oVar = this.f7051a.f6968B;
            C0997g0 c0997g03 = this.f7051a;
            oVar.f7765f0 = c0997g03.b.f6871F.f6521a.f6689i0;
            P9.o oVar2 = c0997g03.f6968B;
            C0997g0 c0997g04 = this.f7051a;
            oVar2.f7753W = c0997g04.f6979N;
            c0997g04.f6968B.f7763e0 = com.android.camera.data.data.v.D();
            this.f7051a.f6968B.f7791s0 = Eg.E0.e();
            this.f7051a.f6968B.l(EffectController.q().c());
            this.f7051a.f6968B.m(EffectController.q().w());
            C2292E c2292e = (C2292E) Z.a.i().v(C2292E.class);
            if (c2292e.f21757f) {
                this.f7051a.f6968B.f7785p0 = c2292e.b;
                LogC.v(this.f7051a.f7441a, "onCaptureStarted setDefaultFNumbersList " + Arrays.toString(c2292e.b), new Object[0]);
            }
            this.f7051a.w(1);
            C0997g0 c0997g05 = this.f7051a;
            Size size = c0997g05.b.f6871F.f6521a.f6688i;
            N n5 = new N();
            n5.b = size;
            n5.f6806c = 0;
            W0 w02 = new W0(c0997g05.f7443f, false, false, false, c0997g05.f7455r);
            a1 a1Var = c0997g05.f6982Q;
            w02.f6857f = a1Var.f6990c;
            n5.f6805a = w02;
            n5.f6806c = c0997g05.f7457t;
            n5.d = a1Var.b().f7026m;
            iVar.onCaptureStart(this.f7051a.f6968B, n5);
            iVar.onAllHalFrameReceived();
            this.f7051a.f6968B.f7759b0 = j11;
            P9.o oVar3 = this.f7051a.f6968B;
            C0997g0 c0997g06 = this.f7051a;
            oVar3.f7758a0 = c0997g06.f7489x;
            P9.o oVar4 = c0997g06.f6968B;
            BufferFormat bufferFormat = this.f7051a.f7485A;
            oVar4.getClass();
            Log.d(this.f7051a.f7441a, this.f7051a.f6983R + "onCaptureStarted: parallelTaskData: " + this.f7051a.f6968B, new Object[0]);
            if (C3593b.C0436b.f29857a.u1()) {
                Boolean bool = (Boolean) captureRequest.get(d6.s.f21411p3.a());
                this.f7051a.f6968B.f7777l0 = bool != null && bool.booleanValue();
            }
            if (com.android.camera.data.data.j.v()) {
                this.f7051a.f6968B.f7781n0 = C3290b.p(((f0.u0) Z.a.i().v(f0.u0.class)).b());
                P9.o oVar5 = this.f7051a.f6968B;
                C1305j0 c1305j0 = (C1305j0) Z.a.a().v(C1305j0.class);
                c1305j0.getClass();
                oVar5.f7783o0 = new RectF(c1305j0.f11296a);
            }
            if (this.f7051a.G()) {
                C0997g0 c0997g07 = this.f7051a;
                String str = c0997g07.f6979N;
                P9.o oVar6 = c0997g07.f6968B;
                C0997g0 c0997g08 = this.f7051a;
                MIVICaptureManager.addAll(j11, str, oVar6, c0997g08.f6985T, c0997g08.f6983R);
                synchronized (this.f7051a.f6971E) {
                    this.f7051a.x(j10);
                    this.f7051a.D();
                }
            }
            if (this.f7051a.f6976J) {
                MIVICaptureManager.releaseData(this.f7051a.f6979N, j11);
            }
        }
    }
}
