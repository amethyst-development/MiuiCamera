package com.android.camera2.compat.theme.custom.mm.top;

import android.view.View;
import b0.C1329w;
import f0.C2311m;
import r2.h;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class B0 implements lf.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17316a;
    public final /* synthetic */ Object b;

    public /* synthetic */ B0(Object obj, int i10) {
        this.f17316a = i10;
        this.b = obj;
    }

    @Override // lf.l
    public final Object invoke(Object obj) {
        int i10 = this.f17316a;
        Object obj2 = this.b;
        switch (i10) {
            case 0:
                return TopConfigItemUtil.getCvTypeItemBuilder$lambda$152$lambda$150((View) obj2, (C1329w) obj);
            case 1:
                return TopConfigItemUtil.showTopMenuExtra$lambda$34$lambda$31$lambda$29((View) obj2, (V3.j1) obj);
            default:
                return TopConfigItemUtil.getCarPanningCaptureItemBuilder$lambda$111$lambda$109((h.a) obj2, (C2311m) obj);
        }
    }
}
