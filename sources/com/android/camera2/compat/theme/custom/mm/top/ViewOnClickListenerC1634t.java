package com.android.camera2.compat.theme.custom.mm.top;

import android.view.View;

/* JADX INFO: renamed from: com.android.camera2.compat.theme.custom.mm.top.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC1634t implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17454a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.getAiAudioSingleItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.getMacroModeItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getEisItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getFlashItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getMimojiGifItemBuilder():r2.g$a] */
    public /* synthetic */ ViewOnClickListenerC1634t(int i10) {
        this.f17454a = i10;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f17454a) {
            case 0:
                TopBarUtils.lambda$getAiAudioSingleItemBuilder$99(view);
                break;
            case 1:
                TopBarUtils.lambda$getMacroModeItemBuilder$58(view);
                break;
            case 2:
                TopConfigItemUtil.getMimojiGifItemBuilder$lambda$248(view);
                break;
            case 3:
                TopConfigItemUtil.getEisItemBuilder$lambda$164(view);
                break;
            default:
                TopConfigItemUtil.getFlashItemBuilder$lambda$176(view);
                break;
        }
    }
}
