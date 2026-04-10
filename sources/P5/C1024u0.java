package P5;

import A.B2;
import A.C0570h3;
import A.C0589l2;
import A.C0644w3;
import android.graphics.Rect;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.media.ImageReader;
import android.os.Parcelable;
import android.util.Size;
import android.view.Surface;
import com.android.camera.b;
import com.android.camera.log.Log;
import com.android.camera.log.LogK;
import com.android.camera2.compat.MiCameraCompat;
import com.xiaomi.camera.imagecodec.FeatureSetting;
import com.xiaomi.camera.imagecodec.OutputConfiguration;
import com.xiaomi.camera.imagecodec.QueryFeatureSettingParameter;
import com.xiaomi.camera.isp.IspInterfaceIO;
import com.xiaomi.engine.BufferFormat;
import com.xiaomi.engine.CameraOperationMode;
import com.xiaomi.engine.PreProcessData;
import d6.C2215h;
import java.util.ArrayList;
import r9.C3230a;
import r9.C3231b;
import v9.C3497a;
import w7.C3593b;
import w7.C3594c;
import x9.EnumC3628c;

/* JADX INFO: renamed from: P5.u0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1024u0 extends AbstractC1013o0<P9.o> {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final a1 f7542B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public boolean f7543C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public int f7544D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public int f7545E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public int f7546F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public FeatureSetting f7547G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public boolean f7548H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final int f7549I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public Surface f7550J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public Surface f7551K;
    public Size L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public Size f7552M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public int f7553N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public P9.o f7554O;

    public C1024u0(Z z4, CaptureResult captureResult, C3497a c3497a) {
        super(z4, c3497a);
        this.f7549I = 11;
        this.f7553N = -1;
        this.f7488w = captureResult;
        this.f7542B = z4.f6903m0;
    }

    @Override // P5.AbstractC1001i0
    public final String f() {
        return "ShotParallelRawBurst";
    }

    @Override // P5.AbstractC1001i0
    public final void k() {
        boolean zA0;
        if (!this.f7548H) {
            x();
        }
        this.f7490y = true;
        this.f7544D = this.f7547G.getFrameCount();
        Z z4 = this.b;
        H h10 = z4.f6871F.f6521a;
        boolean z7 = h10.f6560C2;
        String str = this.f7441a;
        if (z7) {
            C0996g c0996g = z4.f6870E;
            if (c0996g != null) {
                if (h10.f6689i0) {
                    boolean z10 = C3593b.f29847h;
                    if (C3593b.C0436b.f29857a.e.h7()) {
                        Log.d(str, "flash disable anchor", new Object[0]);
                    }
                }
                boolean zI = Z.a.f().I();
                int i10 = 1 ^ (zI ? 1 : 0);
                if (this.f7543C) {
                    zA0 = C0998h.A0(i10, 9, c0996g);
                    Log.d(str, A.O.b("ainr anchor frame ", zA0), new Object[0]);
                } else {
                    zA0 = C0998h.A0(i10, zI ? 8 : 103, c0996g);
                    Log.d(str, A.O.b("mnfr anchor frame ", zA0), new Object[0]);
                }
            }
            this.f7450m = zA0;
            this.f7451n = d(this.f7549I);
            this.f7452o = z4.f6871F.f6521a.f6679g;
            Log.d(str, "anchorFrame=" + this.f7450m + " ,soundTime=" + this.f7451n, new Object[0]);
        }
        Log.d(str, "anchor frame not enabled", new Object[0]);
        zA0 = false;
        this.f7450m = zA0;
        this.f7451n = d(this.f7549I);
        this.f7452o = z4.f6871F.f6521a.f6679g;
        Log.d(str, "anchorFrame=" + this.f7450m + " ,soundTime=" + this.f7451n, new Object[0]);
    }

    @Override // P5.AbstractC1001i0
    public final void m() {
        String str = this.f7441a;
        Z z4 = this.b;
        try {
            C1022t0 c1022t0 = new C1022t0(this);
            CaptureRequest.Builder builderW = w();
            long[] tuningIndexes = this.f7547G.getTuningIndexes();
            ArrayList arrayList = new ArrayList();
            for (int i10 = 0; i10 < this.f7544D; i10++) {
                if (tuningIndexes != null) {
                    if (tuningIndexes.length > i10) {
                        MiCameraCompat.instance().applyIspTuningIndex(builderW, tuningIndexes[i10]);
                    } else if (tuningIndexes.length > 0) {
                        Log.w(str, "startSessionCapture: apply tuningIndexes[0] for frame " + i10, new Object[0]);
                        MiCameraCompat.instance().applyIspTuningIndex(builderW, tuningIndexes[0]);
                    }
                }
                MiCameraCompat.instance().applyIspFrameIndex(builderW, i10);
                arrayList.add(builderW.build());
            }
            PreProcessData preProcessDataR = r(builderW.build(), new BufferFormat(this.f7552M.getWidth(), this.f7552M.getHeight(), z4.f6871F.f6521a.f6682g3 ? 37 : 32), C0998h.i(z4.f6870E));
            if (preProcessDataR != null) {
                u(preProcessDataR);
            }
            LogK.i(str, "startSessionCapture request number: " + arrayList.size());
            L3.l.g().c("algo_prepare_capture");
            L3.l.g().m("algo_device_capture");
            L3.l.g().c("shot_prepare_capture");
            L3.l.g().m("shot_device_capture");
            O0.a.a("MiCamera2ShotParallelRawBurst for camera " + z4.f6950a, (CaptureRequest) arrayList.get(0));
            this.f7489x = z4.q().captureBurst(arrayList, c1022t0, this.f7442c) + "_" + hashCode();
            C0570h3.a(z4.hashCode(), this.f7544D);
        } catch (CameraAccessException e) {
            Log.e(str, e.getMessage(), new Object[0]);
            z4.c0(e.getReason());
        } catch (IllegalStateException e2) {
            Log.e(str, e2.getMessage(), new Object[0]);
            z4.c0(257);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final CaptureRequest.Builder w() throws IllegalStateException, CameraAccessException {
        a1 a1Var;
        Z z4 = this.b;
        CaptureRequest.Builder builderA = z4.f6916v.a(EnumC3628c.b, z4.f6871F.b);
        C0996g c0996g = z4.f6870E;
        G0 g02 = z4.f6868D;
        String str = this.f7441a;
        if (c0996g == null) {
            Log.d(str, "generateRequestBuilder: add Preview", new Object[0]);
            builderA.addTarget(g02.f6535n);
        } else {
            if (c0996g.f7398u4 == null) {
                d6.J<CameraCharacteristics.Key<Boolean>> j10 = C2215h.f21013b3;
                if (c0996g.B0(j10.b())) {
                    Boolean bool = (Boolean) d6.K.g(c0996g.d, j10, 47806);
                    c0996g.f7398u4 = Boolean.valueOf(bool != null && bool.booleanValue());
                } else {
                    c0996g.f7398u4 = Boolean.FALSE;
                }
            }
            if (!c0996g.f7398u4.booleanValue()) {
            }
        }
        builderA.addTarget(this.f7551K);
        int i10 = z4.f6950a;
        int iA = C3231b.a(i10);
        if (z4.q2() || z4.U()) {
            this.f7457t = z4.G();
            MiCameraCompat.instance().applyNotificationTrigger(builderA, true);
            if (this.f7550J == g02.n(0)) {
                iA = 3;
            }
        } else if (F3.f.T().h() == i10 && C3593b.C0436b.f29857a.e.R6()) {
            iA = 4;
        } else if (z4.R()) {
            iA = 17;
        }
        Log.d(str, C0644w3.i("combinationMode: ", iA), new Object[0]);
        if (com.android.camera.module.L.k()) {
            this.f7485A = o(CameraOperationMode.SESSION_OPERATION_MODE_MANUAL, this.L, 35, iA);
        } else {
            this.f7485A = q(this.L, 35, iA);
        }
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (c3593b.B1()) {
            Surface surfaceN = g02.n(16);
            if (surfaceN != null) {
                Log.d(str, "add tuning surface to capture request, size is: %s", Xb.E.d(surfaceN));
                builderA.addTarget(surfaceN);
            }
            if (this.f7450m && !z4.f6871F.f6521a.f6649Z) {
                ImageReader imageReader = g02.f6527f;
                Log.d(str, "add preview callback " + z4.f6873H, new Object[0]);
                if ((16 & z4.f6873H) != 0 && imageReader != null) {
                    Log.d(str, "add preview target", new Object[0]);
                    builderA.addTarget(imageReader.getSurface());
                }
            }
        }
        K.i(builderA, 3, z4.f6871F.f6521a);
        z4.D1(builderA, 3);
        MiCameraCompat.instance().applyIspMetaType(builderA, (byte) 1);
        MiCameraCompat.instance().applyIspFrameCount(builderA, this.f7544D);
        MiCameraCompat.instance().applyIspPackedRawSupport(builderA, 1);
        MiCameraCompat.instance().applyIspPackedRawEnable(builderA, 1);
        int i11 = z4.f6871F.f6521a.f6645X2;
        int i12 = i11 != 3 ? i11 != 4 ? this.f7543C ? 2 : 1 : 6 : 5;
        Log.d(str, B2.e(i11, i12, "motionAlgoType: ", " tuningHint: "), new Object[0]);
        MiCameraCompat.instance().applyIspTuningHint(builderA, i12);
        if (C3594c.f29863i) {
            MiCameraCompat.instance().copyAiSceneFromCaptureResultToRequest(this.f7488w, builderA);
        }
        if (c0996g != null) {
            if (c0996g.f7344n4 == null) {
                d6.J<CameraCharacteristics.Key<Boolean>> j11 = C2215h.Y2;
                if (c0996g.B0(j11.b())) {
                    Boolean bool2 = (Boolean) d6.K.g(c0996g.d, j11, 47806);
                    Log.d("CameraCapabilities", "isSupportDoZipWithBss" + bool2, new Object[0]);
                    c0996g.f7344n4 = Boolean.valueOf(bool2 != null && bool2.booleanValue());
                } else {
                    c0996g.f7344n4 = Boolean.FALSE;
                }
            }
            if (c0996g.f7344n4.booleanValue()) {
                MiCameraCompat.instance().applyDoZipWithBss(builderA, 1);
            }
        }
        boolean z7 = z4.f6871F.f6521a.f6680g0 != 0;
        if ((c3593b.e.g() && z7) || ((a1Var = this.f7542B) != null && !a1Var.f6992g.f7017a)) {
            MiCameraCompat.instance().applyHDR(builderA, false);
        }
        if (z4.f6871F.f6521a.f6616Q0 && 3 == i11) {
            MiCameraCompat.instance().applySuperResolution(builderA, false);
            Log.d(str, "disalbe SR tag when ais1 replace SR", new Object[0]);
            Rect rectG = Ch.j.g(this.f7487v, z4.f6871F.f6521a.f6658b0);
            Log.d(str, B2.f(rectG, "sr set mtkCrop = "), new Object[0]);
            MiCameraCompat.instance().applyPostProcessCropRegion(builderA, rectG);
        }
        this.f7449l = z4.f6871F.f6521a.a();
        d6.K.d(builderA, d6.s.f21417q3, Integer.valueOf(z4.f6871F.f6521a.Y2));
        String strB = b();
        if (strB != null) {
            K.m0(builderA, c0996g, strB);
        }
        return builderA;
    }

    public final void x() {
        Size size;
        int iIntValue;
        Z z4 = this.b;
        int i10 = 0;
        String str = this.f7441a;
        Log.d(str, "initFeatureSetting: E", new Object[0]);
        try {
            this.f7551K = z4.f6868D.n(15);
        } catch (RuntimeException unused) {
        }
        if (this.f7551K == null) {
            this.f7548H = true;
            Log.w(str, "initFeatureSetting: raw surface hasn't been initialized", new Object[0]);
            return;
        }
        Integer numM = null;
        H h10 = z4 != null ? z4.f6871F.f6521a : null;
        if (h10 == null) {
            this.f7548H = true;
            Log.w(str, "initFeatureSetting: null camera configs", new Object[0]);
            return;
        }
        int iG = (z4.q2() || z4.U()) ? z4.G() : z4.f6950a;
        Log.d(str, C0644w3.i("initFeatureSetting: activeCameraId = ", iG), new Object[0]);
        Surface surfaceK = z4.f6868D.k(iG, z4.r2());
        this.f7550J = surfaceK;
        if (surfaceK == null) {
            this.f7548H = true;
            Log.w(str, "initFeatureSetting: yuvSurface is null", new Object[0]);
            return;
        }
        this.f7553N = iG;
        int i11 = 2;
        if (z4.r2()) {
            if (iG == 1) {
                size = h10.L;
            } else if (iG == 2) {
                size = h10.f6599M;
            } else if (iG == 3) {
                size = h10.f6603N;
            } else if (iG != 4) {
                Log.e("CameraConfigs", C0644w3.i("getActiveRawSize: invalid satMasterCameraId ", iG), new Object[0]);
                size = h10.f6599M;
            } else {
                size = h10.f6607O;
            }
            Log.d("CameraConfigs", "getActiveRawSize: cameraId = " + iG + ", size = " + size, new Object[0]);
        } else {
            size = h10.f6712n;
            Log.d("CameraConfigs", C0644w3.j("getActiveRawSize: ", size), new Object[0]);
        }
        this.f7552M = size;
        this.L = Xb.E.d(this.f7550J);
        Log.d(str, "initFeatureSetting: rawInputSize = " + this.f7552M + ", yuvInputSize = " + this.L, new Object[0]);
        Size size2 = h10.f6693j;
        int width = size2 == null ? this.L.getWidth() : size2.getWidth();
        int height = size2 == null ? this.L.getHeight() : size2.getHeight();
        if (width != this.L.getWidth() || height != this.L.getHeight()) {
            Log.d(str, C0644w3.j("initFeatureSetting: outputSize = ", size2), new Object[0]);
        }
        OutputConfiguration outputConfiguration = new OutputConfiguration(width, height, h10.f6634V);
        CaptureResult captureResult = this.f7488w;
        if (b.c.f12763a.a() != null && captureResult != null) {
            int i12 = h10.f6645X2;
            if (i12 == 3) {
                this.f7543C = true;
            } else if (i12 != 4) {
                numM = M.m(captureResult);
                boolean z7 = (3 == h10.f6684h0 || numM == null || (numM.intValue() != 1 && numM.intValue() != 2) || h10.f6673e3) ? false : true;
                this.f7543C = z7;
                if (!z7) {
                    i11 = 1;
                }
            } else {
                this.f7543C = true;
                i11 = 8;
            }
            StringBuilder sbB = C0589l2.b(i12, i11, "motionAlgoType: ", " featureType: ", ", specshotMode ");
            sbB.append(numM);
            Log.d(str, sbB.toString(), new Object[0]);
            Parcelable parcelableB = C3230a.b(captureResult);
            long jLongValue = h10.f6738s0;
            Log.d(str, V1.A.c(jLongValue, "default exposureTime: "), new Object[0]);
            if (3 == i12 || 4 == i12) {
                Integer num = (Integer) d6.K.j(this.f7488w, d6.I.f20838r1, 47806);
                iIntValue = num != null ? num.intValue() : 0;
                Integer num2 = (Integer) d6.K.j(this.f7488w, d6.I.f20834q1, 47806);
                if (num2 != null) {
                    jLongValue = num2.longValue();
                }
                Log.v(str, "initFeatureSetting: aiShutIso=" + num + " aiShutExposureTime=" + num2);
            } else {
                iIntValue = 0;
            }
            if (iIntValue == 0 || jLongValue == 0) {
                Integer num3 = (Integer) captureResult.get(CaptureResult.SENSOR_SENSITIVITY);
                if (num3 != null) {
                    iIntValue = num3.intValue();
                }
                Long l8 = (Long) captureResult.get(CaptureResult.SENSOR_EXPOSURE_TIME);
                if (l8 != null && jLongValue == 0) {
                    jLongValue = l8.longValue();
                    Log.d(str, V1.A.c(jLongValue, "preview exposureTime: "), new Object[0]);
                }
            }
            this.f7547G = com.android.camera.b.b().queryFeatureSetting(C0998h.F1(z4.f6870E) ? new IspInterfaceIO(this.L, this.f7552M, outputConfiguration, 37) : new IspInterfaceIO(this.L, this.f7552M, outputConfiguration), parcelableB, new QueryFeatureSettingParameter.Builder().setActiveCameraId(iG).setExposureTime(jLongValue).setISO(iIntValue).setFeatureType(i11).setQuickShot(h10.f6673e3).build(), true);
            StringBuilder sbG = Mf.f.g(i11, "featureType ", ", initFeatureSetting: ");
            sbG.append(this.f7547G);
            i10 = 0;
            Log.d(str, sbG.toString(), new Object[0]);
            this.f7548H = true;
        }
        Log.d(str, "initFeatureSetting: X", new Object[i10]);
    }

    public final boolean y() {
        if (com.android.camera.data.data.j.X() && M.l(this.f7488w)) {
            return false;
        }
        if (!this.f7548H) {
            x();
        }
        FeatureSetting featureSetting = this.f7547G;
        return featureSetting != null && featureSetting.getFrameCount() > 0;
    }
}
