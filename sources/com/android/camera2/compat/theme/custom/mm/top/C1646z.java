package com.android.camera2.compat.theme.custom.mm.top;

import r2.g;

/* JADX INFO: renamed from: com.android.camera2.compat.theme.custom.mm.top.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1646z implements g.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17473a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.getCineMasterItemBuilder(int):r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.getFlashItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.getFlipSwitchItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.getMultiCamReselectItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getAiAudioSingleItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getCvTypeItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getRatioItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getVideoQualityItemBuilder():r2.g$a] */
    public /* synthetic */ C1646z(int i10) {
        this.f17473a = i10;
    }

    @Override // r2.g.c
    public final r2.h updateResource(int i10) {
        switch (this.f17473a) {
            case 0:
                return TopBarUtils.lambda$getCineMasterItemBuilder$112(i10);
            case 1:
                return TopBarUtils.lambda$getFlipSwitchItemBuilder$132(i10);
            case 2:
                return TopBarUtils.lambda$getMultiCamReselectItemBuilder$117(i10);
            case 3:
                return TopBarUtils.lambda$getFlashItemBuilder$10(i10);
            case 4:
                return TopConfigItemUtil.getRatioItemBuilder$lambda$310(i10);
            case 5:
                return TopConfigItemUtil.getVideoQualityItemBuilder$lambda$482(i10);
            case 6:
                return TopConfigItemUtil.getCvTypeItemBuilder$lambda$141(i10);
            default:
                return TopConfigItemUtil.getAiAudioSingleItemBuilder$lambda$38(i10);
        }
    }
}
