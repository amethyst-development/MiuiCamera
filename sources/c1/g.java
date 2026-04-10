package c1;

import V3.B;
import V3.InterfaceC1108z0;
import android.view.View;
import com.android.camera.R;
import com.android.camera.module.L;
import com.android.camera2.compat.theme.custom.mm.top.TopBarUtils;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class g implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11617a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera.fragment.bottom.FragmentBottomPopupTips.ib(int, boolean, boolean, java.lang.Object[]):void, com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.getCloseItemBuilder(int):r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.getUltraPixelItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getConfigEquipStreetItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getHdrItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getSlowMotionQualityItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getTiltItemBuilder():r2.g$a, t2.i.onCreate(android.os.Bundle):void] */
    public /* synthetic */ g(int i10) {
        this.f11617a = i10;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f11617a) {
            case 0:
                Z.a.i().f21950q = L.f15593a;
                Z.a.f().f21569n = Float.valueOf(1.0f);
                InterfaceC1108z0 interfaceC1108z0A = InterfaceC1108z0.a();
                if (interfaceC1108z0A != null) {
                    interfaceC1108z0A.ub(186, view.getResources().getString(R.string.eyp));
                }
                Ib.i iVar = new Ib.i();
                iVar.f3746a = "key_common_tips";
                Ib.g gVar = new Ib.g();
                gVar.f3742a = new LinkedHashMap();
                gVar.b = new LinkedHashMap();
                gVar.e = new LinkedHashMap();
                iVar.b = gVar;
                iVar.a(new Lb.a("attr_asd_detect_tip", "ai_goto_doc"));
                iVar.d();
                break;
            case 1:
                B.impl().ifPresent(new a2.e(7));
                break;
            case 2:
                TopBarUtils.lambda$getCloseItemBuilder$123(view);
                break;
            case 3:
                TopBarUtils.lambda$getUltraPixelItemBuilder$105(view);
                break;
            case 4:
                TopConfigItemUtil.getSlowMotionQualityItemBuilder$lambda$365(view);
                break;
            case 5:
                TopConfigItemUtil.getHdrItemBuilder$lambda$188(view);
                break;
            case 6:
                TopConfigItemUtil.getConfigEquipStreetItemBuilder$lambda$134(view);
                break;
            case 7:
                TopConfigItemUtil.getTiltItemBuilder$lambda$399(view);
                break;
            case 8:
                B bA = B.a();
                if (bA != null) {
                    bA.t8();
                }
                break;
            default:
                F0.g.c().d();
                break;
        }
    }
}
