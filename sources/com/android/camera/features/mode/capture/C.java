package com.android.camera.features.mode.capture;

import A.C0594m2;
import A3.H2;
import A3.s2;
import V1.C1055f;
import V1.F;
import V1.G;
import android.util.SparseArray;
import b0.C1329w;
import b0.D;
import b0.U;
import b0.W0;
import c1.AbstractC1414c;
import com.android.camera.R;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import f0.d0;
import java.util.ArrayList;
import java.util.List;
import p2.C3132a;
import p2.f;
import r2.C3215e;
import r2.g;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final class C extends AbstractC1414c {
    @Override // c1.AbstractC1414c, c1.l
    public final C1055f c() {
        G gE = H2.e();
        F.a aVar = new F.a();
        aVar.f8923a = -1;
        return new C1055f(gE, aVar.a());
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
        ArrayList arrayList = new ArrayList();
        Z.a.i();
        W0 w0A = Z.a.a();
        e0.q qVarF = Z.a.f();
        boolean zO = qVarF.O();
        boolean zU = qVarF.U();
        if (((D) Z.a.a().v(D.class)).G()) {
            g.a flashItemBuilder = TopConfigItemUtil.INSTANCE.getFlashItemBuilder();
            C0594m2.o(flashItemBuilder, flashItemBuilder, arrayList);
        }
        U u10 = (U) w0A.v(U.class);
        if (!zO) {
            if (!Z.a.f().N() && u10.n()) {
                g.a ratioItemBuilder = TopConfigItemUtil.INSTANCE.getRatioItemBuilder();
                C0594m2.o(ratioItemBuilder, ratioItemBuilder, arrayList);
            }
            g.a timerItemBuilder = TopConfigItemUtil.INSTANCE.getTimerItemBuilder();
            C0594m2.o(timerItemBuilder, timerItemBuilder, arrayList);
            return arrayList;
        }
        if (u10.n()) {
            g.a ratioItemBuilder2 = TopConfigItemUtil.INSTANCE.getRatioItemBuilder();
            C0594m2.o(ratioItemBuilder2, ratioItemBuilder2, arrayList);
        }
        if (!((C1329w) w0A.v(C1329w.class)).isEmpty()) {
            boolean z4 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.e.c3() && Z.a.f().I()) {
                g.a cvTypeItemBuilder = TopConfigItemUtil.INSTANCE.getCvTypeItemBuilder();
                C0594m2.o(cvTypeItemBuilder, cvTypeItemBuilder, arrayList);
            }
        }
        if (((b0.F) w0A.v(b0.F.class)).u()) {
            g.a hdrItemBuilder = TopConfigItemUtil.INSTANCE.getHdrItemBuilder();
            C0594m2.o(hdrItemBuilder, hdrItemBuilder, arrayList);
        }
        if (s2.p()) {
            g.a liveShotItemBuilder = TopConfigItemUtil.INSTANCE.getLiveShotItemBuilder(false);
            C0594m2.o(liveShotItemBuilder, liveShotItemBuilder, arrayList);
        }
        if (!zU) {
            g.a timerItemBuilder2 = TopConfigItemUtil.INSTANCE.getTimerItemBuilder();
            C0594m2.o(timerItemBuilder2, timerItemBuilder2, arrayList);
        }
        arrayList.addAll(C3215e.g());
        g.a watermarkItemBuilder = TopConfigItemUtil.INSTANCE.getWatermarkItemBuilder();
        C0594m2.o(watermarkItemBuilder, watermarkItemBuilder, arrayList);
        return arrayList;
    }

    @Override // c1.k
    public final int getModuleId() {
        return 163;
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
        if (((d0) Z.a.i().v(d0.class)).P()) {
            arrayList.add(this.f11611f.d(3));
        }
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (c3593b.g0() && Z.a.f().K() && !c3593b.f1() && !c3593b.e1()) {
            f.a aVar = new f.a(2);
            aVar.f27412s = R.layout.e7i;
            aVar.f27413t = new androidx.appcompat.widget.a(3);
            aVar.f27399k = false;
            arrayList.add(new p2.f(aVar));
        }
        return arrayList;
    }
}
