package o1;

import A.C0594m2;
import A3.C0671c2;
import V1.C1055f;
import V1.F;
import V1.G;
import android.app.Activity;
import android.util.SparseArray;
import b0.D;
import c1.AbstractC1414c;
import c1.j;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera2.compat.theme.custom.mm.top.TopBarUtils;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import java.util.ArrayList;
import java.util.List;
import r2.g;

/* JADX INFO: renamed from: o1.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3076b extends AbstractC1414c {

    /* JADX INFO: renamed from: o1.b$a */
    public class a implements j {
        public C0671c2 b;

        @Override // c1.j
        public final Q3.a f(Activity activity) {
            if (this.b == null) {
                this.b = new C0671c2();
            }
            return this.b;
        }

        @Override // c1.j
        public final int g() {
            return 0;
        }
    }

    @Override // c1.AbstractC1414c, c1.l
    public final ArrayList a() {
        ArrayList arrayList = new ArrayList();
        if (((D) Z.a.a().v(D.class)).G()) {
            g.a flashItemBuilder = TopConfigItemUtil.INSTANCE.getFlashItemBuilder();
            C0594m2.o(flashItemBuilder, flashItemBuilder, arrayList);
        }
        g.a invalidItemBuilder = TopConfigItemUtil.INSTANCE.getInvalidItemBuilder();
        invalidItemBuilder.getClass();
        arrayList.add(new g(invalidItemBuilder));
        g.a cinematicAspectRatioItemBuilder = TopBarUtils.getCinematicAspectRatioItemBuilder();
        cinematicAspectRatioItemBuilder.getClass();
        arrayList.add(new g(cinematicAspectRatioItemBuilder));
        if (com.android.camera.data.data.j.J()) {
            g.a espDisplayItemBuilder = TopBarUtils.getEspDisplayItemBuilder();
            C0594m2.o(espDisplayItemBuilder, espDisplayItemBuilder, arrayList);
        }
        g.a backItemBuilder = TopBarUtils.getBackItemBuilder();
        C0594m2.o(backItemBuilder, backItemBuilder, arrayList);
        return arrayList;
    }

    @Override // c1.AbstractC1414c, c1.l
    public final C1055f c() {
        G.a aVar = new G.a();
        aVar.f8923a = -1;
        G gA = aVar.a();
        F.a aVar2 = new F.a();
        aVar2.f8917c = true;
        aVar2.f8923a = -1;
        return new C1055f(gA, aVar2.a(), K2.j.f(192));
    }

    @Override // c1.AbstractC1414c, c1.l
    public final SparseArray<List<Integer>> d() {
        super.d();
        m(8, 16777205);
        return this.b;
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
        return 212;
    }
}
