package com.android.camera2.compat.theme.custom.mm.top;

import f0.C2308j;
import r2.C3211a;
import r2.h;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class E0 implements lf.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17322a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f17323c;

    public /* synthetic */ E0(Object obj, int i10, int i11) {
        this.f17322a = i11;
        this.f17323c = obj;
        this.b = i10;
    }

    @Override // lf.l
    public final Object invoke(Object obj) {
        switch (this.f17322a) {
            case 0:
                return TopConfigItemUtil.getApertureItemBuilder$lambda$72$lambda$70((C3211a.C0391a) this.f17323c, this.b, (C2308j) obj);
            default:
                return TopConfigItemUtil.getRatioItemBuilder$lambda$310$lambda$308((h.a) this.f17323c, this.b, (b0.U) obj);
        }
    }
}
