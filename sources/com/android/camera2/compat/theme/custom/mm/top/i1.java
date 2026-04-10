package com.android.camera2.compat.theme.custom.mm.top;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class i1 implements lf.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17424a;
    public final /* synthetic */ String b;

    public /* synthetic */ i1(String str, int i10) {
        this.f17424a = i10;
        this.b = str;
    }

    @Override // lf.l
    public final Object invoke(Object obj) {
        int i10 = this.f17424a;
        String str = this.b;
        V3.B b = (V3.B) obj;
        switch (i10) {
            case 0:
                return TopConfigItemUtil.getMotionCaptureItemBuilder$lambda$268$lambda$266$lambda$264(str, b);
            default:
                return TopConfigItemUtil.getNewMacroModeItemBuilder$lambda$276$lambda$274$lambda$272(str, b);
        }
    }
}
