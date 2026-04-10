package com.android.camera.fragment;

import A.C0548d1;
import A.C0620s;
import A3.C0676e;
import A3.C0725s0;
import A3.C0734v0;
import A3.M0;
import A3.Y;
import V3.A0;
import V3.InterfaceC1064d;
import V3.InterfaceC1086o;
import V3.InterfaceC1087o0;
import V3.e1;
import h1.InterfaceC2673a;

/* JADX INFO: loaded from: classes2.dex */
public interface N {
    default void changeCaptureViewViewAccessibility(boolean z4) {
        e1.impl().ifPresent(new Y(z4, 7));
        InterfaceC1086o.impl().ifPresent(new C0620s(z4, 3));
        a4.d.impl().ifPresent(new C0725s0(z4, 1));
        A0.impl().ifPresent(new C0676e(z4, 3));
        InterfaceC1064d.impl().ifPresent(new C0548d1(z4, 7));
        InterfaceC1087o0.impl().ifPresent(new M0(z4, 2));
        InterfaceC2673a.impl().ifPresent(new C0734v0(z4, 3));
    }
}
