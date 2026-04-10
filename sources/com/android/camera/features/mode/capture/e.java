package com.android.camera.features.mode.capture;

import A.O;
import P5.C0996g;
import P5.C0998h;
import P5.Z0;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import c1.AbstractC1412a;
import c1.AbstractC1415d;
import com.android.camera.log.Log;
import d6.C2215h;
import d6.C2217j;
import d6.J;
import d6.K;
import s3.InterfaceC3314j;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public final class e extends AbstractC1412a {
    public e() {
        super(0);
    }

    @Override // c1.AbstractC1412a
    public final boolean C(C0996g c0996g) {
        if (com.android.camera.data.data.v.x(163)) {
            if (c0996g == null) {
                return false;
            }
            if (c0996g.f7322k4 == null) {
                J<CameraCharacteristics.Key<Integer>> j10 = C2215h.f21089p3;
                if (C3594c.f29864j && c0996g.B0(j10.b())) {
                    Integer num = (Integer) K.g(c0996g.d, j10, 47806);
                    c0996g.f7322k4 = Boolean.valueOf((num == null || (num.intValue() & 2) == 0) ? false : true);
                } else {
                    c0996g.f7322k4 = Boolean.FALSE;
                }
            }
            return c0996g.f7322k4.booleanValue();
        }
        if (c0996g != null) {
            if (c0996g.f7314j4 == null) {
                J<CameraCharacteristics.Key<Integer>> j11 = C2215h.f21089p3;
                if (C3594c.f29864j && c0996g.B0(j11.b())) {
                    Integer num2 = (Integer) K.g(c0996g.d, j11, 47806);
                    c0996g.f7314j4 = Boolean.valueOf((num2 == null || (num2.intValue() & 1) == 0) ? false : true);
                } else {
                    c0996g.f7314j4 = Boolean.FALSE;
                }
            }
            if (c0996g.f7314j4.booleanValue()) {
                return true;
            }
        }
        return c0996g.C() == 36866;
    }

    @Override // c1.AbstractC1412a, c1.AbstractC1415d, c1.m
    public final int b(c1.o oVar) {
        if (!com.android.camera.data.data.j.X()) {
            return super.b(oVar);
        }
        Log.d(this.f11614a, "getOperatingMode: SESSION_OPERATION_MODE_ALGO_UP_HD", new Object[0]);
        return 36868;
    }

    @Override // c1.AbstractC1412a, c1.AbstractC1415d, c1.m
    public final void g(InterfaceC3314j interfaceC3314j) {
        super.g(interfaceC3314j);
        AbstractC1415d.u(interfaceC3314j);
        t(interfaceC3314j);
        C0996g capabilities = interfaceC3314j.getCapabilities();
        String str = this.f11614a;
        if (capabilities != null && C0998h.W1(interfaceC3314j.getCapabilities()) && C0998h.U0(interfaceC3314j.getCapabilities()) && interfaceC3314j.r().f6950a == F3.f.T().F()) {
            boolean zN = com.android.camera.data.data.o.N();
            Z0 z02 = interfaceC3314j.N().b;
            J<CaptureRequest.Key<Integer>> j10 = C2217j.f21149C;
            boolean z4 = !zN;
            z02.a(j10, Integer.valueOf(z4 ? 1 : 0));
            Log.d(str, "set CONTROL_HDR_HIGH_PERFORMANCE_MODE to " + z4, new Object[0]);
        }
        if (C0998h.p0(interfaceC3314j.getCapabilities())) {
            boolean zB = Z.a.i().B();
            Log.d(str, O.b("updateSessionParams: is200M = ", zB), new Object[0]);
            interfaceC3314j.N().b.a(C2217j.f21152F, Boolean.valueOf(zB));
        }
    }

    @Override // c1.k
    public final int getModuleId() {
        return 163;
    }

    @Override // c1.AbstractC1415d
    public final String m() {
        return "CaptureModuleDevice";
    }

    @Override // c1.AbstractC1412a, c1.AbstractC1415d
    public final void r(InterfaceC3314j interfaceC3314j) {
        super.r(interfaceC3314j);
        I(interfaceC3314j);
    }

    @Override // c1.AbstractC1412a, c1.AbstractC1415d
    public final void s(InterfaceC3314j interfaceC3314j) {
        super.s(interfaceC3314j);
        C0996g capabilities = interfaceC3314j.getCapabilities();
        if (capabilities != null) {
            J<CaptureRequest.Key<Boolean>> j10 = d6.s.f21302V;
            if (capabilities.B0(j10.b())) {
                interfaceC3314j.N().b.a(j10, Boolean.TRUE);
            }
        }
    }
}
