package com.android.camera2.compat.theme.custom.mm.top;

import android.view.View;
import b0.C1300h;
import f0.C2308j;

/* JADX INFO: renamed from: com.android.camera2.compat.theme.custom.mm.top.a0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1596a0 implements lf.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17375a;
    public final /* synthetic */ View b;

    public /* synthetic */ C1596a0(View view, int i10) {
        this.f17375a = i10;
        this.b = view;
    }

    @Override // lf.l
    public final Object invoke(Object obj) {
        int i10 = this.f17375a;
        View view = this.b;
        switch (i10) {
            case 0:
                return TopConfigItemUtil.getTimerItemBuilder$lambda$413$lambda$411(view, (f0.l0) obj);
            case 1:
                return TopConfigItemUtil.getApertureItemBuilder$lambda$83$lambda$81(view, (C2308j) obj);
            default:
                return TopConfigItemUtil.getBeautyModeItemBuilder$lambda$105$lambda$103(view, (C1300h) obj);
        }
    }
}
