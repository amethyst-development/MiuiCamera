package com.android.camera2.compat.theme.custom.mm.top;

import r2.g;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class G implements g.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17326a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.getCvTypeItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.getSuperEisItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.getUseGuideItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getMotionCaptureItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getTimerItemBuilder():r2.g$a] */
    public /* synthetic */ G(int i10) {
        this.f17326a = i10;
    }

    @Override // r2.g.c
    public final r2.h updateResource(int i10) {
        switch (this.f17326a) {
            case 0:
                return TopBarUtils.lambda$getCvTypeItemBuilder$30(i10);
            case 1:
                return TopBarUtils.lambda$getSuperEisItemBuilder$80(i10);
            case 2:
                return TopBarUtils.lambda$getUseGuideItemBuilder$115(i10);
            case 3:
                return TopConfigItemUtil.getMotionCaptureItemBuilder$lambda$253(i10);
            default:
                return TopConfigItemUtil.getTimerItemBuilder$lambda$402(i10);
        }
    }
}
