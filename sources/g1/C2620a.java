package g1;

import A.C0594m2;
import A.C0644w3;
import V1.C1055f;
import V1.F;
import V1.G;
import android.util.SparseArray;
import androidx.core.view.GravityCompat;
import b0.U;
import b0.W0;
import c1.AbstractC1414c;
import c1.j;
import com.android.camera.data.data.o;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera2.compat.theme.custom.mm.top.A;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import f0.g0;
import f0.s0;
import java.util.ArrayList;
import java.util.List;
import r2.C3215e;
import r2.g;

/* JADX INFO: renamed from: g1.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2620a extends AbstractC1414c {

    /* JADX INFO: renamed from: g1.a$a, reason: collision with other inner class name */
    public class C0304a implements j {
        @Override // c1.j
        public final boolean d() {
            return true;
        }

        @Override // c1.j
        public final int g() {
            return 1;
        }
    }

    @Override // c1.AbstractC1414c, c1.l
    public final ArrayList a() {
        ArrayList arrayList = new ArrayList();
        g.a aVar = new g.a();
        aVar.f27827a = 217;
        aVar.f27828c = new A(3);
        aVar.e = new com.android.camera.features.mode.street.a(8);
        aVar.b = GravityCompat.START;
        androidx.constraintlayout.core.a.h(aVar, arrayList);
        g.a flashItemBuilder = TopConfigItemUtil.INSTANCE.getFlashItemBuilder();
        C0594m2.o(flashItemBuilder, flashItemBuilder, arrayList);
        return arrayList;
    }

    @Override // c1.AbstractC1414c, c1.l
    public final C1055f c() {
        G.a aVar = new G.a();
        aVar.f8923a = -1;
        G gA = aVar.a();
        F.a aVar2 = new F.a();
        aVar2.f8923a = -1;
        return new C1055f(gA, aVar2.a(), K2.j.f(192));
    }

    @Override // c1.AbstractC1414c, c1.l
    public final SparseArray<List<Integer>> d() {
        super.d();
        m(8, 268435445);
        m(8, 268435446);
        return this.b;
    }

    @Override // c1.AbstractC1414c, c1.l
    public final ArrayList e() {
        ArrayList arrayList = new ArrayList();
        s0 s0VarI = Z.a.i();
        W0 w0A = Z.a.a();
        Z.a.f().z();
        if (((U) w0A.v(U.class)).n()) {
            androidx.constraintlayout.core.a.h(C3215e.b(), arrayList);
        }
        arrayList.add(new g(C3215e.i()));
        if (o.C0()) {
            g.a aVar = new g.a();
            aVar.f27827a = 252;
            aVar.d = new C0644w3(16);
            androidx.constraintlayout.core.a.h(aVar, arrayList);
        }
        if (((g0) s0VarI.v(g0.class)).f21842a) {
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
            this.f11613h = new C0304a();
        }
        return this.f11613h;
    }

    @Override // c1.k
    @JacocoForceIgnore
    public final int getModuleId() {
        return 224;
    }
}
