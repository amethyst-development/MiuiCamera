package com.android.camera2.compat.theme.custom.mm.top;

import r2.g;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class D implements g.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17319a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.getAiSceneItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.getLiveVideoQualityItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.getVVWorkspaceItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getBackItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getPrivacyWatermarkItemBuilder():r2.g$a] */
    public /* synthetic */ D(int i10) {
        this.f17319a = i10;
    }

    @Override // r2.g.c
    public final r2.h updateResource(int i10) {
        switch (this.f17319a) {
            case 0:
                return TopBarUtils.lambda$getVVWorkspaceItemBuilder$124(i10);
            case 1:
                return TopBarUtils.lambda$getLiveVideoQualityItemBuilder$126(i10);
            case 2:
                return TopBarUtils.lambda$getAiSceneItemBuilder$19(i10);
            case 3:
                return TopConfigItemUtil.getBackItemBuilder$lambda$107(i10);
            default:
                return TopConfigItemUtil.getPrivacyWatermarkItemBuilder$lambda$292(i10);
        }
    }
}
