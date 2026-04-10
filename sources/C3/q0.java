package C3;

import A.C0607p0;
import A.C0611q;
import A.C0617r1;
import A.C0622s1;
import A.C0630u;
import A.N0;
import A.P0;
import A3.C0728t0;
import A3.H0;
import A3.M0;
import P5.C0998h;
import V3.InterfaceC1065d0;
import V3.InterfaceC1086o;
import V3.InterfaceC1087o0;
import V3.InterfaceC1092r0;
import V3.c1;
import androidx.annotation.NonNull;
import com.android.camera.features.mode.capture.CaptureModule;
import com.android.camera.log.Log;
import com.android.camera.module.LongExposureModule;
import java.util.Optional;

/* JADX INFO: loaded from: classes2.dex */
public final class q0 extends B3.j<CaptureModule> {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final boolean f1557p;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f1558g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f1559h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f1560i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f1561j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Integer f1562k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f1563l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f1564m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f1565n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f1566o;

    static {
        f1557p = Wb.f.e("super_moon_dbg", 0) == 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00d7  */
    @Override // B3.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() {
        boolean z4;
        Integer num = this.f1562k;
        boolean z7 = f1557p;
        boolean z10 = false;
        if (num == null || num.intValue() < 0) {
            if (z7) {
                Log.d("SuperMoonMultipleASD", "acceptResult: superMoonDetectionResult null or less than 0", new Object[0]);
                return;
            }
            return;
        }
        if (this.f1562k.intValue() == 0 || ((CaptureModule) this.f1067a).isShutterLongClickRecording()) {
            if (z7) {
                Log.d("SuperMoonMultipleASD", "acceptResult: superMoonDetectionResult 0", new Object[0]);
            }
            z4 = false;
        } else if (((CaptureModule) this.f1067a).isNeedBottomTip()) {
            Optional<U> map = a4.b.impl().map(new C0611q(14));
            Boolean bool = Boolean.FALSE;
            if (((Boolean) map.orElse(bool)).booleanValue() || ((Boolean) InterfaceC1065d0.impl().map(new C0630u(8)).orElse(bool)).booleanValue() || ((Boolean) InterfaceC1092r0.impl().map(new A.J(9)).orElse(bool)).booleanValue() || ((Boolean) InterfaceC1065d0.impl().map(new H0(3)).orElse(bool)).booleanValue()) {
                String str = "acceptResult: superMoonDetectionResult: " + this.f1562k;
                if (z7) {
                    Log.d("SuperMoonMultipleASD", str, new Object[0]);
                }
                z4 = false;
                z10 = true;
            } else {
                String str2 = "acceptResult: superMoonDetectionResult: " + this.f1562k;
                if (z7) {
                    Log.d("SuperMoonMultipleASD", str2, new Object[0]);
                }
                if (this.f1558g) {
                    this.f1558g = ((Boolean) InterfaceC1086o.impl().map(new C0607p0(9)).orElse(bool)).booleanValue();
                }
                z4 = true;
                z10 = true;
            }
        }
        f0.j0 j0Var = (f0.j0) Z.a.i().v(f0.j0.class);
        if (j0Var != null) {
            j0Var.f21890a = z10;
        }
        if (z4 == this.f1558g && z10 == this.f1560i) {
            return;
        }
        this.f1558g = z4;
        this.f1560i = z10;
        this.f1559h = true;
    }

    @Override // B3.d
    public final void b() {
        int i10;
        b0.W w5;
        if (!com.android.camera.data.data.o.e0()) {
            i10 = 0;
        } else if (com.android.camera.data.data.h.M0()) {
            Integer num = this.f1562k;
            i10 = (num == null || num.intValue() != 1) ? 3 : 7;
        } else {
            i10 = 1;
        }
        if (this.f1561j != this.f1560i && this.f1565n != i10 && i10 == 7) {
            c1.impl().ifPresent(new C0617r1(15));
            this.f1566o = true;
        } else if (this.f1566o && i10 == 3) {
            c1.impl().ifPresent(new C0622s1(15));
            this.f1566o = false;
        }
        this.f1565n = i10;
        boolean z4 = this.f1560i;
        this.f1561j = z4;
        InterfaceC1086o.impl().ifPresent(new M0(z4 && com.android.camera.data.data.h.M0(), 1));
        if (this.f1559h) {
            this.f1559h = false;
            InterfaceC1086o.impl().ifPresent(new N0(this, 5));
            ((CaptureModule) this.f1067a).supportMultiCaptureByStableCondition();
            boolean z7 = this.f1560i && com.android.camera.data.data.h.M0();
            boolean zBooleanValue = ((Boolean) InterfaceC1086o.impl().map(new A3.V(2)).orElse(Boolean.FALSE)).booleanValue();
            if (z7 && zBooleanValue && (w5 = (b0.W) Z.a.a().v(b0.W.class)) != null && w5.f11240a) {
                e0.q qVarF = Z.a.f();
                InterfaceC1086o.impl().ifPresent(new p0(w5.isSwitchOn(qVarF.B(qVarF.f21573r)), 0));
            }
            if (this.f1563l && this.f1558g) {
                this.f1563l = false;
                this.f1564m = true;
                e0.q qVarF2 = Z.a.f();
                qVarF2.f();
                qVarF2.m("pref_camera_first_super_moon_use_hint_shown_key", false);
                InterfaceC1086o.impl().ifPresent(new P0(17));
            } else if (this.f1564m && !this.f1558g) {
                this.f1564m = false;
                InterfaceC1086o.impl().ifPresent(new A.C(29));
            }
            InterfaceC1087o0.impl().ifPresent(new C0728t0(z7, 2));
            InterfaceC1086o.impl().ifPresent(new A3.X(z7, 2));
        }
    }

    @Override // B3.d
    public final boolean c() {
        return ((CaptureModule) this.f1067a).getCameraManager().D() != 3;
    }

    @Override // B3.d
    public final int d() {
        return LongExposureModule.NEXT_UPDATE_DELAY;
    }

    @Override // B3.d
    @NonNull
    public final String f() {
        return "SuperMoonMultipleASD";
    }

    @Override // B3.d
    public final boolean g() {
        boolean z4 = ((CaptureModule) this.f1067a).getModuleIndex() == 163 && Z.a.f().I() && C0998h.O2(this.b);
        this.f1563l = Z.a.f().g("pref_camera_first_super_moon_use_hint_shown_key", true);
        return z4 && com.android.camera.data.data.o.e0();
    }

    @Override // B3.d
    public final boolean h() {
        return true;
    }

    @Override // B3.j
    public final void q() {
        n(d6.I.f20815l2.a());
    }

    @Override // B3.j
    public final void s() {
        this.f1562k = (Integer) r(0, null);
    }
}
