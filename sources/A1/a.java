package A1;

import A.C0594m2;
import V1.C1053d;
import V1.C1055f;
import V1.InterfaceC1052c;
import V1.n;
import X3.e;
import androidx.core.view.GravityCompat;
import b0.C1329w;
import b0.C1335z;
import b0.D;
import b0.U;
import b0.W0;
import c1.AbstractC1414c;
import c1.j;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera2.compat.theme.MiThemeCompat;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import defpackage.C0491;
import f0.C2290C;
import f0.d0;
import java.util.ArrayList;
import java.util.List;
import p2.C3132a;
import r2.g;
import s0.C3290b;
import s0.C3294f;
import s0.C3299k;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends AbstractC1414c {

    /* JADX INFO: renamed from: A1.a$a, reason: collision with other inner class name */
    public class C0000a implements j {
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
        public final boolean d() {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            return C3594c.c();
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
        public final int h() {
            return 1;
        }
    }

    @Override // c1.AbstractC1414c, c1.l
    public final ArrayList a() {
        ArrayList arrayList = new ArrayList();
        W0 w0A = Z.a.a();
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
        boolean zG = ((D) Z.a.a().v(D.class)).G();
        if ((z7 || z4) && zG) {
            arrayList.add(this.d.c());
        }
        if (zG) {
            g.a flashItemBuilder = TopConfigItemUtil.INSTANCE.getFlashItemBuilder();
            flashItemBuilder.b = GravityCompat.START;
            androidx.constraintlayout.core.a.h(flashItemBuilder, arrayList);
        }
        TopConfigItemUtil topConfigItemUtil = TopConfigItemUtil.INSTANCE;
        g.a menuIndicatorItemBuilder = topConfigItemUtil.getMenuIndicatorItemBuilder();
        menuIndicatorItemBuilder.getClass();
        arrayList.add(new g(menuIndicatorItemBuilder));
        if (!((C1329w) w0A.v(C1329w.class)).isEmpty()) {
            boolean z10 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.e.c3() && Z.a.f().I()) {
                g.a cvTypeItemBuilder = topConfigItemUtil.getCvTypeItemBuilder();
                C0594m2.o(cvTypeItemBuilder, cvTypeItemBuilder, arrayList);
            }
        }
        return arrayList;
    }

    @Override // c1.AbstractC1414c, c1.l
    public final C1055f c() {
        int i10;
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        c3593b.getClass();
        n nVarA = null;
        if (C3593b.G() && C3299k.b()) {
            i10 = 203;
        } else {
            C0491 c0491 = c3593b.e;
            if (c0491.X6()) {
                n.a aVar = new n.a();
                aVar.d = true;
                aVar.f8934c = true;
                nVarA = aVar.a();
            } else if (!c0491.g6() && !c0491.h6()) {
                i10 = 192;
            }
            i10 = 193;
        }
        return new C1055f(this.f11612g.u(), this.f11612g.f(), this.f11612g.g(i10), nVarA, this.f11612g.o(f()));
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
        if (MiThemeCompat.getImpl().getOperationNewTopMenu().isSettingEntranceInMenu()) {
            g.a settingItemBuilder = topConfigItemUtil.getSettingItemBuilder();
            C0594m2.o(settingItemBuilder, settingItemBuilder, arrayList);
        }
        return arrayList;
    }

    @Override // c1.AbstractC1414c, c1.l
    public final j f() {
        if (this.f11613h == null) {
            this.f11613h = new C0000a();
        }
        return this.f11613h;
    }

    @Override // c1.k
    @JacocoForceIgnore
    public final int getModuleId() {
        return 173;
    }

    @Override // c1.AbstractC1414c, c1.l
    public final List<C3132a> i() {
        ArrayList arrayList = new ArrayList(6);
        if (Z.a.f().I() && ((C2290C) Z.a.i().v(C2290C.class)).f21750f) {
            boolean z4 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.p1()) {
                arrayList.add(this.f11611f.a());
            }
        }
        boolean z7 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if (C3594c.d()) {
            boolean z10 = C3294f.f28109o;
        }
        e.a();
        if (((d0) Z.a.i().v(d0.class)).P() && Z.a.f().O()) {
            arrayList.add(this.f11611f.d(3));
        }
        return arrayList;
    }

    @Override // c1.AbstractC1414c
    public final InterfaceC1052c n(C1053d c1053d) {
        return new b(c1053d);
    }
}
