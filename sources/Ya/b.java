package Ya;

import A.C0580j3;
import A.C0594m2;
import A.W;
import A3.C0671c2;
import V1.C1051b;
import V1.C1055f;
import V1.InterfaceC1052c;
import W1.l;
import android.util.SparseArray;
import b0.C1333y;
import c1.AbstractC1414c;
import c1.j;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import f0.C2308j;
import j6.C2802g;
import java.util.ArrayList;
import java.util.List;
import p2.C3132a;
import p2.f;
import q2.C3173a;
import q2.C3175c;
import r2.g;
import s0.C3290b;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes5.dex */
public final class b extends AbstractC1414c {

    public class a implements j {
        @Override // c1.j
        public final boolean a() {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            return C3594c.d();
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
    }

    @Override // c1.AbstractC1414c, c1.l
    public final ArrayList a() {
        ArrayList arrayList = new ArrayList();
        j jVarF = f();
        if (C3290b.U() && jVarF.e()) {
            arrayList.add(this.d.b());
            arrayList.add(this.d.c());
        }
        if (((Boolean) this.f11610c.f11622f.get()).booleanValue()) {
            this.d.getClass();
            g.a flashItemBuilder = TopConfigItemUtil.INSTANCE.getFlashItemBuilder();
            C0594m2.o(flashItemBuilder, flashItemBuilder, arrayList);
        }
        this.d.getClass();
        g.a menuIndicatorItemBuilder = TopConfigItemUtil.INSTANCE.getMenuIndicatorItemBuilder();
        C0594m2.o(menuIndicatorItemBuilder, menuIndicatorItemBuilder, arrayList);
        return arrayList;
    }

    @Override // c1.AbstractC1414c, c1.l
    public final C1055f c() {
        C1051b c1051bU = this.f11612g.u();
        C1051b c1051bF = this.f11612g.f();
        InterfaceC1052c interfaceC1052c = this.f11612g;
        boolean z4 = C3593b.f29847h;
        return new C1055f(c1051bU, c1051bF, interfaceC1052c.g((C3593b.C0436b.f29857a.u0() && Z.a.f().O()) ? 200 : 192));
    }

    @Override // c1.AbstractC1414c, c1.l
    public final SparseArray<List<Integer>> d() {
        super.d();
        if (C3593b.C0436b.f29857a.O0()) {
            m(20, 4089);
            m(21, 249);
        } else {
            m(20, 4089);
        }
        return this.b;
    }

    @Override // c1.AbstractC1414c, c1.l
    public final ArrayList e() {
        ArrayList arrayList = new ArrayList();
        if (((Boolean) this.f11610c.f11623g.get()).booleanValue()) {
            this.e.getClass();
            g.a newMacroModeItemBuilder = TopConfigItemUtil.INSTANCE.getNewMacroModeItemBuilder();
            C0594m2.o(newMacroModeItemBuilder, newMacroModeItemBuilder, arrayList);
        }
        if (C3593b.C0436b.f29857a.e.g4() && (!C2802g.e() || !C0671c2.j().isEmpty())) {
            g.a aVar = new g.a();
            aVar.f27827a = 163;
            aVar.d = new W(2);
            androidx.constraintlayout.core.a.h(aVar, arrayList);
        }
        if (((Boolean) this.f11610c.f11624h.get()).booleanValue()) {
            this.e.getClass();
            g.a ratioItemBuilder = TopConfigItemUtil.INSTANCE.getRatioItemBuilder();
            C0594m2.o(ratioItemBuilder, ratioItemBuilder, arrayList);
        }
        if (((C2308j) Z.a.i().v(C2308j.class)).f21858e0) {
            this.e.getClass();
            g.a apertureItemBuilder = TopConfigItemUtil.INSTANCE.getApertureItemBuilder();
            C0594m2.o(apertureItemBuilder, apertureItemBuilder, arrayList);
        }
        this.e.getClass();
        g.a settingItemBuilder = TopConfigItemUtil.INSTANCE.getSettingItemBuilder();
        C0594m2.o(settingItemBuilder, settingItemBuilder, arrayList);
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
        return 186;
    }

    @Override // c1.AbstractC1414c, c1.l
    public final List<C3132a> i() {
        ArrayList arrayList = new ArrayList(6);
        f.a aVar = new f.a(6);
        aVar.f27412s = Sa.f.popup_tip_privacy_watermark_edit;
        aVar.f27402n = 0;
        aVar.f27392a = new l(1);
        aVar.f27413t = new C0580j3(this, 3);
        aVar.f27414u = true;
        arrayList.add(new f(aVar));
        return arrayList;
    }

    @Override // c1.AbstractC1414c, c1.l
    public final C3175c j() {
        C3175c.a aVar = new C3175c.a();
        aVar.e = 221;
        aVar.f27596a = (com.android.camera.data.data.c) Z.a.a().v(C1333y.class);
        aVar.d = true;
        aVar.f27597c = C3175c.b.f27598a;
        aVar.b = new C3173a();
        return new C3175c(aVar);
    }
}
