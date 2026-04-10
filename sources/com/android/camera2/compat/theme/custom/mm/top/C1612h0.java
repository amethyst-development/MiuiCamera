package com.android.camera2.compat.theme.custom.mm.top;

import f0.C2302d;
import r2.h;

/* JADX INFO: renamed from: com.android.camera2.compat.theme.custom.mm.top.h0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1612h0 implements lf.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17419a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C1612h0(Object obj, int i10) {
        this.f17419a = i10;
        this.b = obj;
    }

    @Override // lf.l
    public final Object invoke(Object obj) {
        int i10 = this.f17419a;
        Object obj2 = this.b;
        switch (i10) {
            case 0:
                return TopConfigItemUtil.getAiAudioSingleItemBuilder$lambda$38$lambda$36((h.a) obj2, (C2302d) obj);
            default:
                return TopConfigItemUtil.getUltraPixelXXXItemBuilder$lambda$449$lambda$447$lambda$445((String) obj2, (V3.c1) obj);
        }
    }
}
