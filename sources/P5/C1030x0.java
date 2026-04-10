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
import b0.C1293d0;
import com.android.camera.b;
import com.android.camera.effect.EffectController;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogC;
import com.android.camera.log.LogK;
import com.xiaomi.protocol.ICustomCaptureResult;
import f0.C2292E;
import java.util.Arrays;
import java.util.Map;
import r9.C3230a;
import v9.C3497a;
import w7.C3593b;

/* JADX INFO: renamed from: P5.x0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1030x0 extends CameraCaptureSession.CaptureCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1032y0 f7564a;

    public C1030x0(C1032y0 c1032y0) {
        this.f7564a = c1032y0;
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureCompleted(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull CaptureRequest captureRequest, @NonNull TotalCaptureResult totalCaptureResult) {
        CaptureResult captureResult;
        CaptureResult captureResult2;
        super.onCaptureCompleted(cameraCaptureSession, captureRequest, totalCaptureResult);
        LogK.i(this.f7564a.f7441a, "onCaptureCompleted: frameNumber=" + totalCaptureResult.getFrameNumber());
        C1032y0 c1032y0 = this.f7564a;
        c1032y0.f7454q = c1032y0.f7453p;
        this.f7564a.l(totalCaptureResult, false);
        C1032y0 c1032y02 = this.f7564a;
        c1032y02.b.z2(c1032y02, true);
        ICustomCaptureResult iCustomCaptureResultA = C3230a.a(totalCaptureResult, this.f7564a.f7489x);
        Map<String, CaptureResult> physicalCameraResults = totalCaptureResult.getPhysicalCameraResults();
        if (physicalCameraResults != null) {
            int i10 = this.f7564a.f7571G;
            if (i10 != -1 && (captureResult2 = physicalCameraResults.get(String.valueOf(i10))) != null) {
                iCustomCaptureResultA.setMainPhysicalResult(C3230a.b(captureResult2));
            }
            int i11 = this.f7564a.f7572H;
            if (i11 != -1 && (captureResult = physicalCameraResults.get(String.valueOf(i11))) != null) {
                iCustomCaptureResultA.setSubPhysicalResult(C3230a.b(captureResult));
            }
        }
        try {
            this.f7564a.b.f6871F.f6521a.getClass();
            d6.K.f(iCustomCaptureResultA.getResults(), d6.s.f21310W2, null);
        } catch (Exception unused) {
            Log.w(this.f7564a.f7441a, "metadata set dxo_asd_scene fail!", new Object[0]);
        }
        b.C0201b c0201bA = b.c.f12763a.a();
        if (c0201bA != null) {
            c0201bA.l(iCustomCaptureResultA, true);
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    @JacocoForceIgnore
    public final void onCaptureFailed(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull CaptureRequest captureRequest, @NonNull CaptureFailure captureFailure) {
        super.onCaptureFailed(cameraCaptureSession, captureRequest, captureFailure);
        C1032y0 c1032y0 = this.f7564a;
        LogK.e(c1032y0.f7441a, "onCaptureFailed: reason=" + captureFailure.getReason() + " timestamp=" + c1032y0.f7491z + " frameNumber=" + captureFailure.getFrameNumber());
        c1032y0.b.z2(c1032y0, false);
        if (c1032y0.f7491z != -1) {
            b.c.f12763a.a().m(captureFailure.getReason(), c1032y0.f7491z);
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureProgressed(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull CaptureRequest captureRequest, @NonNull CaptureResult captureResult) {
        super.onCaptureProgressed(cameraCaptureSession, captureRequest, captureResult);
        C1032y0 c1032y0 = this.f7564a;
        LogK.v(c1032y0.f7441a, "onCaptureProgressed");
        AbstractC0984a.i iVar = c1032y0.f7444g;
        if (c1032y0.t(captureResult) && iVar != null) {
            iVar.onMtkNotifyNextCaptureReady();
        }
        c1032y0.l(captureResult, false);
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    @JacocoForceIgnore
    public final void onCaptureSequenceAborted(@NonNull CameraCaptureSession cameraCaptureSession, int i10) {
        super.onCaptureSequenceAborted(cameraCaptureSession, i10);
        C1032y0 c1032y0 = this.f7564a;
        LogK.e(c1032y0.f7441a, "onCaptureSequenceAborted: sequenceId = " + i10);
        c1032y0.b.z2(c1032y0, false);
        c1032y0.v();
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0103  */
    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onCaptureStarted(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull CaptureRequest captureRequest, long j10, long j11) {
        boolean z4;
        int i10;
        super.onCaptureStarted(cameraCaptureSession, captureRequest, j10, j11);
        C1032y0 c1032y0 = this.f7564a;
        String str = c1032y0.f7441a;
        StringBuilder sbC = C0589l2.c(j10, "onCaptureStarted: timestamp=", " frameNumber=");
        sbC.append(j11);
        LogK.i(str, sbC.toString());
        c1032y0.f7491z = j10;
        AbstractC0984a.i iVar = c1032y0.f7444g;
        String str2 = c1032y0.f7441a;
        if (iVar == null) {
            LogK.w(str2, "onCaptureStarted: null picture callback");
            return;
        }
        iVar.onAllHalFrameReceived();
        Z z7 = c1032y0.b;
        int i11 = z7.f6950a;
        H h10 = z7.f6871F.f6521a;
        P9.o oVar = new P9.o(c1032y0.f7449l, j10, h10.f6650Z0, i11, h10.f6635V0);
        C3497a c3497a = c1032y0.f7455r;
        if (c3497a != null) {
            oVar.f7771i0 = c3497a;
        }
        oVar.f7791s0 = Eg.E0.e();
        oVar.l(EffectController.q().c());
        oVar.m(EffectController.q().w());
        if (C0998h.t2(c1032y0.b.f6870E)) {
            oVar.f7753W = c1032y0.b();
        }
        oVar.f7761c0 = com.android.camera.data.data.v.t();
        C2292E c2292e = (C2292E) Z.a.i().v(C2292E.class);
        if (c2292e.f21757f) {
            oVar.f7785p0 = c2292e.b;
            LogC.v(str2, "onCaptureStarted setDefaultFNumbersList " + Arrays.toString(c2292e.b), new Object[0]);
        }
        oVar.f7770i = c1032y0.f7488w;
        boolean z10 = c1032y0.f7450m;
        boolean z11 = z10 && ((i10 = c1032y0.f7451n) == 1 || i10 == 2);
        Size size = c1032y0.f7486u;
        N n5 = new N();
        n5.b = size;
        n5.f6805a = new W0(c1032y0.f7443f, z10, z11, false, c1032y0.f7455r);
        n5.f6806c = c1032y0.f7457t;
        P9.o oVarOnCaptureStart = iVar.onCaptureStart(oVar, n5);
        Boolean bool = (Boolean) d6.K.i(captureRequest, d6.s.f21451y, d6.K.f20871a);
        if (oVarOnCaptureStart == null) {
            LogK.w(str2, "onCaptureStarted: null task data");
            return;
        }
        oVarOnCaptureStart.f7758a0 = c1032y0.f7489x;
        oVarOnCaptureStart.L = c1032y0.f7569E ? c1032y0.f7568D : v9.d.b;
        oVarOnCaptureStart.f7732A = c1032y0.f7566B;
        if (!c1032y0.b.f6871F.f6521a.f6729q1 || !Z.a.f().I()) {
            boolean z12 = com.android.camera.module.L.f15593a == 175 || ((C1293d0) Z.a.a().v(C1293d0.class)).v();
            boolean z13 = C3593b.f29847h;
            z4 = C3593b.C0436b.f29857a.e.p() && z12 && Z.a.f().I();
        }
        oVarOnCaptureStart.f7762d0 = z4;
        oVarOnCaptureStart.f7733B = 1;
        if (bool == null || !bool.booleanValue()) {
            oVarOnCaptureStart.f7802y = false;
        } else {
            LogK.v(str2, "onCaptureStarted, set HWMFNRProcessing is true");
            oVarOnCaptureStart.f7802y = true;
        }
        if (c1032y0.f7567C && C0998h.G2(c1032y0.b.f6870E)) {
            oVarOnCaptureStart.f7773j0 = true;
        }
        com.android.camera.b bVar = b.c.f12763a;
        if (bVar.a() != null) {
            bVar.a().n(oVarOnCaptureStart);
        }
    }
}
