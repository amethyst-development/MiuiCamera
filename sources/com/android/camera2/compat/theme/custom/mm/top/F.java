package com.android.camera2.compat.theme.custom.mm.top;

import android.view.View;
import j4.C2792a;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class F implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17324a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.getCinematicAspectRatioItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.getHDRItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.getUltraWideBokehItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getMasterFilterItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getPrivacyWatermarkItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getVideoFpsItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getWorkspaceItemBuilder():r2.g$a] */
    public /* synthetic */ F(int i10) {
        this.f17324a = i10;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f17324a) {
            case 0:
                TopBarUtils.lambda$getUltraWideBokehItemBuilder$111(view);
                break;
            case 1:
                TopBarUtils.lambda$getCinematicAspectRatioItemBuilder$2(view);
                break;
            case 2:
                TopBarUtils.lambda$getHDRItemBuilder$16(view);
                break;
            case 3:
                TopConfigItemUtil.getWorkspaceItemBuilder$lambda$503(view);
                break;
            case 4:
                TopConfigItemUtil.getMasterFilterItemBuilder$lambda$224(view);
                break;
            case 5:
                TopConfigItemUtil.getVideoFpsItemBuilder$lambda$467(view);
                break;
            case 6:
                TopConfigItemUtil.getPrivacyWatermarkItemBuilder$lambda$297(view);
                break;
            default:
                if (C2792a.g()) {
                    V3.c1.impl().ifPresent(new com.xiaomi.microfilm.dualcam.mode.d(11));
                }
                break;
        }
    }
}
