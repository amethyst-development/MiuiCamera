package M1;

import A.C0594m2;
import V1.C1055f;
import android.util.SparseArray;
import androidx.core.view.GravityCompat;
import b0.C1335z;
import b0.D;
import c1.AbstractC1414c;
import c1.j;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera2.compat.theme.custom.mm.top.TopBarUtils;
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

    /* JADX INFO: renamed from: M1.a$a, reason: collision with other inner class name */
    public class C0072a implements j {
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
        boolean zG = ((D) Z.a.a().v(D.class)).G();
        if ((z7 || z4) && zG) {
            arrayList.add(this.d.c());
        }
        if (zG) {
            g.a flashItemBuilder = TopConfigItemUtil.INSTANCE.getFlashItemBuilder();
            flashItemBuilder.b = GravityCompat.START;
            androidx.constraintlayout.core.a.h(flashItemBuilder, arrayList);
        }
        g.a menuIndicatorItemBuilder = TopConfigItemUtil.INSTANCE.getMenuIndicatorItemBuilder();
        C0594m2.o(menuIndicatorItemBuilder, menuIndicatorItemBuilder, arrayList);
        boolean z10 = C3593b.f29847h;
        C3593b.C0436b.f29857a.T0();
        g.a slowQualityItemBuilder = TopBarUtils.getSlowQualityItemBuilder();
        slowQualityItemBuilder.getClass();
        androidx.constraintlayout.core.a.h(slowQualityItemBuilder, arrayList);
        return arrayList;
    }

    @Override // c1.AbstractC1414c, c1.l
    public final C1055f c() {
        boolean z4 = C3593b.f29847h;
        return new C1055f(this.f11612g.u(), this.f11612g.f(), this.f11612g.g(C3593b.C0436b.f29857a.e.T() != 0 ? (C3593b.G() && C3299k.b()) ? 203 : 193 : 192), this.f11612g.o(f()));
    }

    @Override // c1.AbstractC1414c, c1.l
    public final SparseArray<List<Integer>> d() {
        super.d();
        m(20, 268435443);
        return this.b;
    }

    @Override // c1.AbstractC1414c, c1.l
    public final ArrayList e() {
        ArrayList arrayList = new ArrayList();
        if (((Boolean) this.f11610c.f11623g.get()).booleanValue()) {
            C3593b.C0436b.f29857a.z0();
        }
        if (K2.j.l()) {
            g.a settingItemBuilder = TopConfigItemUtil.INSTANCE.getSettingItemBuilder();
            C0594m2.o(settingItemBuilder, settingItemBuilder, arrayList);
        }
        return arrayList;
    }

    @Override // c1.AbstractC1414c, c1.l
    @JacocoForceIgnore
    public final j f() {
        if (this.f11613h == null) {
            this.f11613h = new C0072a();
        }
        return this.f11613h;
    }

    @Override // c1.k
    public final int getModuleId() {
        return 172;
    }

    @Override // c1.AbstractC1414c, c1.l
    public final List<C3132a> i() {
        return new ArrayList(0);
    }
}
