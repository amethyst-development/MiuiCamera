package com.android.camera2.compat.theme.custom.mm.top;

import r2.h;

/* JADX INFO: renamed from: com.android.camera2.compat.theme.custom.mm.top.n0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1624n0 implements lf.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17440a = 0;
    public final /* synthetic */ h.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f17441c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ C1624n0(int i10, h.a aVar) {
        this.f17441c = i10;
        this.b = aVar;
    }

    @Override // lf.l
    public final Object invoke(Object obj) {
        switch (this.f17440a) {
            case 0:
                return TopConfigItemUtil.getFlashItemBuilder$lambda$167$lambda$165(this.f17441c, this.b, (b0.D) obj);
            default:
                return TopConfigItemUtil.getNewMacroModeItemBuilder$lambda$271$lambda$269(this.b, this.f17441c, (f0.Y) obj);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ C1624n0(h.a aVar, int i10) {
        this.b = aVar;
        this.f17441c = i10;
    }
}
