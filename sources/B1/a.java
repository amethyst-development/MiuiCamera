package B1;

import A.C0542c0;
import A.C0594m2;
import A3.H2;
import V1.C1055f;
import V1.n;
import android.util.SparseArray;
import b0.C1335z;
import b0.U;
import c1.AbstractC1414c;
import c1.j;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera2.compat.theme.custom.mm.top.TopBarUtils;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import com.google.android.exoplayer2.audio.WavUtil;
import defpackage.C0491;
import java.util.ArrayList;
import java.util.List;
import r2.g;
import s0.C3290b;
import s0.C3299k;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends AbstractC1414c {

    /* JADX INFO: renamed from: B1.a$a, reason: collision with other inner class name */
    public class C0006a implements j {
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
    }

    @Override // c1.AbstractC1414c, c1.l
    public final ArrayList a() {
        ArrayList arrayList = new ArrayList();
        j jVarF = f();
        if (C3290b.U() && jVarF.e()) {
            arrayList.add(this.d.b());
        }
        if (C3290b.U() && !this.f11610c.e && jVarF.c() && ((C1335z) Z.a.a().v(C1335z.class)).g()) {
            arrayList.add(this.d.a());
        }
        g.a menuIndicatorItemBuilder = TopConfigItemUtil.INSTANCE.getMenuIndicatorItemBuilder();
        C0594m2.o(menuIndicatorItemBuilder, menuIndicatorItemBuilder, arrayList);
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.T0();
        g.a videoQualityBuilder = TopBarUtils.getVideoQualityBuilder();
        videoQualityBuilder.getClass();
        androidx.constraintlayout.core.a.h(videoQualityBuilder, arrayList);
        return arrayList;
    }

    @Override // c1.AbstractC1414c, c1.l
    public final C1055f c() {
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        c3593b.getClass();
        int i10 = 192;
        n nVarA = null;
        if (!C3593b.G() || !C3299k.b()) {
            C0491 c0491 = c3593b.e;
            if (c0491.X6()) {
                n.a aVar = new n.a();
                aVar.b = 194;
                aVar.f8934c = true;
                nVarA = aVar.a();
            } else if (c0491.g6() || c0491.h6()) {
                i10 = 193;
            }
        }
        return new C1055f(H2.e(), C0542c0.f(), K2.j.f(i10), nVarA);
    }

    @Override // c1.AbstractC1414c, c1.l
    public final SparseArray<List<Integer>> d() {
        super.d();
        m(22, WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE);
        return this.b;
    }

    @Override // c1.AbstractC1414c, c1.l
    public final ArrayList e() {
        ArrayList arrayList = new ArrayList();
        if (((U) Z.a.a().v(U.class)).n()) {
            g.a ratioItemBuilder = TopConfigItemUtil.INSTANCE.getRatioItemBuilder();
            C0594m2.o(ratioItemBuilder, ratioItemBuilder, arrayList);
        }
        boolean zO = Z.a.f().O();
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.P0() && zO) {
            g.a subtitleItemBuilder = TopConfigItemUtil.INSTANCE.getSubtitleItemBuilder();
            C0594m2.o(subtitleItemBuilder, subtitleItemBuilder, arrayList);
        }
        if (K2.j.l()) {
            g.a settingItemBuilder = TopConfigItemUtil.INSTANCE.getSettingItemBuilder();
            C0594m2.o(settingItemBuilder, settingItemBuilder, arrayList);
        }
        return arrayList;
    }

    @Override // c1.AbstractC1414c, c1.l
    public final j f() {
        if (this.f11613h == null) {
            this.f11613h = new C0006a();
        }
        return this.f11613h;
    }

    @Override // c1.k
    @JacocoForceIgnore
    public final int getModuleId() {
        return 214;
    }
}
