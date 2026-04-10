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
public final class P0 extends CameraCaptureSession.CaptureCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Q0 f6830a;

    public P0(Q0 q02) {
        this.f6830a = q02;
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureCompleted(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull CaptureRequest captureRequest, @NonNull TotalCaptureResult totalCaptureResult) {
        long jLongValue = ((Long) totalCaptureResult.get(TotalCaptureResult.SENSOR_TIMESTAMP)).longValue();
        LogK.i(this.f6830a.f7441a, "onCaptureCompleted: frameNumber=" + totalCaptureResult.getFrameNumber() + " timestamp= " + jLongValue);
        Q0 q02 = this.f6830a;
        q02.f6788J = totalCaptureResult;
        q02.I(totalCaptureResult, q02.f6780B);
        this.f6830a.f6780B.f7768h = this.f6830a.f6788J;
        OfflineImageDataZipper.getInstance().join(totalCaptureResult, jLongValue, this.f6830a.f6785G, totalCaptureResult.getFrameNumber(), false);
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureFailed(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull CaptureRequest captureRequest, @NonNull CaptureFailure captureFailure) {
        Q0 q02 = this.f6830a;
        LogK.e(q02.f7441a, "onCaptureFailed: reason=" + captureFailure.getReason() + " timestamp=" + q02.f7491z + " frameNumber=" + captureFailure.getFrameNumber());
        OfflineImageDataZipper.getInstance().removeParallelTaskData(q02.f7491z);
        q02.b.z2(q02, false);
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureSequenceAborted(@NonNull CameraCaptureSession cameraCaptureSession, int i10) {
        Q0 q02 = this.f6830a;
        LogK.e(q02.f7441a, "onCaptureSequenceAborted: sequenceId = " + i10);
        q02.b.z2(q02, false);
        q02.v();
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureStarted(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull CaptureRequest captureRequest, long j10, long j11) {
        String str = this.f6830a.f7441a;
        StringBuilder sbC = C0589l2.c(j10, "onCaptureStarted: timestamp=", " frameNumber=");
        sbC.append(j11);
        LogK.i(str, sbC.toString());
        Q0 q02 = this.f6830a;
        q02.f7491z = j10;
        AbstractC0984a.i iVar = q02.f7444g;
        if (iVar != null) {
            q02.f6780B.e = j10;
            Q0 q03 = this.f6830a;
            if (q03.f7455r != null) {
                q03.f6780B.f7771i0 = this.f6830a.f7455r;
            }
            this.f6830a.y(1);
            this.f6830a.C();
            Q0 q04 = this.f6830a;
            iVar.onCaptureShutter(new W0(q04.f7443f, false, false, false, q04.f7455r));
            if (this.f6830a.f6780B != null) {
                this.f6830a.f6780B.f7759b0 = j11;
                P9.o oVar = this.f6830a.f6780B;
                Q0 q05 = this.f6830a;
                oVar.f7753W = q05.f6785G;
                q05.f6780B.f7758a0 = this.f6830a.f7489x;
            } else {
                Log.w(this.f6830a.f7441a, "onCaptureStarted: null task data", new Object[0]);
            }
        } else {
            Log.w(q02.f7441a, "onCaptureStarted: null picture callback", new Object[0]);
        }
        OfflineImageDataZipper.getInstance().putParallelTaskData(j10, this.f6830a.f6780B);
        Q0 q06 = this.f6830a;
        MIVICaptureManager.addJpegListener(q06.f6794Q, j11, q06.f6785G);
        OfflineImageDataZipper.getInstance().addOfflineImageData(j10, this.f6830a.f6785G, j11);
        this.f6830a.D();
    }
}
