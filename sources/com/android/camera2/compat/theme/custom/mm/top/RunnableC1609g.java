package com.android.camera2.compat.theme.custom.mm.top;

import android.view.View;

/* JADX INFO: renamed from: com.android.camera2.compat.theme.custom.mm.top.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RunnableC1609g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17413a;
    public final /* synthetic */ MainTopBar b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f17414c;

    public /* synthetic */ RunnableC1609g(MainTopBar mainTopBar, View view, int i10) {
        this.f17413a = i10;
        this.b = mainTopBar;
        this.f17414c = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f17413a) {
            case 0:
                this.b.lambda$onclickCclock$27(this.f17414c);
                break;
            default:
                this.b.lambda$onMiLiveVideoQualityClick$14(this.f17414c);
                break;
        }
    }
}
