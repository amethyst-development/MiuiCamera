package F1;

import A.C0594m2;
import android.util.SparseArray;
import androidx.core.view.GravityCompat;
import b0.C1329w;
import b0.W0;
import c1.AbstractC1414c;
import com.android.camera2.compat.theme.MiThemeCompat;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import f0.C2290C;
import java.util.ArrayList;
import java.util.List;
import p2.C3132a;
import r2.g;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public final class v extends AbstractC1414c {

    public class a implements c1.j {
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
        public final int h() {
            return 2;
        }
    }

    @Override // c1.AbstractC1414c, c1.l
    public final ArrayList a() {
        ArrayList arrayList = new ArrayList();
        if (((b0.D) Z.a.a().v(b0.D.class)).G()) {
            g.a flashItemBuilder = TopConfigItemUtil.INSTANCE.getFlashItemBuilder();
            flashItemBuilder.b = GravityCompat.START;
            androidx.constraintlayout.core.a.h(flashItemBuilder, arrayList);
        }
        g.a menuIndicatorItemBuilder = TopConfigItemUtil.INSTANCE.getMenuIndicatorItemBuilder();
        C0594m2.o(menuIndicatorItemBuilder, menuIndicatorItemBuilder, arrayList);
        return arrayList;
    }

    @Override // c1.AbstractC1414c, c1.l
    public final SparseArray<List<Integer>> d() {
        super.d();
        return this.b;
    }

    @Override // c1.AbstractC1414c, c1.l
    public final ArrayList e() {
        ArrayList arrayList = new ArrayList();
        W0 w0A = Z.a.a();
        if (((b0.F) w0A.v(b0.F.class)).u()) {
            g.a hdrItemBuilder = TopConfigItemUtil.INSTANCE.getHdrItemBuilder();
            C0594m2.o(hdrItemBuilder, hdrItemBuilder, arrayList);
        }
        if (!((C1329w) w0A.v(C1329w.class)).isEmpty()) {
            boolean z4 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.e.c3()) {
                g.a cvTypeItemBuilder = TopConfigItemUtil.INSTANCE.getCvTypeItemBuilder();
                C0594m2.o(cvTypeItemBuilder, cvTypeItemBuilder, arrayList);
            }
        }
        TopConfigItemUtil topConfigItemUtil = TopConfigItemUtil.INSTANCE;
        g.a timerItemBuilder = topConfigItemUtil.getTimerItemBuilder();
        timerItemBuilder.getClass();
        arrayList.add(new r2.g(timerItemBuilder));
        if (MiThemeCompat.getImpl().getOperationNewTopMenu().isSettingEntranceInMenu()) {
            g.a settingItemBuilder = topConfigItemUtil.getSettingItemBuilder();
            C0594m2.o(settingItemBuilder, settingItemBuilder, arrayList);
        }
        return arrayList;
    }

    @Override // c1.AbstractC1414c, c1.l
    public final c1.j f() {
        return new a();
    }

    @Override // c1.k
    public final int getModuleId() {
        return 228;
    }

    @Override // c1.AbstractC1414c, c1.l
    public final ArrayList<Integer> h() {
        ArrayList<Integer> arrayList = new ArrayList<>();
        arrayList.add(4);
        return arrayList;
    }

    @Override // c1.AbstractC1414c, c1.l
    public final List<C3132a> i() {
        ArrayList arrayList = new ArrayList(6);
        if (Z.a.f().I() && ((C2290C) Z.a.i().v(C2290C.class)).f21750f) {
            boolean z4 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.e.b6()) {
                arrayList.add(this.f11611f.a());
            }
        }
        arrayList.add(this.f11611f.d(3));
        return arrayList;
    }
}
