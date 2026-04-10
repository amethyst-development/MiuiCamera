package com.android.camera2.compat.theme.custom.mm.top;

import android.view.View;
import androidx.appcompat.app.ActionBar;
import miuix.appcompat.internal.app.widget.SecondarySegmentTabBar;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class O implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17348a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.getEisItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.getLiveVideoQualityItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getAiAudioTrackItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getAiDetectItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getBeautyModeItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getCarPanningCaptureItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getCineMasterPopupItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getPortraitRepairItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getSuperNightVideoItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getUltraPixelItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getUltraPixelXXXItemBuilder():r2.g$a] */
    public /* synthetic */ O(int i10) {
        this.f17348a = i10;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ActionBar.Tab tab;
        switch (this.f17348a) {
            case 0:
                TopBarUtils.lambda$getLiveVideoQualityItemBuilder$127(view);
                break;
            case 1:
                TopBarUtils.lambda$getEisItemBuilder$77(view);
                break;
            case 2:
                TopConfigItemUtil.getSuperNightVideoItemBuilder$lambda$393(view);
                break;
            case 3:
                TopConfigItemUtil.getCineMasterPopupItemBuilder$lambda$124(view);
                break;
            case 4:
                TopConfigItemUtil.getAiDetectItemBuilder$lambda$63(view);
                break;
            case 5:
                TopConfigItemUtil.getUltraPixelXXXItemBuilder$lambda$451(view);
                break;
            case 6:
                TopConfigItemUtil.getUltraPixelItemBuilder$lambda$439(view);
                break;
            case 7:
                TopConfigItemUtil.getAiAudioTrackItemBuilder$lambda$49(view);
                break;
            case 8:
                TopConfigItemUtil.getPortraitRepairItemBuilder$lambda$305(view);
                break;
            case 9:
                TopConfigItemUtil.getBeautyModeItemBuilder$lambda$97(view);
                break;
            case 10:
                TopConfigItemUtil.getCarPanningCaptureItemBuilder$lambda$118(view);
                break;
            default:
                int i10 = SecondarySegmentTabBar.f25200n;
                if ((view instanceof SecondarySegmentTabBar.a) && (tab = ((SecondarySegmentTabBar.a) view).getTab()) != null) {
                    tab.select();
                    break;
                }
                break;
        }
    }
}
