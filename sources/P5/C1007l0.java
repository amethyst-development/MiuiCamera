package P5;

import A.C0589l2;
import P5.AbstractC0984a;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.util.Size;
import androidx.annotation.NonNull;
import com.android.camera.b;
import com.android.camera.effect.EffectController;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogC;
import com.android.camera.log.LogK;
import com.xiaomi.camera.imagecodec.ImagePool;
import com.xiaomi.protocol.ICustomCaptureResult;
import f0.C2292E;
import java.util.Arrays;
import java.util.Map;
import r9.C3230a;
import v9.C3497a;

/* JADX INFO: renamed from: P5.l0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1007l0 extends CameraCaptureSession.CaptureCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1009m0 f7471a;

    public C1007l0(C1009m0 c1009m0) {
        this.f7471a = c1009m0;
    }

    public final void a() {
        C1009m0 c1009m0 = this.f7471a;
        if (c1009m0.f7474C <= 1) {
            return;
        }
        if (!Z.a.i().E() && (!c1009m0.f7450m || c1009m0.f7451n != 2)) {
            Log.d(c1009m0.f7441a, "not delay sound when multi frame end", new Object[0]);
            return;
        }
        AbstractC0984a.i iVar = c1009m0.f7444g;
        if (iVar != null) {
            iVar.onCaptureShutter(new W0(c1009m0.f7443f, c1009m0.f7450m, c1009m0.f7451n == 2, false, c1009m0.f7455r));
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureCompleted(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull CaptureRequest captureRequest, @NonNull TotalCaptureResult totalCaptureResult) {
        CaptureResult captureResult;
        CaptureResult captureResult2;
        super.onCaptureCompleted(cameraCaptureSession, captureRequest, totalCaptureResult);
        C1009m0 c1009m0 = this.f7471a;
        c1009m0.l(totalCaptureResult, false);
        c1009m0.f7476E++;
        String str = c1009m0.f7441a;
        Log.d(str, "onCaptureCompleted: " + c1009m0.f7476E + "/" + c1009m0.f7474C, new Object[0]);
        ICustomCaptureResult iCustomCaptureResultA = C3230a.a(totalCaptureResult, c1009m0.f7489x);
        Map<String, CaptureResult> physicalCameraResults = totalCaptureResult.getPhysicalCameraResults();
        if (physicalCameraResults != null) {
            int i10 = c1009m0.f7479H;
            if (i10 != -1 && (captureResult2 = physicalCameraResults.get(String.valueOf(i10))) != null) {
                iCustomCaptureResultA.setMainPhysicalResult(C3230a.b(captureResult2));
            }
            int i11 = c1009m0.f7480I;
            if (i11 != -1 && (captureResult = physicalCameraResults.get(String.valueOf(i11))) != null) {
                iCustomCaptureResultA.setSubPhysicalResult(C3230a.b(captureResult));
            }
        }
        b.c.f12763a.a().l(iCustomCaptureResultA, c1009m0.f7476E == 1);
        if (c1009m0.f7474C == c1009m0.f7476E) {
            a();
            c1009m0.b.z2(c1009m0, true);
            Log.d(str, "onCaptureCompleted: finished all frame", new Object[0]);
        }
        ImagePool.getInstance().trimPoolBuffer();
        ImagePool.getHalPoolInstance().trimPoolBuffer();
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    @JacocoForceIgnore
    public final void onCaptureFailed(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull CaptureRequest captureRequest, @NonNull CaptureFailure captureFailure) {
        super.onCaptureFailed(cameraCaptureSession, captureRequest, captureFailure);
        C1009m0 c1009m0 = this.f7471a;
        LogK.e(c1009m0.f7441a, "onCaptureFailed: reason=" + captureFailure.getReason() + " firstFrameTimestamp=" + c1009m0.f7491z + " failedFrameNumber=" + captureFailure.getFrameNumber());
        a();
        c1009m0.b.z2(c1009m0, false);
        if (c1009m0.f7491z != -1) {
            b.c.f12763a.a().m(captureFailure.getReason(), c1009m0.f7491z);
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureProgressed(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull CaptureRequest captureRequest, @NonNull CaptureResult captureResult) {
        super.onCaptureProgressed(cameraCaptureSession, captureRequest, captureResult);
        this.f7471a.l(captureResult, false);
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    @JacocoForceIgnore
    public final void onCaptureSequenceAborted(@NonNull CameraCaptureSession cameraCaptureSession, int i10) {
        super.onCaptureSequenceAborted(cameraCaptureSession, i10);
        C1009m0 c1009m0 = this.f7471a;
        LogK.e(c1009m0.f7441a, "onCaptureSequenceAborted: sequenceId = " + i10);
        c1009m0.b.z2(c1009m0, false);
        c1009m0.v();
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureStarted(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull CaptureRequest captureRequest, long j10, long j11) {
        super.onCaptureStarted(cameraCaptureSession, captureRequest, j10, j11);
        C1009m0 c1009m0 = this.f7471a;
        String str = c1009m0.f7441a;
        StringBuilder sbC = C0589l2.c(j10, "onCaptureStarted: timestamp=", " frameNumber=");
        sbC.append(j11);
        sbC.append(" isFirst=");
        sbC.append(c1009m0.f7490y);
        LogK.i(str, sbC.toString());
        int i10 = c1009m0.f7477F + 1;
        c1009m0.f7477F = i10;
        AbstractC0984a.i iVar = c1009m0.f7444g;
        if (iVar != null && i10 == c1009m0.f7474C) {
            iVar.onAllHalFrameReceived();
        }
        if (c1009m0.f7490y) {
            c1009m0.f7490y = false;
            c1009m0.f7491z = j10;
            String str2 = c1009m0.f7441a;
            if (iVar == null) {
                Log.w(str2, "onCaptureStarted: null picture callback", new Object[0]);
                return;
            }
            Z z4 = c1009m0.b;
            int i11 = z4.f6950a;
            H h10 = z4.f6871F.f6521a;
            P9.o oVar = new P9.o(c1009m0.f7449l, j10, h10.f6650Z0, i11, h10.f6635V0);
            oVar.f7733B = c1009m0.f7474C;
            oVar.f7763e0 = com.android.camera.data.data.v.D();
            oVar.f7791s0 = Eg.E0.e();
            oVar.l(EffectController.q().c());
            oVar.m(EffectController.q().w());
            C2292E c2292e = (C2292E) Z.a.i().v(C2292E.class);
            if (c2292e.f21757f) {
                oVar.f7785p0 = c2292e.b;
                LogC.v(str2, "onCaptureStarted setDefaultFNumbersList " + Arrays.toString(c2292e.b), new Object[0]);
            }
            C3497a c3497a = c1009m0.f7455r;
            if (c3497a != null) {
                oVar.f7771i0 = c3497a;
            }
            if (C0998h.t2(c1009m0.b.f6870E)) {
                oVar.f7753W = c1009m0.b();
            }
            boolean z7 = c1009m0.f7450m;
            boolean z10 = z7 && c1009m0.f7451n == 1;
            Size size = c1009m0.f7486u;
            N n5 = new N();
            n5.b = size;
            n5.f6805a = new W0(c1009m0.f7443f, z7, z10, false, c1009m0.f7455r);
            n5.f6806c = c1009m0.f7457t;
            P9.o oVarOnCaptureStart = iVar.onCaptureStart(oVar, n5);
            if (oVarOnCaptureStart == null) {
                Log.w(str2, "onCaptureStarted: null task data", new Object[0]);
                return;
            }
            oVarOnCaptureStart.f7758a0 = c1009m0.f7489x;
            oVarOnCaptureStart.f7732A = c1009m0.f7478G;
            oVarOnCaptureStart.f7733B = c1009m0.f7474C;
            b.c.f12763a.a().n(oVarOnCaptureStart);
        }
    }
}
