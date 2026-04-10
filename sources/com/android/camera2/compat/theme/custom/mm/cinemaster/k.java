package com.android.camera2.compat.theme.custom.mm.cinemaster;

import android.view.View;
import com.android.camera2.compat.theme.custom.mm.top.TopBarUtils;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class k implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17286a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCinemasterClient.initListener():void, com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.getAiDetectItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.getMotionDetectionItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.getMultiCamReselectItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getApertureItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getMimojiGifItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getShineItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getSubtitleItemBuilder():r2.g$a] */
    public /* synthetic */ k(int i10) {
        this.f17286a = i10;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCinemasterClient.ie(android.view.View):void */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f17286a) {
            case 0:
                FragmentCinemasterClient.lambda$initListener$3(view);
                break;
            case 1:
                TopBarUtils.lambda$getAiDetectItemBuilder$131(view);
                break;
            case 2:
                TopBarUtils.lambda$getMotionDetectionItemBuilder$29(view);
                break;
            case 3:
                TopBarUtils.lambda$getMultiCamReselectItemBuilder$118(view);
                break;
            case 4:
                TopConfigItemUtil.getMimojiGifItemBuilder$lambda$250(view);
                break;
            case 5:
                TopConfigItemUtil.getShineItemBuilder$lambda$347(view);
                break;
            case 6:
                TopConfigItemUtil.getSubtitleItemBuilder$lambda$367(view);
                break;
            default:
                TopConfigItemUtil.getApertureItemBuilder$lambda$69(view);
                break;
        }
    }
}
