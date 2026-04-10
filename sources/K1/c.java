package K1;

import A.C0542c0;
import A.C0594m2;
import A3.C0700k;
import A3.H2;
import F3.f;
import Hg.g;
import P5.C0998h;
import V1.C;
import V1.C1055f;
import V1.F;
import V1.G;
import V3.B;
import android.app.Activity;
import android.util.SparseArray;
import android.view.View;
import androidx.core.view.GravityCompat;
import b0.C1298g;
import b0.C1311m0;
import b0.C1335z;
import b0.D;
import b0.J;
import b0.U;
import b0.W0;
import c1.AbstractC1414c;
import c1.j;
import com.android.camera.R;
import com.android.camera.data.data.o;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera2.compat.theme.MiThemeCompat;
import com.android.camera2.compat.theme.custom.mm.top.TopBarUtils;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import j4.C2792a;
import java.util.ArrayList;
import java.util.List;
import p2.C3132a;
import p2.g;
import r2.g;
import s0.C3290b;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public class c extends AbstractC1414c {

    public class a implements j {
        public g b;

        @Override // c1.j
        public final boolean a() {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            return C3594c.d();
        }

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
        public final boolean e() {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            return C3594c.d();
        }

        @Override // c1.j
        public final Q3.a f(Activity activity) {
            if (this.b == null) {
                this.b = new g();
            }
            return this.b;
        }

        @Override // c1.j
        public final int g() {
            return j.f11619a;
        }
    }

    public static g.a o() {
        g.a aVar = new g.a(37);
        aVar.f27402n = 1;
        aVar.d = R.drawable.ic_vector_config_ai_audio_gain_adjust;
        aVar.f27398j = ((C1298g) Z.a.a().v(C1298g.class)).isSwitchOn(180);
        aVar.f27395g = R.string.g56;
        aVar.f27406r = new d();
        aVar.f27392a = new b(0);
        return aVar;
    }

    public static void p(ArrayList arrayList) {
        final boolean zX = o.X(180);
        int resId = zX ? MiThemeCompat.getImpl().getOperationTab().getResId(R.drawable.ic_pro_video_log_lut_icon) : MiThemeCompat.getImpl().getOperationNewTopMenu().getCreateFilter();
        g.a aVar = new g.a(24);
        aVar.f27402n = 3;
        aVar.d = resId;
        aVar.f27394f = 0;
        aVar.f27395g = R.string.erk;
        aVar.f27398j = (o.X(180) && Z.a.i().i("pref_camera_pro_video_log_lut_select_position", 0) != 0) || ((J) Z.a.a().v(J.class)).isSwitchOn(180);
        aVar.f27392a = new View.OnClickListener() { // from class: K1.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                B.impl().ifPresent(new C0700k(zX, 2));
            }
        };
        arrayList.add(aVar.a());
    }

    @Override // c1.AbstractC1414c, c1.l
    public ArrayList a() {
        ArrayList arrayList = new ArrayList();
        Z.a.f().getClass();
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
        if (C3593b.C0436b.f29857a.e.W4()) {
            g.a eisItemBuilder = TopConfigItemUtil.INSTANCE.getEisItemBuilder();
            C0594m2.o(eisItemBuilder, eisItemBuilder, arrayList);
        }
        g.a menuIndicatorItemBuilder = TopConfigItemUtil.INSTANCE.getMenuIndicatorItemBuilder();
        menuIndicatorItemBuilder.getClass();
        arrayList.add(new r2.g(menuIndicatorItemBuilder));
        g.a videoQualityBuilder = TopBarUtils.getVideoQualityBuilder();
        videoQualityBuilder.getClass();
        androidx.constraintlayout.core.a.h(videoQualityBuilder, arrayList);
        return arrayList;
    }

    @Override // c1.AbstractC1414c, c1.l
    public C1055f c() {
        G gE = H2.e();
        F f10 = C0542c0.f();
        C.a aVar = new C.a();
        boolean z4 = C3593b.f29847h;
        aVar.b(C3593b.C0436b.f29857a.E1() ? 194 : 192);
        return new C1055f(gE, f10, aVar.a());
    }

    @Override // c1.AbstractC1414c, c1.l
    public SparseArray<List<Integer>> d() {
        super.d();
        m(6, 202);
        return this.b;
    }

    @Override // c1.AbstractC1414c, c1.l
    public ArrayList e() {
        ArrayList arrayList = new ArrayList();
        W0 w0A = Z.a.a();
        if (C0998h.w3(f.T().P())) {
            g.a videoLogItemBuilder = TopConfigItemUtil.INSTANCE.getVideoLogItemBuilder();
            C0594m2.o(videoLogItemBuilder, videoLogItemBuilder, arrayList);
        }
        TopConfigItemUtil topConfigItemUtil = TopConfigItemUtil.INSTANCE;
        g.a meterItemBuilder = topConfigItemUtil.getMeterItemBuilder();
        C0594m2.o(meterItemBuilder, meterItemBuilder, arrayList);
        C3593b c3593b = C3593b.C0436b.f29857a;
        c3593b.G1();
        if (((U) w0A.v(U.class)).n()) {
            g.a ratioItemBuilder = topConfigItemUtil.getRatioItemBuilder();
            C0594m2.o(ratioItemBuilder, ratioItemBuilder, arrayList);
        }
        if (c3593b.e.h5()) {
            c3593b.Q();
        }
        if (K2.j.l()) {
            g.a settingItemBuilder = topConfigItemUtil.getSettingItemBuilder();
            C0594m2.o(settingItemBuilder, settingItemBuilder, arrayList);
        }
        return arrayList;
    }

    @Override // c1.AbstractC1414c, c1.l
    public final j f() {
        if (this.f11613h == null) {
            this.f11613h = new a();
        }
        return this.f11613h;
    }

    @Override // c1.k
    public final int getModuleId() {
        return 180;
    }

    @Override // c1.AbstractC1414c, c1.l
    public List<C3132a> i() {
        ArrayList arrayList = new ArrayList(6);
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.c0();
        if (D.a.b() && C2792a.c()) {
            arrayList.add(o().a());
        }
        if (Z.a.i().f21933C) {
            p(arrayList);
        }
        return arrayList;
    }

    @Override // c1.AbstractC1414c, c1.l
    @JacocoIgnore(ignore = false, key = "isSupportSplitInner", type = 0)
    public final ArrayList k() {
        ArrayList arrayListK = super.k();
        if (((C1311m0) Z.a.a().v(C1311m0.class)).f21857d0) {
            g.a parameterResetTip = TopBarUtils.getParameterResetTip();
            C0594m2.o(parameterResetTip, parameterResetTip, arrayListK);
        }
        return arrayListK;
    }
}
