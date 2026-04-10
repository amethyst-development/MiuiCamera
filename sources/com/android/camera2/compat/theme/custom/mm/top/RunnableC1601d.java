package com.android.camera2.compat.theme.custom.mm.top;

import android.view.View;

/* JADX INFO: renamed from: com.android.camera2.compat.theme.custom.mm.top.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RunnableC1601d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17386a;
    public final /* synthetic */ MainTopBar b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f17387c;

    public /* synthetic */ RunnableC1601d(MainTopBar mainTopBar, View view, int i10) {
        this.f17386a = i10;
        this.b = mainTopBar;
        this.f17387c = view;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera2.compat.theme.custom.mm.top.MainTopBar.h8(com.android.camera2.compat.theme.custom.mm.top.MainTopBar, android.view.View):void */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f17386a) {
            case 0:
                this.b.lambda$onFlashClick$1(this.f17387c);
                break;
            default:
                this.b.lambda$onHdrClick$6(this.f17387c);
                break;
        }
    }
}
