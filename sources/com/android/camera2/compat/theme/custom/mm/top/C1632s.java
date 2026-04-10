package com.android.camera2.compat.theme.custom.mm.top;

import r2.g;

/* JADX INFO: renamed from: com.android.camera2.compat.theme.custom.mm.top.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1632s implements g.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17452a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.getAiAudioSingleItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.getCloseObjectFocusItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.getEquipTopItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.getMacroModeItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getMimojiGifItemBuilder():r2.g$a] */
    public /* synthetic */ C1632s(int i10) {
        this.f17452a = i10;
    }

    @Override // r2.g.c
    public final r2.h updateResource(int i10) {
        switch (this.f17452a) {
            case 0:
                return TopBarUtils.lambda$getAiAudioSingleItemBuilder$98(i10);
            case 1:
                return TopBarUtils.lambda$getMacroModeItemBuilder$57(i10);
            case 2:
                return TopBarUtils.lambda$getCloseObjectFocusItemBuilder$92(i10);
            case 3:
                return TopBarUtils.lambda$getEquipTopItemBuilder$44(i10);
            default:
                return TopConfigItemUtil.getMimojiGifItemBuilder$lambda$243(i10);
        }
    }
}
