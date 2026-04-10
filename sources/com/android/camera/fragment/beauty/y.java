package com.android.camera.fragment.beauty;

import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class y implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13753a;
    public final /* synthetic */ View b;

    public /* synthetic */ y(View view, int i10) {
        this.f13753a = i10;
        this.b = view;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera.fragment.beauty.MakeupSingleCheckAdapter.e(android.view.View):void */
    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f13753a;
        View view = this.b;
        switch (i10) {
            case 0:
                view.sendAccessibilityEvent(128);
                break;
            default:
                view.sendAccessibilityEvent(128);
                break;
        }
    }
}
