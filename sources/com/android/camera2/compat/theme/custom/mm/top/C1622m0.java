package com.android.camera2.compat.theme.custom.mm.top;

import android.view.View;

/* JADX INFO: renamed from: com.android.camera2.compat.theme.custom.mm.top.m0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1622m0 implements lf.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17438a;
    public final /* synthetic */ View b;

    public /* synthetic */ C1622m0(View view, int i10) {
        this.f17438a = i10;
        this.b = view;
    }

    @Override // lf.l
    public final Object invoke(Object obj) {
        int i10 = this.f17438a;
        View view = this.b;
        switch (i10) {
            case 0:
                return TopConfigItemUtil.getMeterItemBuilder$lambda$240$lambda$238(view, (b0.K) obj);
            default:
                return TopConfigItemUtil.getHdrItemBuilder$lambda$188$lambda$186(view, (V3.e1) obj);
        }
    }
}
