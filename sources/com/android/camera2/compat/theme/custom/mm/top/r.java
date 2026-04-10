package com.android.camera2.compat.theme.custom.mm.top;

import r2.g;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class r implements g.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17450a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.getSlowQualityItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.getVideoLogItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getEisItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getMeterItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getSlowMotionQualityItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getSuperEisItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getSuperEisProItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getVideoPrompterItemBuilder():r2.g$a] */
    public /* synthetic */ r(int i10) {
        this.f17450a = i10;
    }

    @Override // r2.g.c
    public final r2.h updateResource(int i10) {
        switch (this.f17450a) {
            case 0:
                return TopBarUtils.lambda$getSlowQualityItemBuilder$73(i10);
            case 1:
                return TopBarUtils.lambda$getVideoLogItemBuilder$108(i10);
            case 2:
                return TopConfigItemUtil.getSuperEisItemBuilder$lambda$372(i10);
            case 3:
                return TopConfigItemUtil.getVideoPrompterItemBuilder$lambda$454(i10);
            case 4:
                return TopConfigItemUtil.getMeterItemBuilder$lambda$229(i10);
            case 5:
                return TopConfigItemUtil.getEisItemBuilder$lambda$159(i10);
            case 6:
                return TopConfigItemUtil.getSuperEisProItemBuilder$lambda$380(i10);
            default:
                return TopConfigItemUtil.getSlowMotionQualityItemBuilder$lambda$360(i10);
        }
    }
}
