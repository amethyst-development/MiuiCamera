package u1;

import A.C0542c0;
import A.C0594m2;
import A3.H2;
import H.m;
import V1.C1055f;
import android.text.TextUtils;
import android.util.SparseArray;
import c1.AbstractC1414c;
import c1.j;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera2.compat.theme.MiThemeCompat;
import com.android.camera2.compat.theme.custom.mm.top.TopBarUtils;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import f0.C2300b;
import java.util.ArrayList;
import java.util.List;
import p2.C3132a;
import p2.g;
import r2.g;
import s0.C3290b;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: renamed from: u1.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3404a extends AbstractC1414c {

    /* JADX INFO: renamed from: u1.a$a, reason: collision with other inner class name */
    public class C0405a implements j {
        @Override // c1.j
        public final boolean a() {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            return C3594c.d();
        }

        @Override // c1.j
        public final boolean b() {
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
            return 1;
        }
    }

    @Override // c1.AbstractC1414c, c1.l
    public final ArrayList a() {
        ArrayList arrayList = new ArrayList();
        j jVarF = f();
        if (C3290b.U() && jVarF.e()) {
            arrayList.add(this.d.b());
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
    public final SparseArray<List<Integer>> d() {
        super.d();
        m(20, 268435451);
        return this.b;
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
    public final j f() {
        if (this.f11613h == null) {
            this.f11613h = new C0405a();
        }
        return this.f11613h;
    }

    @Override // c1.k
    @JacocoForceIgnore
    public final int getModuleId() {
        return 188;
    }

    @Override // c1.AbstractC1414c, c1.l
    public final List<C3132a> i() {
        m mVar;
        ArrayList arrayList = new ArrayList(6);
        g.a aVar = new g.a(6);
        boolean z4 = true;
        aVar.f27402n = 1;
        aVar.d = R.drawable.ic_super_moon_effect_load_list_cv;
        aVar.f27395g = R.string.ewb;
        C2300b c2300b = (C2300b) Z.a.i().v(C2300b.class);
        m mVar2 = c2300b.f21781f;
        if ((mVar2 == null || TextUtils.equals("super_moon_reset", mVar2.f3225a)) && ((mVar = c2300b.f21782g) == null || TextUtils.equals("super_moon_reset", mVar.f3225a))) {
            z4 = false;
        }
        aVar.f27398j = z4;
        aVar.f27392a = new Nc.g(this, 5);
        arrayList.add(aVar.a());
        return arrayList;
    }

    @Override // c1.AbstractC1414c, c1.l
    @JacocoIgnore(ignore = false, key = "isPadOrFoldingPhone", type = 0)
    public final ArrayList k() {
        int iB;
        if (C3290b.L()) {
            return super.k();
        }
        ArrayList arrayList = new ArrayList();
        if (!f().e()) {
            return arrayList;
        }
        if ((C3290b.M() || C3290b.O()) && (iB = Q1.a.b()) != 2 && iB != 0) {
            g.a galleryItemBuilder = TopBarUtils.getGalleryItemBuilder();
            C0594m2.o(galleryItemBuilder, galleryItemBuilder, arrayList);
        }
        return arrayList;
    }
}
