package com.android.camera.features.mode.aiwatermark;

import A.C0594m2;
import A.N;
import H1.d;
import K2.i;
import Nc.f;
import V1.C1055f;
import android.util.SparseArray;
import androidx.core.view.GravityCompat;
import b0.C1290c;
import b0.C1335z;
import b0.D;
import b0.F;
import b0.W0;
import c1.AbstractC1414c;
import c1.j;
import com.android.camera.R;
import com.android.camera.data.data.c;
import com.android.camera.data.data.runing.ComponentRunningTiltValue;
import com.android.camera.data.data.v;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import com.google.mlkit.common.MlKitException;
import f0.d0;
import java.util.ArrayList;
import java.util.List;
import p2.C3132a;
import p2.g;
import q2.C3173a;
import q2.C3175c;
import r2.C3215e;
import r2.g;
import s0.C3290b;
import s0.C3299k;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends AbstractC1414c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f13039i;

    /* JADX INFO: renamed from: com.android.camera.features.mode.aiwatermark.a$a, reason: collision with other inner class name */
    public class C0205a implements j {
        @Override // c1.j
        public final boolean a() {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            return C3594c.d();
        }

        @Override // c1.j
        public final boolean c() {
            return true;
        }

        @Override // c1.j
        public final boolean e() {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            return C3594c.d();
        }

        @Override // c1.j
        public final int g() {
            return j.f11619a;
        }

        @Override // c1.j
        @JacocoIgnore(ignore = false, key = "isSupportFlatSelfie", type = 0)
        public final int h() {
            return 1;
        }
    }

    @Override // c1.AbstractC1414c, c1.l
    public final ArrayList a() {
        ArrayList arrayList = new ArrayList();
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
        if (((D) Z.a.a().v(D.class)).G()) {
            g.a flashItemBuilder = TopConfigItemUtil.INSTANCE.getFlashItemBuilder();
            flashItemBuilder.b = GravityCompat.START;
            androidx.constraintlayout.core.a.h(flashItemBuilder, arrayList);
        }
        g.a menuIndicatorItemBuilder = TopConfigItemUtil.INSTANCE.getMenuIndicatorItemBuilder();
        C0594m2.o(menuIndicatorItemBuilder, menuIndicatorItemBuilder, arrayList);
        return arrayList;
    }

    @Override // c1.AbstractC1414c, c1.l
    public final C1055f c() {
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.H();
        return new C1055f(this.f11612g.u(), this.f11612g.f(), this.f11612g.g((C3593b.G() && C3299k.b()) ? 203 : 193), this.f11612g.o(f()));
    }

    @Override // c1.AbstractC1414c, c1.l
    public final SparseArray<List<Integer>> d() {
        super.d();
        m(20, 4082);
        return this.b;
    }

    @Override // c1.AbstractC1414c, c1.l
    public final ArrayList e() {
        ArrayList arrayList = new ArrayList();
        W0 w0A = Z.a.a();
        int iZ = Z.a.f().z();
        if (((F) w0A.v(F.class)).u()) {
            F f10 = (F) Z.a.a().v(F.class);
            boolean z4 = f10 != null && f10.f();
            g.a aVar = new g.a();
            aVar.f27827a = 194;
            aVar.f27831h = true ^ z4;
            aVar.d = new d(f10, 16);
            if (z4) {
                aVar.e = new f(f10, 2);
            }
            androidx.constraintlayout.core.a.h(aVar, arrayList);
        }
        if (!((C1290c) w0A.v(C1290c.class)).isEmpty()) {
            boolean z7 = C3593b.f29847h;
            final boolean zC3 = C3593b.C0436b.f29857a.e.c3();
            g.a aVar2 = new g.a();
            aVar2.f27827a = 201;
            aVar2.d = new g.b() { // from class: r2.b
                @Override // r2.g.b
                public final C3211a updateResource(int i10) {
                    int i11 = zC3 ? R.drawable.ic_new_ai_scene_off_top_mm_leica : R.drawable.ic_new_ai_scene_off_top_mm;
                    boolean zG = com.android.camera.data.data.h.g(i10);
                    C3211a c3211a = new C3211a();
                    c3211a.f27802a = i11;
                    c3211a.b = 0;
                    c3211a.f27803c = R.string.g5l;
                    c3211a.f27804f = null;
                    c3211a.f27805g = zG;
                    c3211a.f27806h = true;
                    c3211a.f27807i = null;
                    c3211a.d = -1;
                    c3211a.e = null;
                    c3211a.f27808j = false;
                    c3211a.f27809k = true;
                    return c3211a;
                }
            };
            androidx.constraintlayout.core.a.h(aVar2, arrayList);
        }
        androidx.constraintlayout.core.a.h(C3215e.i(), arrayList);
        if (iZ == 0) {
            boolean z10 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.e.E4()) {
                g.a aVar3 = new g.a();
                aVar3.f27827a = 228;
                aVar3.d = new androidx.constraintlayout.core.a(14);
                androidx.constraintlayout.core.a.h(aVar3, arrayList);
            }
        }
        if (K2.j.l()) {
            androidx.constraintlayout.core.a.h(C3215e.c(), arrayList);
        }
        return arrayList;
    }

    @Override // c1.AbstractC1414c, c1.l
    public final j f() {
        if (this.f11613h == null) {
            this.f11613h = new C0205a();
        }
        return this.f11613h;
    }

    @Override // c1.k
    @JacocoForceIgnore
    public final int getModuleId() {
        return MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR;
    }

    @Override // c1.AbstractC1414c, c1.l
    public final List<C3132a> i() {
        ArrayList arrayList = new ArrayList(6);
        d0 d0Var = (d0) Z.a.i().v(d0.class);
        if (this.f13039i && C3290b.N()) {
            if (d0Var.P()) {
                arrayList.add(this.f11611f.d(1));
                arrayList.add(o(2));
            } else {
                arrayList.add(o(1));
            }
            return arrayList;
        }
        if (d0Var.P()) {
            arrayList.add(this.f11611f.d(3));
            arrayList.add(o(4));
        } else {
            arrayList.add(o(3));
        }
        return arrayList;
    }

    @Override // c1.AbstractC1414c, c1.l
    public final C3175c j() {
        if (!v.e0()) {
            return null;
        }
        C3175c.a aVar = new C3175c.a();
        aVar.e = 228;
        aVar.f27596a = (c) Z.a.i().v(ComponentRunningTiltValue.class);
        aVar.d = false;
        aVar.f27597c = C3175c.b.f27598a;
        aVar.b = new C3173a();
        return new C3175c(aVar);
    }

    public final p2.g o(int i10) {
        g.a aVar = new g.a(4);
        aVar.f27402n = i10;
        aVar.d = R.drawable.ic_ai_watermark_enter_cv;
        aVar.f27395g = R.string.eq4;
        aVar.f27392a = new i(this, 1);
        aVar.b = new N(1);
        return aVar.a();
    }
}
