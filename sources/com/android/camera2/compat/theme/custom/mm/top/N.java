package com.android.camera2.compat.theme.custom.mm.top;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class N implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17346a;
    public final /* synthetic */ View b;

    public /* synthetic */ N(View view, int i10) {
        this.f17346a = i10;
        this.b = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f17346a) {
            case 0:
                this.b.sendAccessibilityEvent(128);
                break;
            case 1:
                this.b.sendAccessibilityEvent(128);
                break;
            default:
                View view = this.b;
                if (view instanceof ViewGroup) {
                    try {
                        int childCount = ((ViewGroup) view).getChildCount();
                        for (int i10 = 0; i10 < childCount; i10++) {
                            ((ViewGroup) view).getChildAt(i10).setPressed(false);
                        }
                    } catch (Exception e) {
                        Log.e("PopupWindow", "list onTouch error " + e);
                    }
                }
                break;
        }
    }
}
