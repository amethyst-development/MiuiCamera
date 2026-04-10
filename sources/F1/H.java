package F1;

import A.C0594m2;
import A3.H2;
import V1.C1055f;
import V1.F;
import android.util.SparseArray;
import b0.C1329w;
import b0.W0;
import c1.AbstractC1414c;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import java.util.ArrayList;
import java.util.List;
import p2.C3132a;
import r2.C3215e;
import r2.g;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final class H extends AbstractC1414c {
    @Override // c1.AbstractC1414c, c1.l
    public final C1055f c() {
        V1.G gE = H2.e();
        F.a aVar = new F.a();
        aVar.f8923a = -1;
        return new C1055f(gE, aVar.a());
    }

    @Override // c1.AbstractC1414c, c1.l
    public final SparseArray<List<Integer>> d() {
        super.d();
        return this.b;
    }

    @Override // c1.AbstractC1414c, c1.l
    public final ArrayList e() {
        ArrayList arrayList = new ArrayList();
        W0 w0A = Z.a.a();
        if (((b0.D) Z.a.a().v(b0.D.class)).G()) {
            g.a flashItemBuilder = TopConfigItemUtil.INSTANCE.getFlashItemBuilder();
            C0594m2.o(flashItemBuilder, flashItemBuilder, arrayList);
        }
        if (!((C1329w) w0A.v(C1329w.class)).isEmpty()) {
            boolean z4 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.e.c3()) {
                g.a cvTypeItemBuilder = TopConfigItemUtil.INSTANCE.getCvTypeItemBuilder();
                C0594m2.o(cvTypeItemBuilder, cvTypeItemBuilder, arrayList);
            }
        }
        if (((b0.F) w0A.v(b0.F.class)).u()) {
            g.a hdrItemBuilder = TopConfigItemUtil.INSTANCE.getHdrItemBuilder();
            C0594m2.o(hdrItemBuilder, hdrItemBuilder, arrayList);
        }
        g.a timerItemBuilder = TopConfigItemUtil.INSTANCE.getTimerItemBuilder();
        timerItemBuilder.getClass();
        arrayList.add(new r2.g(timerItemBuilder));
        arrayList.addAll(C3215e.g());
        return arrayList;
    }

    @Override // c1.k
    public final int getModuleId() {
        return 228;
    }

    @Override // c1.AbstractC1414c, c1.l
    public final ArrayList<Integer> h() {
        ArrayList<Integer> arrayList = new ArrayList<>();
        arrayList.add(4);
        return arrayList;
    }

    @Override // c1.AbstractC1414c, c1.l
    public final List<C3132a> i() {
        ArrayList arrayList = new ArrayList(6);
        arrayList.add(this.f11611f.d(3));
        return arrayList;
    }
}
