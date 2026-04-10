package e1;

import A.C0559f2;
import A.C0594m2;
import A.S;
import A3.H2;
import F3.f;
import P5.C0996g;
import P5.C0998h;
import V1.C;
import V1.C1055f;
import V1.C1057h;
import V1.F;
import V1.G;
import android.util.SparseArray;
import b0.C1335z;
import b0.K;
import c1.AbstractC1414c;
import c1.j;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera2.compat.theme.custom.mm.top.TopBarUtils;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import com.arcsoft.camera.wideselfie.ArcWideSelfieDef;
import java.util.ArrayList;
import java.util.List;
import r2.C3215e;
import r2.g;
import s0.C3290b;
import s0.C3294f;
import w7.C3593b;

/* JADX INFO: renamed from: e1.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2251a extends AbstractC1414c {

    /* JADX INFO: renamed from: e1.a$a, reason: collision with other inner class name */
    public class C0293a implements j {
        @Override // c1.j
        public final int g() {
            return j.f11619a;
        }
    }

    @Override // c1.AbstractC1414c, c1.l
    public final ArrayList a() {
        ArrayList arrayList = new ArrayList();
        boolean zT = Z.a.f().T();
        j jVarF = f();
        boolean z4 = false;
        boolean z7 = C3290b.U() && jVarF.e();
        if (z7) {
            arrayList.add(this.d.b());
        }
        if (C3290b.U() && !this.f11610c.e && jVarF.c() && ((C1335z) Z.a.a().v(C1335z.class)).g()) {
            z4 = true;
        }
        if (z4) {
            arrayList.add(this.d.a());
        }
        if (z7 || z4) {
            arrayList.add(this.d.c());
        }
        g.a menuIndicatorItemBuilder = TopConfigItemUtil.INSTANCE.getMenuIndicatorItemBuilder();
        menuIndicatorItemBuilder.getClass();
        arrayList.add(new g(menuIndicatorItemBuilder));
        g.a videoQualityBuilder = TopBarUtils.getVideoQualityBuilder();
        videoQualityBuilder.getClass();
        arrayList.add(new g(videoQualityBuilder));
        if (!C3294f.z() || !C3294f.f28108n) {
            g.a closeItemBuilder = TopBarUtils.getCloseItemBuilder(164);
            C0594m2.o(closeItemBuilder, closeItemBuilder, arrayList);
        }
        boolean z10 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (c3593b.e.A1()) {
            g.a cineMasterItemBuilder = TopBarUtils.getCineMasterItemBuilder(164);
            C0594m2.o(cineMasterItemBuilder, cineMasterItemBuilder, arrayList);
        }
        if (D.a.b() && !zT && Z.a.f().I()) {
            c3593b.c0();
            g.a aiAudioZoomItemBuilder = TopBarUtils.getAiAudioZoomItemBuilder();
            aiAudioZoomItemBuilder.getClass();
            androidx.constraintlayout.core.a.h(aiAudioZoomItemBuilder, arrayList);
        }
        return arrayList;
    }

    @Override // c1.AbstractC1414c, c1.l
    public final C1055f c() {
        F.a aVar = new F.a();
        aVar.f8917c = true;
        F fA = aVar.a();
        fA.b = new androidx.constraintlayout.core.state.a(fA);
        G gE = H2.e();
        C.a aVar2 = new C.a();
        aVar2.f8923a = -1;
        aVar2.b(192);
        return new C1057h(gE, fA, aVar2.a());
    }

    @Override // c1.AbstractC1414c, c1.l
    public final SparseArray<List<Integer>> d() {
        super.d();
        Log.d("CinemasterModeUI", "getFragmentInfo: ", new Object[0]);
        SparseArray<List<Integer>> sparseArray = this.b;
        sparseArray.remove(6);
        sparseArray.remove(8);
        m(6, -8);
        m(8, -11);
        return sparseArray;
    }

    @Override // c1.AbstractC1414c, c1.l
    public final ArrayList e() {
        ArrayList arrayList = new ArrayList();
        C0996g c0996gP = f.T().P();
        K k10 = (K) Z.a.a().v(K.class);
        g.a aVar = new g.a();
        aVar.f27827a = 214;
        aVar.f27831h = false;
        aVar.d = new C0559f2(k10, 9);
        aVar.e = new N2.b(k10, 5);
        arrayList.add(new g(aVar));
        if (C0998h.w3(c0996gP)) {
            g.a aVar2 = new g.a();
            aVar2.f27827a = ArcWideSelfieDef.MAsvlOffScreen.ASVL_PAF_RGB16_B5G5R5T;
            aVar2.d = new S(17);
            androidx.constraintlayout.core.a.h(aVar2, arrayList);
        }
        if (C0998h.x3(c0996gP)) {
            androidx.constraintlayout.core.a.h(C3215e.b(), arrayList);
        }
        C3593b c3593b = C3593b.C0436b.f29857a;
        c3593b.getClass();
        if (D.a.b()) {
            c3593b.c0();
            g.a aVar3 = new g.a();
            aVar3.f27827a = 178;
            aVar3.d = new androidx.appcompat.widget.a(12);
            aVar3.e = new com.android.camera2.compat.theme.custom.mm.top.F(7);
            androidx.constraintlayout.core.a.h(aVar3, arrayList);
        }
        if (K2.j.l()) {
            androidx.constraintlayout.core.a.h(C3215e.c(), arrayList);
        }
        return arrayList;
    }

    @Override // c1.AbstractC1414c, c1.l
    @JacocoIgnore(ignore = false, key = "isSupportSplitInner", type = 0)
    public final j f() {
        if (this.f11613h == null) {
            this.f11613h = new C0293a();
        }
        return this.f11613h;
    }

    @Override // c1.k
    @JacocoForceIgnore
    public final int getModuleId() {
        return 164;
    }
}
