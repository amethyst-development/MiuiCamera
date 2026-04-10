package com.android.camera2.compat.theme.custom.mm.top;

import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class V0 implements lf.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17365a;
    public final /* synthetic */ View b;

    public /* synthetic */ V0(View view, int i10) {
        this.f17365a = i10;
        this.b = view;
    }

    @Override // lf.l
    public final Object invoke(Object obj) {
        int i10 = this.f17365a;
        View view = this.b;
        switch (i10) {
            case 0:
                return TopConfigItemUtil.getHdrItemBuilder$lambda$196$lambda$194(view, (b0.F) obj);
            default:
                return TopConfigItemUtil.getFlashItemBuilder$lambda$176$lambda$174(view, (V3.j1) obj);
        }
    }
}
