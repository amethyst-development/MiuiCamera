package com.android.camera2.compat.theme.custom.mm.top;

import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class X implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17368a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.getMasterFilterItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getApertureItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getFriendModeItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getLoficItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getShineItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getVideoQualityItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getWatermarkItemBuilder():r2.g$a] */
    public /* synthetic */ X(int i10) {
        this.f17368a = i10;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f17368a) {
            case 0:
                TopBarUtils.lambda$getMasterFilterItemBuilder$24(view);
                break;
            case 1:
                TopConfigItemUtil.getWatermarkItemBuilder$lambda$499(view);
                break;
            case 2:
                TopConfigItemUtil.getShineItemBuilder$lambda$349(view);
                break;
            case 3:
                TopConfigItemUtil.getVideoQualityItemBuilder$lambda$497(view);
                break;
            case 4:
                TopConfigItemUtil.getFriendModeItemBuilder$lambda$178(view);
                break;
            case 5:
                TopConfigItemUtil.getApertureItemBuilder$lambda$83(view);
                break;
            default:
                TopConfigItemUtil.getLoficItemBuilder$lambda$284(view);
                break;
        }
    }
}
