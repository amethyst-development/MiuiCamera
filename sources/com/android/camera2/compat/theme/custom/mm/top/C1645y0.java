package com.android.camera2.compat.theme.custom.mm.top;

import b0.C1300h;
import f0.C2311m;
import r2.C3211a;

/* JADX INFO: renamed from: com.android.camera2.compat.theme.custom.mm.top.y0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1645y0 implements lf.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17471a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f17472c;

    public /* synthetic */ C1645y0(Object obj, int i10, int i11) {
        this.f17471a = i11;
        this.f17472c = obj;
        this.b = i10;
    }

    @Override // lf.l
    public final Object invoke(Object obj) {
        switch (this.f17471a) {
            case 0:
                return TopConfigItemUtil.getCarPanningCaptureItemBuilder$lambda$118$lambda$116$lambda$112((C2311m) this.f17472c, this.b, (V3.B) obj);
            default:
                return TopConfigItemUtil.getBeautyModeItemBuilder$lambda$100$lambda$98((C3211a.C0391a) this.f17472c, this.b, (C1300h) obj);
        }
    }
}
