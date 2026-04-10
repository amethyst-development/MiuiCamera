package com.xiaomi.mimoji.common.module;

import A.C0542c0;
import A.C0594m2;
import F1.k;
import Tc.v;
import V1.C;
import V1.C1055f;
import V1.F;
import V1.G;
import V1.n;
import android.app.Activity;
import android.graphics.Rect;
import android.util.SparseArray;
import androidx.core.view.GravityCompat;
import b0.D;
import b0.U;
import c1.AbstractC1414c;
import c1.j;
import com.android.camera.R;
import com.android.camera.fragment.top.ViewOnClickListenerC1516c;
import com.android.camera.jacoco.JacocoForceIgnore;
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
import s0.C3290b;
import w7.C3593b;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends AbstractC1414c {

    public class a implements j {
        public C0278a b;

        /* JADX INFO: renamed from: com.xiaomi.mimoji.common.module.e$a$a, reason: collision with other inner class name */
        public class C0278a implements Q3.a {
            @Override // Q3.a
            public final Rect overlayRect(int i10, Rect rect) {
                return ((v) Z.a.d().a(v.class)).f8610k == 2 ? C3290b.q(4, false) : rect;
            }
        }

        @Override // c1.j
        public final Q3.a f(Activity activity) {
            if (this.b == null) {
                this.b = new C0278a();
            }
            return this.b;
        }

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
        if (((D) Z.a.a().v(D.class)).G()) {
            g.a flashItemBuilder = TopConfigItemUtil.INSTANCE.getFlashItemBuilder();
            flashItemBuilder.b = GravityCompat.START;
            androidx.constraintlayout.core.a.h(flashItemBuilder, arrayList);
        }
        g.a menuIndicatorItemBuilder = TopConfigItemUtil.INSTANCE.getMenuIndicatorItemBuilder();
        C0594m2.o(menuIndicatorItemBuilder, menuIndicatorItemBuilder, arrayList);
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.e.getClass();
        return arrayList;
    }

    @Override // c1.AbstractC1414c, c1.l
    public final C1055f c() {
        int i10 = ((v) Z.a.d().a(v.class)).f8610k == 2 ? 192 : 194;
        n.a aVar = new n.a();
        aVar.b = i10;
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
        if (K2.j.l()) {
            g.a settingItemBuilder = TopConfigItemUtil.INSTANCE.getSettingItemBuilder();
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
    @JacocoForceIgnore
    public final int getModuleId() {
        return 203;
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
        aVar2.f27392a = new H1.g(this, i10);
        arrayList.add(aVar2.a());
        if (vVar.f()) {
            return arrayList;
        }
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (c3593b.E0()) {
            g.a aVar3 = new g.a(16);
            aVar3.f27403o = new d(this, arrayList, 0);
            aVar3.d = R.drawable.ic_vector_mimoji_change_timbre_cv;
            aVar3.f27395g = R.string.esy;
            aVar3.f27398j = vVar.a(3) != null;
            aVar3.f27392a = new ViewOnClickListenerC1516c(this, 1);
            arrayList.add(aVar3.a());
        }
        if (c3593b.E0() && TtmlNode.TAG_HEAD.equals(str)) {
            MimojiItem mimojiItemA = vVar.a(4);
            boolean z7 = (mimojiItemA == null || ((MimojiFilterItem) mimojiItemA).f19366a == -1) ? false : true;
            g.a aVar4 = new g.a(33);
            aVar4.f27402n = 3;
            aVar4.f27398j = z7;
            aVar4.d = R.drawable.ic_filter_input_mm;
            aVar4.f27395g = R.string.erk;
            aVar4.f27392a = new X1.f(this, 2);
            arrayList.add(aVar4.a());
        }
        if (!c3593b.E0()) {
            g.a aVar5 = new g.a(16);
            aVar5.f27402n = 1;
            aVar5.d = R.drawable.ic_vector_mimoji_change_timbre_cv;
            aVar5.f27395g = R.string.esy;
            aVar5.f27398j = vVar.a(3) != null;
            aVar5.f27392a = new ViewOnClickListenerC1516c(this, 1);
            arrayList.add(aVar5.a());
        } else if (o()) {
            g.a aVar6 = new g.a(9);
            aVar6.f27402n = 1;
            aVar6.d = R.drawable.ic_vector_mimoji_change_bg_cv;
            aVar6.f27395g = R.string.est;
            aVar6.f27398j = vVar.a(2) != null;
            aVar6.f27392a = new k(this, 5);
            arrayList.add(aVar6.a());
        }
        if (o() && TtmlNode.TAG_BODY.equals(str)) {
            g.a aVar7 = new g.a(21);
            aVar7.f27402n = 2;
            aVar7.d = R.drawable.ic_mimoji_split_screen_cv;
            aVar7.f27395g = R.string.esx;
            aVar7.f27398j = vVar.f8616q;
            aVar7.f27392a = new X1.g(this, 3);
            arrayList.add(aVar7.a());
        }
        return arrayList;
    }
}
