package com.android.camera.features.mode.street;

import P5.C0996g;
import android.hardware.camera2.CameraCharacteristics;
import c1.AbstractC1412a;
import c1.e;
import com.android.camera.data.data.v;
import com.android.camera.log.Log;
import d6.C2215h;
import d6.C2217j;
import d6.J;
import d6.K;
import s3.InterfaceC3314j;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public class c extends AbstractC1412a {
    @Override // c1.AbstractC1412a
    public final int B(e eVar) {
        return w(eVar);
    }

    @Override // c1.AbstractC1412a
    public final boolean C(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (c0996g.m4 == null) {
            J<CameraCharacteristics.Key<Integer>> j10 = C2215h.f21089p3;
            if (C3594c.f29864j && c0996g.B0(j10.b())) {
                Integer num = (Integer) K.g(c0996g.d, j10, 47806);
                c0996g.m4 = Boolean.valueOf((num == null || (num.intValue() & 8) == 0) ? false : true);
            } else {
                c0996g.m4 = Boolean.FALSE;
            }
        }
        return c0996g.m4.booleanValue();
    }

    @Override // c1.AbstractC1412a, c1.AbstractC1415d, c1.m
    public final void g(InterfaceC3314j interfaceC3314j) {
        super.g(interfaceC3314j);
        n(interfaceC3314j);
        if (Z.a.i().f21934D) {
            interfaceC3314j.N().u();
        }
        C0996g capabilities = interfaceC3314j.getCapabilities();
        if (capabilities != null && capabilities.q0()) {
            Log.d(this.f11614a, "applyCarPanningFeatureEnable: " + v.v(getModuleId()), new Object[0]);
            interfaceC3314j.N().b.a(C2217j.f21153G, Boolean.valueOf(v.v(getModuleId())));
        }
        t(interfaceC3314j);
    }

    @Override // c1.k
    public int getModuleId() {
        return 225;
    }

    @Override // c1.AbstractC1415d
    public String m() {
        return "StreetModuleDevice";
    }

    @Override // c1.AbstractC1415d
    public final void o(InterfaceC3314j interfaceC3314j) {
        interfaceC3314j.N().b.a(C2217j.f21168W, 225);
    }

    @Override // c1.AbstractC1412a
    public final int y(e eVar) {
        return AbstractC1412a.z(eVar);
    }
}
