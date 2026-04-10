package com.android.camera2.compat.theme.custom.mm.top;

import b0.C1329w;
import r2.C3211a;

/* JADX INFO: renamed from: com.android.camera2.compat.theme.custom.mm.top.v0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1639v0 implements lf.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17462a;
    public final /* synthetic */ C3211a.C0391a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f17463c;

    public /* synthetic */ C1639v0(C3211a.C0391a c0391a, int i10, int i11) {
        this.f17462a = i11;
        this.b = c0391a;
        this.f17463c = i10;
    }

    @Override // lf.l
    public final Object invoke(Object obj) {
        switch (this.f17462a) {
            case 0:
                return TopConfigItemUtil.getHdrItemBuilder$lambda$191$lambda$189(this.b, this.f17463c, (b0.F) obj);
            default:
                return TopConfigItemUtil.getCvTypeItemBuilder$lambda$147$lambda$145(this.b, this.f17463c, (C1329w) obj);
        }
    }
}
