package K1;

import A.H;
import V3.B;
import a2.i;
import android.view.View;
import com.android.camera.features.mode.capture.A;
import com.android.camera2.compat.theme.custom.mm.top.TopBarUtils;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4210a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.getPortraitRepairItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getAiDetectItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getDolbyVisionItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getSuperNightVideoItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getUltraPixelItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getUltraPixelXXXItemBuilder():r2.g$a, p2.i.c(int):p2.c] */
    public /* synthetic */ b(int i10) {
        this.f4210a = i10;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f4210a) {
            case 0:
                B.impl().ifPresent(new H(21));
                break;
            case 1:
                B.impl().ifPresent(new i(26));
                break;
            case 2:
                TopBarUtils.lambda$getPortraitRepairItemBuilder$121(view);
                break;
            case 3:
                TopConfigItemUtil.getSuperNightVideoItemBuilder$lambda$391(view);
                break;
            case 4:
                A.b();
                break;
            case 5:
                TopConfigItemUtil.getUltraPixelXXXItemBuilder$lambda$449(view);
                break;
            case 6:
                TopConfigItemUtil.getUltraPixelItemBuilder$lambda$431(view);
                break;
            case 7:
                TopConfigItemUtil.getDolbyVisionItemBuilder$lambda$158(view);
                break;
            default:
                H1.c.a();
                break;
        }
    }
}
