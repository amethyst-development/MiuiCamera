package com.android.camera.features.mode.pro.rec;

import A.C0542c0;
import A.C0594m2;
import A3.H2;
import F3.f;
import P5.C0996g;
import P5.C0998h;
import V1.C1055f;
import android.util.SparseArray;
import androidx.core.view.GravityCompat;
import b0.C1335z;
import b0.D;
import b0.U;
import b0.W0;
import c1.j;
import com.android.camera2.compat.theme.custom.mm.top.TopBarUtils;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import defpackage.C0491;
import j4.C2792a;
import java.util.ArrayList;
import java.util.List;
import p2.C3132a;
import r2.g;
import s0.C3290b;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends K1.c {
    @Override // K1.c, c1.AbstractC1414c, c1.l
    public final ArrayList a() {
        ArrayList arrayList = new ArrayList();
        j jVarF = f();
        boolean z4 = false;
        boolean z7 = C3290b.U() && jVarF.e();
        if (z7) {
            arrayList.add(this.d.b());
        }
        if (C3290b.U() && !this.f11610c.e && jVarF.c() && ((C1335z) Z.a.a().v(C1335z.class)).g()) {
            z4 = true;
        }
        if (z4) {
            arrayList.add(this.d.a());
        }
        if (z7 || z4) {
            arrayList.add(this.d.c());
        }
        if (((D) Z.a.a().v(D.class)).G()) {
            g.a flashItemBuilder = TopConfigItemUtil.INSTANCE.getFlashItemBuilder();
            flashItemBuilder.b = GravityCompat.START;
            androidx.constraintlayout.core.a.h(flashItemBuilder, arrayList);
        }
        boolean z10 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (c3593b.e.W4()) {
            g.a eisItemBuilder = TopConfigItemUtil.INSTANCE.getEisItemBuilder();
            C0594m2.o(eisItemBuilder, eisItemBuilder, arrayList);
        }
        g.a menuIndicatorItemBuilder = TopConfigItemUtil.INSTANCE.getMenuIndicatorItemBuilder();
        menuIndicatorItemBuilder.getClass();
        arrayList.add(new g(menuIndicatorItemBuilder));
        c3593b.T0();
        g.a videoQualityBuilder = TopBarUtils.getVideoQualityBuilder();
        videoQualityBuilder.getClass();
        androidx.constraintlayout.core.a.h(videoQualityBuilder, arrayList);
        return arrayList;
    }

    @Override // K1.c, c1.AbstractC1414c, c1.l
    public final C1055f c() {
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        return C3594c.f29859c ? new C1055f(H2.e(), C0542c0.f(), K2.j.f(192)) : super.c();
    }

    @Override // K1.c, c1.AbstractC1414c, c1.l
    public final SparseArray<List<Integer>> d() {
        super.d();
        m(6, 202);
        m(8, -11);
        return this.b;
    }

    @Override // K1.c, c1.AbstractC1414c, c1.l
    public final ArrayList e() {
        C0996g c0996gP = f.T().P();
        W0 w0A = Z.a.a();
        ArrayList arrayList = new ArrayList();
        if (C0998h.w3(c0996gP)) {
            g.a videoLogItemBuilder = TopConfigItemUtil.INSTANCE.getVideoLogItemBuilder();
            C0594m2.o(videoLogItemBuilder, videoLogItemBuilder, arrayList);
        }
        TopConfigItemUtil topConfigItemUtil = TopConfigItemUtil.INSTANCE;
        g.a meterItemBuilder = topConfigItemUtil.getMeterItemBuilder();
        C0594m2.o(meterItemBuilder, meterItemBuilder, arrayList);
        C3593b c3593b = C3593b.C0436b.f29857a;
        c3593b.G1();
        U u10 = (U) w0A.v(U.class);
        if (u10 != null && u10.n()) {
            g.a ratioItemBuilder = topConfigItemUtil.getRatioItemBuilder();
            C0594m2.o(ratioItemBuilder, ratioItemBuilder, arrayList);
        }
        C0491 c0491 = c3593b.e;
        if (c0491.h5()) {
            c3593b.Q();
        }
        if (c0491.A1()) {
            g.a cineMasterPopupItemBuilder = topConfigItemUtil.getCineMasterPopupItemBuilder();
            C0594m2.o(cineMasterPopupItemBuilder, cineMasterPopupItemBuilder, arrayList);
        }
        if (K2.j.l()) {
            g.a settingItemBuilder = topConfigItemUtil.getSettingItemBuilder();
            C0594m2.o(settingItemBuilder, settingItemBuilder, arrayList);
        }
        return arrayList;
    }

    @Override // K1.c, c1.AbstractC1414c, c1.l
    public final List<C3132a> i() {
        ArrayList arrayList = new ArrayList(6);
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        c3593b.e.getClass();
        c3593b.c0();
        if (D.a.b() && C2792a.c()) {
            arrayList.add(K1.c.o().a());
        }
        if (Z.a.i().f21933C) {
            K1.c.p(arrayList);
        }
        return arrayList;
    }
}
