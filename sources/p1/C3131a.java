package p1;

import A.C0542c0;
import A.C0594m2;
import V1.C;
import V1.C1055f;
import V1.F;
import V1.G;
import b0.D;
import c1.AbstractC1414c;
import c1.j;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera2.compat.theme.custom.mm.top.TopBarUtils;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import com.google.mlkit.common.MlKitException;
import java.util.ArrayList;
import r2.g;
import s0.C3290b;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: renamed from: p1.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3131a extends AbstractC1414c {

    /* JADX INFO: renamed from: p1.a$a, reason: collision with other inner class name */
    public class C0377a implements j {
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
        g.a useGuideItemBuilder = TopBarUtils.getUseGuideItemBuilder();
        useGuideItemBuilder.getClass();
        arrayList.add(new g(useGuideItemBuilder));
        g.a cinematicAspectRatioItemBuilder = TopBarUtils.getCinematicAspectRatioItemBuilder();
        cinematicAspectRatioItemBuilder.getClass();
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
        F f10 = C0542c0.f();
        C.a aVar2 = new C.a();
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        aVar2.b((C3594c.d() && C3290b.b() && C3593b.T()) ? 192 : 193);
        return new C1055f(gA, f10, aVar2.a());
    }

    @Override // c1.AbstractC1414c, c1.l
    public final j f() {
        if (this.f11613h == null) {
            this.f11613h = new C0377a();
        }
        return this.f11613h;
    }

    @Override // c1.k
    @JacocoForceIgnore
    public final int getModuleId() {
        return MlKitException.CODE_SCANNER_GOOGLE_PLAY_SERVICES_VERSION_TOO_OLD;
    }
}
