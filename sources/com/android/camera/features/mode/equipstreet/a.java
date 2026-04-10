package com.android.camera.features.mode.equipstreet;

import A.C0594m2;
import A.C0628t2;
import P5.C0998h;
import V1.C1055f;
import android.app.Activity;
import android.util.SparseArray;
import b0.U;
import b0.W0;
import c1.AbstractC1414c;
import c1.j;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera2.compat.theme.MiThemeCompat;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import com.google.mlkit.common.MlKitException;
import f0.C2308j;
import java.util.ArrayList;
import java.util.List;
import r2.C3215e;
import r2.g;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends AbstractC1414c {

    /* JADX INFO: renamed from: com.android.camera.features.mode.equipstreet.a$a, reason: collision with other inner class name */
    public class C0208a implements j {
        public c b;

        @Override // c1.j
        public final Q3.a f(Activity activity) {
            if (this.b == null) {
                boolean z4 = C3593b.f29847h;
                C3593b.C0436b.f29857a.E();
                c cVar = new c();
                cVar.f13153a = activity.getResources().getDimensionPixelSize(R.dimen.bs3);
                this.b = cVar;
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
        if (C0628t2.f402f.d) {
            return null;
        }
        return super.a();
    }

    @Override // c1.AbstractC1414c, c1.l
    public final C1055f c() {
        if (C0628t2.f402f.d) {
            return null;
        }
        return super.c();
    }

    @Override // c1.AbstractC1414c, c1.l
    public final SparseArray<List<Integer>> d() {
        super.d();
        if (C0998h.Q2()) {
            m(10, MlKitException.CODE_SCANNER_GOOGLE_PLAY_SERVICES_VERSION_TOO_OLD);
        }
        return this.b;
    }

    @Override // c1.AbstractC1414c, c1.l
    public final ArrayList e() {
        ArrayList arrayList = new ArrayList();
        W0 w0A = Z.a.a();
        TopConfigItemUtil topConfigItemUtil = TopConfigItemUtil.INSTANCE;
        g.a flashItemBuilder = topConfigItemUtil.getFlashItemBuilder();
        flashItemBuilder.getClass();
        arrayList.add(new g(flashItemBuilder));
        g.a motionCaptureItemBuilder = topConfigItemUtil.getMotionCaptureItemBuilder();
        motionCaptureItemBuilder.getClass();
        arrayList.add(new g(motionCaptureItemBuilder));
        if (((U) w0A.v(U.class)).n()) {
            g.a ratioItemBuilder = topConfigItemUtil.getRatioItemBuilder();
            C0594m2.o(ratioItemBuilder, ratioItemBuilder, arrayList);
        }
        g.a watermarkItemBuilder = topConfigItemUtil.getWatermarkItemBuilder();
        watermarkItemBuilder.getClass();
        arrayList.add(new g(watermarkItemBuilder));
        if (((C2308j) Z.a.i().v(C2308j.class)).f21858e0) {
            androidx.constraintlayout.core.a.h(C3215e.a(), arrayList);
        }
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
            this.f11613h = new C0208a();
        }
        return this.f11613h;
    }

    @Override // c1.k
    public final int getModuleId() {
        return 229;
    }

    @Override // c1.AbstractC1414c, c1.l
    @JacocoForceIgnore
    public final ArrayList k() {
        if (C0628t2.f402f.d) {
            return null;
        }
        return super.k();
    }
}
