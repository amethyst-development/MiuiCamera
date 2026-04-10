package H1;

import A.C0594m2;
import A3.H2;
import V1.C1055f;
import V1.F;
import V1.G;
import android.annotation.SuppressLint;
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
public final class l extends AbstractC1414c {
    @Override // c1.AbstractC1414c, c1.l
    public final C1055f c() {
        G gE = H2.e();
        F.a aVar = new F.a();
        aVar.f8923a = C3290b.Y() ? 1 : -1;
        return new C1055f(gE, aVar.a());
    }

    @Override // c1.AbstractC1414c, c1.l
    public final ArrayList e() {
        ArrayList arrayList = new ArrayList();
        W0 w0A = Z.a.a();
        if (((D) Z.a.a().v(D.class)).G()) {
            g.a flashItemBuilder = TopConfigItemUtil.INSTANCE.getFlashItemBuilder();
            C0594m2.o(flashItemBuilder, flashItemBuilder, arrayList);
        }
        if (!((C1329w) w0A.v(C1329w.class)).isEmpty()) {
            boolean z4 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.e.c3() && Z.a.f().I()) {
                g.a cvTypeItemBuilder = TopConfigItemUtil.INSTANCE.getCvTypeItemBuilder();
                C0594m2.o(cvTypeItemBuilder, cvTypeItemBuilder, arrayList);
            }
        }
        if (((b0.F) w0A.v(b0.F.class)).f11204c) {
            boolean z7 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.e.l6()) {
                g.a hdrItemBuilder = TopConfigItemUtil.INSTANCE.getHdrItemBuilder();
                C0594m2.o(hdrItemBuilder, hdrItemBuilder, arrayList);
            }
        }
        if (((U) w0A.v(U.class)).n()) {
            g.a ratioItemBuilder = TopConfigItemUtil.INSTANCE.getRatioItemBuilder();
            C0594m2.o(ratioItemBuilder, ratioItemBuilder, arrayList);
        }
        if (!Z.a.f().U()) {
            g.a timerItemBuilder = TopConfigItemUtil.INSTANCE.getTimerItemBuilder();
            C0594m2.o(timerItemBuilder, timerItemBuilder, arrayList);
        }
        g.a watermarkItemBuilder = TopConfigItemUtil.INSTANCE.getWatermarkItemBuilder();
        C0594m2.o(watermarkItemBuilder, watermarkItemBuilder, arrayList);
        return arrayList;
    }

    @Override // c1.k
    public final int getModuleId() {
        return 171;
    }

    @Override // c1.AbstractC1414c, c1.l
    @SuppressLint({"RtlHardcoded"})
    public final List<C3132a> i() {
        ArrayList arrayList = new ArrayList(6);
        if (((d0) Z.a.i().v(d0.class)).P()) {
            arrayList.add(this.f11611f.d(3));
        }
        return arrayList;
    }
}
