package P5;

import A.C0589l2;
import A.C0594m2;
import A.C0644w3;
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
import com.xiaomi.camera.imagecodec.ImagePool;
import java.util.concurrent.ConcurrentHashMap;
import r9.C3230a;

/* JADX INFO: renamed from: P5.r0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1018r0 extends CameraCaptureSession.CaptureCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap<Long, Long> f7527a = new ConcurrentHashMap<>();
    public boolean b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1020s0 f7528c;

    public C1018r0(C1020s0 c1020s0) {
        this.f7528c = c1020s0;
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureCompleted(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull CaptureRequest captureRequest, @NonNull TotalCaptureResult totalCaptureResult) {
        super.onCaptureCompleted(cameraCaptureSession, captureRequest, totalCaptureResult);
        C1020s0 c1020s0 = this.f7528c;
        Log.d(c1020s0.f7441a, "onCaptureCompleted: frameNumber=" + totalCaptureResult.getFrameNumber(), new Object[0]);
        c1020s0.f7531B = totalCaptureResult;
        this.f7527a.remove(Long.valueOf(totalCaptureResult.getFrameNumber()));
        b.c.f12763a.a().l(C3230a.a(c1020s0.f7531B, c1020s0.f7489x), true);
        if (C0998h.r2(c1020s0.b.f6870E) && this.b) {
            return;
        }
        if (!c1020s0.b.f6871F.f6521a.f6648Y1) {
            c1020s0.m();
            return;
        }
        c1020s0.f7534E = c1020s0.f7533D;
        Log.d(c1020s0.f7441a, "onCaptureCompleted: latestSequenceId: " + c1020s0.f7534E, new Object[0]);
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    @JacocoForceIgnore
    public final void onCaptureFailed(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull CaptureRequest captureRequest, @NonNull CaptureFailure captureFailure) {
        super.onCaptureFailed(cameraCaptureSession, captureRequest, captureFailure);
        long frameNumber = captureFailure.getFrameNumber();
        Long lRemove = this.f7527a.remove(Long.valueOf(frameNumber));
        long jLongValue = lRemove == null ? -1L : lRemove.longValue();
        C1020s0 c1020s0 = this.f7528c;
        String str = c1020s0.f7441a;
        StringBuilder sb2 = new StringBuilder("onCaptureFailed: reason=");
        sb2.append(captureFailure.getReason());
        sb2.append(" timestamp=");
        sb2.append(jLongValue);
        Log.e(str, C0594m2.c(frameNumber, " frameNumber=", sb2), new Object[0]);
        if (jLongValue != -1) {
            b.c.f12763a.a().m(captureFailure.getReason(), jLongValue);
        }
        C1020s0.w(c1020s0, false, -1);
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureProgressed(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull CaptureRequest captureRequest, @NonNull CaptureResult captureResult) {
        super.onCaptureProgressed(cameraCaptureSession, captureRequest, captureResult);
        C1020s0 c1020s0 = this.f7528c;
        Log.d(c1020s0.f7441a, "onCaptureProgressed: frameNumber=" + captureResult.getFrameNumber(), new Object[0]);
        if (C0998h.r2(c1020s0.b.f6870E) && M.k(captureResult)) {
            this.b = true;
            if (!c1020s0.b.f6871F.f6521a.f6648Y1) {
                c1020s0.m();
                return;
            }
            c1020s0.f7534E = c1020s0.f7533D;
            Log.d(c1020s0.f7441a, "onCaptureProgressed:  latestSequenceId: " + c1020s0.f7534E, new Object[0]);
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    @JacocoForceIgnore
    public final void onCaptureSequenceAborted(@NonNull CameraCaptureSession cameraCaptureSession, int i10) {
        super.onCaptureSequenceAborted(cameraCaptureSession, i10);
        C1020s0 c1020s0 = this.f7528c;
        Log.w(c1020s0.f7441a, C0644w3.i("onCaptureSequenceAborted: sequenceId=", i10), new Object[0]);
        this.f7527a.clear();
        C1020s0.w(c1020s0, false, i10);
        ImagePool.getInstance().trimPoolBuffer();
        ImagePool.getHalPoolInstance().trimPoolBuffer();
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureSequenceCompleted(@NonNull CameraCaptureSession cameraCaptureSession, int i10, long j10) {
        C1020s0 c1020s0 = this.f7528c;
        String str = c1020s0.f7441a;
        StringBuilder sbG = Mf.f.g(i10, "onCaptureSequenceCompleted: sequenceId=", " latestSequenceId= ");
        sbG.append(c1020s0.f7534E);
        sbG.append(" frameNumber=");
        sbG.append(j10);
        Log.d(str, sbG.toString(), new Object[0]);
        this.f7527a.clear();
        if (c1020s0.f7534E == i10) {
            b.c.f12763a.a().o();
            C1020s0.w(c1020s0, true, i10);
            ImagePool.getInstance().trimPoolBuffer();
            ImagePool.getHalPoolInstance().trimPoolBuffer();
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureStarted(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull CaptureRequest captureRequest, long j10, long j11) {
        super.onCaptureStarted(cameraCaptureSession, captureRequest, j10, j11);
        C1020s0 c1020s0 = this.f7528c;
        String str = c1020s0.f7441a;
        StringBuilder sbC = C0589l2.c(j10, "onCaptureStarted: timestamp=", " frameNumber=");
        sbC.append(j11);
        Log.d(str, sbC.toString(), new Object[0]);
        this.f7527a.put(Long.valueOf(j11), Long.valueOf(j10));
        int i10 = C1020s0.f7530J;
        AbstractC0984a.i iVar = c1020s0.f7444g;
        String str2 = c1020s0.f7441a;
        if (iVar != null) {
            Z z4 = c1020s0.b;
            P9.o oVar = new P9.o(z4.f6950a, z4.f6871F.f6521a.f6635V0, null, j10);
            Size size = c1020s0.f7486u;
            N n5 = new N();
            n5.b = size;
            n5.f6805a = new W0(c1020s0.f7443f, false, false, false, null);
            n5.f6806c = c1020s0.f7457t;
            oVar.f7791s0 = Eg.E0.e();
            oVar.l(EffectController.q().c());
            oVar.m(EffectController.q().w());
            P9.o oVarOnCaptureStart = iVar.onCaptureStart(oVar, n5);
            if (oVarOnCaptureStart != null) {
                oVarOnCaptureStart.f7758a0 = c1020s0.f7489x;
                oVarOnCaptureStart.L = c1020s0.f7537H;
                oVarOnCaptureStart.f7732A = 4;
                oVarOnCaptureStart.f7733B = 1;
                if (c1020s0.f7490y) {
                    c1020s0.f7490y = false;
                }
                b.c.f12763a.a().n(oVarOnCaptureStart);
            } else {
                Log.w(str2, "onCaptureStarted: null task data", new Object[0]);
            }
        } else {
            Log.w(str2, "onCaptureStarted: null picture callback", new Object[0]);
        }
        L3.l.g().m("algo_device_multi_capture_" + j10);
    }
}
