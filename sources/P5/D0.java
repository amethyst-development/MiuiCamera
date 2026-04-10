package P5;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import androidx.annotation.NonNull;
import com.android.camera.log.Log;

/* JADX INFO: loaded from: classes2.dex */
public final class D0 extends CameraCaptureSession.CaptureCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ E0 f6516a;

    public D0(E0 e02) {
        this.f6516a = e02;
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureCompleted(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull CaptureRequest captureRequest, @NonNull TotalCaptureResult totalCaptureResult) {
        Log.d(this.f6516a.f7441a, "onCaptureCompleted: " + totalCaptureResult.getFrameNumber(), new Object[0]);
        L3.l.g().c("recording_capture");
    }
}
