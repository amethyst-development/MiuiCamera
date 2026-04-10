package L1;

import A.C0542c0;
import A.C0594m2;
import A.N;
import A.Q;
import A3.H2;
import V1.C1055f;
import android.util.SparseArray;
import androidx.core.view.GravityCompat;
import b0.U;
import c1.AbstractC1414c;
import c1.j;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera2.compat.theme.custom.mm.top.TopBarUtils;
import java.util.ArrayList;
import java.util.List;
import r2.C3215e;
import r2.g;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends AbstractC1414c {

    public class a implements j {
        @Override // c1.j
        public final int g() {
            return 1;
        }
    }

    @Override // c1.AbstractC1414c, c1.l
    @JacocoIgnore(ignore = false, key = "isSupportFriendMode", type = 0)
    public final ArrayList a() {
        ArrayList arrayList = new ArrayList();
        g.a aVar = new g.a();
        aVar.f27827a = 217;
        aVar.f27828c = new L1.a(0);
        aVar.e = new b(0);
        aVar.b = GravityCompat.START;
        arrayList.add(new g(aVar));
        g.a timerItemBuilder = TopBarUtils.getTimerItemBuilder();
        timerItemBuilder.getClass();
        androidx.constraintlayout.core.a.h(timerItemBuilder, arrayList);
        return arrayList;
    }

    @Override // c1.AbstractC1414c, c1.l
    @JacocoIgnore(ignore = false, key = "isSupportFriendMode", type = 0)
    public final C1055f c() {
        return new C1055f(H2.e(), C0542c0.f(), K2.j.f(192));
    }

    @Override // c1.AbstractC1414c, c1.l
    public final SparseArray<List<Integer>> d() {
        m(10, -3);
        super.d();
        return this.b;
    }

    @Override // c1.AbstractC1414c, c1.l
    @JacocoForceIgnore
    public final ArrayList e() {
        ArrayList arrayList = new ArrayList();
        if (((U) Z.a.a().v(U.class)).n()) {
            androidx.constraintlayout.core.a.h(C3215e.b(), arrayList);
        }
        arrayList.add(new g(C3215e.i()));
        g.a aVar = new g.a();
        aVar.f27827a = 219;
        aVar.d = new C0542c0(19);
        ArrayList arrayList2 = new ArrayList();
        g.a aVar2 = new g.a();
        aVar2.f27827a = 185;
        aVar2.d = new Q(14);
        arrayList2.add(new g(aVar2));
        if (Z.a.f().z() == 0) {
            g.a aVar3 = new g.a();
            aVar3.f27827a = 183;
            aVar3.d = new N(18);
            androidx.constraintlayout.core.a.h(aVar3, arrayList2);
            boolean z4 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.e.A3()) {
                g.a aVar4 = new g.a();
                aVar4.f27827a = 229;
                aVar4.d = new C0594m2(21);
                androidx.constraintlayout.core.a.h(aVar4, arrayList2);
            }
        }
        aVar.f27830g = arrayList2;
        androidx.constraintlayout.core.a.h(aVar, arrayList);
        return arrayList;
    }

    @Override // c1.AbstractC1414c, c1.l
    @JacocoIgnore(ignore = false, key = "isSupportSplitInner", type = 0)
    public final j f() {
        if (this.f11613h == null) {
            this.f11613h = new a();
        }
        return this.f11613h;
    }

    @Override // c1.k
    @JacocoForceIgnore
    public final int getModuleId() {
        return 226;
    }
}
