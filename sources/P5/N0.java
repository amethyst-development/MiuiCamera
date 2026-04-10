package P5;

import A.C0589l2;
import A.C0644w3;
import P5.AbstractC0984a;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.util.Size;
import androidx.annotation.NonNull;
import com.android.camera.effect.EffectController;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogK;
import com.xiaomi.camera.imagecodec.ImagePool;
import com.xiaomi.camera.mivi.MIVICaptureManager;
import com.xiaomi.camera.mivi.mtk.OfflineImageDataZipper;

/* JADX INFO: loaded from: classes2.dex */
public final class N0 extends CameraCaptureSession.CaptureCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ O0 f6807a;

    public class a implements MIVICaptureManager.JpegListener {
        public a() {
        }

        @Override // com.xiaomi.camera.mivi.MIVICaptureManager.JpegListener
        public final void onDataReady(long j10) {
        }

        @Override // com.xiaomi.camera.mivi.MIVICaptureManager.JpegListener
        public final void onImageReceived(P9.o oVar, byte[] bArr, String str) {
            N0.this.f6807a.L(oVar);
        }
    }

    public N0(O0 o02) {
        this.f6807a = o02;
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureCompleted(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull CaptureRequest captureRequest, @NonNull TotalCaptureResult totalCaptureResult) {
        super.onCaptureCompleted(cameraCaptureSession, captureRequest, totalCaptureResult);
        long jLongValue = ((Long) totalCaptureResult.get(TotalCaptureResult.SENSOR_TIMESTAMP)).longValue();
        O0 o02 = this.f6807a;
        LogK.i(o02.f7441a, "onCaptureCompleted: frameNumber=" + totalCaptureResult.getFrameNumber() + " timestamp= " + jLongValue);
        o02.b.z2(o02, true);
        if (o02.f6828V) {
            return;
        }
        OfflineImageDataZipper.getInstance().join(totalCaptureResult, jLongValue, o02.f6785G, totalCaptureResult.getFrameNumber(), false);
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    @JacocoForceIgnore
    public final void onCaptureFailed(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull CaptureRequest captureRequest, @NonNull CaptureFailure captureFailure) {
        super.onCaptureFailed(cameraCaptureSession, captureRequest, captureFailure);
        long frameNumber = captureFailure.getFrameNumber();
        O0 o02 = this.f6807a;
        Log.e(o02.f7441a, "onCaptureFailed: reason=" + captureFailure.getReason() + " frameNumber=" + frameNumber, new Object[0]);
        O0.J(o02, false, -1);
        ImagePool.getInstance().trimPoolBuffer();
        ImagePool.getHalPoolInstance().trimPoolBuffer();
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureProgressed(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull CaptureRequest captureRequest, @NonNull CaptureResult captureResult) {
        super.onCaptureProgressed(cameraCaptureSession, captureRequest, captureResult);
        Log.d(this.f6807a.f7441a, "onCaptureProgressed: frameNumber: " + captureResult.getFrameNumber(), new Object[0]);
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    @JacocoForceIgnore
    public final void onCaptureSequenceAborted(@NonNull CameraCaptureSession cameraCaptureSession, int i10) {
        super.onCaptureSequenceAborted(cameraCaptureSession, i10);
        O0 o02 = this.f6807a;
        Log.w(o02.f7441a, C0644w3.i("onCaptureSequenceAborted: sequenceId: ", i10), new Object[0]);
        O0.J(o02, false, i10);
        ImagePool.getInstance().trimPoolBuffer();
        ImagePool.getHalPoolInstance().trimPoolBuffer();
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureSequenceCompleted(@NonNull CameraCaptureSession cameraCaptureSession, int i10, long j10) {
        O0 o02 = this.f6807a;
        Log.d(o02.f7441a, "onCaptureSequenceCompleted: sequenceId: " + i10 + ", frameNumber: " + j10, new Object[0]);
        O0.J(o02, true, i10);
        ImagePool.getInstance().trimPoolBuffer();
        ImagePool.getHalPoolInstance().trimPoolBuffer();
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureStarted(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull CaptureRequest captureRequest, long j10, long j11) {
        super.onCaptureStarted(cameraCaptureSession, captureRequest, j10, j11);
        O0 o02 = this.f6807a;
        String str = o02.f7441a;
        StringBuilder sbC = C0589l2.c(j10, "onCaptureStarted: timestamp: ", ", frameNumber: ");
        sbC.append(j11);
        LogK.d(str, sbC.toString());
        AbstractC0984a.i iVar = o02.f7444g;
        if (iVar == null) {
            Log.w(o02.f7441a, "onCaptureStarted: null callback", new Object[0]);
            return;
        }
        Z z4 = o02.b;
        P9.o oVar = new P9.o(z4.f6950a, z4.f6871F.f6521a.f6635V0, null, j10);
        Size size = o02.b.f6871F.f6521a.f6688i;
        N n5 = new N();
        n5.b = size;
        n5.f6805a = new W0(o02.f7443f, false, false, false, null);
        n5.f6806c = o02.f7457t;
        oVar.f7791s0 = Eg.E0.e();
        oVar.l(EffectController.q().c());
        oVar.m(EffectController.q().w());
        P9.o oVarOnCaptureStart = iVar.onCaptureStart(oVar, n5);
        String str2 = oVarOnCaptureStart.f7786q;
        String strSubstring = str2 != null ? str2.substring(str2.lastIndexOf("/") + 1) : null;
        o02.f6785G = strSubstring;
        oVarOnCaptureStart.f7759b0 = j11;
        oVarOnCaptureStart.f7753W = strSubstring;
        if (oVar.f7738G) {
            MIVICaptureManager.addJpegListener(null, j11, strSubstring);
        } else {
            oVarOnCaptureStart.f7732A = 4;
            oVarOnCaptureStart.f7760c = 103;
            oVarOnCaptureStart.f7733B = 1;
            if (!o02.f6828V) {
                MIVICaptureManager.addJpegListener(new a(), j11, strSubstring);
            }
            if (o02.f6828V) {
                OfflineImageDataZipper.getInstance().putParallelTaskData(j10, oVarOnCaptureStart);
            }
        }
        if (o02.f6828V) {
            return;
        }
        OfflineImageDataZipper.getInstance().putParallelTaskData(j10, oVarOnCaptureStart);
    }
}
