package com.android.camera2.compat.theme.custom.mm.top;

import r2.g;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class W implements g.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17366a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.getMasterFilterItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getFriendModeItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getWatermarkItemBuilder():r2.g$a] */
    public /* synthetic */ W(int i10) {
        this.f17366a = i10;
    }

    @Override // r2.g.c
    public final r2.h updateResource(int i10) {
        switch (this.f17366a) {
            case 0:
                return TopBarUtils.lambda$getMasterFilterItemBuilder$23(i10);
            case 1:
                return TopConfigItemUtil.getWatermarkItemBuilder$lambda$498(i10);
            default:
                return TopConfigItemUtil.getFriendModeItemBuilder$lambda$177(i10);
        }
    }
}
