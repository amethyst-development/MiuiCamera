package com.android.camera2.compat.theme.custom.mm.top;

import r2.g;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class Y implements g.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17370a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.getEisItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getAiAudioTrackItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getBeautyModeItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getCarPanningCaptureItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getCineMasterPopupItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getPortraitRepairItemBuilder():r2.g$a] */
    public /* synthetic */ Y(int i10) {
        this.f17370a = i10;
    }

    @Override // r2.g.c
    public final r2.h updateResource(int i10) {
        switch (this.f17370a) {
            case 0:
                return TopBarUtils.lambda$getEisItemBuilder$75(i10);
            case 1:
                return TopConfigItemUtil.getCineMasterPopupItemBuilder$lambda$121(i10);
            case 2:
                return TopConfigItemUtil.getAiAudioTrackItemBuilder$lambda$48(i10);
            case 3:
                return TopConfigItemUtil.getPortraitRepairItemBuilder$lambda$302(i10);
            case 4:
                return TopConfigItemUtil.getBeautyModeItemBuilder$lambda$96(i10);
            default:
                return TopConfigItemUtil.getCarPanningCaptureItemBuilder$lambda$111(i10);
        }
    }
}
