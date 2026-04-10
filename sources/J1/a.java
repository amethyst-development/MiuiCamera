package J1;

import A.C0542c0;
import A.C0594m2;
import A3.H2;
import F3.f;
import H1.e;
import Hg.g;
import P5.C0996g;
import P5.C0998h;
import V1.C;
import V1.C1055f;
import V1.F;
import V1.G;
import android.app.Activity;
import android.util.SparseArray;
import androidx.core.view.GravityCompat;
import b0.C1293d0;
import b0.C1311m0;
import b0.C1329w;
import b0.C1335z;
import b0.D;
import b0.U;
import b0.V;
import b0.W0;
import c1.AbstractC1414c;
import c1.j;
import com.android.camera.R;
import com.android.camera.data.data.compat.ComponentThemeCompat;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera2.compat.theme.MiThemeCompat;
import com.android.camera2.compat.theme.custom.mm.top.TopBarUtils;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import defpackage.C0491;
import f0.Z;
import f0.a0;
import java.util.ArrayList;
import java.util.List;
import p2.C3132a;
import p2.g;
import r2.g;
import s0.C3290b;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends AbstractC1414c {

    /* JADX INFO: renamed from: J1.a$a, reason: collision with other inner class name */
    public class C0052a implements j {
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
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            if (C3594c.c()) {
                return null;
            }
            return this.b;
        }

        @Override // c1.j
        public final int g() {
            return j.f11619a;
        }
    }

    @Override // c1.AbstractC1414c, c1.l
    @JacocoForceIgnore
    public final ArrayList a() {
        ArrayList arrayList = new ArrayList();
        W0 w0A = Z.a.a();
        C0996g c0996gP = f.T().P();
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
        TopConfigItemUtil topConfigItemUtil = TopConfigItemUtil.INSTANCE;
        g.a menuIndicatorItemBuilder = topConfigItemUtil.getMenuIndicatorItemBuilder();
        menuIndicatorItemBuilder.getClass();
        arrayList.add(new r2.g(menuIndicatorItemBuilder));
        if (!((C1329w) w0A.v(C1329w.class)).isEmpty() && C3593b.C0436b.f29857a.e.c3() && Z.a.f().I()) {
            g.a cvTypeItemBuilder = topConfigItemUtil.getCvTypeItemBuilder();
            C0594m2.o(cvTypeItemBuilder, cvTypeItemBuilder, arrayList);
        }
        if (C0998h.C2(c0996gP)) {
            g.a rawItemBuilder = topConfigItemUtil.getRawItemBuilder();
            C0594m2.o(rawItemBuilder, rawItemBuilder, arrayList);
        }
        if (!((C1293d0) w0A.v(C1293d0.class)).isEmpty()) {
            g.a ultraPixelItemBuilder = topConfigItemUtil.getUltraPixelItemBuilder();
            C0594m2.o(ultraPixelItemBuilder, ultraPixelItemBuilder, arrayList);
        }
        return arrayList;
    }

    @Override // c1.AbstractC1414c, c1.l
    @JacocoForceIgnore
    public final C1055f c() {
        boolean z4 = C3593b.f29847h;
        if (!C3593b.C0436b.f29857a.E1()) {
            return new C1055f(H2.e(), C0542c0.f(), K2.j.f(192));
        }
        G gE = H2.e();
        F f10 = C0542c0.f();
        C.a aVar = new C.a();
        aVar.b = 195;
        return new C1055f(gE, f10, aVar.a());
    }

    @Override // c1.AbstractC1414c, c1.l
    public final SparseArray<List<Integer>> d() {
        super.d();
        m(6, 202);
        return this.b;
    }

    @Override // c1.AbstractC1414c, c1.l
    public final ArrayList e() {
        ArrayList arrayList = new ArrayList();
        W0 w0A = Z.a.a();
        TopConfigItemUtil topConfigItemUtil = TopConfigItemUtil.INSTANCE;
        g.a meterItemBuilder = topConfigItemUtil.getMeterItemBuilder();
        C0594m2.o(meterItemBuilder, meterItemBuilder, arrayList);
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        c3593b.G1();
        if (((U) w0A.v(U.class)).n()) {
            g.a ratioItemBuilder = topConfigItemUtil.getRatioItemBuilder();
            C0594m2.o(ratioItemBuilder, ratioItemBuilder, arrayList);
        }
        g.a timerItemBuilder = topConfigItemUtil.getTimerItemBuilder();
        C0594m2.o(timerItemBuilder, timerItemBuilder, arrayList);
        C0491 c0491 = c3593b.e;
        if (c0491.a7()) {
            g.a timerBurstItemBuilder = topConfigItemUtil.getTimerBurstItemBuilder();
            C0594m2.o(timerBurstItemBuilder, timerBurstItemBuilder, arrayList);
        }
        if (c0491.w2() || !com.android.camera.data.data.j.a0()) {
            g.a watermarkItemBuilder = topConfigItemUtil.getWatermarkItemBuilder();
            C0594m2.o(watermarkItemBuilder, watermarkItemBuilder, arrayList);
        }
        if (K2.j.l()) {
            g.a settingItemBuilder = topConfigItemUtil.getSettingItemBuilder();
            C0594m2.o(settingItemBuilder, settingItemBuilder, arrayList);
        }
        return arrayList;
    }

    @Override // c1.AbstractC1414c, c1.l
    @JacocoIgnore(ignore = false, key = "isFlipPhone", type = 0)
    public final j f() {
        if (this.f11613h == null) {
            this.f11613h = new C0052a();
        }
        return this.f11613h;
    }

    @Override // c1.k
    public final int getModuleId() {
        return 167;
    }

    @Override // c1.AbstractC1414c, c1.l
    public final List<C3132a> i() {
        boolean z4 = true;
        ArrayList arrayList = new ArrayList(6);
        if (!Z.a.i().f21934D) {
            boolean z7 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.e.N3()) {
                g.a aVar = new g.a(32);
                aVar.f27402n = 1;
                aVar.d = R.drawable.ic_panel_manual_picturestyle_mm;
                aVar.f27395g = R.string.fs8;
                aVar.f27398j = ((Z) Z.a.i().v(Z.class)).h();
                aVar.f27392a = new e(1);
                arrayList.add(aVar.a());
            }
        } else if (((V) Z.a.a().v(V.class)).getComponentValue(167).equals("JPEG")) {
            g.a aVar2 = new g.a(32);
            aVar2.f27402n = 1;
            aVar2.d = MiThemeCompat.getImpl().getOperationTab().getResId(R.drawable.ic_panel_manual_picturestyle_new);
            aVar2.f27395g = R.string.fs9;
            aVar2.f27398j = ((a0) Z.a.i().v(a0.class)).h();
            aVar2.f27392a = new C1.b(1);
            arrayList.add(aVar2.a());
        }
        boolean z10 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        boolean zJ3 = c3593b.e.j3();
        if (!c3593b.e.k3() && (com.android.camera.data.data.j.x() || com.android.camera.data.data.j.y())) {
            z4 = false;
        }
        if (zJ3 && z4) {
            arrayList.add(this.f11611f.b(ComponentThemeCompat.getImpl().getComponentThemeFilter().supportShineSecondPanel(false)));
        }
        return arrayList;
    }

    @Override // c1.AbstractC1414c, c1.l
    @JacocoForceIgnore
    public final ArrayList k() {
        ArrayList arrayListK = super.k();
        if (((C1311m0) Z.a.a().v(C1311m0.class)).f21857d0) {
            g.a parameterResetTip = TopBarUtils.getParameterResetTip();
            C0594m2.o(parameterResetTip, parameterResetTip, arrayListK);
        }
        return arrayListK;
    }
}
