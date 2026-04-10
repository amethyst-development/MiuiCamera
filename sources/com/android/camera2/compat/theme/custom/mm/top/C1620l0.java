package com.android.camera2.compat.theme.custom.mm.top;

import r2.g;

/* JADX INFO: renamed from: com.android.camera2.compat.theme.custom.mm.top.l0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1620l0 implements g.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17435a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getAiDetectItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getSuperNightVideoItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getUltraPixelItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getUltraPixelXXXItemBuilder():r2.g$a] */
    public /* synthetic */ C1620l0(int i10) {
        this.f17435a = i10;
    }

    @Override // r2.g.c
    public final r2.h updateResource(int i10) {
        switch (this.f17435a) {
            case 0:
                return TopConfigItemUtil.getSuperNightVideoItemBuilder$lambda$388(i10);
            case 1:
                return TopConfigItemUtil.getAiDetectItemBuilder$lambda$60(i10);
            case 2:
                return TopConfigItemUtil.getUltraPixelXXXItemBuilder$lambda$442(i10);
            default:
                return TopConfigItemUtil.getUltraPixelItemBuilder$lambda$428(i10);
        }
    }
}
