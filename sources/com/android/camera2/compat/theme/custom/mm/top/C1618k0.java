package com.android.camera2.compat.theme.custom.mm.top;

import r2.C3211a;
import r2.h;

/* JADX INFO: renamed from: com.android.camera2.compat.theme.custom.mm.top.k0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1618k0 implements lf.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17430a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f17431c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ C1618k0(int i10, h.a aVar) {
        this.f17430a = 0;
        this.f17431c = i10;
        this.b = aVar;
    }

    @Override // lf.l
    public final Object invoke(Object obj) {
        switch (this.f17430a) {
            case 0:
                return TopConfigItemUtil.getSlowMotionFpsItemBuilder$lambda$352$lambda$350(this.f17431c, (h.a) this.b, (b0.Y) obj);
            case 1:
                return TopConfigItemUtil.getShineItemBuilder$lambda$344$lambda$342((h.a) this.b, this.f17431c, (f0.d0) obj);
            case 2:
                return TopConfigItemUtil.getMeterItemBuilder$lambda$229$lambda$227((h.a) this.b, this.f17431c, (b0.K) obj);
            default:
                return TopConfigItemUtil.getMeterItemBuilder$lambda$235$lambda$233((C3211a.C0391a) this.b, this.f17431c, (b0.K) obj);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ C1618k0(Object obj, int i10, int i11) {
        this.f17430a = i11;
        this.b = obj;
        this.f17431c = i10;
    }
}
