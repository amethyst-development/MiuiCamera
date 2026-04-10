package P5;

import A.B2;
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
import java.util.Locale;
import java.util.Map;
import r9.C3230a;
import v9.C3497a;

/* JADX INFO: renamed from: P5.t0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1022t0 extends CameraCaptureSession.CaptureCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1024u0 f7540a;

    public C1022t0(C1024u0 c1024u0) {
        this.f7540a = c1024u0;
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureBufferLost(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull CaptureRequest captureRequest, @NonNull Surface surface, long j10) {
        super.onCaptureBufferLost(cameraCaptureSession, captureRequest, surface, j10);
        C1024u0 c1024u0 = this.f7540a;
        Log.w(c1024u0.f7441a, "onCaptureBufferLost: frameNumber=" + j10 + ",target = " + surface + ", firstTimestamp = " + c1024u0.f7491z, new Object[0]);
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureCompleted(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull CaptureRequest captureRequest, @NonNull TotalCaptureResult totalCaptureResult) {
        int i10;
        AbstractC0984a.i iVar;
        C0996g c0996g;
        int i11;
        CaptureResult captureResult;
        C1024u0 c1024u0 = this.f7540a;
        c1024u0.f7545E++;
        c1024u0.l(totalCaptureResult, false);
        String str = c1024u0.f7441a;
        Log.d(str, "onCaptureCompleted: " + c1024u0.f7545E + "/" + c1024u0.f7544D, new Object[0]);
        ICustomCaptureResult iCustomCaptureResultA = C3230a.a(totalCaptureResult, c1024u0.f7489x);
        Map<String, CaptureResult> physicalCameraResults = totalCaptureResult.getPhysicalCameraResults();
        if (physicalCameraResults != null && (i11 = c1024u0.f7553N) != -1 && (captureResult = physicalCameraResults.get(String.valueOf(i11))) != null) {
            iCustomCaptureResultA.setMainPhysicalResult(C3230a.b(captureResult));
        }
        boolean z4 = c1024u0.f7545E == 1;
        if (z4 && c1024u0.f7554O != null && (c0996g = c1024u0.b.f6870E) != null) {
            d6.J<CaptureResult.Key<Size>> j10 = d6.I.f20721H1;
            if (c0996g.B0(j10.b())) {
                Size size = (Size) d6.K.j(totalCaptureResult, j10, 47806);
                Log.d(str, C0644w3.j("onCaptureCompleted: rawSize = ", size), new Object[0]);
                if (size != null && size.getWidth() != c1024u0.f7554O.f7748R && size.getHeight() != c1024u0.f7554O.f7749S) {
                    Locale locale = Locale.ENGLISH;
                    Log.d(str, B2.e(size.getWidth(), size.getHeight(), "onCaptureCompleted: override raw size: ", "x"), new Object[0]);
                    P9.o oVar = c1024u0.f7554O;
                    int width = size.getWidth();
                    int height = size.getHeight();
                    oVar.f7748R = width;
                    oVar.f7749S = height;
                }
            }
        }
        b.c.f12763a.a().l(iCustomCaptureResultA, z4);
        int i12 = c1024u0.f7544D;
        if (i12 == c1024u0.f7545E) {
            boolean z7 = c1024u0.f7450m;
            if (z7 && i12 > 1 && (i10 = c1024u0.f7451n) == 2 && (iVar = c1024u0.f7444g) != null) {
                iVar.onCaptureShutter(new W0(c1024u0.f7443f, z7, i10 == 2, false, c1024u0.f7455r));
            }
            c1024u0.b.z2(c1024u0, true);
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    @JacocoForceIgnore
    public final void onCaptureFailed(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull CaptureRequest captureRequest, @NonNull CaptureFailure captureFailure) {
        C1024u0 c1024u0 = this.f7540a;
        Log.e(c1024u0.f7441a, "onCaptureFailed: reason=" + captureFailure.getReason() + " firstFrameTimestamp=" + c1024u0.f7491z + " failedFrameNumber=" + captureFailure.getFrameNumber(), new Object[0]);
        c1024u0.b.z2(c1024u0, false);
        if (c1024u0.f7491z != -1) {
            b.c.f12763a.a().m(captureFailure.getReason(), c1024u0.f7491z);
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureProgressed(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull CaptureRequest captureRequest, @NonNull CaptureResult captureResult) {
        super.onCaptureProgressed(cameraCaptureSession, captureRequest, captureResult);
        C1024u0 c1024u0 = this.f7540a;
        c1024u0.l(captureResult, false);
        Log.d(c1024u0.f7441a, "onCaptureProgressed: frameNumber=" + captureResult.getFrameNumber(), new Object[0]);
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    @JacocoForceIgnore
    public final void onCaptureSequenceAborted(@NonNull CameraCaptureSession cameraCaptureSession, int i10) {
        C1024u0 c1024u0 = this.f7540a;
        Log.w(c1024u0.f7441a, C0644w3.i("onCaptureSequenceAborted: sequenceId = ", i10), new Object[0]);
        c1024u0.b.z2(c1024u0, false);
        c1024u0.v();
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureSequenceCompleted(@NonNull CameraCaptureSession cameraCaptureSession, int i10, long j10) {
        super.onCaptureSequenceCompleted(cameraCaptureSession, i10, j10);
        Log.d(this.f7540a.f7441a, "onCaptureSequenceCompleted: sequenceId=" + i10 + " frameNumber=" + j10, new Object[0]);
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureStarted(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull CaptureRequest captureRequest, long j10, long j11) {
        C1024u0 c1024u0 = this.f7540a;
        String str = c1024u0.f7441a;
        StringBuilder sbC = C0589l2.c(j10, "onCaptureStarted: timestamp=", " frameNumber=");
        sbC.append(j11);
        sbC.append(" isFirst=");
        sbC.append(c1024u0.f7490y);
        boolean z4 = false;
        Log.d(str, sbC.toString(), new Object[0]);
        c1024u0.f7546F++;
        super.onCaptureStarted(cameraCaptureSession, captureRequest, j10, j11);
        AbstractC0984a.i iVar = c1024u0.f7444g;
        if (c1024u0.f7546F == c1024u0.f7544D && iVar != null) {
            iVar.onAllHalFrameReceived();
        }
        if (c1024u0.f7490y) {
            c1024u0.f7490y = false;
            c1024u0.f7491z = j10;
            String str2 = c1024u0.f7441a;
            if (iVar == null) {
                Log.w(str2, "onCaptureStarted: null picture callback", new Object[0]);
                return;
            }
            Z z7 = c1024u0.b;
            int i10 = z7.f6950a;
            H h10 = z7.f6871F.f6521a;
            P9.o oVar = new P9.o(c1024u0.f7449l, j10, h10.f6650Z0, i10, h10.f6635V0);
            C3497a c3497a = c1024u0.f7455r;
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
            Size size = c1024u0.f7486u;
            N n5 = new N();
            n5.b = size;
            n5.f6806c = 0;
            boolean z10 = c1024u0.f7450m;
            n5.f6805a = new W0(false, z10, z10 && c1024u0.f7451n == 1, false, c1024u0.f7455r);
            n5.f6806c = c1024u0.f7457t;
            P9.o oVarOnCaptureStart = iVar.onCaptureStart(oVar, n5);
            if (oVarOnCaptureStart == null) {
                Log.w(str2, "onCaptureStarted: null task data", new Object[0]);
                return;
            }
            oVarOnCaptureStart.f7758a0 = c1024u0.f7489x;
            oVarOnCaptureStart.f7733B = c1024u0.f7544D;
            oVarOnCaptureStart.f7732A = c1024u0.f7549I;
            if (c1024u0.b.f6871F.f6521a.f6729q1 && Z.a.f().I()) {
                z4 = true;
            }
            oVarOnCaptureStart.f7762d0 = z4;
            int width = c1024u0.f7552M.getWidth();
            int height = c1024u0.f7552M.getHeight();
            oVarOnCaptureStart.f7748R = width;
            oVarOnCaptureStart.f7749S = height;
            b.c.f12763a.a().n(oVarOnCaptureStart);
            c1024u0.f7554O = oVarOnCaptureStart;
        }
    }
}
