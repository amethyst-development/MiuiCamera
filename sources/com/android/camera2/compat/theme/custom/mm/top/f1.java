package com.android.camera2.compat.theme.custom.mm.top;

import b0.C1297f0;
import f0.C2291D;
import r2.C3211a;
import r2.h;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f1 implements lf.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17411a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f17412c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ f1(int i10, h.a aVar) {
        this.f17411a = 2;
        this.f17412c = i10;
        this.b = aVar;
    }

    @Override // lf.l
    public final Object invoke(Object obj) {
        switch (this.f17411a) {
            case 0:
                return TopConfigItemUtil.getVideoFpsItemBuilder$lambda$470$lambda$468((C3211a.C0391a) this.b, this.f17412c, (C1297f0) obj);
            case 1:
                return TopConfigItemUtil.getSuperEisProItemBuilder$lambda$386$lambda$384((C3211a.C0391a) this.b, this.f17412c, (C2291D) obj);
            default:
                return TopConfigItemUtil.getHdrItemBuilder$lambda$185$lambda$183(this.f17412c, (h.a) this.b, (b0.F) obj);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ f1(C3211a.C0391a c0391a, int i10, int i11) {
        this.f17411a = i11;
        this.b = c0391a;
        this.f17412c = i10;
    }
}
