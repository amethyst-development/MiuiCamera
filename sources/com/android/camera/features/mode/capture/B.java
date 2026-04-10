package com.android.camera.features.mode.capture;

import A.C0594m2;
import A3.H2;
import A3.s2;
import V1.C1055f;
import V1.F;
import V1.G;
import android.util.SparseArray;
import b0.C1293d0;
import b0.C1329w;
import b0.D;
import b0.U;
import b0.W0;
import c1.AbstractC1414c;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import f0.d0;
import java.util.ArrayList;
import java.util.List;
import p2.C3132a;
import r2.g;
import s0.C3290b;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final class B extends AbstractC1414c {
    @Override // c1.AbstractC1414c, c1.l
    public final C1055f c() {
        G gE = H2.e();
        F.a aVar = new F.a();
        aVar.f8923a = C3290b.Y() ? 1 : -1;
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
        if (s2.p()) {
            g.a liveShotItemBuilder = TopConfigItemUtil.INSTANCE.getLiveShotItemBuilder(false);
            C0594m2.o(liveShotItemBuilder, liveShotItemBuilder, arrayList);
        }
        if (((b0.F) w0A.v(b0.F.class)).u()) {
            g.a hdrItemBuilder = TopConfigItemUtil.INSTANCE.getHdrItemBuilder();
            C0594m2.o(hdrItemBuilder, hdrItemBuilder, arrayList);
        }
        if (u10.n()) {
            g.a ratioItemBuilder2 = TopConfigItemUtil.INSTANCE.getRatioItemBuilder();
            C0594m2.o(ratioItemBuilder2, ratioItemBuilder2, arrayList);
        }
        if (!zU) {
            g.a timerItemBuilder2 = TopConfigItemUtil.INSTANCE.getTimerItemBuilder();
            C0594m2.o(timerItemBuilder2, timerItemBuilder2, arrayList);
        }
        TopConfigItemUtil topConfigItemUtil = TopConfigItemUtil.INSTANCE;
        g.a watermarkItemBuilder = topConfigItemUtil.getWatermarkItemBuilder();
        watermarkItemBuilder.getClass();
        arrayList.add(new r2.g(watermarkItemBuilder));
        if (!((C1329w) w0A.v(C1329w.class)).isEmpty() && C3593b.C0436b.f29857a.e.c3() && Z.a.f().I()) {
            g.a cvTypeItemBuilder = topConfigItemUtil.getCvTypeItemBuilder();
            C0594m2.o(cvTypeItemBuilder, cvTypeItemBuilder, arrayList);
        }
        if (!((C1293d0) w0A.v(C1293d0.class)).isEmpty()) {
            g.a ultraPixelItemBuilder = topConfigItemUtil.getUltraPixelItemBuilder();
            C0594m2.o(ultraPixelItemBuilder, ultraPixelItemBuilder, arrayList);
        }
        return arrayList;
    }

    @Override // c1.k
    public final int getModuleId() {
        return 163;
    }

    @Override // c1.AbstractC1414c, c1.l
    public final List<C3132a> i() {
        ArrayList arrayList = new ArrayList(6);
        if (((d0) Z.a.i().v(d0.class)).P()) {
            arrayList.add(this.f11611f.e(3, !com.android.camera.data.data.j.X()));
        }
        return arrayList;
    }
}
