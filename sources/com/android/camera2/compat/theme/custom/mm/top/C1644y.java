package com.android.camera2.compat.theme.custom.mm.top;

import r2.g;

/* JADX INFO: renamed from: com.android.camera2.compat.theme.custom.mm.top.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1644y implements g.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17470a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.getAiAudioZoomItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.getTimerItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getMenuIndicatorItemBuilder():r2.g$a] */
    public /* synthetic */ C1644y(int i10) {
        this.f17470a = i10;
    }

    @Override // r2.g.c
    public final r2.h updateResource(int i10) {
        switch (this.f17470a) {
            case 0:
                return TopBarUtils.lambda$getAiAudioZoomItemBuilder$82(i10);
            case 1:
                return TopBarUtils.lambda$getTimerItemBuilder$7(i10);
            default:
                return TopConfigItemUtil.getMenuIndicatorItemBuilder$lambda$241(i10);
        }
    }
}
