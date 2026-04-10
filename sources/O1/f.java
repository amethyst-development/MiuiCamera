package O1;

import V3.InterfaceC1065d0;
import V3.j1;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import f0.C2311m;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f implements lf.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5938a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getCarPanningCaptureItemBuilder$lambda$118(android.view.View):void, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getMasterFilterItemBuilder$lambda$224(android.view.View):void] */
    public /* synthetic */ f(int i10) {
        this.f5938a = i10;
    }

    @Override // lf.l
    public final Object invoke(Object obj) {
        switch (this.f5938a) {
            case 0:
                j1 it = (j1) obj;
                kotlin.jvm.internal.l.f(it, "it");
                it.H0(1);
                return We.s.f9920a;
            case 1:
                return TopConfigItemUtil.getMasterFilterItemBuilder$lambda$224$lambda$222((V3.B) obj);
            case 2:
                return TopConfigItemUtil.getCarPanningCaptureItemBuilder$lambda$118$lambda$116((C2311m) obj);
            default:
                InterfaceC1065d0 p10 = (InterfaceC1065d0) obj;
                kotlin.jvm.internal.l.f(p10, "p");
                o3.o oVar = new o3.o();
                oVar.d(8, 181, 3);
                oVar.f27103c = new o3.x();
                p10.Bd(oVar);
                return We.s.f9920a;
        }
    }
}
