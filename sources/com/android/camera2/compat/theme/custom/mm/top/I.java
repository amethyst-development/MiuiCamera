package com.android.camera2.compat.theme.custom.mm.top;

import r2.g;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class I implements g.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17331a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.getAiDetectItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.getMotionDetectionItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getApertureItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getShineItemBuilder():r2.g$a] */
    public /* synthetic */ I(int i10) {
        this.f17331a = i10;
    }

    @Override // r2.g.c
    public final r2.h updateResource(int i10) {
        switch (this.f17331a) {
            case 0:
                return TopBarUtils.lambda$getAiDetectItemBuilder$130(i10);
            case 1:
                return TopBarUtils.lambda$getMotionDetectionItemBuilder$28(i10);
            case 2:
                return TopConfigItemUtil.getShineItemBuilder$lambda$344(i10);
            default:
                return TopConfigItemUtil.getApertureItemBuilder$lambda$68(i10);
        }
    }
}
