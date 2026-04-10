package com.android.camera2.compat.theme.custom.mm.top;

import r2.g;

/* JADX INFO: renamed from: com.android.camera2.compat.theme.custom.mm.top.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1642x implements g.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17467a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.getCloseItemBuilder(int):r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.getUltraPixelItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getHdrItemBuilder():r2.g$a] */
    public /* synthetic */ C1642x(int i10) {
        this.f17467a = i10;
    }

    @Override // r2.g.c
    public final r2.h updateResource(int i10) {
        switch (this.f17467a) {
            case 0:
                return TopBarUtils.lambda$getCloseItemBuilder$122(i10);
            case 1:
                return TopBarUtils.lambda$getUltraPixelItemBuilder$103(i10);
            default:
                return TopConfigItemUtil.getHdrItemBuilder$lambda$185(i10);
        }
    }
}
