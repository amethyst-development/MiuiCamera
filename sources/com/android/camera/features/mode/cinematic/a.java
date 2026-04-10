package com.android.camera.features.mode.cinematic;

import A.C0542c0;
import A.C0594m2;
import A3.H2;
import V1.C;
import V1.C1055f;
import V1.F;
import V1.G;
import android.util.SparseArray;
import androidx.core.view.GravityCompat;
import b0.C1329w;
import b0.C1335z;
import b0.D;
import b0.U;
import b0.W0;
import c1.AbstractC1414c;
import c1.j;
import c1.n;
import com.android.camera.R;
import com.android.camera.data.data.compat.ComponentThemeCompat;
import com.android.camera.data.data.v;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import p2.C3132a;
import p2.f;
import p2.i;
import r2.g;
import s0.C3290b;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends AbstractC1414c {

    /* JADX INFO: renamed from: com.android.camera.features.mode.cinematic.a$a, reason: collision with other inner class name */
    public class C0207a implements j {
        @Override // c1.j
        public final boolean a() {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            return C3594c.d();
        }

        @Override // c1.j
        @JacocoForceIgnore
        public final boolean c() {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            return C3594c.d();
        }

        @Override // c1.j
        public final boolean e() {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            return C3594c.d();
        }

        @Override // c1.j
        public final int g() {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            if (C3594c.d()) {
                return j.f11619a;
            }
            return 1;
        }
    }

    @Override // c1.AbstractC1414c, c1.l
    @JacocoForceIgnore
    public final ArrayList a() {
        ArrayList arrayList = new ArrayList();
        W0 w0A = Z.a.a();
        j jVarF = f();
        if (C3290b.U()) {
            n nVar = this.f11610c;
            Objects.requireNonNull(nVar);
            if (!nVar.e && jVarF != null && jVarF.c()) {
                C1335z c1335z = (C1335z) Z.a.a().v(C1335z.class);
                Objects.requireNonNull(c1335z);
                if (c1335z.g()) {
                    arrayList.add(this.d.a());
                }
            }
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
        if (!((C1329w) w0A.v(C1329w.class)).isEmpty()) {
            boolean z4 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.e.c3() && Z.a.f().I() && !C3290b.b()) {
                g.a cvTypeItemBuilder = topConfigItemUtil.getCvTypeItemBuilder();
                C0594m2.o(cvTypeItemBuilder, cvTypeItemBuilder, arrayList);
            }
        }
        return arrayList;
    }

    @Override // c1.AbstractC1414c, c1.l
    public final C1055f c() {
        G gE = H2.e();
        F f10 = C0542c0.f();
        C.a aVar = new C.a();
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.e.getClass();
        aVar.b(192);
        return new C1055f(gE, f10, aVar.a());
    }

    @Override // c1.AbstractC1414c, c1.l
    @JacocoForceIgnore
    public final SparseArray<List<Integer>> d() {
        super.d();
        if (Z.a.f().M()) {
            m(22, 204, 4083);
        } else {
            m(22, 204);
        }
        return this.b;
    }

    @Override // c1.AbstractC1414c, c1.l
    public final ArrayList e() {
        ArrayList arrayList = new ArrayList();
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
    @JacocoForceIgnore
    public final j f() {
        if (this.f11613h == null) {
            this.f11613h = new C0207a();
        }
        return this.f11613h;
    }

    @Override // c1.k
    public final int getModuleId() {
        return 227;
    }

    @Override // c1.AbstractC1414c, c1.l
    public final List<C3132a> i() {
        ArrayList arrayList = new ArrayList(6);
        v.B();
        i iVar = this.f11611f;
        iVar.getClass();
        arrayList.add(iVar.b(ComponentThemeCompat.getImpl().getComponentThemeFilter().supportShineSecondPanel(true)));
        arrayList.add(this.f11611f.a());
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        c3593b.A();
        f.a aVar = new f.a(1);
        aVar.f27402n = 2;
        aVar.f27412s = R.layout.e7w;
        aVar.f27413t = new H1.a(227, this.f11609a, R.string.eqb);
        aVar.f27399k = true;
        aVar.f27398j = true;
        aVar.f27392a = new c1.g(1);
        aVar.f27395g = R.string.eqb;
        arrayList.add(new p2.f(aVar));
        c3593b.A();
        return arrayList;
    }
}
