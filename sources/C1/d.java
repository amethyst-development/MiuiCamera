package C1;

import A.C0542c0;
import A.C0594m2;
import A3.H2;
import F3.f;
import V1.C1055f;
import android.util.SparseArray;
import c1.AbstractC1414c;
import c1.j;
import com.android.camera.R;
import com.android.camera.data.data.v;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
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

/* JADX INFO: loaded from: classes2.dex */
public final class d extends AbstractC1414c {

    public class a implements j {
        @Override // c1.j
        @JacocoIgnore(ignore = false, key = "isFoldingPhone", type = 0)
        public final boolean a() {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            return C3594c.d();
        }

        @Override // c1.j
        @JacocoIgnore(ignore = false, key = "isFlipPhone", type = 0)
        public final boolean d() {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            return C3594c.c();
        }

        @Override // c1.j
        @JacocoIgnore(ignore = false, key = "isFoldingPhone", type = 0)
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
        boolean z4 = C3593b.f29847h;
        return new C1055f(H2.e(), C0542c0.f(), K2.j.f((C3593b.C0436b.f29857a.X0() && (f.T().H() || C3299k.a() || !C3593b.G())) ? 193 : 192));
    }

    @Override // c1.AbstractC1414c, c1.l
    public final SparseArray<List<Integer>> d() {
        super.d();
        m(20, 4080);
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
            this.f11613h = new a();
        }
        return this.f11613h;
    }

    @Override // c1.k
    @JacocoForceIgnore
    public final int getModuleId() {
        return 166;
    }

    @Override // c1.AbstractC1414c, c1.l
    public final List<C3132a> i() {
        ArrayList arrayList = new ArrayList(6);
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.b4()) {
            boolean z7 = C3294f.f28108n != v.J(this.f11609a);
            g.a aVar = new g.a(z7 ? 22 : 23);
            aVar.f27402n = 1;
            aVar.f27399k = false;
            aVar.d = z7 ? R.drawable.ic_vector_switch_orientation_vertical : R.drawable.ic_vector_switch_orientation_horizontal;
            aVar.f27395g = z7 ? R.string.ese : R.string.esd;
            aVar.f27392a = new b(0);
            arrayList.add(aVar.a());
        }
        return arrayList;
    }
}
