package P5;

import A.B2;
import A.C0570h3;
import A.C0644w3;
import P5.AbstractC0984a;
import android.graphics.Rect;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.util.Size;
import android.view.Surface;
import androidx.annotation.NonNull;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera2.compat.MiCameraCompat;
import com.xiaomi.engine.BufferFormat;
import com.xiaomi.engine.PreProcessData;
import java.util.Locale;
import v9.C3497a;
import w7.C3593b;
import w7.C3594c;
import x9.C3627b;
import x9.EnumC3628c;

/* JADX INFO: renamed from: P5.y0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1032y0 extends AbstractC1013o0<P9.o> {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public int f7566B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public boolean f7567C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    @NonNull
    public final v9.d f7568D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final boolean f7569E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public boolean f7570F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public int f7571G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public int f7572H;

    public C1032y0(@NonNull Z z4, @NonNull CaptureResult captureResult, boolean z7, @NonNull v9.d dVar, C3497a c3497a) {
        super(z4, c3497a);
        this.f7571G = -1;
        this.f7572H = -1;
        this.f7488w = captureResult;
        this.f7567C = z7;
        Log.d(this.f7441a, "fusionType -> " + dVar, new Object[0]);
        this.f7568D = dVar;
        this.f7569E = dVar.d() == 1;
    }

    @Override // P5.AbstractC1001i0
    public final long c() {
        return this.f7491z;
    }

    @Override // P5.AbstractC1001i0
    public final String f() {
        return "ShotParallelStill";
    }

    @Override // P5.AbstractC1001i0
    public final boolean h() {
        return this.f7491z != -1;
    }

    @Override // P5.AbstractC1001i0
    @JacocoIgnore(ignore = false, key = "isFastShutterCallbackSupported", type = 0)
    public final void i() {
        AbstractC0984a.i iVar = this.f7444g;
        if (iVar != null) {
            iVar.onCaptureShutter(new W0(true, this.f7450m, false, false, this.f7455r));
        }
    }

    @Override // P5.AbstractC1001i0
    public final void k() {
        boolean zA0;
        this.f7566B = 0;
        H h10 = this.b.f6871F.f6521a;
        this.f7452o = h10.f6683h;
        if (this.f7567C && (h10.f6593K0.a() || this.b.l2())) {
            this.f7567C = false;
        }
        Log.d(this.f7441a, "prepare: qcfa = " + this.f7567C, new Object[0]);
        Z z4 = this.b;
        H h11 = z4.f6871F.f6521a;
        if (h11.f6596L0) {
            this.f7566B = 8;
        }
        boolean z7 = h11.f6560C2;
        String str = this.f7441a;
        if (z7) {
            C0996g c0996g = z4.f6870E;
            if (c0996g != null) {
                if (z4.V1()) {
                    Log.d(str, "flash disable anchor", new Object[0]);
                } else {
                    boolean zI = Z.a.f().I();
                    int i10 = !zI ? 1 : 0;
                    boolean z10 = C3594c.f29863i;
                    zA0 = !z10;
                    if (this.f7566B == 8) {
                        Log.d(str, "LLS disable anchor frame", new Object[0]);
                    } else if (!z4.f6871F.f6521a.f6734r1) {
                        if (c0996g.i() != 0) {
                            H h12 = z4.f6871F.f6521a;
                            if (h12.f6729q1) {
                                if (zI) {
                                    if (this.f7567C) {
                                        zA0 = C0998h.A0(i10, 4, c0996g);
                                        Log.d(str, A.O.b("qcfa anchor frame ", zA0), new Object[0]);
                                    } else {
                                        zA0 = C0998h.A0(i10, 3, c0996g);
                                        Log.d(str, A.O.b("upscale anchor frame ", zA0), new Object[0]);
                                    }
                                } else if (h12.f6668d1) {
                                    zA0 = C0998h.A0(i10, 101, c0996g);
                                    Log.d(str, A.O.b("front qcfa portrait anchor frame ", zA0), new Object[0]);
                                } else {
                                    zA0 = C0998h.A0(i10, 100, c0996g);
                                    Log.d(str, A.O.b("front qcfa normal anchor frame ", zA0), new Object[0]);
                                }
                            } else if (Z.a.f().K()) {
                                if (z4.f6871F.f6521a.f6668d1) {
                                    zA0 = C0998h.A0(i10, 101, c0996g);
                                    Log.d(str, A.O.b("front portrait anchor frame ", zA0), new Object[0]);
                                } else {
                                    zA0 = C0998h.A0(i10, 100, c0996g);
                                    Log.d(str, A.O.b("front normal anchor frame ", zA0), new Object[0]);
                                }
                            } else if (!Z.a.f().I()) {
                                Log.d(str, A.O.b("default anchor frame ", zA0), new Object[0]);
                            } else if (this.d == 36864) {
                                zA0 = C0998h.A0(i10, 7, c0996g);
                                Log.d(str, A.O.b("back portrait anchor frame ", zA0), new Object[0]);
                            } else if (z10 && this.f7569E) {
                                zA0 = C0998h.A0(i10, 10, c0996g);
                                Log.d(str, A.O.b("back fusion anchor frame ", zA0), new Object[0]);
                            } else {
                                zA0 = C0998h.A0(i10, 1, c0996g);
                                Log.d(str, A.O.b("back normal anchor frame ", zA0), new Object[0]);
                            }
                        } else if (z4.f6871F.f6521a.f6729q1 && this.f7567C) {
                            Log.d(str, "legacy qcfa disable anchor frame", new Object[0]);
                        } else {
                            zA0 = true;
                        }
                    }
                }
            }
            this.f7450m = zA0;
            this.f7453p = zA0;
            this.f7451n = d(this.f7566B);
            Log.d(this.f7441a, "prepare: use anchorframe=" + this.f7450m + " ,soundTime=" + this.f7451n, new Object[0]);
            this.f7570F = this.b.n2(this.f7488w);
        }
        Log.d(str, "anchor frame not enabled", new Object[0]);
        zA0 = false;
        this.f7450m = zA0;
        this.f7453p = zA0;
        this.f7451n = d(this.f7566B);
        Log.d(this.f7441a, "prepare: use anchorframe=" + this.f7450m + " ,soundTime=" + this.f7451n, new Object[0]);
        this.f7570F = this.b.n2(this.f7488w);
    }

    @Override // P5.AbstractC1001i0
    public final void m() {
        String str = this.f7441a;
        Z z4 = this.b;
        try {
            C1030x0 c1030x0 = new C1030x0(this);
            CaptureRequest.Builder builderX = x();
            w(builderX);
            if (C0998h.P2(z4.f6870E)) {
                MiCameraCompat.instance().applySuperNightMfnr(builderX, false);
            }
            int i10 = C0998h.i(z4.f6870E);
            int i11 = this.f7571G;
            if (i11 != -1) {
                i10 = i11;
            }
            CaptureRequest captureRequestBuild = builderX.build();
            BufferFormat bufferFormat = this.f7485A;
            if (bufferFormat == null) {
                bufferFormat = new BufferFormat(this.f7486u.getWidth(), this.f7486u.getHeight(), 35);
            }
            PreProcessData preProcessDataR = r(captureRequestBuild, bufferFormat, i10);
            if (preProcessDataR != null) {
                u(preProcessDataR);
            }
            O0.a.a("parallel shotstill for camera " + z4.f6950a, captureRequestBuild);
            L3.l.g().c("algo_prepare_capture");
            L3.l.g().m("algo_device_capture");
            L3.l.g().c("shot_prepare_capture");
            L3.l.g().m("shot_device_capture");
            CameraCaptureSession cameraCaptureSessionQ = z4.q();
            if (cameraCaptureSessionQ == null) {
                throw new IllegalStateException("CaptureSession must not be null");
            }
            this.f7489x = cameraCaptureSessionQ.capture(captureRequestBuild, c1030x0, this.f7442c) + "_" + hashCode();
            C0570h3.a(z4.hashCode(), 1);
        } catch (CameraAccessException e) {
            Log.w(str, e);
            Log.e(str, "Cannot capture a still picture", new Object[0]);
            z4.c0(e.getReason());
        } catch (IllegalArgumentException e2) {
            Log.e(str, "Failed to capture a still picture, IllegalArgument", e2);
            z4.c0(257);
        } catch (IllegalStateException e4) {
            Log.e(str, "Failed to capture a still picture, IllegalState", e4);
            z4.c0(256);
        }
    }

    public final void w(CaptureRequest.Builder builder) {
        MiCameraCompat.instance().applySwMfnrEnable(builder, false);
        MiCameraCompat.instance().applyHDR(builder, false);
        MiCameraCompat.instance().applySuperResolution(builder, false);
        MiCameraCompat.instance().applyMultiFrameInputNum(builder, 1);
        boolean z4 = C3594c.f29863i;
        Z z7 = this.b;
        if (!z4) {
            if (z7.q2()) {
                K.w0(z7.f6870E, builder, false);
                return;
            }
            return;
        }
        boolean zQ2 = z7.q2();
        String str = this.f7441a;
        if (zQ2 || z7.U()) {
            Rect[] rectArr = (Rect[]) d6.K.j(this.f7488w, d6.I.l1, 47806);
            if (rectArr != null) {
                Log.d(str, "set mtk face", new Object[0]);
                MiCameraCompat.instance().applyFaceRectangles(builder, rectArr);
            } else {
                Log.d(str, "get mtk face = null", new Object[0]);
            }
            Rect rect = (Rect) d6.K.j(this.f7488w, d6.I.f20821n0, 47806);
            if (rect != null) {
                Log.d(str, B2.f(rect, "sat set mtkCrop = "), new Object[0]);
                MiCameraCompat.instance().applyPostProcessCropRegion(builder, rect);
            } else {
                Log.d(str, "sat get mtkCrop = null", new Object[0]);
            }
            MiCameraCompat.instance().applyNotificationTrigger(builder, true);
            Log.d(str, "sat applyNotificationTrigger true", new Object[0]);
        } else {
            C0996g c0996g = z7.f6870E;
            if (C0998h.i(c0996g) == F3.f.T().A()) {
                MiCameraCompat.instance().copyFpcDataFromCaptureResultToRequest(this.f7488w, builder);
                CaptureRequest.Key key = CaptureRequest.SCALER_CROP_REGION;
                Rect rectG = (Rect) builder.get(key);
                boolean zJ3 = C0998h.J3(c0996g);
                Rect rect2 = this.f7487v;
                if (zJ3) {
                    rectG = Ch.j.g(rect2, z7.f6871F.f6521a.f6658b0);
                    Log.d(str, B2.f(rectG, "isZoomRatioSupported: uw set crop = "), new Object[0]);
                } else if (C3593b.C0436b.f29857a.A1()) {
                    Log.d(str, B2.f(rectG, "supportMtkCropRegion: uw set crop = "), new Object[0]);
                    d6.K.b(builder, key, rectG, false);
                } else {
                    Log.d(str, B2.f(rect2, "uw set crop = "), new Object[0]);
                    d6.K.b(builder, key, rect2, false);
                }
                Log.d(str, B2.f(rectG, "uw set mtkCrop = "), new Object[0]);
                MiCameraCompat.instance().applyPostProcessCropRegion(builder, rectG);
            }
        }
        MiCameraCompat.instance().copyAiSceneFromCaptureResultToRequest(this.f7488w, builder);
    }

    public final CaptureRequest.Builder x() throws IllegalStateException, CameraAccessException {
        Surface surfaceK;
        Size sizeD;
        int i10;
        String strB;
        Surface surfaceN;
        Z z4 = this.b;
        C3627b c3627b = z4.f6916v;
        boolean z7 = c3627b.b;
        String str = this.f7441a;
        if (z7) {
            Log.w(str, "generateRequestBuilder: camera device is closed", new Object[0]);
            throw new IllegalStateException("generateRequestBuilder: camera device is closed.");
        }
        CaptureRequest.Builder builderA = c3627b.a(EnumC3628c.b, z4.f6871F.b);
        boolean z10 = z4.f6871F.f6521a.f6729q1;
        G0 g02 = z4.f6868D;
        if (z10) {
            boolean z11 = C3593b.f29847h;
            Surface surfaceN2 = (C3593b.C0436b.f29857a.R() || this.f7567C) ? g02.n(1) : g02.n(5);
            Size sizeD2 = Xb.E.d(surfaceN2);
            this.f7485A = p(sizeD2);
            Log.d(str, String.format(Locale.ENGLISH, "[QCFA]add surface %s to capture request, size is: %s", surfaceN2, sizeD2), new Object[0]);
            builderA.addTarget(surfaceN2);
        } else {
            if (z4.q2() || z4.U()) {
                int iG = z4.G();
                this.f7457t = iG;
                if (this.f7570F) {
                    surfaceK = g02.h(iG, z4.r2());
                    sizeD = z4.d2();
                } else {
                    surfaceK = g02.k(iG, z4.r2());
                    sizeD = Xb.E.d(surfaceK);
                }
                this.f7571G = z4.H();
                Locale locale = Locale.ENGLISH;
                Log.d(str, String.format(locale, "[SAT]add master surface %s to capture request, size is: %s", surfaceK, sizeD), new Object[0]);
                builderA.addTarget(surfaceK);
                int i11 = surfaceK == g02.n(0) ? 3 : 513;
                if (this.f7569E) {
                    Surface surfaceN3 = C3594c.f29863i ? g02.n(28) : g02.n(1);
                    Log.d(str, String.format(locale, "[SAT]add wide surface %s to capture request, size is: %s", surfaceN3, Xb.E.d(surfaceN3)), new Object[0]);
                    this.f7572H = F3.f.T().x();
                    builderA.addTarget(surfaceN3);
                    MiCameraCompat.instance().applySatFusionEnabled(builderA, true);
                    MiCameraCompat.instance().applySatFusionType(builderA, this.f7568D.d());
                    i11 = 514;
                } else {
                    MiCameraCompat.instance().applySatFusionEnabled(builderA, false);
                    MiCameraCompat.instance().applySatFusionType(builderA, v9.d.b.d());
                }
                Log.d(str, C0644w3.i("[SAT]combinationMode: ", i11), new Object[0]);
                this.f7485A = q(sizeD, 35, i11);
            } else {
                for (Surface surface : Y5.d.c(g02.m())) {
                    if (surface != g02.n(15) && surface != g02.n(34) && surface != g02.n(16) && surface != g02.n(17) && surface != g02.n(32) && surface != g02.n(33)) {
                        Log.d(str, String.format(Locale.ENGLISH, "add surface %s to capture request, size is: %s", surface, Xb.E.d(surface)), new Object[0]);
                        builderA.addTarget(surface);
                    }
                }
                this.f7486u = z4.f6871F.f6521a.f6688i;
                boolean z12 = C3593b.f29847h;
                C3593b c3593b = C3593b.C0436b.f29857a;
                c3593b.H();
                if (c3593b.L() || c3593b.M() || c3593b.U()) {
                    this.f7485A = p(this.f7486u);
                }
            }
            if (this.d == 36864) {
                this.f7571G = z4.e2(z4.f6871F.f6521a.c());
                this.f7572H = z4.f2(z4.f6871F.f6521a.c());
            }
            if (!C3594c.f29863i && (i10 = this.d) != 36865 && i10 != 36867 && ((!z4.R() || this.d != 36869) && !Z.a.f().R())) {
                Surface surface2 = g02.f6535n;
                Log.d(str, String.format(Locale.ENGLISH, "add preview surface %s to capture request, size is: %s", surface2, Xb.E.d(surface2)), new Object[0]);
                builderA.addTarget(surface2);
            }
        }
        boolean z13 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.B1() && (surfaceN = g02.n(17)) != null) {
            Log.d(str, "add tuning surface to capture request, size is: %s", Xb.E.d(surfaceN));
            builderA.addTarget(surfaceN);
        }
        K.h(builderA, ((Integer) z4.f6862A.get(CaptureRequest.CONTROL_AF_MODE)).intValue());
        z4.D1(builderA, 3);
        if (this.f7567C && Z.a.f().K()) {
            MiCameraCompat.instance().applyMfnrEnable(builderA, false);
        } else if (Z.a.f().K() && Z.a.i().f21932B) {
            MiCameraCompat.instance().applyMfnrEnable(builderA, true);
        }
        boolean z14 = z4.f6871F.f6521a.f6729q1;
        C0996g c0996g = z4.f6870E;
        if (z14) {
            if (C3594c.f29863i) {
                Log.d(str, "enable remosaic capture hint", new Object[0]);
                MiCameraCompat.instance().applyRemosaicHint(builderA, true);
            }
            Log.d(str, "apply remosaic capture request: " + this.f7567C, new Object[0]);
            MiCameraCompat.instance().applyRemosaicEnabled(builderA, this.f7567C);
            if (this.f7567C && C0998h.G2(c0996g)) {
                MiCameraCompat.instance().applyNoiseReduction(builderA, false);
            }
            Size size = z4.f6871F.f6521a.f6693j;
            if (size != null) {
                d6.K.d(builderA, d6.s.K3, new Size(size.getWidth(), size.getHeight()));
            }
        }
        d6.K.d(builderA, d6.s.f21262M3, Byte.valueOf(z4.f6871F.f6521a.f6692i3));
        if (C3594c.f29863i && z4.f6871F.f6521a.f6620R0) {
            Integer numM = M.m(this.f7488w);
            Log.d(str, A.W.e("apply specshot mode capture request: ", numM), new Object[0]);
            if (numM != null) {
                MiCameraCompat.instance().applySpecshotMode(builderA, numM.intValue());
            }
        }
        K.i(builderA, 3, z4.f6871F.f6521a);
        H h10 = z4.f6871F.f6521a;
        boolean z15 = h10.e2;
        boolean z16 = h10.f6666c3;
        boolean z17 = z4.f6871F.f6521a.f6673e3;
        int iX = z4.x();
        Log.d(str, "generateRequestBuilder.isAiShutterExistMotion: " + z15 + ", isHQQuickShot:" + z16 + ", isMixedQuickShotEnabled:" + z17 + ", numOfHQQuickShots:" + iX + ", isLLSEnabled:" + z4.f6871F.f6521a.f6596L0, new Object[0]);
        if (z4.f6871F.f6521a.f6706l3) {
            Log.d(str, C0644w3.i("isHQQuickShot Do not apply hwmfnr. numOfHQQuickShots:", iX), new Object[0]);
            this.f7447j = false;
            MiCameraCompat.instance().applyMfnrEnable(builderA, false);
            MiCameraCompat.instance().applyMultiFrameInputNum(builderA, 1);
        }
        if (z16) {
            MiCameraCompat.instance().applyHighQualityQuickShot(builderA, (byte) 1);
            if (z4.f6871F.f6521a.f6624S0) {
                MiCameraCompat.instance().applyLimitMfnrNumFrames(builderA, (byte) 1);
            } else {
                MiCameraCompat.instance().applyLimitMfnrNumFrames(builderA, (byte) 0);
            }
        }
        this.f7449l = z4.f6871F.f6521a.a();
        if (C0998h.t2(c0996g) && (strB = b()) != null) {
            K.m0(builderA, c0996g, strB);
        }
        d6.K.d(builderA, d6.s.f21417q3, Integer.valueOf(z4.f6871F.f6521a.Y2));
        if (z4.f6871F.f6521a.f6697j3) {
            MiCameraCompat.instance().applyNotificationTrigger(builderA, true);
        }
        if (c0996g != null && c0996g.B0(d6.s.f21277P3.b())) {
            MiCameraCompat.instance().applyThirdPartSnapshot(builderA, z4.f6871F.f6521a.f6711m3);
        }
        return builderA;
    }
}
