package com.xiaomi.microfilm.vlogpro.mode;

import A.C0594m2;
import V1.C1055f;
import android.util.SparseArray;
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

/* JADX INFO: loaded from: classes6.dex */
public final class a extends AbstractC1414c {

    /* JADX INFO: renamed from: com.xiaomi.microfilm.vlogpro.mode.a$a, reason: collision with other inner class name */
    public class C0274a implements j {
        @Override // c1.j
        public final int g() {
            return j.f11619a;
        }
    }

    @Override // c1.AbstractC1414c, c1.l
    public final ArrayList a() {
        ArrayList arrayList = new ArrayList();
        if (((D) Z.a.a().v(D.class)).G()) {
            g.a flashItemBuilder = TopConfigItemUtil.INSTANCE.getFlashItemBuilder();
            C0594m2.o(flashItemBuilder, flashItemBuilder, arrayList);
        }
        g.a closeItemBuilder = TopBarUtils.getCloseItemBuilder(219);
        closeItemBuilder.getClass();
        arrayList.add(new g(closeItemBuilder));
        if (com.android.camera.data.data.j.J()) {
            g.a espDisplayItemBuilder = TopBarUtils.getEspDisplayItemBuilder();
            C0594m2.o(espDisplayItemBuilder, espDisplayItemBuilder, arrayList);
        }
        return arrayList;
    }

    @Override // c1.AbstractC1414c, c1.l
    public final C1055f c() {
        return null;
    }

    @Override // c1.AbstractC1414c, c1.l
    public final SparseArray<List<Integer>> d() {
        super.d();
        m(21, -13);
        m(8, -12);
        return this.b;
    }

    @Override // c1.AbstractC1414c, c1.l
    public final j f() {
        if (this.f11613h == null) {
            this.f11613h = new C0274a();
        }
        return this.f11613h;
    }

    @Override // c1.k
    @JacocoForceIgnore
    public final int getModuleId() {
        return 219;
    }

    @Override // c1.AbstractC1414c, c1.l
    public final List<C3132a> i() {
        return null;
    }
}
