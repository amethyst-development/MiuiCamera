package com.android.camera2.compat.theme.custom.mm.top;

import r2.C3211a;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class I0 implements lf.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17332a;
    public final /* synthetic */ C3211a.C0391a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f17333c;

    public /* synthetic */ I0(C3211a.C0391a c0391a, int i10, int i11) {
        this.f17332a = i11;
        this.b = c0391a;
        this.f17333c = i10;
    }

    @Override // lf.l
    public final Object invoke(Object obj) {
        switch (this.f17332a) {
            case 0:
                return TopConfigItemUtil.getRawItemBuilder$lambda$335$lambda$333(this.b, this.f17333c, (b0.V) obj);
            default:
                return TopConfigItemUtil.getVideoPrompterItemBuilder$lambda$460$lambda$458(this.b, this.f17333c, (f0.o0) obj);
        }
    }
}
