package com.xiaomi.microfilm.dualcam.mode;

import A.C0542c0;
import A.C0594m2;
import A3.H2;
import Eg.E0;
import V1.C;
import V1.C1055f;
import V1.F;
import V1.G;
import android.app.Activity;
import android.util.SparseArray;
import b0.D;
import c1.AbstractC1414c;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera2.compat.theme.custom.mm.top.TopBarUtils;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import java.util.ArrayList;
import java.util.List;
import r2.C3215e;
import r2.g;
import s0.C3290b;
import w7.C3593b;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends AbstractC1414c {

    /* JADX INFO: renamed from: com.xiaomi.microfilm.dualcam.mode.a$a, reason: collision with other inner class name */
    public class C0271a implements c1.j {
        public E0 b;

        @Override // c1.j
        public final Q3.a f(Activity activity) {
            if (C3290b.U() && this.b == null) {
                this.b = new E0();
            }
            return this.b;
        }

        @Override // c1.j
        public final int g() {
            return c1.j.f11619a;
        }
    }

    @Override // c1.AbstractC1414c, c1.l
    public final ArrayList a() {
        ArrayList arrayList = new ArrayList();
        if (((D) Z.a.a().v(D.class)).G()) {
            g.a flashItemBuilder = TopConfigItemUtil.INSTANCE.getFlashItemBuilder();
            C0594m2.o(flashItemBuilder, flashItemBuilder, arrayList);
        }
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (!c3593b.e.Q3()) {
            g.a menuIndicatorItemBuilder = TopConfigItemUtil.INSTANCE.getMenuIndicatorItemBuilder();
            C0594m2.o(menuIndicatorItemBuilder, menuIndicatorItemBuilder, arrayList);
        }
        if (c3593b.e.Q3()) {
            if (((D) Z.a.a().v(D.class)).G()) {
                c3593b.n0();
            }
            g.a closeItemBuilder = TopBarUtils.getCloseItemBuilder(204);
            C0594m2.o(closeItemBuilder, closeItemBuilder, arrayList);
        }
        c3593b.n0();
        return arrayList;
    }

    @Override // c1.AbstractC1414c, c1.l
    public final C1055f c() {
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.n0();
        G gE = H2.e();
        F f10 = C0542c0.f();
        C.a aVar = new C.a();
        aVar.b = 196;
        return new C1055f(gE, f10, aVar.a());
    }

    @Override // c1.AbstractC1414c, c1.l
    public final SparseArray<List<Integer>> d() {
        super.d();
        m(21, 1048562);
        return this.b;
    }

    @Override // c1.AbstractC1414c, c1.l
    public final ArrayList e() {
        ArrayList arrayList = new ArrayList();
        if (K2.j.l()) {
            androidx.constraintlayout.core.a.h(C3215e.c(), arrayList);
        }
        return arrayList;
    }

    @Override // c1.AbstractC1414c, c1.l
    public final c1.j f() {
        if (this.f11613h == null) {
            this.f11613h = new C0271a();
        }
        return this.f11613h;
    }

    @Override // c1.k
    @JacocoForceIgnore
    public final int getModuleId() {
        return 204;
    }
}
