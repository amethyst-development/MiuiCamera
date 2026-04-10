package w1;

import A.C0542c0;
import A3.H2;
import V1.C1055f;
import android.util.SparseArray;
import c1.AbstractC1414c;
import c1.j;
import com.android.camera.jacoco.JacocoForceIgnore;
import f0.g0;
import java.util.ArrayList;
import java.util.List;
import r2.C3215e;

/* JADX INFO: renamed from: w1.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3578a extends AbstractC1414c {

    /* JADX INFO: renamed from: w1.a$a, reason: collision with other inner class name */
    public class C0434a implements j {
        @Override // c1.j
        public final int g() {
            return j.f11619a;
        }
    }

    @Override // c1.AbstractC1414c, c1.l
    public final C1055f c() {
        return new C1055f(H2.e(), C0542c0.f(), K2.j.f(192));
    }

    @Override // c1.AbstractC1414c, c1.l
    public final SparseArray<List<Integer>> d() {
        super.d();
        m(6, 1048564);
        m(8, 1048563);
        return this.b;
    }

    @Override // c1.AbstractC1414c, c1.l
    public final ArrayList e() {
        ArrayList arrayList = new ArrayList();
        if (((g0) Z.a.i().v(g0.class)).f21842a) {
            androidx.constraintlayout.core.a.h(C3215e.d(), arrayList);
        }
        if (K2.j.l()) {
            androidx.constraintlayout.core.a.h(C3215e.c(), arrayList);
        }
        return arrayList;
    }

    @Override // c1.AbstractC1414c, c1.l
    public final j f() {
        if (this.f11613h == null) {
            this.f11613h = new C0434a();
        }
        return this.f11613h;
    }

    @Override // c1.k
    @JacocoForceIgnore
    public final int getModuleId() {
        return 210;
    }
}
