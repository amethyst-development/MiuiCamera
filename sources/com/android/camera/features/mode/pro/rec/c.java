package com.android.camera.features.mode.pro.rec;

import P5.C0996g;
import P5.C0998h;
import c1.AbstractC1412a;
import c1.AbstractC1415d;
import c1.o;
import c1.p;
import com.android.camera.data.data.j;
import com.android.camera.data.data.v;
import d6.C2215h;
import d6.C2217j;
import s3.InterfaceC3314j;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends AbstractC1412a {
    @Override // c1.AbstractC1412a
    public final boolean D(InterfaceC3314j interfaceC3314j) {
        return j.z(180);
    }

    @Override // c1.AbstractC1412a, c1.AbstractC1415d, c1.m
    public final int b(o oVar) {
        if (v.A()) {
            return 32818;
        }
        return A((p) oVar);
    }

    @Override // c1.AbstractC1412a, c1.AbstractC1415d, c1.m
    public final void g(InterfaceC3314j interfaceC3314j) {
        super.g(interfaceC3314j);
        AbstractC1415d.u(interfaceC3314j);
        H(interfaceC3314j);
        E(interfaceC3314j);
        n(interfaceC3314j);
        F(interfaceC3314j);
        N(interfaceC3314j);
    }

    @Override // c1.k
    public final int getModuleId() {
        return 180;
    }

    @Override // c1.AbstractC1415d
    public final String m() {
        return "ProRecModuleDevice";
    }

    @Override // c1.AbstractC1415d
    public final void n(InterfaceC3314j interfaceC3314j) {
        C0996g capabilities = interfaceC3314j.getCapabilities();
        if (capabilities == null || !capabilities.B0(C2215h.f20934L2.b()) || C0998h.s(interfaceC3314j.getCapabilities())) {
            return;
        }
        interfaceC3314j.N().b.a(C2217j.f21172f, Boolean.TRUE);
    }

    @Override // c1.AbstractC1412a, c1.AbstractC1415d
    public final void r(InterfaceC3314j interfaceC3314j) {
        super.r(interfaceC3314j);
        M(interfaceC3314j);
    }
}
