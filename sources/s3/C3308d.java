package s3;

import A.C0586l;
import A.C0594m2;
import A.C0612q0;
import A.C0644w3;
import A.O;
import A.S;
import A3.C0677e0;
import A3.C0714o0;
import A3.C0720q0;
import A3.C0740x0;
import F3.r;
import F3.s;
import L3.l;
import P5.AbstractC0984a;
import P5.C0996g;
import P5.C0998h;
import P5.C1000i;
import P5.C1002j;
import P5.C1004k;
import P5.C1010n;
import P5.C1014p;
import P5.C1016q;
import P5.C1019s;
import P5.C1021t;
import P5.C1023u;
import P5.C1027w;
import P5.C1029x;
import P5.C1031y;
import P5.C1033z;
import P5.G;
import P5.H;
import P5.Z0;
import P5.a1;
import V1.A;
import W0.B;
import W0.C1110b;
import W0.x;
import W0.y;
import Xb.C1113c;
import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.MeteringRectangle;
import android.media.CameraProfile;
import android.util.Range;
import android.util.Size;
import androidx.annotation.Nullable;
import b0.A0;
import b0.C1289b0;
import b0.C1306k;
import b0.F;
import b0.U;
import b0.U0;
import b0.V;
import c0.C1409a;
import c0.C1410b;
import c0.C1411c;
import com.android.camera.data.data.o;
import com.android.camera.data.data.v;
import com.android.camera.effect.EffectController;
import com.android.camera.features.mode.pro.photo.ProModule;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogK;
import com.android.camera.module.BaseModule;
import com.android.camera.module.K;
import com.android.camera.module.L;
import com.android.camera.module.VideoModule;
import com.android.camera.module.video.D;
import com.android.camera.module.video.q;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.cloudfilter.constant.CameraType;
import com.xiaomi.camera.cloudfilter.entity.CloudFilterItem;
import com.xiaomi.camera.rx.CameraSchedulers;
import com.xiaomi.engine.ResultData;
import com.xiaomi.onetrack.util.ab;
import d6.C2215h;
import d6.J;
import dc.RunnableC2236a;
import defpackage.C0491;
import e0.p;
import f0.C2292E;
import f0.C2317t;
import f0.C2319v;
import f0.W;
import f0.b0;
import f0.d0;
import f0.q0;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicBoolean;
import s0.C3294f;
import v3.C3470n;
import w7.C3593b;
import w7.C3594c;
import w9.C3596a;

