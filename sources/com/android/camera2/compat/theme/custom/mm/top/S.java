package com.android.camera2.compat.theme.custom.mm.top;

import android.view.View;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class S implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17357a;
    public final /* synthetic */ View b;

    public /* synthetic */ S(View view, int i10) {
        this.f17357a = i10;
        this.b = view;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i10 = this.f17357a;
        View view = this.b;
        V3.e1 e1Var = (V3.e1) obj;
        switch (i10) {
            case 0:
                e1Var.onEisClick(view);
                break;
            case 1:
                e1Var.onFlashClick(view);
                break;
            default:
                e1Var.onTimerClick(view);
                break;
        }
    }
}
