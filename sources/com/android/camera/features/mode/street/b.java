package com.android.camera.features.mode.street;

import A.C0542c0;
import A.C0594m2;
import A3.H2;
import P5.C0998h;
import V1.C;
import V1.C1055f;
import V1.F;
import V1.G;
import V1.n;
import android.app.Activity;
import android.util.SparseArray;
import androidx.core.view.GravityCompat;
import b0.C1289b0;
import b0.C1329w;
import b0.D;
import b0.U;
import b0.W0;
import c1.AbstractC1414c;
import c1.j;
import com.android.camera.R;
import com.android.camera.data.data.compat.ComponentThemeCompat;
import com.android.camera.features.mode.capture.x;
import com.android.camera2.compat.theme.MiThemeCompat;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import com.google.mlkit.common.MlKitException;
import f0.C2308j;
import f0.C2311m;
import f0.d0;
import java.util.ArrayList;
import java.util.List;
import p2.C3132a;
import p2.f;
import p2.i;
import r2.C3215e;
import r2.g;
import s0.C3290b;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends AbstractC1414c {

    public class a implements j {
        public Ag.c b;

        @Override // c1.j
        public final Q3.a f(Activity activity) {
            if (this.b == null) {
                this.b = new Ag.c();
            }
            return this.b;
        }

        @Override // c1.j
        public final int g() {
            return 1;
        }
    }

    @Override // c1.AbstractC1414c, c1.l
    public final ArrayList a() {
        ArrayList arrayList = new ArrayList();
        W0 w0A = Z.a.a();
        Z.a.f().getClass();
        if (((D) Z.a.a().v(D.class)).G()) {
            g.a flashItemBuilder = TopConfigItemUtil.INSTANCE.getFlashItemBuilder();
            flashItemBuilder.b = GravityCompat.START;
            androidx.constraintlayout.core.a.h(flashItemBuilder, arrayList);
        }
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (c3593b.e.W0() != 0 && Z.a.f().I()) {
            g.a motionCaptureItemBuilder = TopConfigItemUtil.INSTANCE.getMotionCaptureItemBuilder();
            C0594m2.o(motionCaptureItemBuilder, motionCaptureItemBuilder, arrayList);
        }
        if (((C2311m) Z.a.i().v(C2311m.class)).f21899a) {
            g.a carPanningCaptureItemBuilder = TopConfigItemUtil.INSTANCE.getCarPanningCaptureItemBuilder();
            C0594m2.o(carPanningCaptureItemBuilder, carPanningCaptureItemBuilder, arrayList);
        }
        TopConfigItemUtil topConfigItemUtil = TopConfigItemUtil.INSTANCE;
        g.a menuIndicatorItemBuilder = topConfigItemUtil.getMenuIndicatorItemBuilder();
        menuIndicatorItemBuilder.getClass();
        arrayList.add(new g(menuIndicatorItemBuilder));
        if (!((C1329w) w0A.v(C1329w.class)).isEmpty() && c3593b.e.c3() && Z.a.f().I() && !C3290b.b()) {
            g.a cvTypeItemBuilder = topConfigItemUtil.getCvTypeItemBuilder();
            C0594m2.o(cvTypeItemBuilder, cvTypeItemBuilder, arrayList);
        }
        c3593b.T0();
        g.a configEquipStreetItemBuilder = topConfigItemUtil.getConfigEquipStreetItemBuilder();
        configEquipStreetItemBuilder.getClass();
        androidx.constraintlayout.core.a.h(configEquipStreetItemBuilder, arrayList);
        return arrayList;
    }

    @Override // c1.AbstractC1414c, c1.l
    public final C1055f c() {
        ((C1289b0) Z.a.a().v(C1289b0.class)).getClass();
        G gE = H2.e();
        F f10 = C0542c0.f();
        C.a aVar = new C.a();
        aVar.b = 204;
        C cA = aVar.a();
        n.a aVar2 = new n.a();
        aVar2.b = MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR;
        aVar2.d = true;
        return new C1055f(gE, f10, cA, aVar2.a());
    }

    @Override // c1.AbstractC1414c, c1.l
    public final SparseArray<List<Integer>> d() {
        if (C0998h.Q2()) {
            m(10, MlKitException.CODE_SCANNER_GOOGLE_PLAY_SERVICES_VERSION_TOO_OLD);
        }
        super.d();
        if (C0998h.K2()) {
            m(4, 4087);
        }
        return this.b;
    }

    @Override // c1.AbstractC1414c, c1.l
    public final ArrayList e() {
        ArrayList arrayList = new ArrayList();
        if (((U) Z.a.a().v(U.class)).n()) {
            g.a ratioItemBuilder = TopConfigItemUtil.INSTANCE.getRatioItemBuilder();
            C0594m2.o(ratioItemBuilder, ratioItemBuilder, arrayList);
        }
        TopConfigItemUtil topConfigItemUtil = TopConfigItemUtil.INSTANCE;
        g.a watermarkItemBuilder = topConfigItemUtil.getWatermarkItemBuilder();
        watermarkItemBuilder.getClass();
        arrayList.add(new g(watermarkItemBuilder));
        if (((C2308j) Z.a.i().v(C2308j.class)).f21858e0) {
            androidx.constraintlayout.core.a.h(C3215e.a(), arrayList);
        }
        g.a customShutterItemBuilder = topConfigItemUtil.getCustomShutterItemBuilder();
        customShutterItemBuilder.getClass();
        arrayList.add(new g(customShutterItemBuilder));
        if (MiThemeCompat.getImpl().getOperationNewTopMenu().supportShine()) {
            g.a beautyItemBuilder = topConfigItemUtil.getBeautyItemBuilder();
            C0594m2.o(beautyItemBuilder, beautyItemBuilder, arrayList);
        }
        if (K2.j.l()) {
            g.a settingItemBuilder = topConfigItemUtil.getSettingItemBuilder();
            C0594m2.o(settingItemBuilder, settingItemBuilder, arrayList);
        }
        return arrayList;
    }

    @Override // c1.AbstractC1414c, c1.l
    public final j f() {
        if (this.f11613h == null) {
            this.f11613h = new a();
        }
        return this.f11613h;
    }

    @Override // c1.k
    public final int getModuleId() {
        return 225;
    }

    @Override // c1.AbstractC1414c, c1.l
    public final List<C3132a> i() {
        ArrayList arrayList = new ArrayList(6);
        if (((d0) Z.a.i().v(d0.class)).P()) {
            arrayList.add(this.f11611f.e(3, ((d0) Z.a.i().v(d0.class)).P()));
        } else {
            i iVar = this.f11611f;
            iVar.getClass();
            arrayList.add(iVar.b(ComponentThemeCompat.getImpl().getComponentThemeFilter().supportShineSecondPanel(true)));
        }
        if (!((C2311m) Z.a.i().v(C2311m.class)).isSwitchOn(225)) {
            f.a aVar = new f.a(5);
            aVar.f27412s = R.layout.e7x;
            aVar.f27402n = 1;
            aVar.f27413t = new x(this.f11609a, 225);
            aVar.f27399k = true;
            aVar.f27398j = true;
            aVar.f27392a = new com.android.camera.features.mode.street.a(0);
            aVar.f27395g = R.string.ew8;
            arrayList.add(new f(aVar));
        }
        return arrayList;
    }
}
