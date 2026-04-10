package P5;

import A.C0644w3;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import androidx.annotation.NonNull;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import w7.C3593b;

/* JADX INFO: renamed from: P5.j0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1003j0 extends CameraCaptureSession.CaptureCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1005k0 f7459a;

    public C1003j0(C1005k0 c1005k0) {
        this.f7459a = c1005k0;
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureCompleted(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull CaptureRequest captureRequest, @NonNull TotalCaptureResult totalCaptureResult) {
        C1005k0 c1005k0 = this.f7459a;
        c1005k0.f7466w = totalCaptureResult;
        boolean z4 = C3593b.f29847h;
        if (!C3593b.C0436b.f29857a.F0() || c1005k0.f7469z <= 0) {
            return;
        }
        if (!c1005k0.b.f6871F.f6521a.f6648Y1) {
            c1005k0.m();
            return;
        }
        c1005k0.f7465v = c1005k0.f7464u;
        Log.d(c1005k0.f7441a, "onCaptureCompleted:  latestSequenceId: " + c1005k0.f7465v, new Object[0]);
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    @JacocoForceIgnore
    public final void onCaptureFailed(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull CaptureRequest captureRequest, @NonNull CaptureFailure captureFailure) {
        super.onCaptureFailed(cameraCaptureSession, captureRequest, captureFailure);
        C1005k0 c1005k0 = this.f7459a;
        c1005k0.p(-1, false);
        Log.e(c1005k0.f7441a, "onCaptureFailed: " + captureFailure.getReason() + " frameNumber=" + captureFailure.getFrameNumber(), new Object[0]);
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    @JacocoForceIgnore
    public final void onCaptureSequenceAborted(@NonNull CameraCaptureSession cameraCaptureSession, int i10) {
        super.onCaptureSequenceAborted(cameraCaptureSession, i10);
        C1005k0 c1005k0 = this.f7459a;
        Log.w(c1005k0.f7441a, C0644w3.i("onCaptureSequenceAborted: ", i10), new Object[0]);
        if (c1005k0.f7465v == i10) {
            c1005k0.p(i10, false);
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureSequenceCompleted(@NonNull CameraCaptureSession cameraCaptureSession, int i10, long j10) {
        C1005k0 c1005k0 = this.f7459a;
        String str = c1005k0.f7441a;
        StringBuilder sbG = Mf.f.g(i10, "onCaptureSequenceCompleted: sequenceId=", " latestSequenceId = ");
        sbG.append(c1005k0.f7465v);
        sbG.append(" frameNumber=");
        sbG.append(j10);
        Log.d(str, sbG.toString(), new Object[0]);
        if (c1005k0.f7465v == i10) {
            boolean z4 = C3593b.f29847h;
            if (!C3593b.C0436b.f29857a.F0() || c1005k0.f7462B >= c1005k0.f7461A) {
                c1005k0.p(i10, true);
            } else {
                Log.d(c1005k0.f7441a, "onCaptureSequenceCompleted: [cshot] need wait for last img.", new Object[0]);
                c1005k0.f7463C = true;
            }
        }
    }
}
