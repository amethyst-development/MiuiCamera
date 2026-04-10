package com.android.camera2.compat.theme.custom.mm.top;

import r2.g;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class Q implements g.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17352a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.getInvalidItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getDolbyVisionItemBuilder():r2.g$a] */
    public /* synthetic */ Q(int i10) {
        this.f17352a = i10;
    }

    @Override // r2.g.c
    public final r2.h updateResource(int i10) {
        switch (this.f17352a) {
            case 0:
                return TopBarUtils.lambda$getInvalidItemBuilder$0(i10);
            default:
                return TopConfigItemUtil.getDolbyVisionItemBuilder$lambda$153(i10);
        }
    }
}
