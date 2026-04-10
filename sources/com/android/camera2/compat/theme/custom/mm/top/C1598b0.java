package com.android.camera2.compat.theme.custom.mm.top;

import b0.C1293d0;
import b0.C1297f0;
import r2.C3211a;
import r2.h;

/* JADX INFO: renamed from: com.android.camera2.compat.theme.custom.mm.top.b0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1598b0 implements lf.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17379a = 1;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f17380c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ C1598b0(int i10, C3211a.C0391a c0391a) {
        this.f17380c = c0391a;
        this.b = i10;
    }

    @Override // lf.l
    public final Object invoke(Object obj) {
        switch (this.f17379a) {
            case 0:
                return TopConfigItemUtil.getVideoFpsItemBuilder$lambda$464$lambda$462(this.b, (h.a) this.f17380c, (C1297f0) obj);
            default:
                return TopConfigItemUtil.getUltraPixelItemBuilder$lambda$434$lambda$432((C3211a.C0391a) this.f17380c, this.b, (C1293d0) obj);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ C1598b0(int i10, h.a aVar) {
        this.b = i10;
        this.f17380c = aVar;
    }
}
