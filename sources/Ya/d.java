package Ya;

import V1.v;
import V3.B;
import V3.InterfaceC1065d0;
import android.view.View;
import com.android.camera2.compat.theme.custom.mm.top.TopBarUtils;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class d implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10297a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.getAiSceneItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.getCloseObjectFocusItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.getVVWorkspaceItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getAiAudioZoomItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getBackItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getMultiCamReselectItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getPrivacyWatermarkItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getRawItemBuilder():r2.g$a, p2.i.b(boolean):p2.g] */
    public /* synthetic */ d(int i10) {
        this.f10297a = i10;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f10297a) {
            case 0:
                B.impl().ifPresent(new Vc.a(3));
                break;
            case 1:
                InterfaceC1065d0.impl().ifPresent(new Qc.c(12));
                break;
            case 2:
                TopBarUtils.lambda$getVVWorkspaceItemBuilder$125(view);
                break;
            case 3:
                TopBarUtils.lambda$getCloseObjectFocusItemBuilder$97(view);
                break;
            case 4:
                TopBarUtils.lambda$getAiSceneItemBuilder$20(view);
                break;
            case 5:
                TopConfigItemUtil.getMultiCamReselectItemBuilder$lambda$291(view);
                break;
            case 6:
                TopConfigItemUtil.getBackItemBuilder$lambda$108(view);
                break;
            case 7:
                TopConfigItemUtil.getAiAudioZoomItemBuilder$lambda$59(view);
                break;
            case 8:
                TopConfigItemUtil.getRawItemBuilder$lambda$340(view);
                break;
            case 9:
                TopConfigItemUtil.getPrivacyWatermarkItemBuilder$lambda$295(view);
                break;
            default:
                B.impl().ifPresent(new v(9));
                break;
        }
    }
}
