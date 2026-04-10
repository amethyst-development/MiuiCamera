package P5;

import A.C0594m2;
import A3.H2;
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
import com.android.camera.log.LogC;
import com.xiaomi.camera.mivi.MIVICaptureManager;
import com.xiaomi.camera.mivi.qcom.bean.ResultOutputData;
import com.xiaomi.camera.mivi.util.LogPrefixUtil;
import v3.C3477u;
import w7.C3593b;

/* JADX INFO: renamed from: P5.d0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0991d0 extends CameraCaptureSession.CaptureCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0993e0 f7044a;

    /* JADX INFO: renamed from: P5.d0$a */
    public class a implements MIVICaptureManager.FinalPictureListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ P9.o f7045a;

        /* JADX DEBUG: Incorrect args count in method signature: ()V */
        public a(P9.o oVar) {
            this.f7045a = oVar;
        }

        @Override // com.xiaomi.camera.mivi.MIVICaptureManager.FinalPictureListener
        @JacocoForceIgnore
        public final void onCaptureCompleted() {
            LogC.v(C0991d0.this.f7044a.f7441a, "MIVICaptureManager: onCaptureCompleted: ", new Object[0]);
        }

        @Override // com.xiaomi.camera.mivi.MIVICaptureManager.FinalPictureListener
        @JacocoForceIgnore
        public final void onCaptureFailed(String str) {
            C0991d0 c0991d0 = C0991d0.this;
            Log.e(c0991d0.f7044a.f7441a, A.W.h(new StringBuilder(), c0991d0.f7044a.f6983R, "MIVICaptureManager: onCaptureFailed: "), new Object[0]);
        }

        @Override // com.xiaomi.camera.mivi.MIVICaptureManager.FinalPictureListener
        public final void onImageReceived(ResultOutputData resultOutputData) {
            C0993e0 c0993e0 = C0991d0.this.f7044a;
            c0993e0.getClass();
            P9.o oVar = this.f7045a;
            String str = oVar.f7753W;
            String prefix = LogPrefixUtil.getPrefix(str);
            boolean z4 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.r()) {
                AbstractC0984a.i iVar = c0993e0.f7444g;
                if (iVar instanceof C3477u.b) {
                    boolean z7 = oVar.f7734C;
                    C3477u c3477u = C3477u.this;
                    if (c3477u.f29060g != z7) {
                        Log.d("MultiCaptureManager", "setAllPictureReceived allReceived: " + c3477u.f29060g + " - > " + z7 + ", needWait: " + c3477u.f29061h, new Object[0]);
                    }
                    c3477u.f29060g = z7;
                    C3477u.c cVarB = c3477u.b();
                    cVarB.removeMessages(47);
                    if (c3477u.f29060g) {
                        c3477u.f29061h = false;
                    } else {
                        cVarB.sendEmptyMessageDelayed(47, com.google.android.exoplayer2.C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
                    }
                }
            }
            oVar.f7768h = resultOutputData.getCaptureResult();
            c0993e0.Q(resultOutputData, oVar);
            String str2 = c0993e0.f7441a;
            Log.d(str2, prefix + "onImageReceived: mCurrentParallelTaskData timestamp: " + oVar.e, new Object[0]);
            byte[] bArr = resultOutputData.getOutputData()[0].data;
            StringBuilder sbI = H2.i(prefix, "onImageReceived: dataLen: ");
            sbI.append(bArr == null ? "null" : Integer.valueOf(bArr.length));
            sbI.append(", holder: ");
            sbI.append(c0993e0.hashCode());
            Log.d(str2, sbI.toString(), new Object[0]);
            Log.i(str2, LogPrefixUtil.getPrefix("CAPTURE", 16, str) + "oonImageReceived: final image timestamp: " + resultOutputData.getTimestamp(), new Object[0]);
            oVar.j(bArr);
            l4.j jVar = c0993e0.f7445h;
            if (jVar == null) {
                Log.w(str2, androidx.concurrent.futures.a.g(prefix, "notifyResultData: null parallel callback"), new Object[0]);
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            Log.i(str2, LogPrefixUtil.getPrefix("CAPTURE", 17, str) + "onImageReceived: saving ,savePath: " + oVar.f7786q, new Object[0]);
            jVar.p(oVar, oVar.f7768h, null, null, null);
            Log.d(str2, prefix + "mJpegCallbackFinishTime: " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms", new Object[0]);
            MIVICaptureManager.releaseData(resultOutputData);
        }
    }

    public C0991d0(C0993e0 c0993e0) {
        this.f7044a = c0993e0;
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureCompleted(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull CaptureRequest captureRequest, @NonNull TotalCaptureResult totalCaptureResult) {
        super.onCaptureCompleted(cameraCaptureSession, captureRequest, totalCaptureResult);
        C0993e0 c0993e0 = this.f7044a;
        String str = c0993e0.f7441a;
        StringBuilder sb2 = new StringBuilder();
        String str2 = c0993e0.f7048a0;
        c0993e0.getClass();
        sb2.append(LogPrefixUtil.getPrefix("CAPTURE", 3, str2));
        sb2.append("onCaptureCompleted: frameNumber: ");
        sb2.append(totalCaptureResult.getFrameNumber());
        Log.i(str, sb2.toString(), new Object[0]);
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    @JacocoForceIgnore
    public final void onCaptureFailed(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull CaptureRequest captureRequest, @NonNull CaptureFailure captureFailure) {
        super.onCaptureFailed(cameraCaptureSession, captureRequest, captureFailure);
        long frameNumber = captureFailure.getFrameNumber();
        C0993e0 c0993e0 = this.f7044a;
        Log.e(c0993e0.f7441a, c0993e0.f6983R + "onCaptureFailed: reason=" + captureFailure.getReason() + " frameNumber=" + frameNumber, new Object[0]);
        C0993e0.R(c0993e0, false, -1);
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureProgressed(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull CaptureRequest captureRequest, @NonNull CaptureResult captureResult) {
        super.onCaptureProgressed(cameraCaptureSession, captureRequest, captureResult);
        C0993e0 c0993e0 = this.f7044a;
        Log.d(c0993e0.f7441a, c0993e0.f6983R + "onCaptureProgressed: frameNumber: " + captureResult.getFrameNumber(), new Object[0]);
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    @JacocoForceIgnore
    public final void onCaptureSequenceAborted(@NonNull CameraCaptureSession cameraCaptureSession, int i10) {
        super.onCaptureSequenceAborted(cameraCaptureSession, i10);
        C0993e0 c0993e0 = this.f7044a;
        Log.w(c0993e0.f7441a, c0993e0.f6983R + "onCaptureSequenceAborted: sequenceId: " + i10, new Object[0]);
        C0993e0.R(c0993e0, false, i10);
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureSequenceCompleted(@NonNull CameraCaptureSession cameraCaptureSession, int i10, long j10) {
        C0993e0 c0993e0 = this.f7044a;
        Log.d(c0993e0.f7441a, c0993e0.f6983R + "onCaptureSequenceCompleted: sequenceId: " + i10 + ", frameNumber: " + j10, new Object[0]);
        C0993e0.R(c0993e0, true, i10);
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureStarted(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull CaptureRequest captureRequest, long j10, long j11) {
        super.onCaptureStarted(cameraCaptureSession, captureRequest, j10, j11);
        C0993e0 c0993e0 = this.f7044a;
        String str = c0993e0.f7441a;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(LogPrefixUtil.getPrefix("CAPTURE", 2, c0993e0.f7048a0));
        sb2.append("onCaptureStarted: timestamp: ");
        sb2.append(j10);
        Log.i(str, C0594m2.c(j11, ", frameNumber: ", sb2), new Object[0]);
        AbstractC0984a.i iVar = c0993e0.f7444g;
        String str2 = c0993e0.f7441a;
        if (iVar == null) {
            Log.w(str2, A.W.h(new StringBuilder(), c0993e0.f6983R, "onCaptureStarted: null task data or parallelTaskData is abandoned"), new Object[0]);
            return;
        }
        Z z4 = c0993e0.b;
        P9.o oVar = new P9.o(z4.f6950a, z4.f6871F.f6521a.f6635V0, null, j10);
        Size size = c0993e0.b.f6871F.f6521a.f6688i;
        N n5 = new N();
        n5.b = size;
        n5.f6805a = new W0(c0993e0.f7443f, false, false, false, null);
        n5.f6806c = c0993e0.f7457t;
        iVar.onCaptureStart(oVar, n5);
        oVar.f7753W = c0993e0.f7048a0;
        oVar.f7791s0 = Eg.E0.e();
        oVar.l(EffectController.q().c());
        oVar.m(EffectController.q().w());
        oVar.f7759b0 = j11;
        if (oVar.f7738G) {
            MIVICaptureManager.addAll(j11, c0993e0.f7048a0, oVar, null, c0993e0.f6983R);
            return;
        }
        oVar.f7732A = 4;
        oVar.f7733B = 1;
        Log.d(str2, c0993e0.f6983R + "onCaptureStarted: path: " + oVar.f7786q + ", timestamp: " + oVar.e, new Object[0]);
        MIVICaptureManager.addAll(j11, c0993e0.f7048a0, oVar, new a(oVar), c0993e0.f6983R);
    }
}
