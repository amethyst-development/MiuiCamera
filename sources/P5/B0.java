package P5;

import P5.AbstractC0984a;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import androidx.annotation.NonNull;
import com.android.camera.b;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import java.util.List;
import r9.C3230a;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public final class B0 extends CameraCaptureSession.CaptureCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0 f6504a;

    public B0(C0 c02) {
        this.f6504a = c02;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0070  */
    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onCaptureCompleted(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull CaptureRequest captureRequest, @NonNull TotalCaptureResult totalCaptureResult) {
        P9.o oVar;
        AbstractC0984a.i iVar;
        C0 c02 = this.f6504a;
        Log.d(c02.f7441a, "onCaptureCompleted: " + totalCaptureResult.getFrameNumber(), new Object[0]);
        G g2 = c02.b.f6871F;
        if (g2.f6521a.f6734r1) {
            g2.i(false);
        }
        e0.q qVarF = Z.a.f();
        if (qVarF.B(qVarF.f21573r) != 173 || !Z.a.f().K() || c02.b.f6871F.f6521a.f6635V0 != 0) {
            c02.b.z2(c02, true);
        }
        c02.f6512x = totalCaptureResult;
        e0.q qVarF2 = Z.a.f();
        if (qVarF2.B(qVarF2.f21573r) != 187) {
            e0.q qVarF3 = Z.a.f();
            if (qVarF3.B(qVarF3.f21573r) == 191) {
                AbstractC0984a.i iVar2 = c02.f7444g;
                if (iVar2 != null) {
                    iVar2.onPictureTaken(null, c02.f6512x);
                }
            }
        }
        Z z4 = c02.b;
        if (z4 != null && z4.f6871F.f6521a.f6702k3) {
            TotalCaptureResult totalCaptureResult2 = c02.f6512x;
            List<String> list = M.f6804a;
            Integer num = (Integer) d6.K.j(totalCaptureResult2, d6.I.f20775a0, 57005);
            Log.d("CaptureResultUtil", A.W.e("isSprdNextCaptureReady from capture result: ", num), new Object[0]);
            if (num != null && num.intValue() == 1 && (iVar = c02.f7444g) != null) {
                iVar.onSprdNotifyNextCaptureReady();
            }
        }
        if (C3594c.f29866l && c02.f6508C) {
            c02.f6510v.f7768h = c02.f6512x;
        }
        if (c02.f6513y) {
            AbstractC0984a.i iVar3 = c02.f7444g;
            if (iVar3 == null || (oVar = c02.f6510v) == null) {
                Log.w(c02.f7441a, "onCaptureCompleted: something wrong: callback = " + iVar3 + " mCurrentParallelTaskData = " + c02.f6510v, new Object[0]);
                return;
            }
            if (oVar.f7760c != 14 ? !(!oVar.f() || c02.f6512x == null) : !(!oVar.g("RAW") || c02.f6512x == null)) {
                if (c02.f6511w) {
                    c02.p(c02.f6510v, null, null);
                    P9.o oVar2 = c02.f6510v;
                    if (oVar2.f7760c != 14) {
                        iVar3.onPictureTakenFinished(true, oVar2.e, 0);
                    }
                } else {
                    P9.o oVar3 = c02.f6510v;
                    if (oVar3.f7760c != 14) {
                        iVar3.onPictureTakenFinished(true, oVar3.e, 0);
                    }
                    P9.o oVar4 = c02.f6510v;
                    TotalCaptureResult totalCaptureResult3 = c02.f6512x;
                    C0996g c0996g = c02.b.f6870E;
                    c02.p(oVar4, totalCaptureResult3, c0996g == null ? null : c0996g.d);
                }
            }
        }
        if (c02.b.f6871F.f6521a.f6635V0 == 14) {
            b.c.f12763a.a().l(C3230a.a(totalCaptureResult, null), true);
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    @JacocoForceIgnore
    public final void onCaptureFailed(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull CaptureRequest captureRequest, @NonNull CaptureFailure captureFailure) {
        super.onCaptureFailed(cameraCaptureSession, captureRequest, captureFailure);
        C0 c02 = this.f6504a;
        Log.e(c02.f7441a, "onCaptureFailed: reason=" + captureFailure.getReason() + " frameNumber=" + captureFailure.getFrameNumber(), new Object[0]);
        G g2 = c02.b.f6871F;
        if (g2.f6521a.f6734r1) {
            g2.i(false);
        }
        c02.b.z2(c02, false);
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureProgressed(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull CaptureRequest captureRequest, @NonNull CaptureResult captureResult) {
        AbstractC0984a.i iVar;
        super.onCaptureProgressed(cameraCaptureSession, captureRequest, captureResult);
        C0 c02 = this.f6504a;
        c02.l(captureResult, false);
        Z z4 = c02.b;
        if (z4 != null && z4.f6871F.f6521a.f6697j3 && M.k(captureResult) && (iVar = c02.f7444g) != null) {
            iVar.onMtkNotifyNextCaptureReady();
        }
        e0.q qVarF = Z.a.f();
        if (qVarF.B(qVarF.f21573r) != 187) {
            e0.q qVarF2 = Z.a.f();
            if (qVarF2.B(qVarF2.f21573r) != 191) {
                return;
            }
        }
        AbstractC0984a.i iVar2 = c02.f7444g;
        if (iVar2 != null) {
            iVar2.onCaptureProgress(new W0(false, false, false, false, null), captureResult);
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureStarted(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull CaptureRequest captureRequest, long j10, long j11) {
        v9.f fVar;
        int i10;
        super.onCaptureStarted(cameraCaptureSession, captureRequest, j10, j11);
        C0 c02 = this.f6504a;
        AbstractC0984a.i iVar = c02.f7444g;
        boolean zX = com.android.camera.data.data.j.X();
        String str = c02.f7441a;
        if (zX && !Z.a.a().g("pref_play_tone_on_capture_start_key", true)) {
            if (iVar != null) {
                boolean z4 = c02.f7450m;
                iVar.onCaptureShutter(new W0(false, z4, z4 && ((i10 = c02.f7451n) == 1 || i10 == 2), false, null));
            } else {
                Log.w(str, "onCaptureStarted: null picture callback", new Object[0]);
            }
        }
        if (iVar != null) {
            iVar.onAllHalFrameReceived();
        }
        P9.o oVar = c02.f6510v;
        if (0 == oVar.e) {
            oVar.e = j10;
        }
        if (c02.f6514z) {
            oVar.f7740I = System.currentTimeMillis();
        }
        P9.o oVar2 = c02.f6510v;
        if (oVar2.f7760c == 14) {
            oVar2.f7732A = 0;
            oVar2.f7733B = 1;
            b.c.f12763a.a().n(c02.f6510v);
        }
        P9.p pVar = c02.f6510v.f7788r;
        Object objI = C0998h.U1(c02.b.f6870E) ? d6.K.i(captureRequest, d6.s.f21390m, d6.K.f20871a) : Boolean.FALSE;
        if (objI == null) {
            return;
        }
        boolean zBooleanValue = ((Boolean) objI).booleanValue();
        if (pVar != null && zBooleanValue && (fVar = pVar.f7815M) != null) {
            fVar.f29199F = true;
        }
        Log.d(str, "onCaptureStarted: mCurrentParallelTaskData: " + c02.f6510v.e, new Object[0]);
    }
}
