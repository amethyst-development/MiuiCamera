package q1;

import A.C0594m2;
import V1.C1055f;
import V1.F;
import V1.G;
import android.util.SparseArray;
import b0.D;
import c1.AbstractC1414c;
import c1.j;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera2.compat.theme.custom.mm.top.TopBarUtils;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import java.util.ArrayList;
import java.util.List;
import r2.g;

/* JADX INFO: renamed from: q1.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3171a extends AbstractC1414c {

    /* JADX INFO: renamed from: q1.a$a, reason: collision with other inner class name */
    public class C0383a implements j {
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
        g.a cinematicAspectRatioItemBuilder = TopBarUtils.getCinematicAspectRatioItemBuilder();
        cinematicAspectRatioItemBuilder.b = 17;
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
        aVar.f8923a = 1;
        G gA = aVar.a();
        F.a aVar2 = new F.a();
        aVar2.f8917c = true;
        aVar2.f8923a = 1;
        return new C1055f(gA, aVar2.a(), K2.j.f(192));
    }

    @Override // c1.AbstractC1414c, c1.l
    public final SparseArray<List<Integer>> d() {
        super.d();
        m(8, 268435444);
        m(2, PsExtractor.VIDEO_STREAM_MASK);
        m(1, PsExtractor.VIDEO_STREAM_MASK);
        m(6, PsExtractor.VIDEO_STREAM_MASK);
        m(4, PsExtractor.VIDEO_STREAM_MASK);
        return this.b;
    }

    @Override // c1.AbstractC1414c, c1.l
    public final j f() {
        if (this.f11613h == null) {
            this.f11613h = new C0383a();
        }
        return this.f11613h;
    }

    @Override // c1.k
    @JacocoForceIgnore
    public final int getModuleId() {
        return 217;
    }
}
