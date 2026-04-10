package com.android.camera2.compat.theme.custom.mm.top;

import android.view.View;

/* JADX INFO: renamed from: com.android.camera2.compat.theme.custom.mm.top.p0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1628p0 implements lf.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17447a;
    public final /* synthetic */ View b;

    public /* synthetic */ C1628p0(View view, int i10) {
        this.f17447a = i10;
        this.b = view;
    }

    @Override // lf.l
    public final Object invoke(Object obj) {
        int i10 = this.f17447a;
        View view = this.b;
        switch (i10) {
            case 0:
                return TopConfigItemUtil.getCvTypeItemBuilder$lambda$144$lambda$142(view, (V3.e1) obj);
            default:
                return TopConfigItemUtil.getRawItemBuilder$lambda$340$lambda$338(view, (b0.V) obj);
        }
    }
}
