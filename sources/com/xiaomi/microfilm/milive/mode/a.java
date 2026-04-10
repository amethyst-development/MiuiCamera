package com.xiaomi.microfilm.milive.mode;

import A.C0542c0;
import A.C0594m2;
import A3.H2;
import A3.m2;
import V1.B;
import V1.C;
import V1.C1055f;
import V1.F;
import V1.G;
import V1.n;
import V3.j1;
import V3.l1;
import android.util.SparseArray;
import android.view.View;
import androidx.core.view.GravityCompat;
import androidx.exifinterface.media.ExifInterface;
import b0.C1335z;
import b0.D;
import c1.AbstractC1414c;
import c1.j;
import com.android.camera.R;
import com.android.camera.data.data.s;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera2.compat.theme.custom.mm.top.C1617k;
import com.android.camera2.compat.theme.custom.mm.top.TopBarUtils;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import d0.C2190c;
import f0.Q;
import f0.d0;
import java.util.ArrayList;
import java.util.List;
import p2.C3132a;
import p2.g;
import r2.g;
import s0.C3290b;
import s0.C3299k;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends AbstractC1414c {

    /* JADX INFO: renamed from: com.xiaomi.microfilm.milive.mode.a$a, reason: collision with other inner class name */
    public class C0273a implements j {
        @Override // c1.j
        public final boolean c() {
            return true;
        }

        @Override // c1.j
        public final boolean d() {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            return C3594c.c();
        }

        @Override // c1.j
        public final int g() {
            return j.f11619a;
        }

        @Override // c1.j
        public final int h() {
            return 1;
        }
    }

    @Override // c1.AbstractC1414c, c1.l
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
        g.a liveVideoQualityItemBuilder = TopBarUtils.getLiveVideoQualityItemBuilder();
        C0594m2.o(liveVideoQualityItemBuilder, liveVideoQualityItemBuilder, arrayList);
        boolean z10 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.Q3()) {
            g.a closeItemBuilder = TopBarUtils.getCloseItemBuilder(183);
            C0594m2.o(closeItemBuilder, closeItemBuilder, arrayList);
        } else {
            g.a menuIndicatorItemBuilder = TopConfigItemUtil.INSTANCE.getMenuIndicatorItemBuilder();
            C0594m2.o(menuIndicatorItemBuilder, menuIndicatorItemBuilder, arrayList);
        }
        return arrayList;
    }

    @Override // c1.AbstractC1414c, c1.l
    public final C1055f c() {
        int i10 = 193;
        if (Z.a.f().T()) {
            l1 l1VarA = l1.a();
            if (l1VarA != null && l1VarA.li()) {
                i10 = 192;
            }
        } else {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            if (C3593b.G() && C3299k.b()) {
                i10 = 203;
            }
        }
        G gE = H2.e();
        F f10 = C0542c0.f();
        C cF = K2.j.f(i10);
        n.a aVar = new n.a();
        aVar.b = 192;
        aVar.d = true;
        return new B(gE, f10, cF, aVar.a());
    }

    @Override // c1.AbstractC1414c, c1.l
    public final SparseArray<List<Integer>> d() {
        super.d();
        m(22, 1048561);
        return this.b;
    }

    @Override // c1.AbstractC1414c, c1.l
    public final ArrayList e() {
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.Q3()) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        if (((d0.g) Z.a.g().v(d0.g.class)).getItems().size() > 1) {
            final d0.g gVar = (d0.g) Z.a.g().v(d0.g.class);
            g.a aVar = new g.a();
            aVar.f27831h = false;
            aVar.f27827a = 187;
            aVar.d = new m2(gVar);
            aVar.e = new View.OnClickListener() { // from class: r2.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    j1.impl().ifPresent(new C1617k(2, gVar, view));
                }
            };
            androidx.constraintlayout.core.a.h(aVar, arrayList);
        }
        if (K2.j.l()) {
            g.a settingItemBuilder = TopConfigItemUtil.INSTANCE.getSettingItemBuilder();
            C0594m2.o(settingItemBuilder, settingItemBuilder, arrayList);
        }
        return arrayList;
    }

    @Override // c1.AbstractC1414c, c1.l
    public final j f() {
        if (this.f11613h == null) {
            this.f11613h = new C0273a();
        }
        return this.f11613h;
    }

    @Override // c1.k
    @JacocoForceIgnore
    public final int getModuleId() {
        return 183;
    }

    @Override // c1.AbstractC1414c, c1.l
    public final List<C3132a> i() {
        ArrayList arrayList = new ArrayList(6);
        g.a aVar = new g.a(7);
        aVar.f27402n = 1;
        aVar.d = R.drawable.ic_vector_live_speed_cv;
        aVar.f27395g = R.string.esm;
        aVar.f27398j = !s.b().equals(ExifInterface.GPS_MEASUREMENT_2D);
        aVar.f27392a = new K2.a(this, 4);
        arrayList.add(aVar.a());
        Q q10 = (Q) Z.a.i().v(Q.class);
        g.a aVar2 = new g.a(25);
        aVar2.f27402n = 2;
        aVar2.d = R.drawable.ic_kaleidoscope_icon_cv;
        aVar2.f27395g = R.string.fom;
        aVar2.f27398j = !SessionDescription.SUPPORTED_SDP_VERSION.equals(q10.g());
        aVar2.f27392a = new N2.b(this, 3);
        arrayList.add(aVar2.a());
        boolean zIsEmpty = ((C2190c) Z.a.g().v(C2190c.class)).f20601a.isEmpty();
        boolean zP = ((d0) Z.a.i().v(d0.class)).P();
        if (zP) {
            arrayList.add(this.f11611f.d(3));
        }
        if (zIsEmpty) {
            g.a aVar3 = new g.a(20);
            aVar3.f27402n = zP ? 4 : 3;
            aVar3.d = R.drawable.ic_vector_live_music_cv;
            aVar3.f27395g = R.string.fpu;
            aVar3.f27398j = !s.a()[1].isEmpty();
            aVar3.f27392a = new c1.g(8);
            arrayList.add(aVar3.a());
        }
        return arrayList;
    }
}
