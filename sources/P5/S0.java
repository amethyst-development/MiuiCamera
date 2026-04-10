package P5;

import A.C0589l2;
import A.C0644w3;
import P5.AbstractC0984a;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.util.Size;
import android.view.Surface;
import androidx.annotation.NonNull;
import com.android.camera.b;
import com.android.camera.effect.EffectController;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogC;
import f0.C2292E;
import java.util.Arrays;
import r9.C3230a;
import v9.C3497a;

/* JADX INFO: loaded from: classes2.dex */
public final class S0 extends CameraCaptureSession.CaptureCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ T0 f6833a;

    public S0(T0 t02) {
        this.f6833a = t02;
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureBufferLost(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull CaptureRequest captureRequest, @NonNull Surface surface, long j10) {
        super.onCaptureBufferLost(cameraCaptureSession, captureRequest, surface, j10);
        T0 t02 = this.f6833a;
        Log.w(t02.f7441a, "onCaptureBufferLost: frameNumber=" + j10 + ",target = " + surface + ", firstTimestamp = " + t02.f7491z, new Object[0]);
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureCompleted(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull CaptureRequest captureRequest, @NonNull TotalCaptureResult totalCaptureResult) {
        int i10;
        AbstractC0984a.i iVar;
        T0 t02 = this.f6833a;
        t02.f6837C++;
        t02.l(totalCaptureResult, false);
        Log.i(t02.f7441a, "onCaptureCompleted: " + t02.f6837C + "/" + t02.f6836B, new Object[0]);
        b.c.f12763a.a().l(C3230a.a(totalCaptureResult, t02.f7489x), t02.f6837C == 1);
        int i11 = t02.f6836B;
        if (i11 == t02.f6837C) {
            boolean z4 = t02.f7450m;
            if (z4 && i11 > 1 && (i10 = t02.f7451n) == 2 && (iVar = t02.f7444g) != null) {
                iVar.onCaptureShutter(new W0(t02.f7443f, z4, i10 == 2, false, t02.f7455r));
            }
            t02.b.z2(t02, true);
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    @JacocoForceIgnore
    public final void onCaptureFailed(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull CaptureRequest captureRequest, @NonNull CaptureFailure captureFailure) {
        T0 t02 = this.f6833a;
        Log.e(t02.f7441a, "onCaptureFailed: reason=" + captureFailure.getReason() + " firstFrameTimestamp=" + t02.f7491z + " failedFrameNumber=" + captureFailure.getFrameNumber(), new Object[0]);
        t02.b.z2(t02, false);
        if (t02.f7491z != -1) {
            b.c.f12763a.a().m(captureFailure.getReason(), t02.f7491z);
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureProgressed(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull CaptureRequest captureRequest, @NonNull CaptureResult captureResult) {
        super.onCaptureProgressed(cameraCaptureSession, captureRequest, captureResult);
        T0 t02 = this.f6833a;
        t02.l(captureResult, false);
        Log.i(t02.f7441a, "onCaptureProgressed: frameNumber=" + captureResult.getFrameNumber(), new Object[0]);
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    @JacocoForceIgnore
    public final void onCaptureSequenceAborted(@NonNull CameraCaptureSession cameraCaptureSession, int i10) {
        T0 t02 = this.f6833a;
        Log.w(t02.f7441a, C0644w3.i("onCaptureSequenceAborted: sequenceId = ", i10), new Object[0]);
        t02.b.z2(t02, false);
        t02.v();
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureSequenceCompleted(@NonNull CameraCaptureSession cameraCaptureSession, int i10, long j10) {
        super.onCaptureSequenceCompleted(cameraCaptureSession, i10, j10);
        Log.d(this.f6833a.f7441a, "onCaptureSequenceCompleted: sequenceId=" + i10 + " frameNumber=" + j10, new Object[0]);
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureStarted(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull CaptureRequest captureRequest, long j10, long j11) {
        v9.f fVar;
        T0 t02 = this.f6833a;
        String str = t02.f7441a;
        StringBuilder sbC = C0589l2.c(j10, "onCaptureStarted: timestamp=", " frameNumber=");
        sbC.append(j11);
        sbC.append(" isFirst=");
        sbC.append(t02.f7490y);
        Log.i(str, sbC.toString(), new Object[0]);
        t02.f6838D++;
        super.onCaptureStarted(cameraCaptureSession, captureRequest, j10, j11);
        AbstractC0984a.i iVar = t02.f7444g;
        if (t02.f6838D == t02.f6836B && iVar != null) {
            iVar.onAllHalFrameReceived();
        }
        if (t02.f7490y) {
            t02.f7490y = false;
            t02.f7491z = j10;
            String str2 = t02.f7441a;
            if (iVar == null) {
                Log.w(str2, "onCaptureStarted: null picture callback", new Object[0]);
                return;
            }
            Z z4 = t02.b;
            P9.o oVar = new P9.o(t02.f7449l, j10, z4.f6871F.f6521a.f6650Z0, z4.f6950a, 21);
            C3497a c3497a = t02.f7455r;
            if (c3497a != null) {
                oVar.f7771i0 = c3497a;
            }
            oVar.f7791s0 = Eg.E0.e();
            oVar.l(EffectController.q().c());
            oVar.m(EffectController.q().w());
            oVar.f7763e0 = true;
            C2292E c2292e = (C2292E) Z.a.i().v(C2292E.class);
            if (c2292e.f21757f) {
                oVar.f7785p0 = c2292e.b;
                LogC.v(str2, "onCaptureStarted setDefaultFNumbersList " + Arrays.toString(c2292e.b), new Object[0]);
            }
            Size size = t02.f7486u;
            N n5 = new N();
            n5.b = size;
            n5.f6806c = 0;
            boolean z7 = t02.f7450m;
            n5.f6805a = new W0(false, z7, z7 && t02.f7451n == 1, false, t02.f7455r);
            n5.f6806c = t02.f7457t;
            P9.o oVarOnCaptureStart = iVar.onCaptureStart(oVar, n5);
            if (oVarOnCaptureStart == null) {
                Log.w(str2, "onCaptureStarted: null task data", new Object[0]);
                return;
            }
            oVarOnCaptureStart.f7758a0 = t02.f7489x;
            oVarOnCaptureStart.f7733B = t02.f6836B;
            oVarOnCaptureStart.f7732A = t02.f6839E;
            P9.p pVar = oVarOnCaptureStart.f7788r;
            if (pVar != null && (fVar = pVar.f7815M) != null) {
                fVar.f29199F = true;
                fVar.f29198E = t02.f6840F;
            }
            b.c.f12763a.a().n(oVarOnCaptureStart);
        }
    }
}
