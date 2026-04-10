package f1;

import V1.C1055f;
import V1.F;
import V1.G;
import android.util.SparseArray;
import c1.AbstractC1414c;
import c1.j;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera2.compat.theme.custom.mm.top.TopBarUtils;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import java.util.ArrayList;
import java.util.List;
import r2.g;

/* JADX INFO: renamed from: f1.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2324a extends AbstractC1414c {

    /* JADX INFO: renamed from: f1.a$a, reason: collision with other inner class name */
    public class C0297a implements j {
        @Override // c1.j
        public final int g() {
            return 0;
        }
    }

    @Override // c1.AbstractC1414c, c1.l
    public final ArrayList a() {
        ArrayList arrayList = new ArrayList();
        g.a useGuideItemBuilder = TopBarUtils.getUseGuideItemBuilder();
        useGuideItemBuilder.getClass();
        arrayList.add(new g(useGuideItemBuilder));
        g.a backItemBuilder = TopBarUtils.getBackItemBuilder();
        backItemBuilder.getClass();
        androidx.constraintlayout.core.a.h(backItemBuilder, arrayList);
        return arrayList;
    }

    @Override // c1.AbstractC1414c, c1.l
    public final C1055f c() {
        G.a aVar = new G.a();
        aVar.f8923a = -1;
        G gA = aVar.a();
        F.a aVar2 = new F.a();
        aVar2.f8917c = true;
        aVar2.f8923a = -1;
        return new C1055f(gA, aVar2.a(), K2.j.f(192));
    }

    @Override // c1.AbstractC1414c, c1.l
    public final SparseArray<List<Integer>> d() {
        super.d();
        m(8, 1048563);
        m(4, PsExtractor.VIDEO_STREAM_MASK);
        return this.b;
    }

    @Override // c1.AbstractC1414c, c1.l
    public final j f() {
        if (this.f11613h == null) {
            this.f11613h = new C0297a();
        }
        return this.f11613h;
    }

    @Override // c1.k
    @JacocoForceIgnore
    public final int getModuleId() {
        return 185;
    }
}
