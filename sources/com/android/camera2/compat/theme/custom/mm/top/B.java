package com.android.camera2.compat.theme.custom.mm.top;

import r2.g;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class B implements g.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17315a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.getBeautyModeItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getCustomShutterItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getNewMacroModeItemBuilder():r2.g$a] */
    public /* synthetic */ B(int i10) {
        this.f17315a = i10;
    }

    @Override // r2.g.c
    public final r2.h updateResource(int i10) {
        switch (this.f17315a) {
            case 0:
                return TopBarUtils.lambda$getBeautyModeItemBuilder$50(i10);
            case 1:
                return TopConfigItemUtil.getNewMacroModeItemBuilder$lambda$271(i10);
            default:
                return TopConfigItemUtil.getCustomShutterItemBuilder$lambda$135(i10);
        }
    }
}
