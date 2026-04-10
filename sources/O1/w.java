package O1;

import V3.InterfaceC1065d0;
import android.view.View;
import com.android.camera2.compat.theme.custom.mm.top.TopBarUtils;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class w implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5961a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera.features.mode.street.ui.FragmentStreet.updateView(android.view.View, android.os.Bundle):void, com.android.camera.fragment.bottom.FragmentBottomPopupTips.ib(int, boolean, boolean, java.lang.Object[]):void, com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.getFlipItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getAiSceneItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getBeautyItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getHdrItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getTimerBurstItemBuilder():r2.g$a] */
    public /* synthetic */ w(int i10) {
        this.f5961a = i10;
    }

    private final void a(View view) {
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f5961a) {
            case 0:
                break;
            case 1:
                InterfaceC1065d0.impl().ifPresent(new com.android.camera.features.mode.capture.f(27));
                ua.c.a("ocr_recognition");
                break;
            case 2:
                TopBarUtils.lambda$getFlipItemBuilder$135(view);
                break;
            case 3:
                TopConfigItemUtil.getHdrItemBuilder$lambda$196(view);
                break;
            case 4:
                TopConfigItemUtil.getAiSceneItemBuilder$lambda$65(view);
                break;
            case 5:
                TopConfigItemUtil.getBeautyItemBuilder$lambda$90(view);
                break;
            default:
                TopConfigItemUtil.getTimerBurstItemBuilder$lambda$417(view);
                break;
        }
    }
}