/* JADX INFO: renamed from: s3.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C3308d implements InterfaceC3314j {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public int f28162A;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public Size f28164C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public int f28165D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public boolean f28166E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public volatile boolean f28167F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public r f28168G;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public int f28171J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public Size f28172K;
    public int L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public C0996g f28173M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public a f28174N;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile AbstractC0984a f28175a;
    public final BaseModule b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f28176c;
    public int d;
    public boolean e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile boolean f28179h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public volatile boolean f28181j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public C3307c f28182k;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f28185n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f28186o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f28187p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f28188q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f28189r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f28190s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f28191t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f28192u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f28193v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f28194w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f28195x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f28196y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public float f28197z;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AtomicBoolean f28177f = new AtomicBoolean(false);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile int f28178g = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile int f28180i = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f28183l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public volatile int f28184m = 0;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final Object f28163B = new Object();

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public float f28169H = 1.0f;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final G f28170I = new G();

    /* JADX INFO: renamed from: s3.d$a */
    public static class a implements l.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakReference<C3308d> f28198a;

        public a(C3308d c3308d) {
            this.f28198a = new WeakReference<>(c3308d);
        }

        @Override // L3.l.a
        public final void S(L3.a aVar) {
            BaseModule baseModule;
            C3308d c3308d = this.f28198a.get();
            if (c3308d == null || (baseModule = c3308d.b) == null) {
                return;
            }
            baseModule.getModuleCallback().S(aVar);
        }

        @Override // L3.l.a
        @JacocoForceIgnore
        public final void T() {
            C3308d c3308d = this.f28198a.get();
            if (c3308d == null) {
                Log.d("BaseModuleCameraManager", "PerformanceListener: baseModuleCameraManager is null!", new Object[0]);
                return;
            }
            G g2 = c3308d.f28170I;
            if (g2 == null) {
                Log.d("BaseModuleCameraManager", "PerformanceListener: configManager is null!", new Object[0]);
                return;
            }
            BaseModule baseModule = c3308d.b;
            if (baseModule == null) {
                Log.d("BaseModuleCameraManager", "PerformanceListener: module is null!", new Object[0]);
                return;
            }
            try {
                g2.c().ifPresent(new C0612q0(baseModule.getModuleIndex(), 1));
            } catch (Exception unused) {
                Log.d("CameraConfigManager", "device was crash, there is no way to notify hal flush offline log", new Object[0]);
            }
        }

        @Override // L3.l.a
        public final String U(int i10) {
            p pVar = (p) Z.a.f().v(p.class);
            return pVar == null ? "Unknown" : pVar.k(i10, !pVar.v(i10));
        }

        @Override // L3.l.a
        public final long getCaptureExposureTime() {
            BaseModule baseModule;
            C3308d c3308d = this.f28198a.get();
            if (c3308d == null || (baseModule = c3308d.b) == null) {
                return 0L;
            }
            return baseModule.getCaptureExposureTime();
        }
    }

    public C3308d(BaseModule baseModule) {
        this.b = baseModule;
    }

    @Override // s3.InterfaceC3314j
    @JacocoIgnore(ignore = false, key = "isSupport3SATZoomingOptimization", type = 0)
    public final void A(byte b) {
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.I2() && C3593b.u() && this.f28175a != null) {
            this.f28175a.s().f6691i2 = b;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003a  */
    @Override // s3.InterfaceC3314j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0() {
        boolean z4;
        if (x0() || Q1.e.c().d() || C3294f.w()) {
            boolean z7 = C3593b.f29847h;
            z4 = C3593b.C0436b.f29857a.e.d5() && o.J() && com.android.camera.data.data.h.A(this.b.getModuleIndex(), x0());
        }
        this.f28170I.f6521a.f6724p1 = z4;
    }

    @Override // s3.InterfaceC3314j
    public final void B() {
        G g2;
        H h10;
        w9.c cVarClone;
        HashMap<Integer, Float> map;
        if (this.b.getModuleIndex() == 171 && C0998h.w1(this.f28173M) && (h10 = (g2 = this.f28170I).f6521a) != null) {
            w9.c cVar = h10.f6571E3;
            if (cVar == null) {
                b0 b0Var = (b0) Z.a.i().v(b0.class);
                cVarClone = new w9.c();
                C3596a c3596a = b0Var.f21786a;
                cVarClone.f29901k = c3596a.f29880m;
                cVarClone.f29894a = c3596a.f29881n;
                cVarClone.b = c3596a.f29871a;
                cVarClone.f29895c = c3596a == null ? 0 : c3596a.b;
                cVarClone.d = c3596a == null ? 0 : c3596a.f29872c;
                cVarClone.e = c3596a == null ? 0 : c3596a.d;
            } else {
                cVarClone = cVar.clone();
            }
            int i10 = h10.f6601M1;
            float f10 = h10.f6658b0;
            cVarClone.f29896f = f10;
            String str = h10.I1;
            if (str != null) {
                cVarClone.f29897g = Ch.j.h(0.0f, str);
            } else {
                b0 b0Var2 = (b0) Z.a.i().v(b0.class);
                C3596a c3596a2 = b0Var2.f21786a;
                if (c3596a2 == null) {
                    map = null;
                } else {
                    int size = c3596a2.f29875h.size();
                    int i11 = 0;
                    while (true) {
                        if (i11 >= size) {
                            map = null;
                            break;
                        }
                        C3596a c3596a3 = b0Var2.f21786a;
                        kotlin.jvm.internal.l.c(c3596a3);
                        if (c3596a3.f29875h.get(i11).f29886a <= f10) {
                            C3596a c3596a4 = b0Var2.f21786a;
                            kotlin.jvm.internal.l.c(c3596a4);
                            if (f10 <= c3596a4.f29875h.get(i11).b) {
                                C3596a c3596a5 = b0Var2.f21786a;
                                kotlin.jvm.internal.l.c(c3596a5);
                                map = c3596a5.f29875h.get(i11).f29891i;
                                break;
                            }
                        }
                        i11++;
                    }
                    if (map == null) {
                        C3596a c3596a6 = b0Var2.f21786a;
                        kotlin.jvm.internal.l.c(c3596a6);
                        map = c3596a6.f29875h.get(0).f29891i;
                    }
                }
                Float f11 = map != null ? map.get(Integer.valueOf(i10)) : null;
                cVarClone.f29897g = f11 != null ? f11.floatValue() : 0.0f;
            }
            cVarClone.f29898h = i10;
            cVarClone.f29899i = h10.x2;
            cVarClone.f29900j = h10.f6590J1 ? 1 : 0;
            H h11 = g2.f6521a;
            if (Objects.equals(h11.f6571E3, cVarClone)) {
                return;
            }
            h11.f6571E3 = cVarClone;
            Log.v("CameraConfigs", "setBokehRequestInfo: " + cVarClone.toString());
            g2.c().ifPresent(new C1021t(g2, 4));
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [s3.c] */
    @Override // s3.InterfaceC3314j
    @JacocoIgnore(ignore = false, key = "!isSupportMIVI2", type = 0)
    public final P9.j B0() {
        if (this.f28182k == null) {
            this.f28182k = new P9.j() { // from class: s3.c
                @Override // P9.j
                public final void a(int i10, Object obj) {
                    C3308d c3308d = this.f28161a;
                    BaseModule baseModule = c3308d.b;
                    if (baseModule == null || !baseModule.getModuleState().w()) {
                        Log.d("BaseModuleCameraManager", "died while receive result data from postprocessor", new Object[0]);
                        return;
                    }
                    if (i10 != 10) {
                        return;
                    }
                    long timeStamp = ((ResultData) obj).getTimeStamp();
                    Log.d("BaseModuleCameraManager", A.c(timeStamp, "get anchor timestamp "), new Object[0]);
                    if (c3308d.f28175a != null) {
                        c3308d.f28175a.n().a(timeStamp, c3308d.f28164C.getWidth(), c3308d.f28164C.getHeight(), String.valueOf(System.currentTimeMillis()), null);
                    }
                }
            };
        }
        return this.f28182k;
    }

    @Override // s3.InterfaceC3314j
    public final void C(boolean z4) {
        this.f28179h = z4;
    }

    @Override // s3.InterfaceC3314j
    public final void C0(r rVar) {
        this.f28168G = rVar;
    }

    @Override // s3.InterfaceC3314j
    public final int D() {
        return this.f28184m;
    }

    @Override // s3.InterfaceC3314j
    public final boolean D0() {
        return this.e;
    }

    @Override // s3.InterfaceC3314j
    public final void E(boolean z4) {
        if (this.f28175a != null) {
            this.f28175a.s().f6696j2 = z4;
        }
    }

    @Override // s3.InterfaceC3314j
    public final void E0() {
        this.e = true;
    }

    @Override // s3.InterfaceC3314j
    public final void F(boolean z4) {
        K moduleCallback = this.b.getModuleCallback();
        AbstractC0984a abstractC0984a = this.f28175a;
        if (moduleCallback == null || moduleCallback.isActivityPaused() || abstractC0984a == null || !this.b.getModuleState().w() || this.f28168G == null) {
            Log.e("BaseModuleCameraManager", "updateFocusArea: isAlive false", new Object[0]);
            return;
        }
        Log.d("BaseModuleCameraManager", O.b("updateFocusArea: isAFSaliencyCheck = ", z4), new Object[0]);
        if (z4) {
            r rVar = this.f28168G;
            rVar.m0(Ag.c.u(this.f28176c, ((C3305a) this.b.getAppStateMgr()).f28147c, 90), rVar.f2727X);
        }
        synchronized (this.f28163B) {
            try {
                Rect rectT0 = t0();
                Rect rectD = C0998h.d(this.f28173M);
                moduleCallback.zh().i(this.f28168G.n0(rectT0, rectD) != null);
                if (this.f28192u) {
                    this.f28170I.e(this.f28168G.n0(rectT0, rectD));
                }
                if (this.f28188q) {
                    if (z4) {
                        G g2 = this.f28170I;
                        MeteringRectangle[] meteringRectangleArrJ = this.f28168G.j(rectT0, rectD, false);
                        g2.getClass();
                        Log.v("CameraConfigManager", "setSaliencyOriginAFRegions");
                        H h10 = g2.f6521a;
                        if (!Arrays.equals(h10.d, meteringRectangleArrJ)) {
                            h10.d = meteringRectangleArrJ;
                            g2.c().ifPresent(new C1004k(g2, 4));
                        }
                    }
                    this.f28170I.f(this.f28168G.j(rectT0, rectD, z4));
                    if (z4) {
                        this.f28170I.S(this.f28168G.f2714J);
                    }
                }
                int focusMode = this.b.getFocusMode();
                if (!this.f28188q || focusMode == 0) {
                    abstractC0984a.q0();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (z4) {
            Bg.l.u(CameraSchedulers.sMainThreadScheduler, new RunnableC2236a(this, 6));
        }
    }

    @Override // s3.InterfaceC3314j
    @JacocoIgnore(ignore = false, key = "isAsdEnabled", type = 2)
    public final void F0(boolean z4) {
        boolean z7;
        if (this.f28175a != null) {
            G g2 = this.f28170I;
            H h10 = g2.f6521a;
            if (h10.f6730q2 != z4) {
                h10.f6730q2 = z4;
                z7 = true;
            } else {
                z7 = false;
            }
            Log.v("CameraConfigManager", "setASDEnable: " + z4);
            if (z7) {
                g2.c().ifPresent(new P5.r(g2, 2));
            }
            Log.d("BaseModuleCameraManager", O.b("updateASD call setASDEnable with ", z4), new Object[0]);
        }
    }

    @Override // s3.InterfaceC3314j
    public final boolean G() {
        return this.f28190s;
    }

    @Override // s3.InterfaceC3314j
    public final int G0() {
        return this.f28176c;
    }

    @Override // s3.InterfaceC3314j
    @JacocoIgnore(ignore = false, key = "isZoomSupported", type = 2)
    public final boolean H0() {
        return this.f28193v;
    }

    @Override // s3.InterfaceC3314j
    public final void I(C0996g c0996g) {
        this.f28185n = C0998h.u0(c0996g);
        this.f28186o = C0998h.x0(c0996g);
        this.f28188q = C0998h.w0(c0996g);
        boolean z4 = false;
        boolean z7 = C0998h.v0(c0996g) && this.b.getModuleIndex() != 227;
        this.f28192u = z7;
        boolean z10 = this.f28188q;
        boolean z11 = !z10 && z7 && this.f28185n;
        this.f28191t = z11;
        this.f28189r = z10 || z11;
        if (!L.n() && Z.a.f().g("pref_camera_ae_af_lock_support_key", true) && (this.f28188q || !x0() || this.f28191t)) {
            z4 = true;
        }
        this.f28190s = z4;
    }

    @Override // s3.InterfaceC3314j
    public final s I0() {
        return this.f28168G;
    }

    @Override // s3.InterfaceC3314j
    public final void J(int i10) {
        this.f28176c = i10;
    }

    @Override // s3.InterfaceC3314j
    @JacocoForceIgnore
    public final void J0(int i10) {
        this.f28183l = i10;
    }

    @Override // s3.InterfaceC3314j
    public final float K() {
        return this.f28169H;
    }

    @Override // s3.InterfaceC3314j
    public final boolean K0() {
        AbstractC0984a abstractC0984a = this.f28175a;
        return (abstractC0984a == null || abstractC0984a.K() == 0.0f) ? false : true;
    }

    @Override // s3.InterfaceC3314j
    public final Size L() {
        return this.f28164C;
    }

    @Override // s3.InterfaceC3314j
    public final Optional<AbstractC0984a> L0() {
        return Optional.ofNullable(this.f28175a);
    }

    @Override // s3.InterfaceC3314j
    public final void M() {
        float fH = Z.a.a().h("pref_camera_target_zoom_key", 0.0f);
        G g2 = this.f28170I;
        H h10 = g2.f6521a;
        if (fH != h10.f6550A2) {
            Log.d("CameraConfigs", S.e(fH, "setTargetZoom: "), new Object[0]);
            h10.f6550A2 = fH;
            g2.c().ifPresent(new C1002j(g2, 1));
        }
    }

    @Override // s3.InterfaceC3314j
    public final void M0() {
        Size sizeA = C3470n.a(this);
        H h10 = this.f28170I.f6521a;
        if (!Objects.equals(h10.f6588J, sizeA)) {
            h10.f6588J = sizeA;
        }
        Log.d("BaseModuleCameraManager", C0644w3.j("thumbnailSize=", sizeA), new Object[0]);
    }

    @Override // s3.InterfaceC3314j
    public final G N() {
        return this.f28170I;
    }

    @Override // s3.InterfaceC3314j
    public final Object N0() {
        return this.f28163B;
    }

    @Override // s3.InterfaceC3314j
    public final boolean O() {
        return this.f28186o;
    }

    @Override // s3.InterfaceC3314j
    public final void O0(int i10, q qVar) {
        Log.v("BaseModuleCameraManager", "capture: start");
        H h10 = this.f28170I.f6521a;
        if (h10.f6623S != i10) {
            h10.f6623S = i10;
        }
        this.f28170I.f6521a.f6653a = q3.b.j().f27599a.c();
        int jpegEncodingQualityParameter = CameraProfile.getJpegEncodingQualityParameter(this.f28176c, 2);
        Log.d("BaseModuleCameraManager", C0644w3.i("jpegQuality=", jpegEncodingQualityParameter), new Object[0]);
        this.f28170I.M(jpegEncodingQualityParameter);
        A0();
        if (Optional.ofNullable(this.f28175a).isPresent()) {
            this.f28175a.h(qVar);
        }
        Ib.i iVar = new Ib.i();
        iVar.f3746a = "key_common";
        Ib.g gVar = new Ib.g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.b(new A4.a(1));
        iVar.d();
    }

    @Override // s3.InterfaceC3314j
    public final void P() {
        int moduleIndex = this.b.getModuleIndex();
        C0996g c0996g = this.f28173M;
        if (c0996g.f7266d0 == null) {
            c0996g.f7266d0 = (Range[]) c0996g.d.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES);
        }
        Range<Integer>[] rangeArr = c0996g.f7266d0;
        if (rangeArr == null || rangeArr.length < 1) {
            Log.w("BaseModuleCameraManager", "updateFpsRange: no fps range is available", new Object[0]);
            return;
        }
        Range<Integer> rangeCreate = rangeArr[0];
        int i10 = D.i(this.f28175a.f6950a);
        if (i10 == 60) {
            if (o.o0(moduleIndex, this.f28175a.f6950a)) {
                float[] fArrN = C0998h.n(i10, this.f28173M);
                rangeCreate = new Range<>(Integer.valueOf(fArrN == null ? 30 : (int) fArrN[1]), Integer.valueOf(i10));
            } else {
                rangeCreate = new Range<>(Integer.valueOf(i10), Integer.valueOf(i10));
            }
        } else if (i10 == 0) {
            rangeCreate = o.o0(moduleIndex, this.f28175a.f6950a) ? new Range<>(24, 30) : new Range<>(30, 30);
        } else if (i10 == 24) {
            rangeCreate = Range.create(24, 24);
        } else {
            for (Range<Integer> range : rangeArr) {
                Log.d("BaseModuleCameraManager", "updateFpsRange: available fps:" + range, new Object[0]);
                if (((Integer) rangeCreate.getUpper()).intValue() < ((Integer) range.getUpper()).intValue() || (rangeCreate.getUpper() == range.getUpper() && ((Integer) rangeCreate.getLower()).intValue() < ((Integer) range.getLower()).intValue())) {
                    rangeCreate = range;
                }
            }
        }
        if (C3594c.f29863i && rangeCreate != null && (moduleIndex == 180 || moduleIndex == 164 || (moduleIndex == 169 && C3593b.C0436b.f29857a.r0()))) {
            long j10 = Long.parseLong(((A0) Z.a.a().v(A0.class)).getComponentValue(moduleIndex));
            Integer num = (Integer) rangeCreate.getUpper();
            int iIntValue = num.intValue();
            if ((iIntValue == 60 && j10 > 16670000) || (iIntValue == 30 && j10 > 33300000)) {
                rangeCreate = new Range<>(8, num);
            }
        }
        Log.d("BaseModuleCameraManager", "bestRange = " + rangeCreate, new Object[0]);
        this.f28170I.J(rangeCreate);
        this.f28170I.d0(rangeCreate);
    }

    @Override // s3.InterfaceC3314j
    public final void P0(boolean z4) {
        if (this.f28175a != null) {
            this.f28175a.s().f6701k2 = z4;
        }
    }

    @Override // s3.InterfaceC3314j
    public final void Q(boolean z4) {
        this.f28187p = z4;
    }

    @Override // s3.InterfaceC3314j
    @JacocoIgnore(ignore = false, key = "isZoomSupported", type = 2)
    public final void Q0(boolean z4) {
        this.f28193v = z4;
    }

    @Override // s3.InterfaceC3314j
    public final void R() {
        Log.d("BaseModuleCameraManager", "lockAEAF", new Object[0]);
        r rVar = this.f28168G;
        if (rVar != null) {
            rVar.f2733v = true;
        }
        this.f28166E = true;
    }

    @Override // s3.InterfaceC3314j
    public final void R0(AbstractC0984a abstractC0984a) {
        this.f28175a = abstractC0984a;
        if (this.f28175a != null) {
            this.L = this.f28175a.f6950a;
            C0996g c0996gP = this.f28175a.p();
            this.f28173M = c0996gP;
            G g2 = this.f28170I;
            g2.getClass();
            g2.b = new Z0(c0996gP);
            G g10 = this.f28170I;
            g10.getClass();
            g10.f6522c = new WeakReference<>(abstractC0984a);
            abstractC0984a.z0(this.f28170I);
            this.f28171J = this.f28175a.hashCode();
        }
    }

    @Override // s3.InterfaceC3314j
    public final int S() {
        return this.f28195x;
    }

    @Override // s3.InterfaceC3314j
    public final int S0() {
        return this.f28180i;
    }

    @Override // s3.InterfaceC3314j
    public final int T() {
        return this.f28194w;
    }

    @Override // s3.InterfaceC3314j
    public final void T0(int i10) {
        this.f28178g = i10;
    }

    @Override // s3.InterfaceC3314j
    public final boolean U() {
        return this.b.getModuleIndex() == 175;
    }

    @Override // s3.InterfaceC3314j
    @JacocoForceIgnore
    public final void U0() {
        if (this.f28175a != null) {
            G g2 = this.f28170I;
            g2.f6521a.f6715n2 = this.f28183l;
            g2.c().ifPresent(new C1029x(g2, 4));
        }
    }

    @Override // s3.InterfaceC3314j
    @JacocoIgnore(ignore = false, key = "isSupportedQcfa", type = 2)
    public final boolean V() {
        if (x0() && C0998h.u3(this.f28173M)) {
            boolean z4 = C3593b.f29847h;
            if (!C3593b.C0436b.f29857a.e.r1()) {
                if (C3593b.f29851l.contains(Integer.valueOf(this.b.getModuleIndex()))) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // s3.InterfaceC3314j
    public final void V0() {
        String componentValue;
        if (d1()) {
            if (L.j() || L.g()) {
                e0.q qVarF = Z.a.f();
                componentValue = ((b0.K) Z.a.a().v(b0.K.class)).getComponentValue(qVarF.B(qVarF.f21573r));
            } else {
                componentValue = Global.getContext().getString(O9.f.pref_camera_autoexposure_default);
            }
            int i10 = Ch.j.i(1, componentValue);
            G g2 = this.f28170I;
            g2.getClass();
            Log.v("CameraConfigManager", "setExposureMeteringMode: " + i10);
            H h10 = g2.f6521a;
            if (h10.f6573F0 != i10) {
                h10.f6573F0 = i10;
                g2.c().ifPresent(new C1027w(g2, 1));
            }
        }
    }

    @Override // s3.InterfaceC3314j
    public final boolean W() {
        return this.f28189r;
    }

    @Override // s3.InterfaceC3314j
    @JacocoIgnore(ignore = false, key = "isSupportVideoBokehAdjust", type = 2)
    public final void W0(boolean z4) {
        synchronized (this.f28163B) {
            try {
                if (this.f28175a != null && this.f28175a.s() != null) {
                    H hS = this.f28175a.s();
                    boolean z7 = z4 && C0998h.a3(this.f28173M);
                    if (hS.f6758w2 != z7) {
                        hS.f6758w2 = z7;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // s3.InterfaceC3314j
    public final boolean X() {
        BaseModule baseModule = this.b;
        if (baseModule.getModuleIndex() == 162 || baseModule.getModuleIndex() == 180) {
            Range<Integer> range = this.f28170I.f6521a.f6574F1;
            if (range != null) {
                return ((Integer) range.getUpper()).intValue() == 120;
            }
            Log.w("BaseModuleCameraManager", "isRecordVideo4K120FpsCamcorder: highSpeedFPSRange is null", new Object[0]);
        }
        return false;
    }

    @Override // s3.InterfaceC3314j
    public final void X0(boolean z4) {
        this.f28181j = z4;
    }

    @Override // s3.InterfaceC3314j
    public final void Y(Size size) {
        this.f28172K = size;
    }

    @Override // s3.InterfaceC3314j
    public final void Y0(boolean z4) {
        this.f28166E = z4;
    }

    @Override // s3.InterfaceC3314j
    public final int Z() {
        C0996g c0996g = this.f28173M;
        if (c0996g == null) {
            return 0;
        }
        if (c0996g.f7260c0 == null) {
            Integer num = (Integer) c0996g.d.get(CameraCharacteristics.STATISTICS_INFO_MAX_FACE_COUNT);
            c0996g.f7260c0 = Integer.valueOf(num != null ? num.intValue() : 0);
        }
        return c0996g.f7260c0.intValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x013b  */
    @Override // s3.InterfaceC3314j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Z0() {
        float fL0 = this.b.getZoomManager().l0();
        int i10 = this.f28175a.f6950a;
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        List listAsList = Arrays.asList(c3593b.e.R0().toUpperCase(Locale.ENGLISH).split(":"));
        boolean z7 = false;
        boolean z10 = (c3593b.e.d3() && fL0 >= Wb.g.f9889a && fL0 < Wb.g.d() && i10 == F3.f.T().F()) || (listAsList.contains("MACRO") && F3.f.T().h() == i10) || ((listAsList.contains("TELE") && F3.f.T().j() == i10) || ((listAsList.contains("ULTRA_TELE") && F3.f.T().s() == i10) || ((listAsList.contains("WIDE") && F3.f.T().x() == i10) || ((listAsList.contains("ULTRA_WIDE") && F3.f.T().A() == i10) || (listAsList.contains("SAT") && F3.f.T().F() == i10)))));
        if (!this.f28175a.s().f6593K0.a()) {
            z10 = true;
        }
        if (this.f28175a.a0() || (this.b.getModuleIndex() == 173 && c3593b.e.C1())) {
            z10 = false;
        }
        if (z10) {
            C0996g c0996gO = F3.f.T().F() == i10 ? F3.f.T().O(this.f28175a.H()) : this.f28175a.p();
            if (c0996gO != null) {
                if (c0996gO.f7164O1 == null) {
                    J<CameraCharacteristics.Key<Byte>> j10 = C2215h.f21126w0;
                    Byte b = c0996gO.B0(j10.b()) ? (Byte) d6.K.g(c0996gO.d, j10, d6.K.f20871a) : null;
                    c0996gO.f7164O1 = Boolean.valueOf(b != null && b.byteValue() == 1);
                }
                if (!c0996gO.f7164O1.booleanValue()) {
                }
            }
        } else {
            z7 = z10;
        }
        G g2 = this.f28170I;
        H h10 = g2.f6521a;
        if (h10.f6771z1 != z7) {
            h10.f6771z1 = z7;
            g2.c().ifPresent(new P5.D(g2, 2));
        }
    }

    @Override // s3.InterfaceC3314j
    public final boolean a() {
        return this.f28188q;
    }

    @Override // s3.InterfaceC3314j
    public final void a0(int i10) {
        if (d1() && C1113c.d(this.f28173M.Y(), i10)) {
            this.f28170I.I(i10);
        }
    }

    @Override // s3.InterfaceC3314j
    @JacocoForceIgnore
    public final void a1(boolean z4) {
        Optional.ofNullable(this.f28175a).map(new C0714o0(27)).ifPresent(new com.android.camera.module.r(z4, 1));
    }

    @Override // s3.InterfaceC3314j
    public final boolean b() {
        float fL0 = this.b.getZoomManager().l0();
        return x0() ? fL0 >= Wb.g.f9889a && fL0 < Wb.g.a() : fL0 >= Wb.g.f9889a && fL0 < 1.0f;
    }

    @Override // s3.InterfaceC3314j
    public final void b0(float f10) {
        this.f28169H = f10;
    }

    @Override // s3.InterfaceC3314j
    @JacocoIgnore(ignore = false, key = "!isSupportMIVI2", type = 0)
    public final int b1() {
        return this.f28171J;
    }

    @Override // s3.InterfaceC3314j
    public final void c(int i10) {
        this.f28180i = i10;
    }

    @Override // s3.InterfaceC3314j
    public final void c0(int i10) {
        this.f28174N = new a(this);
        l lVarG = l.g();
        Integer numValueOf = Integer.valueOf(i10);
        a aVar = this.f28174N;
        lVarG.getClass();
        lVarG.f4745m = i10;
        lVarG.f4748p.put(numValueOf, aVar);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v149, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r1v150, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r1v170, resolved type: java.lang.Object[] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01f5  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // s3.InterfaceC3314j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c1(int i10) {
        CloudFilterItem cloudFilterItem;
        int i11 = 5;
        int i12 = 4;
        int i13 = 2;
        boolean z4 = false;
        int i14 = 1;
        int i15 = 3;
        String str = SessionDescription.SUPPORTED_SDP_VERSION;
        if (i10 == 15) {
            String strL = L.k() ? Z.a.a().l("pref_qc_camera_iso_key", SessionDescription.SUPPORTED_SDP_VERSION) : SessionDescription.SUPPORTED_SDP_VERSION;
            V v2 = (V) Z.a.a().v(V.class);
            if (strL == null || strL.equals(SessionDescription.SUPPORTED_SDP_VERSION) || v2.g(this.b.getModuleIndex())) {
                this.f28175a.I0(0);
            } else {
                this.f28175a.I0(Math.min(Ch.j.i(0, strL), C0998h.w(this.f28173M)));
            }
        } else if (i10 == 16) {
            String str2 = L.k() ? (String) Z.a.a().t(A0.class).map(new C0586l(25)).orElse(SessionDescription.SUPPORTED_SDP_VERSION) : SessionDescription.SUPPORTED_SDP_VERSION;
            if (!((V) Z.a.a().v(V.class)).g(this.b.getModuleIndex())) {
                str = str2;
            }
            this.f28175a.L0(Z.a.i().f21954u);
            this.f28175a.B0(Long.parseLong(str));
        } else if (i10 == 68) {
            int iU = v.W() ? com.android.camera.data.data.h.U() : com.android.camera.data.data.h.K();
            if (iU == 200) {
                iU = P0.d.f6479w;
            }
            int i16 = P0.d.f6479w;
            if (iU == i16) {
                iU = 0;
            }
            boolean z7 = C3593b.f29847h;
            C3593b c3593b = C3593b.C0436b.f29857a;
            boolean zD7 = c3593b.e.d7();
            G g2 = this.f28170I;
            g2.f6521a.f6621R1 = zD7;
            g2.c().ifPresent(new C1002j(g2, i15));
            g2.f6521a.f6613P1 = iU;
            g2.c().ifPresent(new C1000i(g2, z ? 1 : 0));
            int value = com.android.camera.data.data.h.o0() ? CameraType.CAMERA_FRONT_ID.getValue() : this.f28176c;
            g2.f6521a.f6617Q1 = com.android.camera.data.data.h.T(iU, value);
            g2.c().ifPresent(new C1029x(g2, i13));
            HashMap map = S0.i.b;
            e0.q qVarF = Z.a.f();
            int iB = qVarF.B(qVarF.f21573r);
            int i17 = Integer.parseInt((b0.J.j(iB) ? (C2317t) Z.a.a().v(C1306k.class) : (C2317t) Z.a.i().v(C2317t.class)).getComponentValue(iB));
            int i18 = (i17 >> 8) == 18 ? Ch.j.i(0, String.valueOf(i17)) : Ch.j.i(0, String.valueOf(Integer.parseInt((b0.J.j(iB) ? (W) Z.a.a().v(b0.J.class) : (W) Z.a.i().v(W.class)).getComponentValue(iB))));
            EffectController.q().getClass();
            boolean zC = EffectController.C();
            int iG = EffectController.q().g();
            int iT = com.android.camera.data.data.h.T(iU, value);
            Fe.c cVar = new Fe.c();
            boolean zO6 = c3593b.e.O6();
            if (!c3593b.e.d7() || i18 == i16) {
                cloudFilterItem = null;
            } else {
                CloudFilterItem cloudFilterItemA = P0.f.a(i18);
                if (cloudFilterItemA != null) {
                    String[] strArrB = P0.f.b(cloudFilterItemA.getExtra());
                    cVar.f2926c = String.valueOf(cloudFilterItemA.getFilterId());
                    cVar.f2927f = iT;
                    cVar.e = Integer.parseInt(strArrB[0]);
                    cVar.d = Boolean.parseBoolean(strArrB[1]);
                    cVar.f2928g = Boolean.parseBoolean(strArrB[2]);
                    cVar.f2930i = Boolean.parseBoolean(strArrB[3]) && zO6;
                    cVar.f2934m = Boolean.parseBoolean(strArrB[4]);
                    cVar.f2935n = Boolean.parseBoolean(strArrB[5]);
                    cVar.f2936o = Boolean.parseBoolean(strArrB[6]);
                    cVar.f2931j = P0.f.e(strArrB[7].split(ab.b));
                    cVar.f2932k = true;
                }
                cloudFilterItem = cloudFilterItemA;
            }
            if (cloudFilterItem == null) {
                y yVar = B.f9470a.get(Integer.valueOf(i18 & 255));
                int iOrdinal = yVar != null ? yVar.ordinal() : 0;
                if (yVar != null && iOrdinal < y.values().length) {
                    C1110b c1110bB = x.b(yVar, zC, iG, iT);
                    cVar.f2926c = c1110bB.f9473j;
                    cVar.f2927f = iT;
                    cVar.e = c1110bB.f9472i;
                    EffectController.q().getClass();
                    cVar.d = EffectController.z(iOrdinal);
                    EffectController.q().getClass();
                    cVar.f2928g = EffectController.A(iOrdinal);
                    EffectController.q().getClass();
                    cVar.f2930i = EffectController.B(iOrdinal) && zO6;
                    EffectController.q().getClass();
                    int i19 = 65535 & iOrdinal;
                    if (i19 == 169) {
                        c3593b.e.getClass();
                    }
                    cVar.f2934m = false;
                    EffectController.q().getClass();
                    if (i19 == 171) {
                        c3593b.e.getClass();
                    }
                    cVar.f2935n = false;
                    cVar.f2936o = false;
                    cVar.f2931j = c1110bB.f9475l;
                    cVar.f2932k = false;
                }
            }
            StringBuilder sb2 = new StringBuilder("@CvEffect;");
            float[] fArr = cVar.f2931j;
            if (cVar.d) {
                sb2.append("SmoothStartValue=");
                sb2.append(fArr[0]);
                sb2.append(";Falloff=");
                sb2.append(fArr[1]);
                sb2.append(";SmoothEndValue=");
                sb2.append(fArr[2]);
                sb2.append(";DarkStrength=");
                sb2.append(fArr[3]);
                sb2.append(";");
            }
            if (cVar.f2928g) {
                sb2.append("NoiseStrength=");
                sb2.append(fArr[4]);
                sb2.append(";");
            }
            if (cVar.f2930i) {
                sb2.append("@SharpenEffect;SharpenIntensity=");
                sb2.append(fArr[5]);
                sb2.append(";");
            }
            sb2.append((char) 0);
            g2.c().ifPresent(new C0740x0(sb2.toString().getBytes(), 6));
            if (c3593b.e.B2()) {
                g2.f6521a.getClass();
            }
        } else if (i10 == 69) {
            boolean z10 = (v.W() ? com.android.camera.data.data.h.U() : com.android.camera.data.data.h.K()) == 200;
            boolean zX0 = x0();
            G g10 = this.f28170I;
            if (zX0) {
                H h10 = g10.f6521a;
                if (h10.f6633U1 != z10) {
                    h10.f6633U1 = z10;
                    g10.c().ifPresent(new C1019s(g10, i14));
                }
            } else {
                if (z10) {
                    BaseModule baseModule = this.b;
                    if (baseModule instanceof VideoModule) {
                        int i20 = ((VideoModule) baseModule).mUserRecordSetting.b;
                        boolean z11 = i20 == 5 || i20 == 0;
                        Log.d("BaseModuleCameraManager", O.b("updateVideoColorRetention  isLow720PCamcorder = ", z11), new Object[0]);
                        z10 = z11;
                    } else {
                        z10 = true;
                    }
                }
                H h11 = g10.f6521a;
                if (h11.f6636V1 != z10) {
                    h11.f6636V1 = z10;
                    g10.c().ifPresent(new C1010n(g10, i15));
                }
            }
        } else if (i10 != 92) {
            if (i10 == 93) {
                AbstractC0984a abstractC0984a = this.f28175a;
                if (abstractC0984a != null) {
                    byte b = abstractC0984a.s().f6691i2;
                    G g11 = this.f28170I;
                    g11.f6521a.f6691i2 = b;
                    g11.c().ifPresent(new C1002j(g11, i11));
                }
            } else if (i10 == 132) {
                AbstractC0984a abstractC0984a2 = this.f28175a;
                if (abstractC0984a2 != null) {
                    boolean z12 = abstractC0984a2.s().f6696j2;
                    G g12 = this.f28170I;
                    g12.f6521a.f6696j2 = z12;
                    g12.c().ifPresent(new C1019s(g12, i15));
                }
            } else if (i10 != 133) {
                switch (i10) {
                    case 6:
                        y(L.k() ? Z.a.a().l("pref_camera_whitebalance_key_new", String.valueOf(1)) : String.valueOf(1));
                        break;
                    case 8:
                        M0();
                        break;
                    case 11:
                        F f10 = (F) Z.a.a().v(F.class);
                        if (!f10.isEmpty()) {
                            z = "normal".equals(f10.getComponentValue(this.b.getModuleIndex())) || com.android.camera.data.data.j.H();
                            if (this.f28175a != null) {
                                H h12 = this.f28170I.f6521a;
                                if (z != h12.f6660b2) {
                                    h12.f6660b2 = z;
                                }
                            }
                        }
                        break;
                    case 20:
                        r0();
                        break;
                    case 29:
                        V0();
                        break;
                    case 33:
                        this.f28170I.f6521a.f6569E1 = this.f28172K;
                        break;
                    case 37:
                        boolean zI = L.i();
                        G g13 = this.f28170I;
                        if (!zI) {
                            g13.X(false);
                            g13.z(false);
                        } else if (!u()) {
                            g13.X(false);
                            g13.z(true);
                        } else {
                            g13.X(true);
                            g13.z(false);
                        }
                        break;
                    case 41:
                        p();
                        break;
                    case 48:
                        boolean z13 = C3593b.f29847h;
                        if (C3593b.C0436b.f29857a.e.Q0() != C0491.a.d) {
                            String strI0 = v.i0();
                            int moduleIndex = this.b.getModuleIndex();
                            G g14 = this.f28170I;
                            if (moduleIndex != 171) {
                                g14.f6521a.I1 = strI0;
                                g14.c().ifPresent(new C1027w(g14, i12));
                            } else {
                                C2292E c2292e = (C2292E) Z.a.i().v(C2292E.class);
                                if (c2292e != null && c2292e.i(171)) {
                                    strI0 = "1000";
                                }
                                boolean zJ = c2292e.j();
                                H h13 = g14.f6521a;
                                h13.f6590J1 = zJ;
                                h13.I1 = strI0;
                                g14.c().ifPresent(new C1014p(g14, i12));
                            }
                        }
                        break;
                    case 52:
                        o(this.b.getModuleIndex());
                        break;
                    case 60:
                        boolean zX = v.x(this.b.getModuleIndex());
                        G g15 = this.f28170I;
                        g15.getClass();
                        Log.v("CameraConfigManager", "setCinematicVideoEnabled: " + zX);
                        g15.f6521a.f6757w1 = zX;
                        EffectController effectControllerQ = EffectController.q();
                        effectControllerQ.f12942k = zX;
                        effectControllerQ.E(9);
                        break;
                    case 97:
                        this.f28175a.A0(Integer.parseInt(v.e()), this.b.getModuleIndex());
                        break;
                    case 118:
                        e0.q qVarF2 = Z.a.f();
                        int i21 = Ch.j.i(0, ((f0.O) Z.a.i().v(f0.O.class)).getComponentValue(qVarF2.B(qVarF2.f21573r)));
                        G g16 = this.f28170I;
                        g16.f6521a.f6629T1 = i21;
                        g16.c().ifPresent(new C1029x(g16, i14));
                        break;
                    case 136:
                        if (((d0) Z.a.i().v(d0.class)).f21794b0) {
                            boolean zA = com.android.camera.data.data.j.A();
                            G g17 = this.f28170I;
                            if (zA) {
                                g17.f6521a.f6716n3 = true;
                                g17.c().ifPresent(new C1031y(g17, i13));
                            } else {
                                g17.f6521a.f6716n3 = false;
                                g17.c().ifPresent(new C1031y(g17, i13));
                            }
                            g17.f6521a.f6721o3 = com.android.camera.data.data.j.N() ? -1 : com.android.camera.data.data.j.d();
                            g17.c().ifPresent(new C1033z(g17, z ? 1 : 0));
                        }
                        break;
                    case 149:
                        B();
                        break;
                    case 51967:
                        BaseModule baseModule2 = this.b;
                        int moduleIndex2 = baseModule2.getModuleIndex();
                        String componentValue = (moduleIndex2 == 163 || moduleIndex2 == 173) ? ((U) Z.a.a().v(U.class)).getComponentValue(baseModule2.getModuleIndex()) : null;
                        if (componentValue != null) {
                            switch (componentValue) {
                                case "1x1":
                                    i13 = 0;
                                    break;
                                case "3x2":
                                case "4x3":
                                    i13 = 1;
                                    break;
                                case "16x9":
                                case "2.39x1":
                                    break;
                                default:
                                    i13 = 3;
                                    break;
                            }
                            this.f28170I.f6521a.f6641W2 = i13;
                            Log.d("BaseModuleCameraManager", "updateFrameRatio: %d (%s)", Integer.valueOf(i13), componentValue);
                        }
                        break;
                    default:
                        switch (i10) {
                            case 74:
                                if (this.f28175a != null && C0998h.t3(F3.f.T().P())) {
                                    C2319v c2319v = (C2319v) Z.a.i().v(C2319v.class);
                                    if (this.b.getModuleIndex() != 163) {
                                        c2319v.getClass();
                                    } else {
                                        z4 = c2319v.f21977a;
                                    }
                                    this.f28170I.s(z4);
                                }
                                break;
                            case 75:
                                int moduleIndex3 = this.b.getModuleIndex();
                                Optional.ofNullable(this.f28175a).ifPresent(new A.K(this, (moduleIndex3 == 180 || moduleIndex3 == 164) ? com.android.camera.data.data.h.I0(moduleIndex3) : com.android.camera.data.data.h.I0(moduleIndex3), i15));
                                break;
                            case 76:
                                Z0();
                                break;
                            case 77:
                                this.f28175a.s0(!o.a0() ? true : !com.android.camera.data.data.h.F0(this.b.getModuleIndex()));
                                break;
                            case 78:
                                v0();
                                break;
                            case 79:
                                M();
                                break;
                            case 80:
                                C1409a c1409a = (C1409a) Z.a.a().v(C1409a.class);
                                if (c1409a.n(1) || c1409a.n(2) || ((C1410b) Z.a.a().v(C1410b.class)).d || ((C1411c) Z.a.a().v(C1411c.class)).e) {
                                    Object[] objArr = com.android.camera.data.data.h.v0() || com.android.camera.data.data.h.t0() || com.android.camera.data.data.h.u0() || com.android.camera.data.data.h.b1();
                                    if (this.f28175a != null) {
                                        if (objArr == true && com.android.camera.data.data.h.k1()) {
                                            boolean z14 = C3593b.f29847h;
                                            if ((C3593b.C0436b.f29857a.e.h5() && com.android.camera.data.data.h.b1()) || (C0998h.G3(this.f28173M) && com.android.camera.data.data.h.u0())) {
                                                i13 = 1;
                                            } else if (!C0998h.D3(this.f28173M) || !com.android.camera.data.data.h.v0()) {
                                                if (C0998h.F3(this.f28173M) && com.android.camera.data.data.h.t0()) {
                                                    i13 = 3;
                                                }
                                            }
                                            G g18 = this.f28170I;
                                            g18.c().ifPresent(new C0720q0(g18, i13, i14));
                                        } else {
                                            i13 = 0;
                                            G g182 = this.f28170I;
                                            g182.c().ifPresent(new C0720q0(g182, i13, i14));
                                        }
                                    }
                                }
                                break;
                            default:
                                switch (i10) {
                                    case 109:
                                        int i22 = C0998h.i(this.f28173M);
                                        boolean z15 = (i22 == F3.f.T().F() || i22 == F3.f.T().d() || i22 == F3.f.T().o() || i22 == F3.f.T().i()) ? !o.b0(this.b.getModuleIndex()) : i22 == F3.f.T().g() && !(((C1289b0) Z.a.a().v(C1289b0.class)).h() && o.b0(this.b.getModuleIndex()));
                                        Log.d("BaseModuleCameraManager", "updateTeleFallbackMode: curCamId=" + i22 + ", isDisable = " + z15, new Object[0]);
                                        this.f28175a.R0(z15);
                                        break;
                                    case 110:
                                        this.f28170I.f6521a.f6711m3 = !Z.a.f().O();
                                        break;
                                    case 111:
                                        boolean z16 = ((q0) Z.a.i().v(q0.class)).f21920l;
                                        G g19 = this.f28170I;
                                        g19.getClass();
                                        Log.v("CameraConfigManager", "setIsZoomSpeedUp(): " + z16);
                                        g19.f6521a.f6726p3 = z16;
                                        g19.c().ifPresent(new C1004k(g19, z ? 1 : 0));
                                        break;
                                    case 112:
                                        boolean z17 = ((q0) Z.a.i().v(q0.class)).f21921m;
                                        G g20 = this.f28170I;
                                        g20.getClass();
                                        Log.v("CameraConfigManager", "setIsZoomSpeedDown(): " + z17);
                                        g20.f6521a.f6731q3 = z17;
                                        g20.c().ifPresent(new C1021t(g20, i15));
                                        break;
                                    default:
                                        Log.w("BaseModuleCameraManager", C0644w3.i("no consumer for this updateType: ", i10), new Object[0]);
                                        return false;
                                }
                                break;
                        }
                        break;
                }
            } else {
                AbstractC0984a abstractC0984a3 = this.f28175a;
                if (abstractC0984a3 != null) {
                    boolean z18 = abstractC0984a3.s().f6701k2;
                    G g21 = this.f28170I;
                    g21.f6521a.f6701k2 = z18;
                    g21.c().ifPresent(new C1019s(g21, i11));
                }
            }
        } else if (v.b0()) {
            int i23 = Integer.parseInt(v.c());
            G g22 = this.f28170I;
            g22.getClass();
            Log.d("CameraConfigManager", "setBeautyLens " + i23, new Object[0]);
            g22.c().ifPresent(new C0677e0(g22, i23, i14));
        }
        return true;
    }

    @Override // s3.InterfaceC3314j
    public final void d(int i10) {
        this.d = i10;
    }

    @Override // s3.InterfaceC3314j
    public final void d0(float f10) {
        this.f28197z = f10;
    }

    public final boolean d1() {
        boolean z4 = this.f28175a != null && this.b.getModuleState().w();
        if (!z4) {
            M9.a.b(this, this.b.getModuleState());
        }
        return z4;
    }

    @Override // s3.InterfaceC3314j
    public final boolean e() {
        return this.f28179h;
    }

    @Override // s3.InterfaceC3314j
    public final boolean e0() {
        return this.f28192u;
    }

    @Override // s3.InterfaceC3314j
    @JacocoIgnore(ignore = false, key = "isSupportVideoBokehAdjust", type = 2)
    public final void f() {
        float fP = v.p();
        boolean zX0 = x0();
        G g2 = this.f28170I;
        if (zX0) {
            Log.i("BaseModuleCameraManager", S.e(fP, "frontVideoBokeh: "), new Object[0]);
            g2.c0(fP);
        } else {
            int i10 = (int) fP;
            Log.i("BaseModuleCameraManager", C0644w3.i("backVideoBokeh: ", i10), new Object[0]);
            g2.b0(i10);
        }
        if (x0()) {
            int i11 = Z.a.i().i("pref_video_bokeh_color_retention_mode_key", 0);
            H h10 = g2.f6521a;
            if (h10.f6575F2 != i11) {
                h10.f6575F2 = i11;
                g2.c().ifPresent(new C1023u(g2, 2));
                return;
            }
            return;
        }
        int i12 = Z.a.i().i("pref_video_bokeh_color_retention_mode_key", 0);
        H h11 = g2.f6521a;
        if (h11.f6580G2 != i12) {
            h11.f6580G2 = i12;
            g2.c().ifPresent(new C1016q(g2, 1));
        }
    }

    @Override // s3.InterfaceC3314j
    public final void f0(int i10) {
        this.f28196y = i10;
    }

    @Override // s3.InterfaceC3314j
    public final boolean g() {
        return this.f28187p;
    }

    @Override // s3.InterfaceC3314j
    public final boolean g0() {
        return (this.f28184m == 3 || this.f28175a == null || this.f28175a.N(true) || !this.f28177f.get()) ? false : true;
    }

    @Override // s3.InterfaceC3314j
    public final int getActualCameraId() {
        return this.L;
    }

    @Override // s3.InterfaceC3314j
    public final C0996g getCapabilities() {
        return this.f28173M;
    }

    @Override // s3.InterfaceC3314j
    public final int h() {
        return this.f28162A;
    }

    @Override // s3.InterfaceC3314j
    public final void h0(int i10) {
        this.f28195x = i10;
    }

    @Override // s3.InterfaceC3314j
    public final void i(int i10) {
        this.f28170I.f6521a.f6735r2 = i10;
        Log.d("BaseModuleCameraManager", C0644w3.i("setBokehRoleId ", i10), new Object[0]);
    }

    @Override // s3.InterfaceC3314j
    public final boolean i0() {
        return this.f28177f.get();
    }

    @Override // s3.InterfaceC3314j
    public final void j(int i10) {
        Log.d("BaseModuleCameraManager", C0644w3.i("setCameraState: ", i10), new Object[0]);
        this.f28184m = i10;
    }

    @Override // s3.InterfaceC3314j
    @JacocoForceIgnore
    public boolean j0() {
        return false;
    }

    @Override // s3.InterfaceC3314j
    public final int k() {
        return this.f28178g;
    }

    @Override // s3.InterfaceC3314j
    public final boolean k0() {
        return this.f28191t;
    }

    @Override // s3.InterfaceC3314j
    public final int l() {
        return this.f28165D;
    }

    @Override // s3.InterfaceC3314j
    @JacocoIgnore(ignore = false, key = "!isSupportMIVI2", type = 0)
    public final boolean l0() {
        return this.L == F3.f.T().J() || this.L == F3.f.T().f();
    }

    @Override // s3.InterfaceC3314j
    public final int m0() {
        AbstractC0984a abstractC0984a = this.f28175a;
        if (abstractC0984a == null) {
            return 0;
        }
        return abstractC0984a.s().f6623S;
    }

    @Override // s3.InterfaceC3314j
    public final boolean n() {
        return this.f28185n;
    }

    @Override // s3.InterfaceC3314j
    public final void n0(int i10) {
        this.f28165D = i10;
    }

    @Override // s3.InterfaceC3314j
    @JacocoIgnore(ignore = false, key = "isSupportMacroMode", type = 0)
    public final void o(int i10) {
        boolean zA0 = com.android.camera.data.data.h.A0(i10);
        G g2 = this.f28170I;
        H h10 = g2.f6521a;
        if (zA0 != h10.f6656a2) {
            h10.f6656a2 = zA0;
            g2.c().ifPresent(new C1021t(g2, 1));
        }
    }

    @Override // s3.InterfaceC3314j
    public final Size o0() {
        return this.f28172K;
    }

    @Override // s3.InterfaceC3314j
    @JacocoIgnore(ignore = false, key = "isSupportSkinColor", type = 2)
    public final void p() {
        if (x0()) {
            int i10 = Integer.parseInt(com.android.camera.data.data.j.u());
            G g2 = this.f28170I;
            H h10 = g2.f6521a;
            if (h10.f6583H1 != i10) {
                h10.f6583H1 = i10;
                g2.c().ifPresent(new C1027w(g2, 3));
            }
        }
    }

    @Override // s3.InterfaceC3314j
    public final void p0(Size size) {
        this.f28164C = size;
    }

    @Override // s3.InterfaceC3314j
    public final void q(int i10) {
        this.f28162A = i10;
    }

    @Override // s3.InterfaceC3314j
    public final void q0() {
        Log.d("BaseModuleCameraManager", "unlockAEAF", new Object[0]);
        this.f28166E = false;
        if (this.f28185n) {
            if (d1()) {
                this.f28175a.r1();
            }
            if (this.f28167F) {
                int focusMode = this.b.getFocusMode();
                Log.d("BaseModuleCameraManager", C0644w3.i("unlockAEAF: focusMode = ", focusMode), new Object[0]);
                a0(focusMode);
                this.f28167F = false;
            }
        }
        r rVar = this.f28168G;
        if (rVar != null) {
            rVar.f2733v = false;
        }
    }

    @Override // s3.InterfaceC3314j
    public final AbstractC0984a r() {
        return this.f28175a;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00c9  */
    @Override // s3.InterfaceC3314j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r0() {
        int i10;
        boolean zG = Z.a.i().g("pref_camera_portrait_mode_key", false);
        float fL0 = this.b.getZoomManager().l0();
        if (zG) {
            this.f28170I.C(false);
            return;
        }
        if (this.b.getModuleIndex() == 167) {
            A0 a02 = (A0) Z.a.a().v(A0.class);
            Objects.requireNonNull(a02);
            if (Long.parseLong(a02.getComponentValue(167)) >= 1000000000 && ((ProModule) this.b).isTripodDetectedOrUnsupported()) {
                this.f28170I.C(false);
                return;
            }
        }
        if (this.f28175a != null && ((i10 = this.f28175a.f6950a) == F3.f.T().F() || i10 == F3.f.T().l())) {
            C0996g c0996g = this.f28173M;
            if (c0996g != null) {
                if (c0996g.f7150M1 == null) {
                    J<CameraCharacteristics.Key<Byte>> j10 = C2215h.f21132x0;
                    if (c0996g.B0(j10.b())) {
                        Byte b = (Byte) d6.K.g(c0996g.d, j10, d6.K.f20871a);
                        Log.d("CameraCapabilities", "isOISSupportedAfterZoom: " + b, new Object[0]);
                        c0996g.f7150M1 = Boolean.valueOf(b != null && b.byteValue() == 1);
                    } else {
                        c0996g.f7150M1 = Boolean.FALSE;
                    }
                }
                if (!c0996g.f7150M1.booleanValue()) {
                }
            } else if (fL0 > 1.0f) {
                this.f28170I.C(false);
                return;
            }
        }
        this.f28170I.C(true);
    }

    @Override // s3.InterfaceC3314j
    public final void release() {
        l lVarG = l.g();
        lVarG.f4748p.remove(Integer.valueOf(this.b.getModuleIndex()));
    }

    @Override // s3.InterfaceC3314j
    public final boolean s() {
        AbstractC0984a abstractC0984a = this.f28175a;
        return abstractC0984a != null && abstractC0984a.U();
    }

    @Override // s3.InterfaceC3314j
    public final float s0() {
        return this.f28197z;
    }

    @Override // s3.InterfaceC3314j
    public final void setActualCameraId(int i10) {
        this.L = i10;
    }

    @Override // s3.InterfaceC3314j
    public final void setFrameAvailable(boolean z4) {
        this.f28177f.set(z4);
    }

    @Override // s3.InterfaceC3314j
    public final boolean t() {
        return this.d != 0;
    }

    @Override // s3.InterfaceC3314j
    public final Rect t0() {
        return Wb.g.m(C0998h.d(this.f28173M), this.b.getZoomManager().F1());
    }

    @Override // s3.InterfaceC3314j
    public final boolean u() {
        return this.f28175a.f6950a == F3.f.T().x() || this.f28175a.f6950a == F3.f.T().m() || this.f28175a.f6950a == F3.f.T().p();
    }

    @Override // s3.InterfaceC3314j
    public final boolean u0() {
        return this.f28166E;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x009f  */
    @Override // s3.InterfaceC3314j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v(Range range, boolean z4) {
        if (z4) {
            LogK.i("BaseModuleCameraManager", "mHfrFPSLower = " + range.getLower() + ", mHfrFPSUpper = " + range.getUpper());
            this.f28170I.J(range);
            this.f28170I.d0(range);
            return;
        }
        if (com.android.camera.data.data.j.d0(this.b.getModuleIndex(), this.f28173M)) {
            C0996g c0996g = this.f28173M;
            if (c0996g.f7152M3 == null) {
                J<CameraCharacteristics.Key<Integer>> j10 = C2215h.f20907F2;
                if (c0996g.B0(j10.b())) {
                    Integer num = (Integer) d6.K.g(c0996g.d, j10, 47806);
                    c0996g.f7152M3 = Integer.valueOf(num == null ? -1 : num.intValue());
                } else {
                    c0996g.f7152M3 = -1;
                }
            }
            int iIntValue = c0996g.f7152M3.intValue();
            Log.d("BaseModuleCameraManager", C0644w3.i("updateVideoFpsRangeNeedForHDR: setFreqValue = ", iIntValue), new Object[0]);
            if (iIntValue != -1) {
                boolean zX0 = true;
                if (iIntValue == 1) {
                    zX0 = x0();
                } else if (iIntValue == 0 || iIntValue == 3 ? iIntValue != 3 : iIntValue != 2 || this.f28176c != 0) {
                    zX0 = false;
                }
                if (zX0) {
                    int i10 = D.i(this.f28175a.f6950a);
                    Range<Integer> rangeCreate = i10 == 24 ? Range.create(24, 24) : i10 == 60 ? Range.create(30, 60) : Range.create(24, 30);
                    Log.d("BaseModuleCameraManager", "updateFpsRange: vhdrRang = " + rangeCreate, new Object[0]);
                    this.f28170I.J(rangeCreate);
                    this.f28170I.d0(rangeCreate);
                    return;
                }
            }
        }
        if (!C3594c.f29863i || !this.b.isPurePreview()) {
            P();
            return;
        }
        int i11 = D.i(this.f28175a.f6950a);
        Log.d("BaseModuleCameraManager", C0644w3.i("updateFpsRange: hdr10Plus fps = ", i11), new Object[0]);
        int i12 = i11 != 0 ? i11 : 30;
        Range<Integer> range2 = new Range<>(Integer.valueOf(i12), Integer.valueOf(i12));
        this.f28170I.J(range2);
        this.f28170I.d0(range2);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00a1  */
    @Override // s3.InterfaceC3314j
    @JacocoIgnore(ignore = false, key = "isSpecshotModeSupported", type = 2)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean v0() {
        C0996g c0996g;
        int moduleIndex = this.b.getModuleIndex();
        int i10 = this.f28175a.f6950a;
        float fL0 = this.b.getZoomManager().l0();
        boolean z4 = false;
        if (!C3594c.f29863i) {
            return false;
        }
        if ((moduleIndex == 163 || moduleIndex == 175 || (moduleIndex == 167 && C0998h.L3(this.b.getCameraManager().getCapabilities()))) && !Z.a.f().K() && ((F3.f.T().x() == i10 || F3.f.T().F() == i10) && fL0 == 1.0f)) {
            z4 = true;
        } else if (F3.f.T().A() == i10 && (c0996g = this.f28173M) != null) {
            if (c0996g.f7219W == null) {
                J<CameraCharacteristics.Key<Boolean>> j10 = C2215h.f20957Q0;
                if (c0996g.B0(j10.b())) {
                    Boolean bool = (Boolean) d6.K.g(c0996g.d, j10, d6.K.f20871a);
                    c0996g.f7219W = Boolean.valueOf(bool != null && bool.booleanValue());
                } else {
                    c0996g.f7219W = Boolean.FALSE;
                }
            }
            if (c0996g.f7219W.booleanValue()) {
            }
        }
        H h10 = this.f28170I.f6521a;
        if (h10.f6620R0 != z4) {
            h10.f6620R0 = z4;
        }
        return z4;
    }

    @Override // s3.InterfaceC3314j
    public final boolean w() {
        return this.f28181j;
    }

    @Override // s3.InterfaceC3314j
    public final void w0(int i10) {
        this.f28194w = i10;
    }

    @Override // s3.InterfaceC3314j
    public final int x() {
        return this.f28196y;
    }

    @Override // s3.InterfaceC3314j
    public final boolean x0() {
        return this.f28176c == 1;
    }

    @Override // s3.InterfaceC3314j
    public final void y(String str) {
        if (d1()) {
            G g2 = this.f28170I;
            boolean z4 = false;
            g2.i(false);
            if (!U0.i(str)) {
                int i10 = Ch.j.i(1, str);
                C0996g c0996g = this.f28173M;
                if (c0996g.f7379s0 == null) {
                    c0996g.f7379s0 = (int[]) c0996g.d.get(CameraCharacteristics.CONTROL_AWB_AVAILABLE_MODES);
                }
                if (C1113c.d(c0996g.f7379s0, i10)) {
                    g2.j(i10);
                    return;
                } else {
                    g2.j(1);
                    return;
                }
            }
            if (C3594c.f29863i) {
                g2.j(10);
            } else {
                g2.j(0);
            }
            int iIntValue = Integer.valueOf(str).intValue();
            C0594m2.k(iIntValue, "setCustomAWB: ", "CameraConfigManager");
            H h10 = g2.f6521a;
            if (h10.f6713n0 != iIntValue) {
                h10.f6713n0 = iIntValue;
                z4 = true;
            }
            g2.c().ifPresent(new A3.K(g2, z4, 1));
        }
    }

    @Override // s3.InterfaceC3314j
    @JacocoForceIgnore
    public boolean y0(@Nullable a1.a aVar) {
        return false;
    }

    @Override // s3.InterfaceC3314j
    public final boolean z() {
        int i10 = this.d;
        return i10 >= 4 && i10 <= 5;
    }

    @Override // s3.InterfaceC3314j
    public final void z0() {
        this.f28167F = false;
    }
}
