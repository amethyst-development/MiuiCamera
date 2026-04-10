package P;

import A.C0587l0;
import A.C0617r1;
import A.C0644w3;
import A.E;
import A.H;
import A.P1;
import A.S;
import A.W;
import A3.C0727t;
import A3.C0736w;
import C3.C0785m;
import Ch.j;
import P5.C1004k;
import P5.G;
import S3.g;
import V3.InterfaceC1065d0;
import V3.InterfaceC1087o0;
import V3.InterfaceC1094s0;
import V3.c1;
import V3.e1;
import V3.j1;
import b0.C1311m0;
import b0.E0;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.module.BaseModule;
import com.android.camera.module.J;
import com.google.android.exoplayer2.C;
import com.xiaomi.camera.basic.Global;
import e0.q;
import f0.C2308j;
import java.lang.ref.WeakReference;
import s3.C3305a;
import s3.InterfaceC3314j;

/* JADX INFO: loaded from: classes.dex */
public class c implements f, W3.a, C0785m.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference<J> f6388a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f6389c;
    public boolean d = false;
    public C2308j e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f6390f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final InterfaceC3314j f6391g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f6392h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f6393i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f6394j;

    public c(BaseModule baseModule) {
        this.f6388a = new WeakReference<>(baseModule);
        this.b = baseModule.getModuleIndex();
        this.f6391g = baseModule.getCameraManager();
    }

    public final void B() {
        C1311m0 c1311m0 = (C1311m0) Z.a.a().v(C1311m0.class);
        if (c1311m0.f21860f0) {
            this.e = c1311m0;
        } else {
            this.e = (C2308j) Z.a.i().v(C2308j.class);
        }
    }

    public final void G() {
        B();
        this.f6389c = j.h(this.e.v(), this.e.getComponentValue(this.b));
        this.f6392h = this.e.D();
        this.f6390f = true;
        this.f6394j = this.e.s().floatValue();
    }

    @Override // W3.a
    @JacocoIgnore(ignore = false, key = "isSupportApertureAdjust", type = 2)
    public final void R5() {
        q qVarF = Z.a.f();
        int iB = qVarF.B(qVarF.f21573r);
        if (167 == iB || 180 == iB || 164 == iB || 169 == iB) {
            InterfaceC1065d0.impl().ifPresent(new E(24));
        } else if (163 == iB || 186 == iB || 162 == iB) {
            j1.impl().ifPresent(new H(23));
        }
    }

    @Override // W3.a
    @JacocoIgnore(ignore = false, key = "isSupportApertureAdjust", type = 2)
    public final void Ud() {
        this.f6390f = true;
    }

    @Override // W3.a
    @JacocoIgnore(ignore = false, key = "isSupportApertureAdjust", type = 2)
    public final void W1() {
        float f10 = Float.parseFloat(this.e.getComponentValue(this.b));
        if (this.f6389c != f10) {
            b9(f10);
        }
    }

    @Override // W3.a
    @JacocoIgnore(ignore = false, key = "isSupportApertureAdjust", type = 2)
    public boolean b9(float f10) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        J j10 = this.f6388a.get();
        if (j10 == null || !j10.isDeviceAndModuleAlive()) {
            return false;
        }
        boolean z4 = C2308j.f21847r0;
        if (z4) {
            Log.d("ApertureManager", S.e(f10, "onApertureActionUpdate(): newValue = "), new Object[0]);
        }
        InterfaceC3314j interfaceC3314j = this.f6391g;
        if (interfaceC3314j != null && interfaceC3314j.I0() != null && (interfaceC3314j.u0() || interfaceC3314j.I0().L0())) {
            if (((E0) Z.a.a().v(E0.class)).a()) {
                interfaceC3314j.I0().v0(true);
            } else {
                InterfaceC1087o0.impl().ifPresent(new C0617r1(22));
                interfaceC3314j.I0().N0();
            }
        }
        if (z4) {
            Log.d("ApertureManager", S.e(f10, "setAperture(): "), new Object[0]);
        }
        this.f6389c = f10;
        C2308j c2308j = this.e;
        if (c2308j.f21862g0 && c2308j.F(c2308j.f21861g)) {
            C2308j c2308j2 = this.e;
            String string = Float.toString(f10);
            int i10 = this.b;
            c2308j2.setComponentValue(i10, string);
            this.e.I(i10, Float.toString(f10));
        }
        j10.getUserEventMgr().updatePreferenceInWorkThread(104);
        if (this.e.f21858e0) {
            l1();
        }
        if (this.e.C()) {
            this.d = Math.abs(f10 - this.e.f21867j) < 0.01f;
        } else {
            this.d = true;
        }
        if (z4) {
            Log.d("ApertureManager", W.a(jCurrentTimeMillis, "ms", new StringBuilder("onApertureActionUpdate():  cost  ")), new Object[0]);
        }
        return true;
    }

    @Override // W3.a
    @JacocoIgnore(ignore = false, key = "isSupportApertureAdjust", type = 2)
    public final void c3() {
        String componentValue = this.e.getComponentValue(this.b);
        if ("-1.0".equals(componentValue)) {
            return;
        }
        C2308j c2308j = this.e;
        if (c2308j.f21883r == 2) {
            float f10 = !c2308j.F(c2308j.f21861g) ? -1.0f : Float.parseFloat(componentValue);
            Float fValueOf = Float.valueOf(f10);
            if (this.f6389c != f10) {
                b9(f10);
                Log.d("ApertureManager", "updateSatWideAperture  targetAperture = " + fValueOf, new Object[0]);
            }
        }
    }

    @Override // W3.a
    @JacocoIgnore(ignore = false, key = "isSupportApertureAdjust", type = 2)
    public final boolean l1() {
        if (this.e == null) {
            G();
        }
        if (!this.e.f21857d0) {
            return false;
        }
        int moduleIndex = this.f6388a.get().getModuleIndex();
        float fU = this.e.u(moduleIndex);
        Float fValueOf = Float.valueOf(fU);
        if (this.f6390f || this.f6392h != this.e.D() || Float.compare(this.f6393i, fU) != 0) {
            C2308j c2308j = this.e;
            if (!c2308j.f21860f0) {
                j1.impl().ifPresent(new C0587l0(25));
                j1.impl().ifPresent(new F2.f(2, this, fValueOf));
            } else if (c2308j instanceof C1311m0) {
                ((C1311m0) c2308j).f11301s0 = !r4.D();
                this.f6393i = fU;
                if (169 == moduleIndex) {
                    X3.c.impl().ifPresent(new P1(this, 6));
                } else {
                    InterfaceC1094s0.impl().ifPresent(new C0736w(this, 7));
                }
                if (C2308j.f21847r0) {
                    Log.d("ApertureManager", " update ProApertureMode " + this.f6393i, new Object[0]);
                }
            } else {
                Log.d("ApertureManager", "componentAperture is Invalid parameter", new Object[0]);
            }
            this.f6392h = this.e.D();
            this.f6390f = false;
        }
        return true;
    }

    @Override // C3.C0785m.a
    @JacocoIgnore(ignore = false, key = "isSupportApertureAdjust", type = 2)
    public final void m(int i10, boolean z4) {
        if (i10 != 12 || Z3.a.h()) {
            return;
        }
        if (this.d || z4) {
            c1 c1VarA = c1.a();
            J j10 = this.f6388a.get();
            if (c1VarA != null && j10 != null) {
                int i11 = ((C3305a) j10.getAppStateMgr()).f28147c;
                if (C2308j.f21847r0) {
                    Log.d("ApertureManager", C0644w3.i("consumeApertureAsdResult   orientation = ", i11), new Object[0]);
                }
                C2308j c2308j = this.e;
                int i12 = c2308j.f21870k0;
                if ((i12 == 2 || i12 == 3) && (c2308j.f21862g0 || c2308j.f21860f0)) {
                    e1.impl().ifPresent(new C0727t(17));
                    c1VarA.alertRecommendTipHint(0, Global.getContext().getString(t9.c.aperture_dark_use_small_aperture_tip, Float.valueOf(this.e.v())), C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
                } else if (this.b == 166 && (i11 == 0 || i11 == 180)) {
                    e1.impl().ifPresent(new C0727t(17));
                    c1VarA.alertPanoramaApertureTipHint(0, Global.getContext().getString(t9.c.aperture_dark_use_small_aperture_tip, Float.valueOf(this.e.f21869k)), C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
                } else {
                    e1.impl().ifPresent(new C0727t(17));
                    c1VarA.alertRecommendTipHint(0, Global.getContext().getString(t9.c.aperture_dark_use_small_aperture_tip, Float.valueOf(this.e.f21869k)), C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
                }
            }
            this.d = false;
        }
    }

    @Override // P.e
    @JacocoIgnore(ignore = false, key = "isSupportApertureAdjust", type = 2)
    public final void n(float f10, int i10) {
        C2308j c2308j;
        if (i10 == 13 && (c2308j = this.e) != null && c2308j.f21876n0 && f10 != this.f6394j) {
            this.f6394j = f10;
            l1();
        }
    }

    @Override // S3.a
    public final void registerProtocol() {
        g.a.f8386a.a(W3.a.class, this);
    }

    @Override // P.f
    @JacocoIgnore(ignore = false, key = "isSupportApertureAdjust", type = 2)
    public void s() {
        float f10 = this.f6389c;
        if (this.e == null) {
            B();
        }
        byte b = f10 == -1.0f ? this.e.e : this.e.f21859f;
        if (C2308j.f21847r0) {
            Log.d("ApertureManager", S.e(f10, "applyAperture(): apply aperture to device = "), new Object[0]);
        }
        G gN = this.f6388a.get().getCameraManager().N();
        gN.getClass();
        Log.v("CameraConfigManager", "setAperture(): " + f10);
        P5.H h10 = gN.f6521a;
        h10.getClass();
        Log.d("CameraConfigs", "aperture: " + f10, new Object[0]);
        h10.f6663c0 = f10;
        P5.H h11 = gN.f6521a;
        h11.getClass();
        Log.d("CameraConfigs", "apertureMode: " + ((int) b), new Object[0]);
        h11.f6667d0 = b;
        gN.c().ifPresent(new C1004k(gN, 2));
    }

    @Override // W3.a
    @JacocoIgnore(ignore = false, key = "isSupportApertureAdjust", type = 2)
    public final void te() {
        this.f6389c = Float.parseFloat(this.e.getDefaultValue(this.b));
        s();
    }

    @Override // S3.a
    public final void unRegisterProtocol() {
        g.a.f8386a.b(W3.a.class, this);
    }
}
