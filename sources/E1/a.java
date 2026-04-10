package E1;

import A.C0594m2;
import Q1.e;
import V1.C1053d;
import V1.C1055f;
import V1.InterfaceC1052c;
import androidx.core.view.GravityCompat;
import b0.C1293d0;
import b0.C1335z;
import b0.D;
import b0.F;
import c1.AbstractC1414c;
import c1.j;
import com.android.camera.data.data.compat.ComponentThemeCompat;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import java.util.ArrayList;
import java.util.List;
import p2.C3132a;
import r2.g;
import s0.C3290b;
import s0.C3299k;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends AbstractC1414c {

    /* JADX INFO: renamed from: E1.a$a, reason: collision with other inner class name */
    public class C0027a implements j {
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
        g.a flashItemBuilder;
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
        boolean zT = Z.a.f().T();
        if (((D) Z.a.a().v(D.class)).G()) {
            if (zT) {
                flashItemBuilder = TopConfigItemUtil.INSTANCE.getFlashItemBuilder();
                flashItemBuilder.b = GravityCompat.START;
            } else {
                flashItemBuilder = TopConfigItemUtil.INSTANCE.getFlashItemBuilder();
                flashItemBuilder.b = GravityCompat.START;
            }
            androidx.constraintlayout.core.a.h(flashItemBuilder, arrayList);
        }
        TopConfigItemUtil topConfigItemUtil = TopConfigItemUtil.INSTANCE;
        g.a menuIndicatorItemBuilder = topConfigItemUtil.getMenuIndicatorItemBuilder();
        menuIndicatorItemBuilder.getClass();
        arrayList.add(new g(menuIndicatorItemBuilder));
        C1293d0 c1293d0 = (C1293d0) Z.a.a().v(C1293d0.class);
        if (c1293d0 != null && c1293d0.p() && c1293d0.z()) {
            g.a ultraPixelXXXItemBuilder = topConfigItemUtil.getUltraPixelXXXItemBuilder();
            C0594m2.o(ultraPixelXXXItemBuilder, ultraPixelXXXItemBuilder, arrayList);
        }
        return arrayList;
    }

    @Override // c1.AbstractC1414c, c1.l
    public final C1055f c() {
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.e.getClass();
        return new C1055f(this.f11612g.u(), this.f11612g.f(), this.f11612g.g((C3593b.G() && !C3299k.a() && e.c().d()) ? 203 : 192), this.f11612g.o(f()));
    }

    @Override // c1.AbstractC1414c, c1.l
    public final ArrayList e() {
        ArrayList arrayList = new ArrayList();
        F f10 = (F) Z.a.a().v(F.class);
        if (f10 != null && f10.u() && f10.f11205f) {
            g.a hdrItemBuilder = TopConfigItemUtil.INSTANCE.getHdrItemBuilder();
            C0594m2.o(hdrItemBuilder, hdrItemBuilder, arrayList);
        }
        TopConfigItemUtil topConfigItemUtil = TopConfigItemUtil.INSTANCE;
        g.a timerItemBuilder = topConfigItemUtil.getTimerItemBuilder();
        C0594m2.o(timerItemBuilder, timerItemBuilder, arrayList);
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.w2()) {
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
    @JacocoIgnore(ignore = false, key = "isSupportSplitInner", type = 0)
    public final j f() {
        if (this.f11613h == null) {
            this.f11613h = new C0027a();
        }
        return this.f11613h;
    }

    @Override // c1.k
    @JacocoForceIgnore
    public final int getModuleId() {
        return 175;
    }

    @Override // c1.AbstractC1414c, c1.l
    public final ArrayList<Integer> h() {
        ArrayList<Integer> arrayList = new ArrayList<>();
        arrayList.add(20);
        arrayList.add(21);
        return arrayList;
    }

    @Override // c1.AbstractC1414c, c1.l
    public final List<C3132a> i() {
        ArrayList arrayList = new ArrayList(6);
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (c3593b.p1()) {
            arrayList.add(this.f11611f.a());
        }
        if (c3593b.e.g3()) {
            arrayList.add(this.f11611f.b(ComponentThemeCompat.getImpl().getComponentThemeFilter().supportShineSecondPanel(false)));
        }
        return arrayList;
    }

    @Override // c1.AbstractC1414c
    public final InterfaceC1052c n(C1053d c1053d) {
        return new b(c1053d);
    }
}
