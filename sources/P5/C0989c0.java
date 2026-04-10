package P5;

import A.E1;
import P5.AbstractC0984a;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.media.ImageReader;
import com.android.camera.log.Log;
import com.google.android.play.core.splitinstall.model.SplitInstallErrorCode;
import com.iqiyi.android.qigsaw.core.splitreport.SplitInstallError;
import com.xiaomi.camera.mivi.MIVICaptureManager;
import com.xiaomi.camera.mivi.qcom.bean.ResultOutputData;
import com.xiaomi.camera.mivi.util.ImageFormatUtil;
import com.xiaomi.camera.mivi.util.LogPrefixUtil;
import com.xiaomi.camera.rx.CameraSchedulers;
import java.util.ArrayList;
import r9.C3232c;
import w7.C3593b;
import x9.EnumC3628c;

/* JADX INFO: renamed from: P5.c0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0989c0 extends AbstractC0985a0 {
    @Override // P5.AbstractC0985a0
    public final void C() {
        boolean z4;
        P9.o oVar;
        AbstractC0984a.i iVar = this.f7444g;
        String str = this.f7441a;
        if (iVar == null) {
            Log.w(str, A.W.h(new StringBuilder(), this.f6983R, "handleCaptureFinished: something wrong: callback is null"), new Object[0]);
            return;
        }
        Log.d(str, A.W.h(new StringBuilder(), this.f6983R, "handleCaptureFinished"), new Object[0]);
        Z z7 = this.b;
        int i10 = z7.f6871F.f6521a.f6635V0;
        int i11 = C3232c.f27877a;
        switch (i10) {
            case SplitInstallError.APK_FILE_ILLEGAL /* -11 */:
            case -10:
            case SplitInstallErrorCode.SERVICE_DIED /* -9 */:
            case -7:
            case -6:
            case -5:
            case -3:
            case -2:
                z4 = true;
                break;
            case -8:
            case -4:
            default:
                z4 = false;
                break;
        }
        z7.z2(this, true);
        if (z4) {
            return;
        }
        if (F()) {
            a1 a1Var = this.f6982Q;
            long j10 = a1Var.b().f7010R;
            boolean z10 = C3593b.f29847h;
            if (j10 >= C3593b.C0436b.f29857a.e.M()) {
                long jCurrentTimeMillis = a1Var.b().f7010R - (System.currentTimeMillis() - a1Var.b().f7011S);
                if (jCurrentTimeMillis > 0) {
                    Log.d(str, this.f6983R + "handleCaptureFinished: -> night capture done ahead of time, call finish after " + jCurrentTimeMillis + " ms", new Object[0]);
                    Bg.l.v(CameraSchedulers.sImageProcessScheduler, new E1(this, 6), jCurrentTimeMillis);
                    return;
                }
            }
        }
        Log.d(str, A.W.h(new StringBuilder(), this.f6983R, "handleCaptureFinished: -> onPictureTakenFinished"), new Object[0]);
        if (E() && (oVar = this.f6972F) != null && oVar.f7772j != null) {
            Log.i(str, LogPrefixUtil.getPrefix("CAPTURE", 7, this.f6979N) + "Notify Super night early image,quickview, start saving", new Object[0]);
            H();
        }
        Log.i(str, LogPrefixUtil.getPrefix("CAPTURE", 4, this.f6979N) + "handleCaptureFinished: -> onPictureTakenFinished(shot2shot)", new Object[0]);
        iVar.onPictureTakenFinished(true, B(), 0);
    }

    @Override // P5.AbstractC0985a0
    public final void L(ResultOutputData resultOutputData) {
        this.f6968B = resultOutputData.getParallelTaskData();
        AbstractC0984a.i iVar = this.f7444g;
        int i10 = AbstractC0985a0.f6967Y;
        if (iVar == null || this.f6968B == null) {
            Log.w(this.f7441a, this.f6983R + "onFinalImageReceived: something wrong happened when image received, callback: " + iVar + ", mCurrentParallelTaskData: " + this.f6968B, new Object[0]);
            w(i10);
            return;
        }
        if (this.f6968B.f7738G) {
            Log.w(this.f7441a, A.W.h(new StringBuilder(), this.f6983R, "onFinalImageReceived: return because the task is abandoned"), new Object[0]);
            w(i10);
            return;
        }
        L3.l.g().m("algo_image_save_" + this.f6968B.e);
        Q(resultOutputData, this.f6968B);
        Log.i(this.f7441a, LogPrefixUtil.getPrefix("CAPTURE", 17, this.f6979N) + "onImageReceived: saving", new Object[0]);
        ResultOutputData.OutputData[] outputData = resultOutputData.getOutputData();
        int length = outputData.length;
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12++) {
            ResultOutputData.OutputData outputData2 = outputData[i12];
            Log.d(this.f7441a, this.f6983R + "onFinalImageReceived: " + outputData2 + ", index: " + i11, new Object[0]);
            if (outputData2 == null) {
                Log.w(this.f7441a, A.W.h(new StringBuilder(), this.f6983R, "onFinalImageReceived: with null outputData"), new Object[0]);
            } else {
                int optResultType = ImageFormatUtil.getOptResultType(outputData2.format, i11);
                Log.d(this.f7441a, this.f6983R + "onFinalImageReceived: result type: " + optResultType, new Object[0]);
                this.f6968B.i(optResultType, outputData2.data);
                i11++;
            }
        }
        if (this.f6968B.f()) {
            int i13 = this.L.get();
            int i14 = AbstractC0985a0.f6964V;
            this.f6968B.f7734C = !((i13 & i14) == i14);
            P9.o oVar = this.f6968B;
            TotalCaptureResult captureResult = resultOutputData.getCaptureResult();
            C0996g c0996g = this.b.f6870E;
            I(oVar, captureResult, c0996g == null ? null : c0996g.d, null);
        }
        w(AbstractC0985a0.f6966X);
    }

    public final CaptureRequest.Builder R() throws IllegalStateException, CameraAccessException {
        z();
        this.f6983R = LogPrefixUtil.getPrefix(this.f6979N);
        Z z4 = this.b;
        CaptureRequest.Builder builderA = z4.f6916v.a(EnumC3628c.b, z4.f6871F.b);
        G0 g02 = z4.f6868D;
        ImageReader imageReader = g02.f6525a;
        builderA.addTarget(imageReader.getSurface());
        String str = this.f7441a;
        Log.d(str, this.f6983R + "size=" + imageReader.getWidth() + "x" + imageReader.getHeight(), new Object[0]);
        boolean z7 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (c3593b.e.z1() && (!g() || F3.f.T().f() == z4.f6950a)) {
            Log.d(str, A.W.h(new StringBuilder(), this.f6983R, "generateRequestBuilder: add preview surface"), new Object[0]);
            builderA.addTarget(g02.f6535n);
        }
        K.h(builderA, ((Integer) z4.f6862A.get(CaptureRequest.CONTROL_AF_MODE)).intValue());
        z4.D1(builderA, 3);
        d6.K.e(builderA, d6.s.f21205A3, Boolean.valueOf(z4.f6871F.f6521a.f6638W == 1212500294));
        if (c3593b.e.h7() && z4.W()) {
            z4.j0();
        }
        String str2 = this.f6979N;
        C0996g c0996g = z4.f6870E;
        if (str2 != null) {
            K.m0(builderA, c0996g, str2);
        }
        if (N()) {
            Log.d(str, A.W.h(new StringBuilder(), this.f6983R, "generateRequestBuilder: force snapshot single frame"), new Object[0]);
            d6.K.e(builderA, d6.s.f21267N3, 1);
        }
        if (Z.a.f().f21576u != null) {
            e6.x xVar = Z.a.f().f21576u;
            ArrayList arrayList = this.f6982Q.f6992g.f7016X;
            xVar.getClass();
            e6.x.a(arrayList, builderA);
        }
        if (F()) {
            K.x0(c0996g, builderA, true);
        }
        return builderA;
    }

    @Override // P5.AbstractC1001i0
    public final String f() {
        return "MiCamera2MIVIPortraitStill";
    }

    @Override // P5.AbstractC1001i0
    public final void k() {
        G g2 = this.b.f6871F;
        if (g2.f6521a.f6734r1) {
            g2.i(true);
        }
    }

    @Override // P5.AbstractC1001i0
    public final void m() {
        String str = this.f7441a;
        Z z4 = this.b;
        try {
            C0987b0 c0987b0 = new C0987b0(this);
            CaptureRequest.Builder builderR = R();
            O0.a.a("shotstill for camera " + z4.f6950a, builderR.build());
            MIVICaptureManager.addListener(this.f6979N, this.f6985T, this.f6983R);
            L3.l.g().c("shot_prepare_capture");
            Log.i(str, LogPrefixUtil.getPrefix("CAPTURE", 1, this.f6979N) + "requestId:" + z4.q().capture(builderR.build(), c0987b0, this.f7442c), new Object[0]);
            MIVICaptureManager.sendCheckTimeout(true, 0L);
        } catch (CameraAccessException e) {
            Log.e(str, this.f6983R + "Cannot capture a still picture" + e, new Object[0]);
            z4.c0(e.getReason());
        } catch (IllegalArgumentException e2) {
            Log.e(str, this.f6983R + "Failed to capture a still picture, IllegalArgument " + e2, new Object[0]);
            z4.c0(257);
        } catch (IllegalStateException e4) {
            Log.e(str, this.f6983R + "Failed to capture a still picture, IllegalState " + e4, new Object[0]);
            z4.c0(256);
        }
    }
}
