package v3;

import V3.InterfaceC1086o;

/* JADX INFO: renamed from: v3.B, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3450B implements lf.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C3451C f28930a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f28931c;

    public /* synthetic */ C3450B(C3451C c3451c, boolean z4, int i10) {
        this.f28930a = c3451c;
        this.b = z4;
        this.f28931c = i10;
    }

    @Override // lf.l
    public final Object invoke(Object obj) {
        InterfaceC1086o bottomPopupTips = (InterfaceC1086o) obj;
        kotlin.jvm.internal.l.f(bottomPopupTips, "bottomPopupTips");
        boolean zE0 = com.android.camera.data.data.v.e0();
        C3451C c3451c = this.f28930a;
        if (!zE0) {
            if (this.b) {
                c3451c.b.removeMessages(2);
                if (!bottomPopupTips.N1(34)) {
                    switch (this.f28931c) {
                        case 16:
                        case 17:
                        case 18:
                            bottomPopupTips.ib(20, true, false, new Object[0]);
                            break;
                        case 19:
                            bottomPopupTips.ib(21, true, false, new Object[0]);
                            break;
                    }
                }
            }
        } else {
            c3451c.getClass();
            bottomPopupTips.ib(20, false, false, new Object[0]);
            bottomPopupTips.ib(21, false, false, new Object[0]);
        }
        return We.s.f9920a;
    }
}
