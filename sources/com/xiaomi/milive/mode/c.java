package com.xiaomi.milive.mode;

import P5.C0998h;
import V1.A;
import c1.AbstractC1413b;
import c1.AbstractC1415d;
import c1.o;
import c1.p;
import com.android.camera.data.data.j;
import com.android.camera.data.data.v;
import com.android.camera.log.LogK;
import s3.InterfaceC3314j;
import w7.C3593b;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends AbstractC1413b {
    @Override // c1.AbstractC1413b, c1.AbstractC1415d, c1.m
    public final int b(o oVar) {
        int i10;
        if (v.I(oVar.f11626a) || !j.N() || (oVar.a() && C0998h.h2(oVar.d))) {
            i10 = 32793;
        } else if (((p) oVar).e) {
            i10 = 32772;
        } else if (C0998h.X2(oVar.d)) {
            i10 = 32777;
        } else {
            boolean z4 = C3593b.f29847h;
            i10 = C3593b.C0436b.f29857a.e.d2() ? 32816 : 0;
        }
        LogK.i(this.f11614a, A.b(i10, new StringBuilder("getOperatingMode: ")));
        return i10;
    }

    @Override // c1.k
    public final int getModuleId() {
        return 190;
    }

    @Override // c1.AbstractC1415d
    public final String m() {
        return "MiLiveMasterModuleDevice";
    }

    @Override // c1.AbstractC1415d
    public final void q(InterfaceC3314j interfaceC3314j) {
        super.q(interfaceC3314j);
        AbstractC1415d.v(interfaceC3314j);
    }
}
