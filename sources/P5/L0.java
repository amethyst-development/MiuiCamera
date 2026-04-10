package P5;

import A.C0589l2;
import P5.AbstractC0984a;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import androidx.annotation.NonNull;
import com.android.camera.log.Log;
import com.android.camera.log.LogK;
import com.xiaomi.camera.mivi.MIVICaptureManager;
import com.xiaomi.camera.mivi.mtk.OfflineImageDataZipper;

/* JADX INFO: loaded from: classes2.dex */
public final class L0 extends CameraCaptureSession.CaptureCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ M0 f6803a;

    public L0(M0 m02) {
        this.f6803a = m02;
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureCompleted(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull CaptureRequest captureRequest, @NonNull TotalCaptureResult totalCaptureResult) {
        this.f6803a.f6788J = totalCaptureResult;
        long jLongValue = ((Long) totalCaptureResult.get(TotalCaptureResult.SENSOR_TIMESTAMP)).longValue();
        LogK.i(this.f6803a.f7441a, "onCaptureCompleted: frameNumber=" + totalCaptureResult.getFrameNumber() + " timestamp= " + jLongValue);
        M0 m02 = this.f6803a;
        m02.I(totalCaptureResult, m02.f6780B);
        OfflineImageDataZipper.getInstance().join(totalCaptureResult, jLongValue, this.f6803a.f6785G, totalCaptureResult.getFrameNumber(), true);
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureFailed(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull CaptureRequest captureRequest, @NonNull CaptureFailure captureFailure) {
        M0 m02 = this.f6803a;
        LogK.e(m02.f7441a, "onCaptureFailed: reason=" + captureFailure.getReason() + " timestamp=" + m02.f7491z + " frameNumber=" + captureFailure.getFrameNumber());
        OfflineImageDataZipper.getInstance().removeParallelTaskData(m02.f7491z);
        m02.b.z2(m02, false);
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureSequenceAborted(@NonNull CameraCaptureSession cameraCaptureSession, int i10) {
        M0 m02 = this.f6803a;
        LogK.e(m02.f7441a, "onCaptureSequenceAborted: sequenceId = " + i10);
        m02.b.z2(m02, false);
        m02.v();
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureStarted(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull CaptureRequest captureRequest, long j10, long j11) {
        String str = this.f6803a.f7441a;
        StringBuilder sbC = C0589l2.c(j10, "onCaptureStarted: timestamp=", " frameNumber=");
        sbC.append(j11);
        LogK.i(str, sbC.toString());
        M0 m02 = this.f6803a;
        m02.f7491z = j10;
        AbstractC0984a.i iVar = m02.f7444g;
        if (iVar != null) {
            iVar.onCaptureShutter(new W0(m02.f7443f, false, false, false, m02.f7455r));
            this.f6803a.y(1);
            this.f6803a.C();
            this.f6803a.f6780B.e = j10;
            Log.d(this.f6803a.f7441a, "shotType =" + this.f6803a.b.f6871F.f6521a.f6635V0, new Object[0]);
            M0 m03 = this.f6803a;
            if (m03.f7455r != null) {
                m03.f6780B.f7771i0 = this.f6803a.f7455r;
            }
            if (this.f6803a.f6780B != null) {
                this.f6803a.f6780B.f7759b0 = j11;
                P9.o oVar = this.f6803a.f6780B;
                M0 m04 = this.f6803a;
                oVar.f7753W = m04.f6785G;
                m04.f6780B.f7758a0 = this.f6803a.f7489x;
            } else {
                LogK.i(this.f6803a.f7441a, "onCaptureStarted: null task data");
            }
        } else {
            LogK.i(m02.f7441a, "onCaptureStarted: null picture callback");
        }
        OfflineImageDataZipper.getInstance().putParallelTaskData(j10, this.f6803a.f6780B);
        M0 m05 = this.f6803a;
        MIVICaptureManager.addJpegListener(m05.f6794Q, j11, m05.f6785G);
        OfflineImageDataZipper.getInstance().addOfflineImageData(j10, this.f6803a.f6785G, j11);
        this.f6803a.D();
    }
}
