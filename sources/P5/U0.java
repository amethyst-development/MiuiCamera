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
import com.xiaomi.protocol.ICustomCaptureResult;
import f0.C2292E;
import java.util.Arrays;
import java.util.Map;
import r9.C3230a;
import v9.C3497a;

/* JADX INFO: loaded from: classes2.dex */
public final class U0 extends CameraCaptureSession.CaptureCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ V0 f6843a;

    public U0(V0 v02) {
        this.f6843a = v02;
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureBufferLost(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull CaptureRequest captureRequest, @NonNull Surface surface, long j10) {
        super.onCaptureBufferLost(cameraCaptureSession, captureRequest, surface, j10);
        V0 v02 = this.f6843a;
        Log.w(v02.f7441a, "onCaptureBufferLost: frameNumber=" + j10 + ",target = " + surface + ", firstTimestamp = " + v02.f7491z, new Object[0]);
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureCompleted(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull CaptureRequest captureRequest, @NonNull TotalCaptureResult totalCaptureResult) {
        int i10;
        AbstractC0984a.i iVar;
        int i11;
        CaptureResult captureResult;
        V0 v02 = this.f6843a;
        v02.f6846C++;
        v02.l(totalCaptureResult, false);
        Log.i(v02.f7441a, "onCaptureCompleted: " + v02.f6846C + "/" + v02.f6845B, new Object[0]);
        ICustomCaptureResult iCustomCaptureResultA = C3230a.a(totalCaptureResult, v02.f7489x);
        Map<String, CaptureResult> physicalCameraResults = totalCaptureResult.getPhysicalCameraResults();
        if (physicalCameraResults != null && (i11 = v02.f6853J) != -1 && (captureResult = physicalCameraResults.get(String.valueOf(i11))) != null) {
            iCustomCaptureResultA.setMainPhysicalResult(C3230a.b(captureResult));
        }
        b.c.f12763a.a().l(iCustomCaptureResultA, v02.f6846C == 1);
        int i12 = v02.f6845B;
        if (i12 == v02.f6846C) {
            boolean z4 = v02.f7450m;
            if (z4 && i12 > 1 && (i10 = v02.f7451n) == 2 && (iVar = v02.f7444g) != null) {
                iVar.onCaptureShutter(new W0(v02.f7443f, z4, i10 == 2, false, v02.f7455r));
            }
            v02.b.z2(v02, true);
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    @JacocoForceIgnore
    public final void onCaptureFailed(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull CaptureRequest captureRequest, @NonNull CaptureFailure captureFailure) {
        V0 v02 = this.f6843a;
        Log.e(v02.f7441a, "onCaptureFailed: reason=" + captureFailure.getReason() + " firstFrameTimestamp=" + v02.f7491z + " failedFrameNumber=" + captureFailure.getFrameNumber(), new Object[0]);
        v02.b.z2(v02, false);
        if (v02.f7491z != -1) {
            b.c.f12763a.a().m(captureFailure.getReason(), v02.f7491z);
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureProgressed(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull CaptureRequest captureRequest, @NonNull CaptureResult captureResult) {
        super.onCaptureProgressed(cameraCaptureSession, captureRequest, captureResult);
        V0 v02 = this.f6843a;
        v02.l(captureResult, false);
        Log.i(v02.f7441a, "onCaptureProgressed: frameNumber=" + captureResult.getFrameNumber(), new Object[0]);
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    @JacocoForceIgnore
    public final void onCaptureSequenceAborted(@NonNull CameraCaptureSession cameraCaptureSession, int i10) {
        V0 v02 = this.f6843a;
        Log.w(v02.f7441a, C0644w3.i("onCaptureSequenceAborted: sequenceId = ", i10), new Object[0]);
        v02.b.z2(v02, false);
        v02.v();
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureSequenceCompleted(@NonNull CameraCaptureSession cameraCaptureSession, int i10, long j10) {
        super.onCaptureSequenceCompleted(cameraCaptureSession, i10, j10);
        Log.d(this.f6843a.f7441a, "onCaptureSequenceCompleted: sequenceId=" + i10 + " frameNumber=" + j10, new Object[0]);
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureStarted(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull CaptureRequest captureRequest, long j10, long j11) {
        v9.f fVar;
        V0 v02 = this.f6843a;
        String str = v02.f7441a;
        StringBuilder sbC = C0589l2.c(j10, "onCaptureStarted: timestamp=", " frameNumber=");
        sbC.append(j11);
        sbC.append(" isFirst=");
        sbC.append(v02.f7490y);
        Log.i(str, sbC.toString(), new Object[0]);
        v02.f6847D++;
        super.onCaptureStarted(cameraCaptureSession, captureRequest, j10, j11);
        AbstractC0984a.i iVar = v02.f7444g;
        if (v02.f6847D == v02.f6845B && iVar != null) {
            iVar.onAllHalFrameReceived();
        }
        if (v02.f7490y) {
            v02.f7490y = false;
            v02.f7491z = j10;
            String str2 = v02.f7441a;
            if (iVar == null) {
                Log.w(str2, "onCaptureStarted: null picture callback", new Object[0]);
                return;
            }
            Z z4 = v02.b;
            int i10 = z4.f6950a;
            H h10 = z4.f6871F.f6521a;
            P9.o oVar = new P9.o(v02.f7449l, j10, h10.f6650Z0, i10, h10.f6635V0);
            C3497a c3497a = v02.f7455r;
            if (c3497a != null) {
                oVar.f7771i0 = c3497a;
            }
            oVar.f7791s0 = Eg.E0.e();
            oVar.l(EffectController.q().c());
            oVar.m(EffectController.q().w());
            C2292E c2292e = (C2292E) Z.a.i().v(C2292E.class);
            if (c2292e.f21757f) {
                oVar.f7785p0 = c2292e.b;
                LogC.v(str2, "onCaptureStarted setDefaultFNumbersList " + Arrays.toString(c2292e.b), new Object[0]);
            }
            Size size = v02.f7486u;
            N n5 = new N();
            n5.b = size;
            n5.f6806c = 0;
            boolean z7 = v02.f7450m;
            n5.f6805a = new W0(false, z7, z7 && v02.f7451n == 1, false, v02.f7455r);
            n5.f6806c = v02.f7457t;
            P9.o oVarOnCaptureStart = iVar.onCaptureStart(oVar, n5);
            if (oVarOnCaptureStart == null) {
                Log.w(str2, "onCaptureStarted: null task data", new Object[0]);
                return;
            }
            oVarOnCaptureStart.f7758a0 = v02.f7489x;
            oVarOnCaptureStart.f7733B = v02.f6845B;
            oVarOnCaptureStart.f7732A = v02.f6848E;
            P9.p pVar = oVarOnCaptureStart.f7788r;
            if (pVar != null && (fVar = pVar.f7815M) != null) {
                fVar.f29199F = true;
                fVar.f29198E = v02.f6849F;
            }
            b.c.f12763a.a().n(oVarOnCaptureStart);
        }
    }
}
