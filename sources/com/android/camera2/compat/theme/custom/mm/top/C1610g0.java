package com.android.camera2.compat.theme.custom.mm.top;

import r2.C3211a;
import r2.h;

/* JADX INFO: renamed from: com.android.camera2.compat.theme.custom.mm.top.g0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1610g0 implements lf.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17415a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f17416c;

    public /* synthetic */ C1610g0(Object obj, int i10, int i11) {
        this.f17415a = i11;
        this.f17416c = obj;
        this.b = i10;
    }

    @Override // lf.l
    public final Object invoke(Object obj) {
        switch (this.f17415a) {
            case 0:
                return TopConfigItemUtil.getVideoPrompterItemBuilder$lambda$454$lambda$452((h.a) this.f17416c, this.b, (f0.o0) obj);
            default:
                return TopConfigItemUtil.getLoficItemBuilder$lambda$287$lambda$285((C3211a.C0391a) this.f17416c, this.b, (f0.S) obj);
        }
    }
}
