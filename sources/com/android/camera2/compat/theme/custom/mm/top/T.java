package com.android.camera2.compat.theme.custom.mm.top;

import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class T implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17359a;
    public final /* synthetic */ View b;

    public /* synthetic */ T(View view, int i10) {
        this.f17359a = i10;
        this.b = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f17359a) {
            case 0:
                this.b.sendAccessibilityEvent(128);
                break;
            default:
                this.b.sendAccessibilityEvent(128);
                break;
        }
    }
}
