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

/* JADX INFO: renamed from: P5.v0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1026v0 extends CameraCaptureSession.CaptureCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap<Long, Long> f7556a = new ConcurrentHashMap<>();
    public final /* synthetic */ C1028w0 b;

    public C1026v0(C1028w0 c1028w0) {
        this.b = c1028w0;
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureCompleted(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull CaptureRequest captureRequest, @NonNull TotalCaptureResult totalCaptureResult) {
        super.onCaptureCompleted(cameraCaptureSession, captureRequest, totalCaptureResult);
        C1028w0 c1028w0 = this.b;
        Log.d(c1028w0.f7441a, "onCaptureCompleted: frameNumber=" + totalCaptureResult.getFrameNumber(), new Object[0]);
        c1028w0.f7559B = totalCaptureResult;
        this.f7556a.remove(Long.valueOf(totalCaptureResult.getFrameNumber()));
        b.c.f12763a.a().l(C3230a.a(c1028w0.f7559B, c1028w0.f7489x), true);
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    @JacocoForceIgnore
    public final void onCaptureFailed(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull CaptureRequest captureRequest, @NonNull CaptureFailure captureFailure) {
        super.onCaptureFailed(cameraCaptureSession, captureRequest, captureFailure);
        long frameNumber = captureFailure.getFrameNumber();
        Long lRemove = this.f7556a.remove(Long.valueOf(frameNumber));
        long jLongValue = lRemove == null ? -1L : lRemove.longValue();
        C1028w0 c1028w0 = this.b;
        String str = c1028w0.f7441a;
        StringBuilder sb2 = new StringBuilder("onCaptureFailed: reason=");
        sb2.append(captureFailure.getReason());
        sb2.append(" timestamp=");
        sb2.append(jLongValue);
        Log.w(str, C0594m2.c(frameNumber, " frameNumber=", sb2), new Object[0]);
        if (jLongValue != -1) {
            b.c.f12763a.a().m(captureFailure.getReason(), jLongValue);
        }
        C1028w0.w(c1028w0, false, -1);
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureProgressed(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull CaptureRequest captureRequest, @NonNull CaptureResult captureResult) {
        super.onCaptureProgressed(cameraCaptureSession, captureRequest, captureResult);
        Log.d(this.b.f7441a, "onCaptureProgressed: frameNumber=" + captureResult.getFrameNumber(), new Object[0]);
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    @JacocoForceIgnore
    public final void onCaptureSequenceAborted(@NonNull CameraCaptureSession cameraCaptureSession, int i10) {
        super.onCaptureSequenceAborted(cameraCaptureSession, i10);
        C1028w0 c1028w0 = this.b;
        Log.w(c1028w0.f7441a, C0644w3.i("onCaptureSequenceAborted: sequenceId=", i10), new Object[0]);
        this.f7556a.clear();
        C1028w0.w(c1028w0, false, i10);
        ImagePool.getInstance().trimPoolBuffer();
        ImagePool.getHalPoolInstance().trimPoolBuffer();
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureSequenceCompleted(@NonNull CameraCaptureSession cameraCaptureSession, int i10, long j10) {
        C1028w0 c1028w0 = this.b;
        String str = c1028w0.f7441a;
        StringBuilder sb2 = new StringBuilder("onCaptureSequenceCompleted: sequenceId=");
        sb2.append(i10);
        sb2.append(" latestSequenceId= 0 frameNumber=");
        c1028w0.getClass();
        sb2.append(j10);
        Log.d(str, sb2.toString(), new Object[0]);
        this.f7556a.clear();
        b.c.f12763a.a().o();
        C1028w0.w(c1028w0, true, i10);
        ImagePool.getInstance().trimPoolBuffer();
        ImagePool.getHalPoolInstance().trimPoolBuffer();
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureStarted(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull CaptureRequest captureRequest, long j10, long j11) {
        super.onCaptureStarted(cameraCaptureSession, captureRequest, j10, j11);
        C1028w0 c1028w0 = this.b;
        String str = c1028w0.f7441a;
        StringBuilder sbC = C0589l2.c(j10, "onCaptureStarted: timestamp=", " frameNumber=");
        sbC.append(j11);
        Log.d(str, sbC.toString(), new Object[0]);
        this.f7556a.put(Long.valueOf(j11), Long.valueOf(j10));
        int i10 = C1028w0.f7558F;
        AbstractC0984a.i iVar = c1028w0.f7444g;
        String str2 = c1028w0.f7441a;
        if (iVar != null) {
            Z z4 = c1028w0.b;
            P9.o oVar = new P9.o(z4.f6950a, z4.f6871F.f6521a.f6635V0, null, j10);
            Size size = c1028w0.f7486u;
            N n5 = new N();
            n5.b = size;
            n5.f6805a = new W0(c1028w0.f7443f, false, false, false, null);
            n5.f6806c = c1028w0.f7457t;
            oVar.f7791s0 = Eg.E0.e();
            oVar.l(EffectController.q().c());
            oVar.m(EffectController.q().w());
            P9.o oVarOnCaptureStart = iVar.onCaptureStart(oVar, n5);
            if (oVarOnCaptureStart != null) {
                oVarOnCaptureStart.f7758a0 = c1028w0.f7489x;
                oVarOnCaptureStart.L = c1028w0.f7561D;
                oVarOnCaptureStart.f7732A = 4;
                oVarOnCaptureStart.f7733B = 1;
                if (c1028w0.f7490y) {
                    c1028w0.f7490y = false;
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
