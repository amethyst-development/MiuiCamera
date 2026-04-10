package com.android.camera2.compat.theme.custom.mm.top;

import r2.g;

/* JADX INFO: renamed from: com.android.camera2.compat.theme.custom.mm.top.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1636u implements g.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17459a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.getMenuIndicatorItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.getParameterDescriptionTip():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.getSwitchGalleryPreviewItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.getVideoQualityBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getAiAudioZoomItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getMultiCamReselectItemBuilder():r2.g$a] */
    public /* synthetic */ C1636u(int i10) {
        this.f17459a = i10;
    }

    @Override // r2.g.c
    public final r2.h updateResource(int i10) {
        switch (this.f17459a) {
            case 0:
                return TopBarUtils.lambda$getMenuIndicatorItemBuilder$59(i10);
            case 1:
                return TopBarUtils.lambda$getSwitchGalleryPreviewItemBuilder$5(i10);
            case 2:
                return TopBarUtils.lambda$getParameterDescriptionTip$136(i10);
            case 3:
                return TopBarUtils.lambda$getVideoQualityBuilder$70(i10);
            case 4:
                return TopConfigItemUtil.getMultiCamReselectItemBuilder$lambda$288(i10);
            default:
                return TopConfigItemUtil.getAiAudioZoomItemBuilder$lambda$54(i10);
        }
    }
}
