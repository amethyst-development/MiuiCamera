package com.xiaomi.mimoji.common.module;

import A.C0542c0;
import A.C0594m2;
import Tc.v;
import V1.C;
import V1.C1055f;
import V1.F;
import V1.G;
import V1.n;
import android.util.SparseArray;
import androidx.core.view.GravityCompat;
import b0.D;
import b0.U;
import c1.AbstractC1414c;
import c1.j;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera2.compat.theme.MiThemeCompat;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.xiaomi.mimoji.common.bean.AvatarItem;
import com.xiaomi.mimoji.common.bean.MimojiFilterItem;
import com.xiaomi.mimoji.common.bean.MimojiItem;
import java.util.ArrayList;
import java.util.List;
import p2.C3132a;
import p2.d;
import p2.g;
import r2.g;
import w7.C3593b;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends AbstractC1414c {

    /* JADX INFO: renamed from: com.xiaomi.mimoji.common.module.a$a, reason: collision with other inner class name */
    public class C0277a implements j {
        @Override // c1.j
        public final int g() {
            return 1;
        }
    }

    public static boolean o() {
        MimojiItem mimojiItemA = ((v) Z.a.d().a(v.class)).a(1);
        if (mimojiItemA == null) {
            return false;
        }
        AvatarItem avatarItem = (AvatarItem) mimojiItemA;
        if (!"close_state".equals(avatarItem.f19358j) && !avatarItem.f19362n) {
            if (Z.a.f().K()) {
                return true;
            }
            boolean z4 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.E0()) {
                return true;
            }
        }
        return false;
    }

    @Override // c1.AbstractC1414c, c1.l
    public final ArrayList a() {
        ArrayList arrayList = new ArrayList();
        boolean zT = Z.a.f().T();
        if (((D) Z.a.a().v(D.class)).G()) {
            if (zT) {
                g.a flashItemBuilder = TopConfigItemUtil.INSTANCE.getFlashItemBuilder();
                flashItemBuilder.b = GravityCompat.START;
                androidx.constraintlayout.core.a.h(flashItemBuilder, arrayList);
            } else {
                g.a flashItemBuilder2 = TopConfigItemUtil.INSTANCE.getFlashItemBuilder();
                flashItemBuilder2.b = GravityCompat.START;
                androidx.constraintlayout.core.a.h(flashItemBuilder2, arrayList);
            }
        }
        g.a menuIndicatorItemBuilder = TopConfigItemUtil.INSTANCE.getMenuIndicatorItemBuilder();
        C0594m2.o(menuIndicatorItemBuilder, menuIndicatorItemBuilder, arrayList);
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.e.getClass();
        return arrayList;
    }

    @Override // c1.AbstractC1414c, c1.l
    public final C1055f c() {
        n.a aVar = new n.a();
        aVar.b = 195;
        aVar.d = true;
        n nVarA = aVar.a();
        G.a aVar2 = new G.a();
        aVar2.f8923a = 1;
        G gA = aVar2.a();
        F f10 = C0542c0.f();
        C.a aVar3 = new C.a();
        aVar3.b = 193;
        return new C1055f(gA, f10, aVar3.a(), nVarA);
    }

    @Override // c1.AbstractC1414c, c1.l
    public final SparseArray<List<Integer>> d() {
        super.d();
        m(21, 1048562);
        m(8, 65523);
        return this.b;
    }

    @Override // c1.AbstractC1414c, c1.l
    public final ArrayList e() {
        ArrayList arrayList = new ArrayList();
        if (((U) Z.a.a().v(U.class)).n()) {
            g.a ratioItemBuilder = TopConfigItemUtil.INSTANCE.getRatioItemBuilder();
            C0594m2.o(ratioItemBuilder, ratioItemBuilder, arrayList);
        }
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.e.getClass();
        TopConfigItemUtil topConfigItemUtil = TopConfigItemUtil.INSTANCE;
        g.a watermarkItemBuilder = topConfigItemUtil.getWatermarkItemBuilder();
        watermarkItemBuilder.getClass();
        arrayList.add(new r2.g(watermarkItemBuilder));
        if (MiThemeCompat.getImpl().getOperationNewTopMenu().isSettingEntranceInMenu()) {
            g.a settingItemBuilder = topConfigItemUtil.getSettingItemBuilder();
            C0594m2.o(settingItemBuilder, settingItemBuilder, arrayList);
        }
        return arrayList;
    }

    @Override // c1.AbstractC1414c, c1.l
    public final j f() {
        if (this.f11613h == null) {
            this.f11613h = new C0277a();
        }
        return this.f11613h;
    }

    @Override // c1.k
    @JacocoForceIgnore
    public final int getModuleId() {
        return 184;
    }

    @Override // c1.AbstractC1414c, c1.l
    public final List<C3132a> i() {
        int i10 = 5;
        ArrayList arrayList = new ArrayList(6);
        v vVar = (v) Z.a.d().a(v.class);
        String str = vVar.f8617r;
        AvatarItem avatarItem = (AvatarItem) vVar.a(1);
        String str2 = avatarItem == null ? "close_state" : avatarItem.f19358j;
        d.a aVar = new d.a(3);
        aVar.f27412s = R.layout.ec_;
        arrayList.add(new p2.d(aVar));
        g.a aVar2 = new g.a(8);
        aVar2.f27402n = 0;
        aVar2.d = R.drawable.ic_vector_live_sticker_cv;
        aVar2.f27395g = R.string.esw;
        aVar2.f27398j = ("add_state".equals(str2) || "close_state".equals(str2)) ? false : true;
        aVar2.f27392a = new R1.a(this, 5);
        arrayList.add(aVar2.a());
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.E0() && TtmlNode.TAG_HEAD.equals(str)) {
            MimojiItem mimojiItemA = vVar.a(4);
            boolean z7 = (mimojiItemA == null || ((MimojiFilterItem) mimojiItemA).f19366a == -1) ? false : true;
            g.a aVar3 = new g.a(33);
            aVar3.f27402n = 3;
            aVar3.f27398j = z7;
            aVar3.d = R.drawable.ic_filter_input_mm;
            aVar3.f27395g = R.string.erk;
            aVar3.f27392a = new L2.a(this, 4);
            arrayList.add(aVar3.a());
        }
        if (o()) {
            g.a aVar4 = new g.a(9);
            aVar4.f27402n = 1;
            aVar4.d = R.drawable.ic_vector_mimoji_change_bg_cv;
            aVar4.f27395g = R.string.est;
            aVar4.f27398j = vVar.a(2) != null;
            aVar4.f27392a = new N2.a(this, 4);
            arrayList.add(aVar4.a());
        }
        if (o() && TtmlNode.TAG_BODY.equals(str)) {
            g.a aVar5 = new g.a(21);
            aVar5.f27402n = 2;
            aVar5.d = R.drawable.ic_mimoji_split_screen_cv;
            aVar5.f27395g = R.string.esx;
            aVar5.f27398j = vVar.f8616q;
            aVar5.f27392a = new K2.a(this, i10);
            arrayList.add(aVar5.a());
        }
        return arrayList;
    }
}
