package P1;

import A.B2;
import A.C0594m2;
import V1.C1055f;
import V3.l1;
import android.util.SparseArray;
import b0.C1335z;
import b0.D;
import b0.F;
import b0.U;
import b0.W0;
import c1.AbstractC1414c;
import c1.j;
import com.android.camera.R;
import com.android.camera.data.data.h;
import com.android.camera.data.data.v;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera2.compat.theme.MiThemeCompat;
import com.android.camera2.compat.theme.custom.mm.top.TopBarUtils;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import com.google.android.exoplayer2.audio.WavUtil;
import defpackage.C0491;
import f0.C2308j;
import f0.C2318u;
import f0.S;
import f0.d0;
import java.util.ArrayList;
import java.util.List;
import p2.C3132a;
import p2.g;
import r2.C3215e;
import r2.g;
import s0.C3290b;
import s0.C3299k;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public final class d extends AbstractC1414c {

    public class a implements j {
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
            return 3;
        }
    }

    @Override // c1.AbstractC1414c, c1.l
    public final ArrayList a() {
        g.a slowQualityItemBuilder;
        ArrayList arrayList = new ArrayList();
        boolean zT = Z.a.f().T();
        boolean zO = Z.a.f().O();
        j jVarF = f();
        boolean z4 = false;
        boolean z7 = zO && C3290b.U() && jVarF.e();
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
            C0594m2.o(flashItemBuilder, flashItemBuilder, arrayList);
        }
        if (!zT) {
            g.a menuIndicatorItemBuilder = TopConfigItemUtil.INSTANCE.getMenuIndicatorItemBuilder();
            C0594m2.o(menuIndicatorItemBuilder, menuIndicatorItemBuilder, arrayList);
        }
        boolean z10 = C3593b.f29847h;
        C3593b.C0436b.f29857a.T0();
        if (!zO || zT || com.android.camera.data.data.j.S()) {
            if (com.android.camera.data.data.j.S()) {
                slowQualityItemBuilder = TopBarUtils.getSlowQualityItemBuilder();
            }
            return arrayList;
        }
        slowQualityItemBuilder = TopBarUtils.getVideoQualityBuilder();
        C0594m2.o(slowQualityItemBuilder, slowQualityItemBuilder, arrayList);
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003b  */
    @Override // c1.AbstractC1414c, c1.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C1055f c() {
        int i10 = 193;
        if (Z.a.f().T()) {
            l1 l1VarA = l1.a();
            if (l1VarA != null && l1VarA.li()) {
                i10 = 192;
            }
        } else {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            if (C3593b.G() && C3299k.b()) {
                if (Z.a.f().O()) {
                    i10 = 203;
                }
            } else if (v.T()) {
            }
        }
        boolean z7 = C3593b.f29847h;
        C3593b.C0436b.f29857a.S0();
        return new C1055f(this.f11612g.u(), this.f11612g.f(), this.f11612g.o(f()), this.f11612g.g(i10));
    }

    @Override // c1.AbstractC1414c, c1.l
    public final SparseArray<List<Integer>> d() {
        super.d();
        if (Z.a.f().M()) {
            m(22, WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE, 4083);
        } else {
            m(22, WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE);
        }
        return this.b;
    }

    @Override // c1.AbstractC1414c, c1.l
    public final ArrayList e() {
        ArrayList arrayList = new ArrayList();
        W0 w0A = Z.a.a();
        boolean zT = Z.a.f().T();
        int iZ = Z.a.f().z();
        boolean zO = Z.a.f().O();
        if (((F) w0A.v(F.class)).u() && zO) {
            g.a hdrItemBuilder = TopConfigItemUtil.INSTANCE.getHdrItemBuilder();
            C0594m2.o(hdrItemBuilder, hdrItemBuilder, arrayList);
        }
        if (iZ == 0) {
            if (((Boolean) this.f11610c.f11623g.get()).booleanValue() && !zT) {
                g.a newMacroModeItemBuilder = TopConfigItemUtil.INSTANCE.getNewMacroModeItemBuilder();
                C0594m2.o(newMacroModeItemBuilder, newMacroModeItemBuilder, arrayList);
            }
            if (((U) w0A.v(U.class)).n() && !zT) {
                g.a ratioItemBuilder = TopConfigItemUtil.INSTANCE.getRatioItemBuilder();
                C0594m2.o(ratioItemBuilder, ratioItemBuilder, arrayList);
            }
            if (!((S) Z.a.i().v(S.class)).isEmpty() && !zT) {
                g.a loficItemBuilder = TopConfigItemUtil.INSTANCE.getLoficItemBuilder();
                C0594m2.o(loficItemBuilder, loficItemBuilder, arrayList);
            }
            if (zO) {
                C3593b c3593b = C3593b.C0436b.f29857a;
                if (c3593b.e.z4() && !zT) {
                    androidx.constraintlayout.core.a.h(c3593b.Q0() ? C3215e.f() : C3215e.e(), arrayList);
                }
            }
            if (zO && ((C2308j) Z.a.i().v(C2308j.class)).f21858e0 && !zT) {
                androidx.constraintlayout.core.a.h(C3215e.a(), arrayList);
            }
        } else if (iZ == 1 && ((U) w0A.v(U.class)).n() && !zT) {
            g.a ratioItemBuilder2 = TopConfigItemUtil.INSTANCE.getRatioItemBuilder();
            C0594m2.o(ratioItemBuilder2, ratioItemBuilder2, arrayList);
        }
        boolean z4 = C3593b.f29847h;
        C3593b c3593b2 = C3593b.C0436b.f29857a;
        if (c3593b2.e.h5()) {
            c3593b2.Q();
        }
        if (c3593b2.P0() && zO && !zT) {
            g.a subtitleItemBuilder = TopConfigItemUtil.INSTANCE.getSubtitleItemBuilder();
            C0594m2.o(subtitleItemBuilder, subtitleItemBuilder, arrayList);
        }
        C0491 c0491 = c3593b2.e;
        if (c0491.K4() && zO && !zT) {
            g.a videoPrompterItemBuilder = TopConfigItemUtil.INSTANCE.getVideoPrompterItemBuilder();
            C0594m2.o(videoPrompterItemBuilder, videoPrompterItemBuilder, arrayList);
        }
        if (((C2318u) Z.a.i().v(C2318u.class)).b && !zT) {
            g.a aVar = new g.a();
            aVar.f27827a = 530;
            aVar.d = new B2(16);
            aVar.e = new com.android.camera.features.mode.street.a(10);
            androidx.constraintlayout.core.a.h(aVar, arrayList);
        }
        if (!c0491.a5() && c0491.X6() && zO && iZ == 0) {
            g.a superNightVideoItemBuilder = TopConfigItemUtil.INSTANCE.getSuperNightVideoItemBuilder();
            C0594m2.o(superNightVideoItemBuilder, superNightVideoItemBuilder, arrayList);
        }
        c0491.getClass();
        c3593b2.h1();
        c3593b2.b1(iZ);
        if (MiThemeCompat.getImpl().getOperationNewTopMenu().supportShine()) {
            g.a beautyItemBuilder = TopConfigItemUtil.INSTANCE.getBeautyItemBuilder();
            C0594m2.o(beautyItemBuilder, beautyItemBuilder, arrayList);
        }
        if (K2.j.l()) {
            g.a settingItemBuilder = TopConfigItemUtil.INSTANCE.getSettingItemBuilder();
            C0594m2.o(settingItemBuilder, settingItemBuilder, arrayList);
        }
        return arrayList;
    }

    @Override // c1.AbstractC1414c, c1.l
    @JacocoIgnore(ignore = false, key = "isSupportSplitInner", type = 0)
    public final j f() {
        if (this.f11613h == null) {
            this.f11613h = new a();
        }
        return this.f11613h;
    }

    @Override // c1.k
    public final int getModuleId() {
        return 162;
    }

    @Override // c1.AbstractC1414c, c1.l
    public final ArrayList<Integer> h() {
        ArrayList<Integer> arrayList = new ArrayList<>();
        arrayList.add(20);
        arrayList.add(21);
        return arrayList;
    }

    @Override // c1.AbstractC1414c, c1.l
    public final List<C3132a> i() {
        ArrayList arrayList = new ArrayList(6);
        if (Z.a.f().I() && Z.a.f().O()) {
            boolean z4 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.e.b6() && !v.T()) {
                arrayList.add(this.f11611f.a());
            }
        }
        d0 d0Var = (d0) Z.a.i().v(d0.class);
        d0Var.getClass();
        boolean zP0 = h.p0(162, null);
        if (h.A0(162)) {
            zP0 = false;
        }
        if (v.T()) {
            zP0 = false;
        }
        if (com.android.camera.data.data.j.K()) {
            zP0 = false;
        }
        if (h.b1()) {
            zP0 = false;
        }
        if ((!zP0 || d0Var.f21806i0 || d0Var.f21817p) ? false : true) {
            g.a aVar = new g.a(5);
            aVar.f27402n = 4;
            aVar.d = R.drawable.ic_vector_manually_indicator;
            aVar.f27395g = R.string.eq9;
            aVar.f27399k = false;
            aVar.f27392a = new c(0);
            arrayList.add(aVar.a());
        }
        if (((d0) Z.a.i().v(d0.class)).P()) {
            arrayList.add(this.f11611f.d(3));
        }
        return arrayList;
    }
}
