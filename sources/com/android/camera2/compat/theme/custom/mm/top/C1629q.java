package com.android.camera2.compat.theme.custom.mm.top;

import r2.g;

/* JADX INFO: renamed from: com.android.camera2.compat.theme.custom.mm.top.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1629q implements g.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17448a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.getPortraitRepairItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.getTimerBurstBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getAiSceneItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getBlankItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getInvalidItemBuilder():r2.g$a] */
    public /* synthetic */ C1629q(int i10) {
        this.f17448a = i10;
    }

    @Override // r2.g.c
    public final r2.h updateResource(int i10) {
        switch (this.f17448a) {
            case 0:
                return TopBarUtils.lambda$getPortraitRepairItemBuilder$120(i10);
            case 1:
                return TopBarUtils.lambda$getTimerBurstBuilder$61(i10);
            case 2:
                return TopConfigItemUtil.getBlankItemBuilder$lambda$106(i10);
            case 3:
                return TopConfigItemUtil.getAiSceneItemBuilder$lambda$64(i10);
            default:
                return TopConfigItemUtil.getInvalidItemBuilder$lambda$197(i10);
        }
    }
}
