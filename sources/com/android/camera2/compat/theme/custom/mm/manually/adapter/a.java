package com.android.camera2.compat.theme.custom.mm.manually.adapter;

import android.view.View;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17304a;
    public final /* synthetic */ View b;

    public /* synthetic */ a(View view, int i10) {
        this.f17304a = i10;
        this.b = view;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera2.compat.theme.custom.mm.manually.adapter.DiverseAdapter.e(android.view.View):void */
    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f17304a;
        View view = this.b;
        switch (i10) {
            case 0:
                view.sendAccessibilityEvent(128);
                break;
            default:
                TopConfigItemUtil.showTopMenuExtra$lambda$34$lambda$31(view);
                break;
        }
    }
}
