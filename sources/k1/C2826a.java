package k1;

import A.C0594m2;
import V1.C1055f;
import androidx.core.view.GravityCompat;
import b0.C1311m0;
import b0.C1335z;
import b0.D;
import b0.U;
import c1.AbstractC1414c;
import c1.j;
import com.android.camera.R;
import com.android.camera.data.data.compat.ComponentThemeCompat;
import com.android.camera.fragment.top.ViewOnClickListenerC1516c;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera2.compat.theme.MiThemeCompat;
import com.android.camera2.compat.theme.custom.mm.top.TopBarUtils;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import com.xiaomi.mimoji.common.module.d;
import defpackage.C0474;
import defpackage.C0491;
import java.util.ArrayList;
import java.util.List;
import p2.C3132a;
import p2.g;
import p2.i;
import r2.g;
import s0.C3290b;
import s0.C3299k;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: renamed from: k1.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2826a extends AbstractC1414c {

    /* JADX INFO: renamed from: k1.a$a, reason: collision with other inner class name */
    public class C0323a implements j {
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

    @Override // c1.AbstractC1414c, c1.l
    public final C1055f c() {
        boolean z4 = C3593b.f29847h;
        return new C1055f(this.f11612g.u(), this.f11612g.f(), this.f11612g.g(C3593b.C0436b.f29857a.e.w3() ? (C3593b.G() && C3299k.b()) ? 203 : 193 : 192), this.f11612g.o(f()));
    }

    @Override // c1.AbstractC1414c, c1.l
    public final ArrayList e() {
        ArrayList arrayList = new ArrayList();
        int iZ = Z.a.f().z();
        if (((Boolean) this.f11610c.f11623g.get()).booleanValue()) {
            C0491 c0491 = C3593b.C0436b.f29857a.e;
            if (c0491.M3() && c0491.o3()) {
                g.a newMacroModeItemBuilder = TopConfigItemUtil.INSTANCE.getNewMacroModeItemBuilder();
                C0594m2.o(newMacroModeItemBuilder, newMacroModeItemBuilder, arrayList);
            }
        }
        if (iZ == 0 && C3593b.C0436b.f29857a.r0()) {
            g.a meterItemBuilder = TopConfigItemUtil.INSTANCE.getMeterItemBuilder();
            C0594m2.o(meterItemBuilder, meterItemBuilder, arrayList);
        }
        if (((U) Z.a.a().v(U.class)).n()) {
            g.a ratioItemBuilder = TopConfigItemUtil.INSTANCE.getRatioItemBuilder();
            C0594m2.o(ratioItemBuilder, ratioItemBuilder, arrayList);
        }
        if (K2.j.l()) {
            g.a settingItemBuilder = TopConfigItemUtil.INSTANCE.getSettingItemBuilder();
            C0594m2.o(settingItemBuilder, settingItemBuilder, arrayList);
        }
        return arrayList;
    }

    @Override // c1.AbstractC1414c, c1.l
    @JacocoIgnore(ignore = false, key = "isSupportSplitInner", type = 0)
    public final j f() {
        if (this.f11613h == null) {
            this.f11613h = new C0323a();
        }
        return this.f11613h;
    }

    @Override // c1.k
    public final int getModuleId() {
        return 169;
    }

    @Override // c1.AbstractC1414c, c1.l
    public final List<C3132a> i() {
        int i10 = 6;
        ArrayList arrayList = new ArrayList(6);
        boolean zO = Z.a.f().O();
        if (zO) {
            boolean z4 = C3593b.f29847h;
            C3593b c3593b = C3593b.C0436b.f29857a;
            if (c3593b.q0() || c3593b.r0()) {
                g.a aVar = new g.a(17);
                aVar.f27402n = 1;
                aVar.d = MiThemeCompat.getImpl().getOperationTab().getResId(R.drawable.ic_vector_fastmotion_indicator_cv);
                aVar.f27395g = R.string.erj;
                aVar.f27392a = new H1.g(this, i10);
                arrayList.add(aVar.a());
            }
        }
        if (zO && Z.a.f().I()) {
            boolean z7 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.r0()) {
                g.a aVar2 = new g.a(18);
                aVar2.f27403o = new d(this, arrayList, 1);
                aVar2.d = R.drawable.ic_vector_fastmotion_pro_adjust_indicator_cv;
                aVar2.f27395g = R.string.ett;
                aVar2.f27392a = new ViewOnClickListenerC1516c(this, 2);
                arrayList.add(aVar2.a());
            }
        }
        boolean z10 = C3593b.f29847h;
        C3593b c3593b2 = C3593b.C0436b.f29857a;
        C0491 c0491 = c3593b2.e;
        c0491.getClass();
        if (c0491 instanceof C0474) {
            return arrayList;
        }
        if ((c3593b2.q0() || c3593b2.r0()) && Z.a.i().f21933C) {
            i iVar = this.f11611f;
            iVar.getClass();
            arrayList.add(iVar.b(ComponentThemeCompat.getImpl().getComponentThemeFilter().supportShineSecondPanel(true)));
        }
        return arrayList;
    }

    @Override // c1.AbstractC1414c, c1.l
    @JacocoIgnore(ignore = false, key = "isSupportSplitInner", type = 0)
    public final ArrayList k() {
        ArrayList arrayListK = super.k();
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.r0() && ((C1311m0) Z.a.a().v(C1311m0.class)).f21857d0) {
            g.a parameterResetTip = TopBarUtils.getParameterResetTip();
            C0594m2.o(parameterResetTip, parameterResetTip, arrayListK);
        }
        return arrayListK;
    }
}
