package N1;

import A.C0542c0;
import A.C0576j;
import A.C0594m2;
import A3.H2;
import V1.C1055f;
import androidx.core.view.GravityCompat;
import b0.C1296f;
import b0.D;
import b0.H;
import c1.AbstractC1414c;
import c1.j;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera2.compat.theme.MiThemeCompat;
import com.android.camera2.compat.theme.custom.mm.top.TopBarUtils;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import java.util.ArrayList;
import java.util.List;
import p2.C3132a;
import p2.g;
import r2.g;
import s0.C3290b;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends AbstractC1414c {

    public class a implements j {
        @Override // c1.j
        public final boolean a() {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            return C3594c.d();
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
    }

    @Override // c1.AbstractC1414c, c1.l
    public final ArrayList a() {
        ArrayList arrayList = new ArrayList();
        if (((Boolean) Z.a.a().t(D.class).map(new C0576j(6)).orElse(Boolean.FALSE)).booleanValue()) {
            g.a flashItemBuilder = TopConfigItemUtil.INSTANCE.getFlashItemBuilder();
            flashItemBuilder.b = GravityCompat.START;
            androidx.constraintlayout.core.a.h(flashItemBuilder, arrayList);
        }
        g.a menuIndicatorItemBuilder = TopConfigItemUtil.INSTANCE.getMenuIndicatorItemBuilder();
        C0594m2.o(menuIndicatorItemBuilder, menuIndicatorItemBuilder, arrayList);
        return arrayList;
    }

    @Override // c1.AbstractC1414c, c1.l
    public final C1055f c() {
        return new C1055f(H2.e(), C0542c0.f(), K2.j.f(192));
    }

    @Override // c1.AbstractC1414c, c1.l
    public final ArrayList e() {
        ArrayList arrayList = new ArrayList();
        TopConfigItemUtil topConfigItemUtil = TopConfigItemUtil.INSTANCE;
        g.a timerItemBuilder = topConfigItemUtil.getTimerItemBuilder();
        timerItemBuilder.getClass();
        arrayList.add(new g(timerItemBuilder));
        g.a watermarkItemBuilder = topConfigItemUtil.getWatermarkItemBuilder();
        watermarkItemBuilder.getClass();
        arrayList.add(new g(watermarkItemBuilder));
        if (MiThemeCompat.getImpl().getOperationNewTopMenu().isSettingEntranceInMenu()) {
            g.a settingItemBuilder = topConfigItemUtil.getSettingItemBuilder();
            C0594m2.o(settingItemBuilder, settingItemBuilder, arrayList);
        }
        return arrayList;
    }

    @Override // c1.AbstractC1414c, c1.l
    @JacocoForceIgnore
    public final j f() {
        if (this.f11613h == null) {
            this.f11613h = new a();
        }
        return this.f11613h;
    }

    @Override // c1.k
    @JacocoForceIgnore
    public final int getModuleId() {
        return 191;
    }

    @Override // c1.AbstractC1414c, c1.l
    public final ArrayList<Integer> h() {
        ArrayList<Integer> arrayList = new ArrayList<>();
        arrayList.add(40);
        return arrayList;
    }

    @Override // c1.AbstractC1414c, c1.l
    public final List<C3132a> i() {
        ArrayList arrayList = new ArrayList(6);
        C1296f c1296f = (C1296f) Z.a.a().v(H.class);
        g.a aVar = new g.a(16);
        aVar.f27402n = 1;
        aVar.d = MiThemeCompat.getImpl().getOperationTab().getResId(R.drawable.ic_vector_ambilight);
        aVar.f27395g = R.string.eq5;
        aVar.f27416s = new N1.a(this, c1296f);
        aVar.f27398j = true;
        aVar.f27392a = new K1.b(1);
        arrayList.add(aVar.a());
        return arrayList;
    }

    @Override // c1.AbstractC1414c, c1.l
    public final ArrayList k() {
        ArrayList arrayListK = super.k();
        if (C3290b.P()) {
            g.a useGuideItemBuilder = TopBarUtils.getUseGuideItemBuilder();
            C0594m2.o(useGuideItemBuilder, useGuideItemBuilder, arrayListK);
        }
        return arrayListK;
    }
}
