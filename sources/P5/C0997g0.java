package P5;

import A.C0644w3;
import A.N2;
import A.RunnableC0648x2;
import P5.AbstractC0984a;
import P5.a1;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.media.Image;
import android.media.ImageReader;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogC;
import com.android.camera2.compat.MiCameraCompat;
import com.google.android.play.core.splitinstall.model.SplitInstallErrorCode;
import com.iqiyi.android.qigsaw.core.splitreport.SplitInstallError;
import com.xiaomi.camera.mivi.MIVICaptureManager;
import com.xiaomi.camera.mivi.qcom.bean.ResultOutputData;
import com.xiaomi.camera.mivi.util.LogPrefixUtil;
import com.xiaomi.camera.rx.CameraSchedulers;
import defpackage.C0491;
import f8.C2346a;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.TimeZone;
import r9.C3232c;
import v9.C3497a;
import w7.C3593b;
import x9.EnumC3628c;

/* JADX INFO: renamed from: P5.g0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0997g0 extends AbstractC0985a0 {

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public byte[] f7436Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public volatile boolean f7437a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public long f7438b0;

    public C0997g0(Z z4, C3497a c3497a, a1 a1Var) {
        super(z4, c3497a, a1Var);
        this.f7437a0 = false;
    }

    @Override // P5.AbstractC0985a0
    public final int A() {
        int i10;
        int i11 = this.b.f6871F.f6521a.f6635V0;
        int i12 = AbstractC0985a0.f6963U;
        if (i11 == 20) {
            i10 = i12 | 1 | AbstractC0985a0.f6965W;
        } else {
            a1 a1Var = this.f6982Q;
            i10 = (a1Var == null || !a1Var.f6992g.f7014V) ? 1 | i12 : i12 | 1;
        }
        LogC.v(this.f7441a, C0644w3.i("getCaptureFinishState: ", i10), new Object[0]);
        return i10;
    }

    @Override // P5.AbstractC0985a0
    public final void C() {
        boolean z4;
        P9.o oVar;
        AbstractC0984a.i iVar = this.f7444g;
        String str = this.f7441a;
        if (iVar == null) {
            Log.w(str, A.W.h(new StringBuilder(), this.f6983R, "handleCaptureFinished: pictureCallback is null."), new Object[0]);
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
                    Bg.l.v(CameraSchedulers.sImageProcessScheduler, new RunnableC0648x2(this, 8), jCurrentTimeMillis);
                    return;
                }
            }
        }
        if (E() && (oVar = this.f6972F) != null && oVar.f7772j != null) {
            Log.i(str, LogPrefixUtil.getPrefix("CAPTURE", 7, this.f6979N) + "Notify Super night early image,quickview, start saving", new Object[0]);
            H();
        }
        Log.i(str, LogPrefixUtil.getPrefix("CAPTURE", 4, this.f6979N) + "handleCaptureFinished: -> onPictureTakenFinished(shot2shot)", new Object[0]);
        iVar.onPictureTakenFinished(true, B(), 0);
    }

    @Override // P5.AbstractC0985a0
    public final void L(ResultOutputData resultOutputData) {
        byte[] bArr;
        ResultOutputData.OutputData outputData;
        ResultOutputData.OutputData outputData2;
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
        Log.d(this.f7441a, this.f6983R + "onFinalImageReceived: resultOutputData: " + resultOutputData, new Object[0]);
        boolean zIsUltraRawType = resultOutputData.isUltraRawType();
        int i11 = AbstractC0985a0.f6964V;
        if (zIsUltraRawType) {
            ResultOutputData.OutputData outputData3 = resultOutputData.getOutputData()[0];
            if (!resultOutputData.isRgb16ForUltraRaw()) {
                ResultOutputData.OutputData outputData4 = outputData3;
                outputData = null;
                for (ResultOutputData.OutputData outputData5 : resultOutputData.getOutputData()) {
                    int i12 = outputData5.format;
                    if (i12 == 256) {
                        outputData4 = outputData5;
                    } else if (i12 == 32) {
                        outputData = outputData5;
                    }
                }
                outputData2 = outputData4;
            } else if (resultOutputData.getOutputData()[0].width > resultOutputData.getOutputData()[1].width) {
                outputData = resultOutputData.getOutputData()[0];
                outputData2 = resultOutputData.getOutputData()[1];
            } else {
                outputData = resultOutputData.getOutputData()[1];
                outputData2 = resultOutputData.getOutputData()[0];
            }
            if (C0998h.D2(this.b.f6870E)) {
                TotalCaptureResult captureResult = resultOutputData.getCaptureResult();
                if (outputData == null || outputData.data == null || captureResult == null || outputData2 == null || outputData2.data == null) {
                    Log.w(this.f7441a, this.f6983R + "handleUltraRawImageDataIfNeed: no image or result, this " + this, new Object[0]);
                } else if (this.f6968B.f7738G) {
                    Log.w(this.f7441a, A.W.h(new StringBuilder(), this.f6983R, "handleUltraRawImageDataIfNeed: return because the task is abandoned"), new Object[0]);
                } else {
                    l4.j jVar = this.f7445h;
                    if (jVar == null || this.f6968B == null) {
                        Log.w(this.f7441a, A.W.h(new StringBuilder(), this.f6983R, "handleUltraRawImageDataIfNeed: null parallel callback"), new Object[0]);
                    } else {
                        P9.o oVar = new P9.o(this.f6968B);
                        oVar.a(0, outputData2.data);
                        oVar.a(3, outputData.data);
                        if (outputData.format == 256) {
                            Log.d(this.f7441a, this.f6983R + "handleUltraRawImageDataIfNeed : size = " + outputData.width + "x" + outputData.height, new Object[0]);
                            oVar.f7794u = true;
                            int i13 = outputData.width;
                            int i14 = outputData.height;
                            oVar.f7748R = i13;
                            oVar.f7749S = i14;
                        }
                        oVar.f7760c = 20;
                        oVar.f7734C = !((this.L.get() & i11) == i11);
                        Log.d(this.f7441a, A.W.h(new StringBuilder(), this.f6983R, "handleUltraRawImageDataIfNeed: start to save raw data + jpeg data"), new Object[0]);
                        C0996g c0996g = this.b.f6870E;
                        jVar.p(oVar, captureResult, c0996g == null ? null : c0996g.d, "RAW", null);
                    }
                }
            } else {
                TotalCaptureResult captureResult2 = resultOutputData.getCaptureResult();
                if (outputData == null || outputData.data == null || captureResult2 == null) {
                    Log.w(this.f7441a, this.f6983R + "handleUltraRawImageDataIfNeed: no image or result, this " + this, new Object[0]);
                } else if (this.f6968B.f7738G) {
                    Log.w(this.f7441a, A.W.h(new StringBuilder(), this.f6983R, "handleUltraRawImageDataIfNeed: return because the task is abandoned"), new Object[0]);
                } else {
                    l4.j jVar2 = this.f7445h;
                    if (jVar2 == null || this.f6968B == null) {
                        Log.w(this.f7441a, A.W.h(new StringBuilder(), this.f6983R, "handleUltraRawImageDataIfNeed: null parallel callback"), new Object[0]);
                    } else {
                        P9.o oVar2 = new P9.o(this.f6968B);
                        oVar2.a(3, outputData.data);
                        oVar2.f7760c = 20;
                        oVar2.f7790s = this.f7446i;
                        Log.d(this.f7441a, A.W.h(new StringBuilder(), this.f6983R, "handleUltraRawImageDataIfNeed: start to save raw data"), new Object[0]);
                        C0996g c0996g2 = this.b.f6870E;
                        jVar2.p(oVar2, captureResult2, c0996g2 == null ? null : c0996g2.d, "RAW", null);
                    }
                }
            }
            bArr = outputData2.data;
        } else {
            bArr = resultOutputData.getOutputData()[0].data;
            if (r9.e.f27883h && this.b.f6871F.f6521a.f6556B3 == 186) {
                r9.e.m(resultOutputData.getPictureName(), bArr);
            }
        }
        this.f6968B.i(0, bArr);
        this.f6968B.f7734C = !((this.L.get() & i11) == i11);
        Log.i(this.f7441a, LogPrefixUtil.getPrefix("CAPTURE", 17, this.f6979N) + "onImageReceived: saving", new Object[0]);
        P9.o oVar3 = this.f6968B;
        TotalCaptureResult captureResult3 = resultOutputData.getCaptureResult();
        C0996g c0996g3 = this.b.f6870E;
        I(oVar3, captureResult3, c0996g3 == null ? null : c0996g3.d, this.f6968B.f7760c == 20 ? "JPEG" : null);
        w(AbstractC0985a0.f6966X);
    }

    public final CaptureRequest.Builder R() throws IllegalStateException, CameraAccessException {
        String str;
        z();
        this.f6983R = LogPrefixUtil.getPrefix(this.f6979N);
        Z z4 = this.b;
        CaptureRequest.Builder builderA = z4.f6916v.a(EnumC3628c.b, z4.f6871F.b);
        G0 g02 = z4.f6868D;
        ImageReader imageReader = g02.f6525a;
        builderA.addTarget(imageReader.getSurface());
        String str2 = this.f7441a;
        Log.d(str2, this.f6983R + "generateRequestBuilder: size: " + imageReader.getWidth() + " x " + imageReader.getHeight(), new Object[0]);
        boolean z7 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        boolean zZ1 = c3593b.e.z1();
        a1 a1Var = this.f6982Q;
        if (zZ1 && (!g() || F3.f.T().f() == z4.f6950a)) {
            builderA.addTarget(g02.f6535n);
            if (g02.f6546y != null && a1Var != null && a1Var.b().f7025l) {
                builderA.addTarget(g02.f6546y);
            }
        }
        if (z4.f6871F.f6521a.f6635V0 == 20) {
            builderA.addTarget(g02.f6533l.getSurface());
        }
        K.h(builderA, ((Integer) z4.f6862A.get(CaptureRequest.CONTROL_AF_MODE)).intValue());
        z4.D1(builderA, 3);
        boolean z10 = z4.f6871F.f6521a.f6638W == 1212500294;
        d6.K.e(builderA, d6.s.f21205A3, Boolean.valueOf(z10));
        C0996g c0996g = z4.f6870E;
        if (C0998h.s2(c0996g) && z10) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.f7438b0 = jCurrentTimeMillis;
            Charset charset = C2346a.f22044a;
            TimeZone timeZone = TimeZone.getDefault();
            SimpleDateFormat simpleDateFormat = C2346a.b;
            simpleDateFormat.setTimeZone(timeZone);
            String str3 = simpleDateFormat.format(Long.valueOf(jCurrentTimeMillis)) + "_" + C2346a.f22045c.format(ZonedDateTime.ofInstant(Instant.ofEpochMilli(jCurrentTimeMillis), TimeZone.getDefault().toZoneId())) + "_" + DateTimeFormatter.ofPattern("xxx").format(ZonedDateTime.ofInstant(Instant.ofEpochMilli(jCurrentTimeMillis), ZoneId.systemDefault()));
            StringBuilder sb2 = new StringBuilder();
            A.X.o(sb2, this.f6983R, "generateRequestBuilder, millis: ", str3, ", exif date time");
            sb2.append(str3);
            Log.d(str2, sb2.toString(), new Object[0]);
            if (C0998h.s2(c0996g)) {
                Log.d("CaptureRequestBuilder", N2.g("applyParallelExifDateTime: ", str3), new Object[0]);
                MiCameraCompat.instance().applyParallelExifDateTime(builderA, str3);
            }
        } else {
            this.f7438b0 = 0L;
        }
        if (a1Var != null) {
            a1.a aVar = a1Var.f6992g;
            if (aVar.f6997D) {
                MiCameraCompat.instance().applyMiviNightMotionMode(builderA, aVar.f6998E);
            }
        }
        if (a1Var != null && a1Var.f6992g.f7013U) {
            MiCameraCompat.instance().applyDepthExpandMode(builderA, 1);
        }
        if (a1Var != null && a1Var.f6992g.f7014V) {
            MiCameraCompat.instance().applySdsrTriggerMode(builderA, 1);
        }
        boolean z11 = z4.f6871F.f6521a.f6616Q0;
        C0491 c0491 = c3593b.e;
        if (z11) {
            Boolean bool = (Boolean) builderA.get(CaptureRequest.CONTROL_ENABLE_ZSL);
            if (c0491.l5() && Boolean.TRUE.equals(bool)) {
                K.a(builderA, false);
                K.f(builderA, false);
            } else {
                K.a(builderA, true);
                K.f(builderA, true);
            }
        }
        if (c0491.h7() && z4.W()) {
            z4.j0();
        }
        if (C0998h.t2(c0996g) && (str = this.f6979N) != null) {
            K.m0(builderA, c0996g, str);
        }
        if (N()) {
            Log.d(str2, A.W.h(new StringBuilder(), this.f6983R, "generateRequestBuilder: force snapshot single frame"), new Object[0]);
            d6.K.e(builderA, d6.s.f21267N3, 1);
        }
        if (Z.a.f().f21576u != null) {
            e6.x xVar = Z.a.f().f21576u;
            ArrayList arrayList = a1Var.f6992g.f7016X;
            xVar.getClass();
            e6.x.a(arrayList, builderA);
        }
        int i10 = z4.f6871F.f6521a.f6635V0;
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
                Log.d(str2, A.W.h(new StringBuilder(), this.f6983R, "generateRequestBuilder: set third part snapshot to true"), new Object[0]);
                MiCameraCompat.instance().applyThirdPartSnapshot(builderA, true);
                break;
        }
        if (C0998h.l2(c0996g)) {
            K.c0(3, c0996g, z4.f6871F.f6521a, builderA);
        }
        return builderA;
    }

    public final long S(CaptureRequest.Builder builder) {
        int i10 = this.f6984S;
        long jLongValue = 0;
        if (i10 != 167) {
            return 0L;
        }
        b0.V v2 = (b0.V) Z.a.a().v(b0.V.class);
        boolean z4 = v2 != null && v2.l(i10);
        Long l8 = (Long) builder.get(CaptureRequest.SENSOR_EXPOSURE_TIME);
        if (l8 != null) {
            jLongValue = z4 ? (l8.longValue() * ((long) v2.h())) / 1000000 : l8.longValue() / 1000000;
            Log.d(this.f7441a, this.f6983R + "getTotalExposureTime:" + jLongValue, new Object[0]);
        }
        return jLongValue;
    }

    @JacocoIgnore(ignore = false, key = "!supportMIVI3OutputJpeg", type = 2)
    public final void T() {
        if (this.f7436Z == null) {
            Log.w(this.f7441a, this.f6983R + "handleRawImageDataIfNeed: no image, this " + this, new Object[0]);
            return;
        }
        TotalCaptureResult totalCaptureResult = this.f6969C;
        int i10 = AbstractC0985a0.f6967Y;
        if (totalCaptureResult == null || this.f6968B == null) {
            Log.w(this.f7441a, A.W.h(new StringBuilder(), this.f6983R, "handleRawImageDataIfNeed: return because of data is not ready"), new Object[0]);
            this.f7436Z = null;
            w(i10);
            return;
        }
        if (this.f7437a0) {
            Log.w(this.f7441a, A.W.h(new StringBuilder(), this.f6983R, "handleRawImageDataIfNeed: return because handled already"), new Object[0]);
            this.f7436Z = null;
            w(i10);
            return;
        }
        if (this.f6968B.f7738G) {
            Log.w(this.f7441a, A.W.h(new StringBuilder(), this.f6983R, "handleRawImageDataIfNeed: return because the task is abandoned"), new Object[0]);
            this.f7436Z = null;
            w(i10);
            return;
        }
        this.f7437a0 = true;
        l4.j jVar = this.f7445h;
        if (jVar == null || this.f6968B == null) {
            Log.w(this.f7441a, this.f6983R + "handleRawImageDataIfNeed: null parallel callback , mCurrentParallelTaskData: " + this.f6968B, new Object[0]);
            return;
        }
        P9.o oVar = new P9.o(this.f6968B);
        oVar.a(3, this.f7436Z);
        oVar.f7790s = this.f7446i;
        Log.d(this.f7441a, A.W.h(new StringBuilder(), this.f6983R, "handleRawImageDataIfNeed: start to save raw data"), new Object[0]);
        TotalCaptureResult totalCaptureResult2 = this.f6969C;
        C0996g c0996g = this.b.f6870E;
        jVar.p(oVar, totalCaptureResult2, c0996g != null ? c0996g.d : null, "RAW", null);
    }

    @Override // P5.AbstractC1001i0
    public final String f() {
        return "MiCamera2MIVIStill";
    }

    @Override // P5.AbstractC0985a0, P5.AbstractC1013o0, P5.AbstractC1001i0
    @JacocoIgnore(ignore = false, key = "!supportMIVI3OutputJpeg", type = 2)
    public final void j(Image image, int i10) {
        Log.d(this.f7441a, this.f6983R + "onImageReceived: imageType: " + i10 + ", this " + this, new Object[0]);
        if (i10 != 3 || this.b.f6871F.f6521a.f6635V0 != 20) {
            super.j(image, i10);
            return;
        }
        w(AbstractC0985a0.f6965W);
        this.f7436Z = r9.e.h(image);
        image.close();
        T();
    }

    @Override // P5.AbstractC1001i0
    public final void k() {
        G g2 = this.b.f6871F;
        if (g2.f6521a.f6734r1) {
            g2.i(true);
        }
    }

    @Override // P5.AbstractC1001i0
    @JacocoForceIgnore
    public final void m() {
        String str = this.f7441a;
        Z z4 = this.b;
        try {
            C0995f0 c0995f0 = new C0995f0(this);
            CaptureRequest.Builder builderR = R();
            O0.a.a("startSessionCapture: shotstill for camera " + z4.f6950a, builderR.build());
            if (G()) {
                MIVICaptureManager.addListener(this.f6979N, this.f6985T, this.f6983R);
            }
            L3.l.g().c("shot_prepare_capture");
            int iCapture = z4.q().capture(builderR.build(), c0995f0, this.f7442c);
            StringBuilder sb2 = new StringBuilder();
            boolean z7 = true;
            sb2.append(LogPrefixUtil.getPrefix("CAPTURE", 1, this.f6979N));
            sb2.append("requestId:");
            sb2.append(iCapture);
            Log.i(str, sb2.toString(), new Object[0]);
            MIVICaptureManager.sendCheckTimeout(true, S(builderR));
            if (this.f6984S != 191) {
                z7 = false;
            }
            MIVICaptureManager.setIsLongExp(z7);
        } catch (CameraAccessException e) {
            Log.w(str, this.f6983R + "Cannot capture a still picture: " + e, new Object[0]);
            z4.c0(e.getReason());
        } catch (IllegalArgumentException e2) {
            Log.e(str, this.f6983R + "Failed to capture a still picture, IllegalArgument: " + e2, new Object[0]);
            z4.c0(257);
        } catch (IllegalStateException e4) {
            Log.e(str, this.f6983R + "Failed to capture a still picture, IllegalState: " + e4, new Object[0]);
            z4.c0(256);
        }
    }
}
