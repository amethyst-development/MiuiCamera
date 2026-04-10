package com.android.camera2.compat.theme.custom.mm.top;

import b0.C1297f0;
import r2.C3211a;
import r2.h;

/* JADX INFO: renamed from: com.android.camera2.compat.theme.custom.mm.top.c0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1600c0 implements lf.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17383a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f17384c;

    public /* synthetic */ C1600c0(int i10, Object obj, int i11) {
        this.f17383a = i11;
        this.b = i10;
        this.f17384c = obj;
    }

    @Override // lf.l
    public final Object invoke(Object obj) {
        switch (this.f17383a) {
            case 0:
                return TopConfigItemUtil.getVideoQualityItemBuilder$lambda$482$lambda$480(this.b, (h.a) this.f17384c, (C1297f0) obj);
            default:
                return TopConfigItemUtil.getSubtitleItemBuilder$lambda$370$lambda$368(this.b, (C3211a.C0391a) this.f17384c, (f0.h0) obj);
        }
    }
}
