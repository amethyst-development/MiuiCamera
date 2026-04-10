package com.android.camera2.compat.theme.custom.mm.top;

import android.view.View;
import b0.C1293d0;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class Z implements lf.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17372a;
    public final /* synthetic */ Object b;

    public /* synthetic */ Z(Object obj, int i10) {
        this.f17372a = i10;
        this.b = obj;
    }

    @Override // lf.l
    public final Object invoke(Object obj) {
        int i10 = this.f17372a;
        Object obj2 = this.b;
        switch (i10) {
            case 0:
                return TopConfigItemUtil.getEisItemBuilder$lambda$162$lambda$160((View) obj2, (V3.e1) obj);
            case 1:
                return TopConfigItemUtil.getUltraPixelItemBuilder$lambda$439$lambda$437((View) obj2, (C1293d0) obj);
            case 2:
                return TopConfigItemUtil.getTimerItemBuilder$lambda$405$lambda$403((View) obj2, (V3.e1) obj);
            default:
                return TopConfigItemUtil.getMotionCaptureItemBuilder$lambda$260$lambda$258$lambda$254((String) obj2, (V3.B) obj);
        }
    }
}
