package com.xiaomi.microfilm.dualcam.mode;

import V1.A;
import c1.AbstractC1415d;
import com.android.camera.log.Log;
import d6.C2217j;
import s3.InterfaceC3314j;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends AbstractC1415d {
    @Override // c1.AbstractC1415d, c1.m
    public final int b(c1.o oVar) {
        return 32772;
    }

    @Override // c1.k
    public final int getModuleId() {
        return 204;
    }

    @Override // c1.AbstractC1415d
    public final void r(InterfaceC3314j interfaceC3314j) {
        super.r(interfaceC3314j);
        int[] iArr = interfaceC3314j.N().f6521a.f6772z2;
        if (iArr != null) {
            Log.d(this.f11614a, A.g(new StringBuilder("updateMtkPipDevicesParam: "), iArr), new Object[0]);
            interfaceC3314j.N().b.a(C2217j.f21179m, iArr);
        }
    }
}
