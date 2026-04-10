package com.android.camera2.compat.theme.custom.mm.top;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class S0 implements lf.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17358a;
    public final /* synthetic */ int b;

    public /* synthetic */ S0(int i10, int i11) {
        this.f17358a = i11;
        this.b = i10;
    }

    @Override // lf.l
    public final Object invoke(Object obj) {
        switch (this.f17358a) {
            case 0:
                return TopConfigItemUtil.onSlowMotionVideoFpsClick$lambda$14$lambda$12$lambda$11$lambda$7(this.b, (V3.e1) obj);
            default:
                return Boolean.valueOf(((T.c) obj).f8495a == this.b);
        }
    }
}
