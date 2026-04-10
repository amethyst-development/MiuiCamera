package com.android.camera2.compat.theme.custom.mm.top;

import f0.C2291D;
import r2.h;

/* JADX INFO: renamed from: com.android.camera2.compat.theme.custom.mm.top.o0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1626o0 implements lf.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17444a;
    public final /* synthetic */ h.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f17445c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ C1626o0(int i10, h.a aVar) {
        this.f17444a = 2;
        this.f17445c = i10;
        this.b = aVar;
    }

    @Override // lf.l
    public final Object invoke(Object obj) {
        switch (this.f17444a) {
            case 0:
                return TopConfigItemUtil.getSuperEisProItemBuilder$lambda$380$lambda$378(this.b, this.f17445c, (C2291D) obj);
            case 1:
                return TopConfigItemUtil.getMotionCaptureItemBuilder$lambda$253$lambda$251(this.b, this.f17445c, (b0.L) obj);
            case 2:
                return TopConfigItemUtil.getSlowMotionQualityItemBuilder$lambda$360$lambda$358(this.f17445c, this.b, (b0.Z) obj);
            default:
                return TopConfigItemUtil.getRawItemBuilder$lambda$327$lambda$325(this.b, this.f17445c, (b0.V) obj);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ C1626o0(h.a aVar, int i10, int i11) {
        this.f17444a = i11;
        this.b = aVar;
        this.f17445c = i10;
    }
}
