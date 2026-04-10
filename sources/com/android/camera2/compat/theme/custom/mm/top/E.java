package com.android.camera2.compat.theme.custom.mm.top;

import r2.g;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class E implements g.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17321a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.getCinematicAspectRatioItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.getHDRItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.getUltraWideBokehItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getMasterFilterItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getVideoFpsItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getWorkspaceItemBuilder():r2.g$a] */
    public /* synthetic */ E(int i10) {
        this.f17321a = i10;
    }

    @Override // r2.g.c
    public final r2.h updateResource(int i10) {
        switch (this.f17321a) {
            case 0:
                return TopBarUtils.lambda$getUltraWideBokehItemBuilder$110(i10);
            case 1:
                return TopBarUtils.lambda$getCinematicAspectRatioItemBuilder$1(i10);
            case 2:
                return TopBarUtils.lambda$getHDRItemBuilder$13(i10);
            case 3:
                return TopConfigItemUtil.getWorkspaceItemBuilder$lambda$502(i10);
            case 4:
                return TopConfigItemUtil.getMasterFilterItemBuilder$lambda$221(i10);
            default:
                return TopConfigItemUtil.getVideoFpsItemBuilder$lambda$464(i10);
        }
    }
}
