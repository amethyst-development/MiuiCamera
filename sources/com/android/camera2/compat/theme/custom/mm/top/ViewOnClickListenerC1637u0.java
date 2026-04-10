package com.android.camera2.compat.theme.custom.mm.top;

import android.view.View;

/* JADX INFO: renamed from: com.android.camera2.compat.theme.custom.mm.top.u0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC1637u0 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17460a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getDolbyVisionItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getWatermarkItemBuilder():r2.g$a] */
    public /* synthetic */ ViewOnClickListenerC1637u0(int i10) {
        this.f17460a = i10;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f17460a) {
            case 0:
                TopConfigItemUtil.getWatermarkItemBuilder$lambda$501(view);
                break;
            default:
                TopConfigItemUtil.getDolbyVisionItemBuilder$lambda$156(view);
                break;
        }
    }
}
