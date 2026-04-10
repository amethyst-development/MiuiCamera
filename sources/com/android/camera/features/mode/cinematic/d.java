package com.android.camera.features.mode.cinematic;

import P5.C0998h;
import android.annotation.SuppressLint;
import c1.AbstractC1412a;
import c1.o;
import com.android.camera.data.data.v;
import s3.InterfaceC3314j;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final class d extends AbstractC1412a {
    @Override // c1.AbstractC1412a, c1.AbstractC1415d, c1.m
    @SuppressLint({"WrongConstant"})
    public final int b(o oVar) {
        v.B();
        v.y();
        return 32818;
    }

    @Override // c1.k
    public final int getModuleId() {
        return 227;
    }

    @Override // c1.AbstractC1412a, c1.AbstractC1415d
    public final void q(InterfaceC3314j interfaceC3314j) {
        super.q(interfaceC3314j);
        if (C0998h.U2(interfaceC3314j.getCapabilities())) {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.A();
        }
        F(interfaceC3314j);
    }
}
