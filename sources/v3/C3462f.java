package v3;

import A.C0561g;
import A.C0593m1;
import P5.AbstractC0984a;
import P5.C0996g;
import P5.C0998h;
import P5.a1;
import V3.InterfaceC1065d0;
import V3.InterfaceC1087o0;
import androidx.annotation.Nullable;
import com.android.camera.effect.EffectController;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.module.BaseModule;
import com.android.camera.module.Camera2Module;
import com.android.camera.module.K;
import com.android.camera.module.loader.camera2.FocusTask;
import com.android.camera2.compat.theme.custom.mm.top.C1638v;
import j6.C2797b;
import java.util.Locale;
import java.util.Optional;
import s0.C3299k;
import s3.C3305a;
import s3.C3308d;
import w7.C3593b;

/* JADX INFO: renamed from: v3.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C3462f extends C3308d implements AbstractC0984a.h {

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public final a f28952O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public boolean f28953P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final boolean f28954Q;

    /* JADX INFO: renamed from: v3.f$a */
    public class a implements AbstractC0984a.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f28955a;

        public a() {
        }

        @Override // P5.AbstractC0984a.f
        public final void onFocusStateChanged(FocusTask focusTask) {
            String str;
            if (!C3462f.this.f28177f.get() || C3462f.this.b.getModuleState().isDeparted() || C3462f.this.f28184m == 0) {
                return;
            }
            int i10 = focusTask.f15663a;
            if (i10 == 1) {
                Log.v("ImageModuleCameraManager", String.format(Locale.ENGLISH, "FocusTime=%1$dms focused=%2$b", Long.valueOf(focusTask.c()), Boolean.valueOf(focusTask.d)));
                if (!C3462f.this.f28168G.G0() && C3462f.this.f28184m != 3) {
                    C3462f.this.j(1);
                }
                C3462f.this.f28168G.p0(focusTask);
                K moduleCallback = C3462f.this.b.getModuleCallback();
                if (moduleCallback != null) {
                    moduleCallback.zh().h();
                }
                boolean z4 = focusTask.d;
                if (!z4 || !C3462f.this.f28166E) {
                    if (z4) {
                        return;
                    }
                    C3462f c3462f = C3462f.this;
                    if (c3462f.f28166E) {
                        c3462f.q0();
                        return;
                    }
                    return;
                }
                C0996g c0996gW = F3.f.T().W();
                if (C3462f.this.b() && c0996gW != null) {
                    Log.d("ImageModuleCameraManager", "onFocusStateChanged: isUltraFocusAreaSupported = " + C0998h.w0(c0996gW), new Object[0]);
                    C3462f c3462f2 = C3462f.this;
                    c3462f2.getClass();
                    if (!C0998h.w0(c0996gW)) {
                        c3462f2.f28170I.I(0);
                        c3462f2.f28170I.H(0.0f);
                        c3462f2.f28167F = true;
                    }
                }
                Optional.ofNullable(C3462f.this.f28175a).ifPresent(new C1638v(12));
                return;
            }
            if (i10 == 2) {
                if (focusTask.d) {
                    Log.v("ImageModuleCameraManager", String.format(Locale.ENGLISH, "AutoFocusTime=%1$dms focused=%2$b", Long.valueOf(focusTask.c()), Boolean.valueOf(focusTask.d)));
                }
                boolean zBooleanValue = ((Boolean) InterfaceC1087o0.impl().map(new C0593m1(23)).orElse(Boolean.FALSE)).booleanValue();
                if ((!C3462f.this.f28168G.e0() && focusTask.f15666g && (!C3462f.this.f28953P || !zBooleanValue)) || C3462f.this.b.getModuleState().K()) {
                    return;
                }
            } else if (i10 != 3) {
                return;
            }
            if (focusTask.d()) {
                this.f28955a = 0;
                str = "onAutoFocusMoving start";
            } else if (this.f28955a == 0) {
                str = "onAutoFocusMoving end. result=" + focusTask.d;
                this.f28955a++;
                C3462f c3462f3 = C3462f.this;
                if (c3462f3.f28953P) {
                    c3462f3.f28953P = false;
                }
            } else {
                str = null;
            }
            if (C2797b.b && str != null) {
                Log.v("ImageModuleCameraManager", str);
            }
            if (C3462f.this.f28184m == 3 && focusTask.f15663a != 3) {
                if (focusTask.d) {
                    C3462f.this.f28168G.p0(focusTask);
                    return;
                }
                return;
            }
            C3462f c3462f4 = C3462f.this;
            if (c3462f4.f28166E) {
                return;
            }
            if (c3462f4.f28175a != null) {
                C3462f c3462f5 = C3462f.this;
                c3462f5.f28168G.f2724U = c3462f5.f28175a.W();
            }
            C3462f.this.f28168G.p0(focusTask);
        }
    }

    public C3462f(Camera2Module camera2Module) {
        super(camera2Module);
        this.f28952O = new a();
        this.f28954Q = Wb.f.e("persist.vendor.cam.icap.dump", 0) == 1;
    }

    @Override // P5.AbstractC0984a.h
    public final boolean H() {
        return this.f28177f.get() && ((Boolean) InterfaceC1065d0.impl().map(new C0561g(21)).orElse(Boolean.FALSE)).booleanValue();
    }

    public final boolean e1() {
        return (this.L == F3.f.T().f() || f1()) && !C3593b.C0436b.f29857a.e.N1();
    }

    public final boolean f1() {
        if (this.L == F3.f.T().l()) {
            C3593b.C0436b.f29857a.getClass();
            if (C3593b.G() && C3299k.b()) {
                return true;
            }
        }
        return false;
    }

    @Override // s3.C3308d, s3.InterfaceC3314j
    @JacocoIgnore(ignore = false, key = "isSupportSprdShotToShot", type = 2)
    public final boolean j0() {
        C0996g c0996g = this.f28173M;
        if (!((c0996g == null || c0996g.X() == 0) ? false : true)) {
            Log.d("ImageModuleCameraManager", "isCurrentModuleSupportSprdShotToShot: not supportSprdShotToShot", new Object[0]);
            return false;
        }
        AbstractC0984a abstractC0984a = this.f28175a;
        BaseModule baseModule = this.b;
        if (baseModule == null || abstractC0984a == null || ((C3305a) baseModule.getAppStateMgr()).f28151i) {
            return false;
        }
        if (Y.a.f10219f.b) {
            Log.d("ImageModuleCameraManager", "isCurrentModuleSupportSprdShotToShot: flash halo not supportSprdShotToShot", new Object[0]);
            return false;
        }
        int moduleIndex = this.b.getModuleIndex();
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.k1()) {
            EffectController effectControllerQ = EffectController.q();
            effectControllerQ.getClass();
            if (effectControllerQ.x(true, com.android.camera.data.data.v.x(moduleIndex))) {
                Log.d("ImageModuleCameraManager", "isCurrentModuleSupportSprdShotToShot: effect not supportSprdShotToShot", new Object[0]);
                return false;
            }
        }
        if (abstractC0984a.W() || s4.i.s(moduleIndex)) {
            Log.d("ImageModuleCameraManager", "isCurrentModuleSupportSprdShotToShot: flash on not supportSprdShotToShot", new Object[0]);
            return false;
        }
        if (this.f28954Q) {
            Log.d("ImageModuleCameraManager", "isCurrentModuleSupportSprdShotToShot: icap not supportSprdShotToShot", new Object[0]);
            return false;
        }
        D5.b.a().getClass();
        if (D5.b.b()) {
            return false;
        }
        if (moduleIndex == 163 && x0() && c0996g != null) {
            if (c0996g.O4 == null) {
                c0996g.O4 = Boolean.valueOf((c0996g.X() & 1) != 0);
            }
            if (c0996g.O4.booleanValue()) {
                Log.d("ImageModuleCameraManager", "isCurrentModuleSupportSprdShotToShot: CaptureModeFrontSupport", new Object[0]);
                return true;
            }
        }
        if (moduleIndex == 163 && F3.f.c0(abstractC0984a.f6950a) && c0996g != null) {
            if (c0996g.f7174P4 == null) {
                c0996g.f7174P4 = Boolean.valueOf((c0996g.X() & 2) != 0);
            }
            if (c0996g.f7174P4.booleanValue()) {
                Log.d("ImageModuleCameraManager", "isCurrentModuleSupportSprdShotToShot: CaptureModeBackSupport", new Object[0]);
                return true;
            }
        }
        if (moduleIndex == 171 && x0() && c0996g != null) {
            if (c0996g.f7182Q4 == null) {
                c0996g.f7182Q4 = Boolean.valueOf((c0996g.X() & 4) != 0);
            }
            if (c0996g.f7182Q4.booleanValue()) {
                Log.d("ImageModuleCameraManager", "isCurrentModuleSupportSprdShotToShot: PortraitModeFrontSupport", new Object[0]);
                return true;
            }
        }
        if (moduleIndex == 171 && F3.f.c0(abstractC0984a.f6950a) && c0996g != null) {
            if (c0996g.f7190R4 == null) {
                c0996g.f7190R4 = Boolean.valueOf((c0996g.X() & 8) != 0);
            }
            if (c0996g.f7190R4.booleanValue()) {
                Log.d("ImageModuleCameraManager", "isCurrentModuleSupportSprdShotToShot: PortraitModeBackSupport", new Object[0]);
                return true;
            }
        }
        return false;
    }

    @Override // P5.AbstractC0984a.h
    public final boolean m() {
        return this.f28953P;
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x012b  */
    @Override // s3.C3308d, s3.InterfaceC3314j
    @JacocoIgnore(ignore = false, key = "isSupportP2done", type = 2)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean y0(@Nullable a1.a aVar) {
        boolean z4;
        boolean z7;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean zBooleanValue;
        C0996g c0996g = this.f28173M;
        if (!C0998h.r2(c0996g)) {
            Log.d("ImageModuleCameraManager", "isCurrentModuleSupportP2done: not supportP2done", new Object[0]);
            return false;
        }
        AbstractC0984a abstractC0984a = this.f28175a;
        BaseModule baseModule = this.b;
        if (baseModule == null || abstractC0984a == null || ((C3305a) baseModule.getAppStateMgr()).f28151i) {
            return false;
        }
        if (Y.a.f10219f.b) {
            Log.d("ImageModuleCameraManager", "isCurrentModuleSupportP2done: flash halo not supportP2done", new Object[0]);
            return false;
        }
        int moduleIndex = this.b.getModuleIndex();
        AbstractC0984a abstractC0984a2 = this.f28175a;
        if (abstractC0984a2 != null) {
            BaseModule baseModule2 = this.b;
            boolean zIsISORight4HWMFNR = baseModule2 instanceof Camera2Module ? ((Camera2Module) baseModule2).isISORight4HWMFNR() : false;
            if ((abstractC0984a2.s().f6670d3 && !zIsISORight4HWMFNR) || ((abstractC0984a2.s().f6666c3 && !zIsISORight4HWMFNR) || (abstractC0984a2.s().f6686h2 && !zIsISORight4HWMFNR))) {
                Log.d("ImageModuleCameraManager", "isCurrentModuleSupportP2done: QuickShotEnable not supportP2done", new Object[0]);
                return false;
            }
        }
        if (aVar != null && aVar.f7038y == 1) {
            Log.d("ImageModuleCameraManager", "isCurrentModuleSupportP2done: llhdr not supportP2done", new Object[0]);
            return false;
        }
        if (C3593b.C0436b.f29857a.k1() && !s4.i.s(moduleIndex)) {
            EffectController effectControllerQ = EffectController.q();
            effectControllerQ.getClass();
            if (effectControllerQ.x(true, com.android.camera.data.data.v.x(moduleIndex))) {
                Log.d("ImageModuleCameraManager", "isCurrentModuleSupportP2done: effect not supportP2done", new Object[0]);
                return false;
            }
        }
        if (moduleIndex == 171) {
            if (c0996g == null) {
                zBooleanValue = false;
            } else if (c0996g.w() == 0) {
                if (c0996g.f7108G4 == null) {
                    c0996g.f7108G4 = Boolean.valueOf((c0996g.V() & 2) != 0);
                }
                zBooleanValue = c0996g.f7108G4.booleanValue();
            } else {
                if (c0996g.f7100F4 == null) {
                    c0996g.f7100F4 = Boolean.valueOf((c0996g.V() & 1) != 0);
                }
                zBooleanValue = c0996g.f7100F4.booleanValue();
            }
            if (zBooleanValue) {
                Log.d("ImageModuleCameraManager", "isCurrentModuleSupportP2done: PortraitModeSupport", new Object[0]);
                return true;
            }
        }
        if (moduleIndex == 163 && F3.f.c0(abstractC0984a.f6950a)) {
            if (c0996g == null) {
                z14 = false;
                if (z14) {
                    Log.d("ImageModuleCameraManager", "isCurrentModuleSupportP2done: CaptureModeBackSupport", new Object[0]);
                    return true;
                }
            } else {
                if (c0996g.f7116H4 == null) {
                    c0996g.f7116H4 = Boolean.valueOf((c0996g.V() & 4) != 0);
                }
                if (c0996g.f7116H4.booleanValue()) {
                    z14 = true;
                }
                if (z14) {
                }
            }
            return false;
        }
        if (moduleIndex == 163 && x0()) {
            if (c0996g == null) {
                z13 = false;
                if (z13) {
                    Log.d("ImageModuleCameraManager", "isCurrentModuleSupportP2done: CaptureModeFrontSupport", new Object[0]);
                    return true;
                }
            } else {
                if (c0996g.f7123I4 == null) {
                    c0996g.f7123I4 = Boolean.valueOf((c0996g.V() & 8) != 0);
                }
                if (c0996g.f7123I4.booleanValue()) {
                    z13 = true;
                }
                if (z13) {
                }
            }
            return false;
        }
        if (moduleIndex == 163 && F3.f.d0(abstractC0984a.f6950a)) {
            if (c0996g == null) {
                z12 = false;
                if (z12) {
                    Log.d("ImageModuleCameraManager", "isCurrentModuleSupportP2done: CaptureModeMacroSupport", new Object[0]);
                    return true;
                }
            } else {
                if (c0996g.f7131J4 == null) {
                    c0996g.f7131J4 = Boolean.valueOf((c0996g.V() & 16) != 0);
                }
                if (c0996g.f7131J4.booleanValue()) {
                    z12 = true;
                }
                if (z12) {
                }
            }
            return false;
        }
        if (moduleIndex == 163 && F3.f.f0(abstractC0984a.f6950a)) {
            if (c0996g == null) {
                z11 = false;
                if (z11) {
                    Log.d("ImageModuleCameraManager", "isCurrentModuleSupportP2done: CaptureModeUltraWideSupport", new Object[0]);
                    return true;
                }
            } else {
                if (c0996g.f7138K4 == null) {
                    c0996g.f7138K4 = Boolean.valueOf((c0996g.V() & 32) != 0);
                }
                if (c0996g.f7138K4.booleanValue()) {
                    z11 = true;
                }
                if (z11) {
                }
            }
            return false;
        }
        if (moduleIndex == 175) {
            if (c0996g == null) {
                z10 = false;
                if (z10) {
                    Log.d("ImageModuleCameraManager", "isCurrentModuleSupportP2done: UltraPixelModeSupport", new Object[0]);
                    return true;
                }
            } else {
                if (c0996g.f7145L4 == null) {
                    c0996g.f7145L4 = Boolean.valueOf((c0996g.V() & 64) != 0);
                }
                if (c0996g.f7145L4.booleanValue()) {
                    z10 = true;
                }
                if (z10) {
                }
            }
            return false;
        }
        if (moduleIndex == 167 && F3.f.c0(abstractC0984a.f6950a)) {
            if (c0996g == null) {
                z7 = false;
                if (z7) {
                    Log.d("ImageModuleCameraManager", "isCurrentModuleSupportP2done: ProModeWideSupport", new Object[0]);
                    return true;
                }
            } else {
                if (c0996g.M4 == null) {
                    c0996g.M4 = Boolean.valueOf((c0996g.V() & 128) != 0);
                }
                if (c0996g.M4.booleanValue()) {
                    z7 = true;
                }
                if (z7) {
                }
            }
            return false;
        }
        if (moduleIndex == 167 && F3.f.f0(abstractC0984a.f6950a)) {
            if (c0996g == null) {
                z4 = false;
                if (z4) {
                    Log.d("ImageModuleCameraManager", "isCurrentModuleSupportP2done: ProModeUltraWideSupport", new Object[0]);
                    return true;
                }
            } else {
                if (c0996g.N4 == null) {
                    c0996g.N4 = Boolean.valueOf((c0996g.V() & 256) != 0);
                }
                if (c0996g.N4.booleanValue()) {
                    z4 = true;
                }
                if (z4) {
                }
            }
            return false;
        }
        Log.d("ImageModuleCameraManager", "isCurrentModuleSupportP2done: current mode not support next capture", new Object[0]);
        return false;
    }
}
