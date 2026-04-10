package com.android.camera2.compat.theme.custom.mm.top;

import V3.InterfaceC1065d0;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class O0 implements lf.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17349a;
    public final /* synthetic */ View b;

    public /* synthetic */ O0(View view, int i10) {
        this.f17349a = i10;
        this.b = view;
    }

    @Override // lf.l
    public final Object invoke(Object obj) {
        int i10 = this.f17349a;
        View view = this.b;
        switch (i10) {
            case 0:
                return TopConfigItemUtil.showTopMenuExtra$lambda$34(view, (InterfaceC1065d0) obj);
            default:
                return TopConfigItemUtil.getRawItemBuilder$lambda$332$lambda$330(view, (b0.V) obj);
        }
    }
}
