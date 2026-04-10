package Ic;

import A.C0542c0;
import A3.H2;
import V1.C;
import V1.C1055f;
import V1.F;
import V1.G;
import android.util.SparseArray;
import c1.AbstractC1414c;
import c1.j;
import com.android.camera.jacoco.JacocoForceIgnore;
import java.util.ArrayList;
import java.util.List;
import r2.C3215e;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends AbstractC1414c {

    /* JADX INFO: renamed from: Ic.a$a, reason: collision with other inner class name */
    public class C0051a implements j {
        @Override // c1.j
        public final int g() {
            return j.f11619a;
        }
    }

    @Override // c1.AbstractC1414c, c1.l
    public final C1055f c() {
        G gE = H2.e();
        F f10 = C0542c0.f();
        C.a aVar = new C.a();
        aVar.b = 197;
        return new C1055f(gE, f10, aVar.a());
    }

    @Override // c1.AbstractC1414c, c1.l
    public final SparseArray<List<Integer>> d() {
        super.d();
        m(21, -13);
        m(6, 194);
        m(8, -12);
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
    public final j f() {
        if (this.f11613h == null) {
            this.f11613h = new C0051a();
        }
        return this.f11613h;
    }

    @Override // c1.k
    @JacocoForceIgnore
    public final int getModuleId() {
        return 220;
    }
}
