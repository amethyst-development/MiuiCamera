package P1;

import A.B2;
import A.C0542c0;
import A.C0594m2;
import A3.H2;
import K2.j;
import V1.C;
import V1.C1055f;
import V1.F;
import V1.G;
import V1.n;
import android.util.SparseArray;
import b0.C1297f0;
import b0.C1302i;
import b0.D;
import b0.U;
import b0.W0;
import c1.AbstractC1414c;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import f0.C2318u;
import f0.d0;
import java.util.ArrayList;
import java.util.List;
import p2.C3132a;
import r2.C3215e;
import r2.g;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends AbstractC1414c {
    @Override // c1.AbstractC1414c, c1.l
    public final C1055f c() {
        G gE = H2.e();
        F f10 = C0542c0.f();
        C cF = j.f(192);
        n.a aVar = new n.a();
        aVar.b = 192;
        return new C1055f(gE, f10, cF, aVar.a());
    }

    @Override // c1.AbstractC1414c, c1.l
    public final SparseArray<List<Integer>> d() {
        super.d();
        if (Z.a.f().M()) {
            m(22, 4083);
        }
        return this.b;
    }

    @Override // c1.AbstractC1414c, c1.l
    public final ArrayList e() {
        W0 w0A = Z.a.a();
        ArrayList arrayList = new ArrayList();
        boolean zO = Z.a.f().O();
        boolean zT = Z.a.f().T();
        if (((D) Z.a.a().v(D.class)).G()) {
            g.a flashItemBuilder = TopConfigItemUtil.INSTANCE.getFlashItemBuilder();
            C0594m2.o(flashItemBuilder, flashItemBuilder, arrayList);
        }
        if (zO) {
            boolean z4 = C3593b.f29847h;
            C3593b c3593b = C3593b.C0436b.f29857a;
            if (c3593b.e.z4()) {
                androidx.constraintlayout.core.a.h(c3593b.Q0() ? C3215e.f() : C3215e.e(), arrayList);
            }
        }
        if (zO) {
            TopConfigItemUtil topConfigItemUtil = TopConfigItemUtil.INSTANCE;
            g.a videoQualityItemBuilder = topConfigItemUtil.getVideoQualityItemBuilder();
            videoQualityItemBuilder.getClass();
            arrayList.add(new g(videoQualityItemBuilder));
            if (!((C1297f0) Z.a.a().v(C1297f0.class)).f11284f.getItems().isEmpty()) {
                g.a videoFpsItemBuilder = topConfigItemUtil.getVideoFpsItemBuilder();
                C0594m2.o(videoFpsItemBuilder, videoFpsItemBuilder, arrayList);
            }
        }
        if (zO) {
            boolean z7 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.e.j5() && !zT && ((b0.F) w0A.v(b0.F.class)).u()) {
                g.a hdrItemBuilder = TopConfigItemUtil.INSTANCE.getHdrItemBuilder();
                C0594m2.o(hdrItemBuilder, hdrItemBuilder, arrayList);
            }
        }
        if (((U) Z.a.a().v(U.class)).n() && !zT) {
            g.a ratioItemBuilder = TopConfigItemUtil.INSTANCE.getRatioItemBuilder();
            C0594m2.o(ratioItemBuilder, ratioItemBuilder, arrayList);
        }
        if (zO && ((C1302i) Z.a.a().v(C1302i.class)).b) {
            C1302i c1302i = (C1302i) Z.a.a().v(C1302i.class);
            g.a aVar = new g.a();
            aVar.f27827a = 215;
            aVar.d = new com.google.android.material.search.d(c1302i);
            aVar.e = new H1.g(c1302i, 7);
            androidx.constraintlayout.core.a.h(aVar, arrayList);
        }
        if (((C2318u) Z.a.i().v(C2318u.class)).b && !zT) {
            g.a aVar2 = new g.a();
            aVar2.f27827a = 530;
            aVar2.d = new B2(16);
            aVar2.e = new com.android.camera.features.mode.street.a(10);
            androidx.constraintlayout.core.a.h(aVar2, arrayList);
        }
        return arrayList;
    }

    @Override // c1.k
    public final int getModuleId() {
        return 162;
    }

    @Override // c1.AbstractC1414c, c1.l
    public final List<C3132a> i() {
        ArrayList arrayList = new ArrayList(6);
        if (((d0) Z.a.i().v(d0.class)).P()) {
            arrayList.add(this.f11611f.d(3));
        }
        return arrayList;
    }
}
