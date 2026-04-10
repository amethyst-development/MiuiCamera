package com.xiaomi.milive.mode;

import A.C0594m2;
import A.C0630u;
import H1.e;
import Rc.f;
import V1.B;
import V1.C1051b;
import V1.C1053d;
import V1.C1055f;
import V1.E;
import V1.H;
import V1.InterfaceC1052c;
import V1.n;
import V3.l1;
import android.content.Context;
import android.util.SparseArray;
import androidx.core.view.GravityCompat;
import androidx.exifinterface.media.ExifInterface;
import b0.D;
import c1.AbstractC1414c;
import c1.j;
import com.android.camera.R;
import com.android.camera.data.data.s;
import com.android.camera.features.mode.capture.z;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera2.compat.theme.custom.mm.top.C1640w;
import com.android.camera2.compat.theme.custom.mm.top.TopBarUtils;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.milive.data.EffectItem;
import com.xiaomi.milive.data.LiveMasterProcessing;
import f0.Q;
import f0.d0;
import java.util.ArrayList;
import java.util.List;
import p2.C3132a;
import p2.g;
import r2.g;
import s0.C3290b;
import s0.C3294f;
import s0.C3299k;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends AbstractC1414c {

    /* JADX INFO: renamed from: com.xiaomi.milive.mode.a$a, reason: collision with other inner class name */
    public class C0276a implements j {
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
        g.a aVar = new g.a();
        aVar.f27827a = 217;
        aVar.f27828c = new C1640w(5);
        aVar.e = new z(10);
        aVar.b = GravityCompat.START;
        arrayList.add(new g(aVar));
        if (((D) Z.a.a().v(D.class)).G()) {
            g.a flashItemBuilder = TopConfigItemUtil.INSTANCE.getFlashItemBuilder();
            flashItemBuilder.b = GravityCompat.START;
            androidx.constraintlayout.core.a.h(flashItemBuilder, arrayList);
        }
        g.a menuIndicatorItemBuilder = TopConfigItemUtil.INSTANCE.getMenuIndicatorItemBuilder();
        menuIndicatorItemBuilder.getClass();
        arrayList.add(new g(menuIndicatorItemBuilder));
        g.a liveVideoQualityItemBuilder = TopBarUtils.getLiveVideoQualityItemBuilder();
        liveVideoQualityItemBuilder.getClass();
        androidx.constraintlayout.core.a.h(liveVideoQualityItemBuilder, arrayList);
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
        C1051b c1051bU = this.f11612g.u();
        C1051b c1051bT = this.f11612g.t(2);
        C1051b c1051bG = this.f11612g.g(i10);
        E.a aVar = new E.a();
        aVar.b = 192;
        E e = new E(aVar);
        e.f8915c = aVar.b;
        n.a aVar2 = new n.a();
        aVar2.b = 192;
        aVar2.d = true;
        n nVarA = aVar2.a();
        H.a aVar3 = new H.a();
        aVar3.f8919c = true;
        aVar3.b = 197;
        H h10 = new H(aVar3);
        h10.f8918c = aVar3.b;
        h10.d = aVar3.f8919c;
        return new B(c1051bU, c1051bT, c1051bG, e, nVarA, h10, this.f11612g.o(f()));
    }

    @Override // c1.AbstractC1414c, c1.l
    public final SparseArray<List<Integer>> d() {
        super.d();
        m(8, 218);
        m(8, 219);
        return this.b;
    }

    @Override // c1.AbstractC1414c, c1.l
    public final ArrayList e() {
        ArrayList arrayList = new ArrayList();
        if (K2.j.l()) {
            g.a settingItemBuilder = TopConfigItemUtil.INSTANCE.getSettingItemBuilder();
            C0594m2.o(settingItemBuilder, settingItemBuilder, arrayList);
        }
        return arrayList;
    }

    @Override // c1.AbstractC1414c, c1.l
    public final j f() {
        if (this.f11613h == null) {
            this.f11613h = new C0276a();
        }
        return this.f11613h;
    }

    @Override // c1.k
    @JacocoForceIgnore
    public final int getModuleId() {
        return 190;
    }

    @Override // c1.AbstractC1414c, c1.l
    public final List<C3132a> i() {
        ArrayList arrayList = new ArrayList(6);
        g.a aVar = new g.a(7);
        aVar.f27402n = 1;
        aVar.d = R.drawable.ic_vector_live_speed_cv;
        aVar.f27395g = R.string.esm;
        aVar.f27398j = !s.b().equals(ExifInterface.GPS_MEASUREMENT_2D);
        aVar.f27392a = new Nc.g(this, 4);
        arrayList.add(aVar.a());
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.Q3()) {
            Q q10 = (Q) Z.a.i().v(Q.class);
            g.a aVar2 = new g.a(25);
            aVar2.f27402n = 2;
            aVar2.d = R.drawable.ic_kaleidoscope_icon_cv;
            aVar2.f27394f = R.drawable.ic_kaleidoscope_icon_cv_bg;
            aVar2.f27395g = R.string.fom;
            aVar2.f27398j = !SessionDescription.SUPPORTED_SDP_VERSION.equals(q10.g());
            aVar2.f27392a = new W5.a(this, 4);
            arrayList.add(aVar2.a());
        }
        LiveMasterProcessing liveMasterProcessing = (LiveMasterProcessing) Z.a.d().a(LiveMasterProcessing.class);
        boolean zBooleanValue = ((Boolean) f.impl().map(new C0630u(23)).orElse(Boolean.FALSE)).booleanValue();
        if (Z.a.f().g("live_effect_template", true)) {
            liveMasterProcessing.setCurrentEffect(null);
        }
        EffectItem currentEffect = liveMasterProcessing.getCurrentEffect();
        g.a aVar3 = new g.a(36);
        aVar3.f27402n = 2;
        aVar3.d = R.drawable.live_effects_icon;
        aVar3.f27395g = R.string.gp0;
        aVar3.f27400l = zBooleanValue;
        aVar3.f27398j = currentEffect != null;
        aVar3.f27392a = new e(11);
        Context context = Global.getContext();
        int dimensionPixelSize = C3294f.f28108n ? context.getResources().getDimensionPixelSize(R.dimen.c3a) : (C3290b.v() / 2) + (context.getResources().getDimensionPixelSize(R.dimen.bf6) / 2) + context.getResources().getDimensionPixelSize(R.dimen.d89);
        Z.a.f().m("live_effect_template", false);
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R.dimen.d_4);
        String string = context.getString(R.string.fqq);
        int dimensionPixelSize3 = context.getResources().getDimensionPixelSize(R.dimen.d88);
        C3132a.c cVar = new C3132a.c();
        cVar.f27407a = string;
        cVar.b = dimensionPixelSize3;
        cVar.f27408c = dimensionPixelSize;
        cVar.d = dimensionPixelSize2;
        aVar3.f27401m = cVar;
        arrayList.add(aVar3.a());
        if (((d0) Z.a.i().v(d0.class)).P()) {
            arrayList.add(this.f11611f.d(3));
        }
        return arrayList;
    }

    @Override // c1.AbstractC1414c
    public final InterfaceC1052c n(C1053d c1053d) {
        return new b(c1053d);
    }
}
