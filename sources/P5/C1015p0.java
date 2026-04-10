package P5;

import A.C0589l2;
import A.C0644w3;
import A.C0649x3;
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
import com.xiaomi.protocol.ICustomCaptureResult;
import f0.C2292E;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import r9.C3230a;
import r9.C3232c;
import v9.C3497a;

/* JADX INFO: renamed from: P5.p0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1015p0 extends CameraCaptureSession.CaptureCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1017q0 f7493a;

    public C1015p0(C1017q0 c1017q0) {
        this.f7493a = c1017q0;
    }

    public final void a() {
        C1017q0 c1017q0 = this.f7493a;
        if (c1017q0.f7496C <= 1) {
            return;
        }
        if (!Z.a.i().E() && (!c1017q0.f7450m || c1017q0.f7451n != 2)) {
            Log.d(c1017q0.f7441a, "not delay sound when multi frame end", new Object[0]);
            return;
        }
        AbstractC0984a.i iVar = c1017q0.f7444g;
        if (iVar != null) {
            iVar.onCaptureShutter(new W0(c1017q0.f7443f, c1017q0.f7450m, c1017q0.f7451n == 2, false, c1017q0.f7455r));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0025  */
    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onCaptureCompleted(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull CaptureRequest captureRequest, @NonNull TotalCaptureResult totalCaptureResult) {
        boolean z4;
        CaptureResult captureResult;
        CaptureResult captureResult2;
        super.onCaptureCompleted(cameraCaptureSession, captureRequest, totalCaptureResult);
        C1017q0 c1017q0 = this.f7493a;
        c1017q0.f7498E++;
        if (c1017q0.f7453p) {
            C1017q0 c1017q02 = this.f7493a;
            z4 = c1017q02.f7498E == c1017q02.f7496C && c1017q02.f7503J != 17 && c1017q02.f7522d0 == 0;
        }
        c1017q0.f7454q = z4;
        this.f7493a.l(totalCaptureResult, false);
        Log.d(this.f7493a.f7441a, "onCaptureCompleted: " + this.f7493a.f7498E + "/" + this.f7493a.f7496C, new Object[0]);
        ICustomCaptureResult iCustomCaptureResultA = C3230a.a(totalCaptureResult, this.f7493a.f7489x);
        Map<String, CaptureResult> physicalCameraResults = totalCaptureResult.getPhysicalCameraResults();
        if (physicalCameraResults != null) {
            int i10 = this.f7493a.f7514V;
            if (i10 != -1 && (captureResult2 = physicalCameraResults.get(String.valueOf(i10))) != null) {
                iCustomCaptureResultA.setMainPhysicalResult(C3230a.b(captureResult2));
            }
            int i11 = this.f7493a.f7515W;
            if (i11 != -1 && (captureResult = physicalCameraResults.get(String.valueOf(i11))) != null) {
                iCustomCaptureResultA.setSubPhysicalResult(C3230a.b(captureResult));
            }
        }
        b.c.f12763a.a().l(iCustomCaptureResultA, this.f7493a.f7498E == 1);
        C1017q0 c1017q03 = this.f7493a;
        if (c1017q03.f7496C == c1017q03.f7498E) {
            a();
            C1017q0 c1017q04 = this.f7493a;
            c1017q04.b.z2(c1017q04, true);
            Log.d(this.f7493a.f7441a, "onCaptureCompleted: finished all frame", new Object[0]);
        }
        List<String> list = M.f6804a;
        Boolean bool = (Boolean) d6.K.j(totalCaptureResult, d6.I.f20817m0, 47806);
        boolean z7 = bool != null && bool.booleanValue();
        if (z7) {
            Boolean bool2 = (Boolean) captureRequest.get(new CaptureRequest.Key("xiaomi.superResolution.enabled", Boolean.class));
            Log.d(this.f7493a.f7441a, "onCaptureCompleted: isSRRequest = " + bool2, new Object[0]);
        }
        Log.d(this.f7493a.f7441a, A.O.b("onCaptureCompleted: isSREnabled = ", z7), new Object[0]);
        Boolean bool3 = (Boolean) d6.K.j(totalCaptureResult, d6.I.f20825o0, d6.K.f20871a);
        Log.d(this.f7493a.f7441a, "onCaptureCompleted: hdrEnabled = " + bool3, new Object[0]);
        Log.d(this.f7493a.f7441a, "onCaptureCompleted: fusionShot = " + this.f7493a.f7510R, new Object[0]);
        Log.d(this.f7493a.f7441a, "onCaptureCompleted: fusionType = " + this.f7493a.f7509Q, new Object[0]);
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    @JacocoForceIgnore
    public final void onCaptureFailed(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull CaptureRequest captureRequest, @NonNull CaptureFailure captureFailure) {
        super.onCaptureFailed(cameraCaptureSession, captureRequest, captureFailure);
        C1017q0 c1017q0 = this.f7493a;
        LogK.e(c1017q0.f7441a, "onCaptureFailed: reason=" + captureFailure.getReason() + " firstFrameTimestamp=" + c1017q0.f7491z + " failedFrameNumber=" + captureFailure.getFrameNumber());
        a();
        c1017q0.b.z2(c1017q0, false);
        if (c1017q0.f7491z != -1) {
            b.c.f12763a.a().m(captureFailure.getReason(), c1017q0.f7491z);
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureProgressed(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull CaptureRequest captureRequest, @NonNull CaptureResult captureResult) {
        super.onCaptureProgressed(cameraCaptureSession, captureRequest, captureResult);
        C1017q0 c1017q0 = this.f7493a;
        AbstractC0984a.i iVar = c1017q0.f7444g;
        if (c1017q0.t(captureResult) && iVar != null) {
            iVar.onMtkNotifyNextCaptureReady();
        }
        c1017q0.l(captureResult, false);
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    @JacocoForceIgnore
    public final void onCaptureSequenceAborted(@NonNull CameraCaptureSession cameraCaptureSession, int i10) {
        super.onCaptureSequenceAborted(cameraCaptureSession, i10);
        C1017q0 c1017q0 = this.f7493a;
        LogK.e(c1017q0.f7441a, "onCaptureSequenceAborted: sequenceId = " + i10);
        c1017q0.b.z2(c1017q0, false);
        c1017q0.v();
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureStarted(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull CaptureRequest captureRequest, long j10, long j11) {
        int i10;
        super.onCaptureStarted(cameraCaptureSession, captureRequest, j10, j11);
        C1017q0 c1017q0 = this.f7493a;
        String str = c1017q0.f7441a;
        StringBuilder sbC = C0589l2.c(j10, "onCaptureStarted: timestamp=", " frameNumber=");
        sbC.append(j11);
        sbC.append(" isFirst=");
        sbC.append(c1017q0.f7490y);
        LogK.i(str, sbC.toString());
        int i11 = c1017q0.f7499F + 1;
        c1017q0.f7499F = i11;
        AbstractC0984a.i iVar = c1017q0.f7444g;
        if (i11 == c1017q0.f7496C && iVar != null) {
            iVar.onAllHalFrameReceived();
        }
        if (c1017q0.f7490y) {
            c1017q0.f7490y = false;
            c1017q0.f7491z = j10;
            String str2 = c1017q0.f7441a;
            if (iVar == null) {
                Log.w(str2, "onCaptureStarted: null picture callback", new Object[0]);
                return;
            }
            Z z4 = c1017q0.b;
            int i12 = z4.f6950a;
            H h10 = z4.f6871F.f6521a;
            P9.o oVar = new P9.o(c1017q0.f7449l, j10, h10.f6650Z0, i12, h10.f6635V0);
            oVar.f7733B = c1017q0.f7496C;
            oVar.f7763e0 = com.android.camera.data.data.v.D();
            oVar.f7791s0 = Eg.E0.e();
            oVar.l(EffectController.q().c());
            oVar.m(EffectController.q().w());
            oVar.f7770i = c1017q0.f7488w;
            C2292E c2292e = (C2292E) Z.a.i().v(C2292E.class);
            if (c2292e.f21757f) {
                oVar.f7785p0 = c2292e.b;
                LogC.v(str2, "onCaptureStarted setDefaultFNumbersList " + Arrays.toString(c2292e.b), new Object[0]);
            }
            C3497a c3497a = c1017q0.f7455r;
            if (c3497a != null) {
                oVar.f7771i0 = c3497a;
            }
            if (C0998h.t2(c1017q0.b.f6870E)) {
                oVar.f7753W = c1017q0.b();
            }
            boolean z7 = c1017q0.f7450m;
            boolean z10 = z7 && c1017q0.f7451n == 1;
            Size size = c1017q0.f7486u;
            N n5 = new N();
            n5.b = size;
            n5.f6805a = new W0(c1017q0.f7443f, z7, z10, false, c1017q0.f7455r);
            n5.f6806c = c1017q0.f7457t;
            P9.o oVarOnCaptureStart = iVar.onCaptureStart(oVar, n5);
            if (oVarOnCaptureStart == null) {
                Log.w(str2, "onCaptureStarted: null task data", new Object[0]);
                return;
            }
            oVarOnCaptureStart.f7758a0 = c1017q0.f7489x;
            oVarOnCaptureStart.L = c1017q0.f7510R ? c1017q0.f7509Q : v9.d.b;
            oVarOnCaptureStart.f7732A = c1017q0.f7503J;
            oVarOnCaptureStart.f7745O = c1017q0.f7502I;
            Z z11 = c1017q0.b;
            Size sizeF = z11.f6871F.f6521a.f6712n;
            if (sizeF == null) {
                C0996g c0996g = z11.f6870E;
                List<Size> listB0 = c0996g.b0(32, c0996g.b);
                e0.q qVarF = Z.a.f();
                sizeF = C0649x3.f(qVarF.B(qVarF.f21573r), listB0);
                Log.w(str2, C0644w3.j("onCaptureStarted, sensor raw size is null then get it again, size: ", sizeF), new Object[0]);
            }
            if (C3232c.c(c1017q0.f7503J) || C3232c.b(c1017q0.f7503J)) {
                int width = sizeF.getWidth();
                int height = sizeF.getHeight();
                oVarOnCaptureStart.f7748R = width;
                oVarOnCaptureStart.f7749S = height;
                oVarOnCaptureStart.f7750T = C0998h.d(c1017q0.b.f6870E);
                oVarOnCaptureStart.f7751U = c1017q0.b.f6871F.f6521a.f6658b0;
            } else if (20 == c1017q0.f7503J) {
                int width2 = sizeF.getWidth();
                int height2 = sizeF.getHeight();
                oVarOnCaptureStart.f7748R = width2;
                oVarOnCaptureStart.f7749S = height2;
            }
            P9.p pVar = oVarOnCaptureStart.f7788r;
            if (pVar != null && ((i10 = c1017q0.f7503J) == 1 || C3232c.b(i10) || c1017q0.f7503J == 20 || oVarOnCaptureStart.f7745O)) {
                if (oVarOnCaptureStart.f7745O) {
                    oVarOnCaptureStart.f7775k0 = c1017q0.f7516X;
                }
                v9.f fVar = pVar.f7815M;
                if (fVar != null) {
                    fVar.f29199F = c1017q0.f7503J != 25;
                    fVar.f29198E = c1017q0.f7504K;
                }
            }
            b.c.f12763a.a().n(oVarOnCaptureStart);
        }
    }
}
