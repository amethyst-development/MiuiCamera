package C3;

import A.C0593m1;
import A.C0598n1;
import A.C0611q;
import A.T0;
import A3.C0714o0;
import A3.H0;
import P5.C0996g;
import P5.C0998h;
import V3.InterfaceC1065d0;
import V3.InterfaceC1086o;
import V3.InterfaceC1092r0;
import androidx.annotation.NonNull;
import com.android.camera.features.mode.capture.CaptureModule;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.module.LongExposureModule;
import java.util.Optional;
import lb.InterfaceC2898a;
import v3.C3477u;

/* JADX INFO: loaded from: classes2.dex */
public final class k0 extends B3.j<CaptureModule> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f1508g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f1509h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1510i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f1511j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f1512k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f1513l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f1514m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f1515n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f1516o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f1517p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Integer f1518q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Integer f1519r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Integer f1520s;

    @Override // B3.d
    public final void a() {
        Integer num = this.f1520s;
        this.f1517p = (num == null || (num.intValue() & 16) == 0) ? false : true;
        this.f1513l = ((CaptureModule) this.f1067a).getZoomManager().l0() >= ((float) this.f1510i);
        f0.j0 j0Var = (f0.j0) Z.a.i().v(f0.j0.class);
        boolean z4 = j0Var != null && j0Var.f21890a && com.android.camera.data.data.h.M0();
        if ((this.f1508g && !this.f1513l) || this.f1517p || z4) {
            this.f1515n = false;
            this.f1511j = false;
            ((CaptureModule) this.f1067a).setSdsrDetected(false, this.f1517p);
            return;
        }
        Integer num2 = this.f1519r;
        boolean z7 = num2 == null || num2.intValue() == 1;
        Integer num3 = this.f1518q;
        boolean z10 = z7 && (num3 != null && num3.intValue() == 1) && !(this.f1508g && com.android.camera.data.data.j.L());
        this.f1515n = z10;
        ((CaptureModule) this.f1067a).setSdsrDetected(z10, this.f1517p);
        if (((CaptureModule) this.f1067a).isNeedBottomTip()) {
            C3477u c3477u = ((CaptureModule) this.f1067a).mMultiCap;
            if (!c3477u.f29058c && !c3477u.d) {
                Optional<U> map = InterfaceC2898a.impl().map(new H0(9));
                Boolean bool = Boolean.FALSE;
                if (!((Boolean) map.orElse(bool)).booleanValue() && !((Boolean) a4.b.impl().map(new C0611q(14)).orElse(bool)).booleanValue() && !((Boolean) InterfaceC1065d0.impl().map(new C0714o0(3)).orElse(bool)).booleanValue() && !((Boolean) InterfaceC1092r0.impl().map(new A.J(9)).orElse(bool)).booleanValue() && !((Boolean) InterfaceC1065d0.impl().map(new C0593m1(4)).orElse(bool)).booleanValue()) {
                    if (!this.f1508g) {
                        this.f1511j = this.f1515n;
                        return;
                    }
                    this.f1511j = true;
                    if (this.f1512k) {
                        this.f1512k = ((Boolean) InterfaceC1086o.impl().map(new C0598n1(3)).orElse(bool)).booleanValue();
                        return;
                    }
                    return;
                }
            }
        }
        this.f1511j = false;
    }

    @Override // B3.d
    public final void b() {
        if (o()) {
            this.f1512k = this.f1511j;
            this.f1516o = this.f1515n;
            this.f1514m = this.f1513l;
            f0.j0 j0Var = (f0.j0) Z.a.i().v(f0.j0.class);
            boolean z4 = j0Var != null && j0Var.f21890a && com.android.camera.data.data.h.M0();
            b0.W w5 = (b0.W) Z.a.a().v(b0.W.class);
            if (w5 != null && w5.f11240a) {
                e0.q qVarF = Z.a.f();
                InterfaceC1086o.impl().ifPresent(new j0(this, z4, w5.isSwitchOn(qVarF.B(qVarF.f21573r)), 0));
            }
            V3.B.impl().ifPresent(new T0(this, 4));
        }
    }

    @Override // B3.d
    public final boolean c() {
        return true;
    }

    @Override // B3.d
    public final int d() {
        return LongExposureModule.NEXT_UPDATE_DELAY;
    }

    @Override // B3.d
    @NonNull
    @JacocoForceIgnore
    public final String f() {
        return "SdsrMultipleASD";
    }

    @Override // B3.d
    public final boolean g() {
        boolean z4 = C0998h.I2(this.b) && C0998h.P0(this.b);
        if (z4) {
            C0996g c0996g = this.b;
            this.f1510i = (c0996g == null || c0996g.i0() == 0) ? 30 : c0996g.i0();
            this.f1508g = C0998h.J2(this.b);
            this.f1509h = C0998h.l1(this.b);
        }
        return z4 && com.android.camera.data.data.o.Z();
    }

    @Override // B3.d
    public final boolean h() {
        return true;
    }

    @Override // B3.j
    public final boolean o() {
        return (this.f1512k == this.f1511j && this.f1516o == this.f1515n && this.f1513l == this.f1514m) ? false : true;
    }

    @Override // B3.j
    public final void q() {
        n(d6.I.f20750S.a());
        n(d6.I.f20776a1.a());
        n(d6.I.f20835q2.a());
    }

    @Override // B3.j
    public final void s() {
        this.f1518q = (Integer) r(0, null);
        this.f1520s = (Integer) r(1, null);
        this.f1519r = (Integer) r(2, null);
    }
}
