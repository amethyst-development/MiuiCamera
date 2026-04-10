package F1;

import V3.InterfaceC1065d0;
import V3.InterfaceC1108z0;
import V3.e1;
import com.android.camera2.compat.theme.common.MiThemeOperationNewTopMenu;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import f0.d0;

/* JADX INFO: renamed from: F1.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0863b implements lf.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2600a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [Ag.c.z():void, com.android.camera.guide.DualScreenManager.k(android.app.Activity, androidx.fragment.app.FragmentManager, boolean):void, com.android.camera2.compat.theme.common.MiThemeOperationNewTopMenu.getClickListener$lambda$11(int, android.view.View):void, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getApertureItemBuilder$lambda$83$lambda$81$lambda$77(java.lang.String, V3.c1):We.s, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getBeautyItemBuilder$lambda$95(android.view.View):void] */
    public /* synthetic */ C0863b(int i10) {
        this.f2600a = i10;
    }

    @Override // lf.l
    public final Object invoke(Object obj) {
        switch (this.f2600a) {
            case 0:
                InterfaceC1108z0 it = (InterfaceC1108z0) obj;
                kotlin.jvm.internal.l.f(it, "it");
                it.t6();
                return We.s.f9920a;
            case 1:
                InterfaceC1065d0 p10 = (InterfaceC1065d0) obj;
                kotlin.jvm.internal.l.f(p10, "p");
                p10.U3(7, 251, 2);
                return We.s.f9920a;
            case 2:
                return MiThemeOperationNewTopMenu.getClickListener$lambda$11$lambda$2((V3.B) obj);
            case 3:
                return TopConfigItemUtil.getApertureItemBuilder$lambda$83$lambda$81$lambda$77$lambda$75((e1) obj);
            case 4:
                return TopConfigItemUtil.getBeautyItemBuilder$lambda$95$lambda$93((d0) obj);
            default:
                d3.m obj2 = (d3.m) obj;
                kotlin.jvm.internal.l.f(obj2, "obj");
                obj2.bh();
                return We.s.f9920a;
        }
    }
}
