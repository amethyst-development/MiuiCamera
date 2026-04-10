package com.android.camera2.compat.theme.custom.mm.cinemaster;

import android.view.View;
import com.android.camera2.compat.theme.custom.mm.top.TopBarUtils;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class j implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17285a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCinemasterClient.initListener():void, com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.getCineMasterItemBuilder(int):r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.getFlashItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.getFlipSwitchItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getAiAudioSingleItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getCvTypeItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getRatioItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getVideoPrompterItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getVideoQualityItemBuilder():r2.g$a] */
    public /* synthetic */ j(int i10) {
        this.f17285a = i10;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.u4(android.view.View):void */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f17285a) {
            case 0:
                FragmentCinemasterClient.lambda$initListener$2(view);
                break;
            case 1:
                TopBarUtils.lambda$getCineMasterItemBuilder$114(view);
                break;
            case 2:
                TopBarUtils.lambda$getFlipSwitchItemBuilder$133(view);
                break;
            case 3:
                TopBarUtils.lambda$getFlashItemBuilder$12(view);
                break;
            case 4:
                TopConfigItemUtil.getRatioItemBuilder$lambda$313(view);
                break;
            case 5:
                TopConfigItemUtil.getVideoPrompterItemBuilder$lambda$461(view);
                break;
            case 6:
                TopConfigItemUtil.getVideoQualityItemBuilder$lambda$485(view);
                break;
            case 7:
                TopConfigItemUtil.getCvTypeItemBuilder$lambda$144(view);
                break;
            default:
                TopConfigItemUtil.getAiAudioSingleItemBuilder$lambda$41(view);
                break;
        }
    }
}
