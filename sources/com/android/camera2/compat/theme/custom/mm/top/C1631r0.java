package com.android.camera2.compat.theme.custom.mm.top;

import android.view.View;

/* JADX INFO: renamed from: com.android.camera2.compat.theme.custom.mm.top.r0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1631r0 implements lf.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17451a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C1631r0(Object obj, int i10) {
        this.f17451a = i10;
        this.b = obj;
    }

    @Override // lf.l
    public final Object invoke(Object obj) {
        int i10 = this.f17451a;
        Object obj2 = this.b;
        switch (i10) {
            case 0:
                return TopConfigItemUtil.getTimerBurstItemBuilder$lambda$422$lambda$420((kotlin.jvm.internal.C) obj2, (s4.e) obj);
            default:
                return TopConfigItemUtil.getFlashItemBuilder$lambda$170$lambda$168((View) obj2, (V3.e1) obj);
        }
    }
}
