package com.android.camera2.compat.theme.common;

import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17256a;
    public final /* synthetic */ View b;

    public /* synthetic */ g(View view, int i10) {
        this.f17256a = i10;
        this.b = view;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera2.compat.theme.common.MiThemeOperationNewTopMenu.k(android.view.View):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.google.android.material.bottomappbar.BottomAppBar.a(android.view.View):void */
    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f17256a;
        View view = this.b;
        switch (i10) {
            case 0:
                MiThemeOperationNewTopMenu.getClickListener$lambda$11$lambda$8(view);
                break;
            case 1:
                view.sendAccessibilityEvent(128);
                break;
            default:
                view.requestLayout();
                break;
        }
    }
}
