package C3;

import A.C0597n0;
import A.C0607p0;
import A.C0611q;
import A.E0;
import A3.C0668c;
import A3.C0736w;
import P5.C0998h;
import V3.InterfaceC1065d0;
import V3.InterfaceC1086o;
import V3.InterfaceC1092r0;
import androidx.annotation.NonNull;
import com.android.camera.features.mode.capture.CaptureModule;
import com.android.camera.jacoco.JacocoForceIgnore;
import java.util.Optional;
import s0.C3290b;
import v3.C3477u;

/* JADX INFO: loaded from: classes2.dex */
public final class A extends B3.j<CaptureModule> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f1310g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f1311h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f1312i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public e6.f f1313j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f1314k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f1315l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f1316m;

    public static boolean t() {
        return ((Boolean) InterfaceC1065d0.impl().map(new C0611q(4)).orElse(Boolean.FALSE)).booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00d0  */
    @Override // B3.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() {
        boolean z4;
        e6.f fVar = this.f1313j;
        boolean z7 = false;
        if (fVar == null || !fVar.a() || com.android.camera.data.data.v.e0() || ((CaptureModule) this.f1067a).getCameraManager().N().f6521a.f6684h0 == 1) {
            z4 = false;
        } else if (((CaptureModule) this.f1067a).isNeedBottomTip()) {
            C3477u c3477u = ((CaptureModule) this.f1067a).mMultiCap;
            if (c3477u.f29058c || c3477u.d) {
                z4 = true;
            } else {
                Optional<U> map = a4.b.impl().map(new C0611q(14));
                Boolean bool = Boolean.FALSE;
                if (!((Boolean) map.orElse(bool)).booleanValue() && !((Boolean) InterfaceC1065d0.impl().map(new C0607p0(8)).orElse(bool)).booleanValue() && !((Boolean) InterfaceC1092r0.impl().map(new A.J(9)).orElse(bool)).booleanValue() && !((Boolean) InterfaceC1065d0.impl().map(new A3.H(2)).orElse(bool)).booleanValue()) {
                    if (this.f1310g) {
                        this.f1310g = ((Boolean) InterfaceC1086o.impl().map(new C0597n0(6)).orElse(bool)).booleanValue();
                    }
                    z4 = true;
                    z7 = true;
                }
            }
        }
        if (z7 == this.f1310g && z4 == this.f1312i) {
            return;
        }
        this.f1310g = z7;
        this.f1312i = z4;
        this.f1311h = true;
    }

    @Override // B3.d
    public final void b() {
        boolean z4 = this.f1316m != t();
        this.f1316m = t();
        if (this.f1311h || z4) {
            this.f1311h = false;
            InterfaceC1086o.impl().ifPresent(new E0(this, 2));
            if (this.f1314k && this.f1310g && !t()) {
                this.f1314k = false;
                this.f1315l = true;
                e0.q qVarF = Z.a.f();
                qVarF.f();
                qVarF.m("pref_camera_first_depth_expand_use_hint_shown_key", false);
                qVarF.b();
                InterfaceC1086o.impl().ifPresent(new C0668c(17));
            } else if (this.f1315l && !this.f1310g) {
                this.f1315l = false;
                InterfaceC1086o.impl().ifPresent(new A.C(29));
            }
            V3.B.impl().ifPresent(new C0736w(this, 2));
        }
    }

    @Override // B3.d
    public final boolean c() {
        return ((CaptureModule) this.f1067a).getCameraManager().D() != 3;
    }

    @Override // B3.d
    public final int d() {
        return 1000;
    }

    @Override // B3.d
    @NonNull
    @JacocoForceIgnore
    public final String f() {
        return "DepthExpandMultipleASD";
    }

    @Override // B3.d
    public final boolean g() {
        boolean z4 = ((CaptureModule) this.f1067a).getModuleIndex() == 163 && Z.a.f().I() && !Q1.e.c().d() && !C3290b.Y() && C0998h.K1(this.b);
        this.f1314k = Z.a.f().g("pref_camera_first_depth_expand_use_hint_shown_key", true);
        return z4 && com.android.camera.data.data.o.H();
    }

    @Override // B3.d
    public final boolean h() {
        return true;
    }

    @Override // B3.j
    public final void q() {
        n(d6.I.f20812k2.a());
    }

    @Override // B3.j
    public final void s() {
        this.f1313j = e6.f.b((byte[]) r(0, null));
    }
}
