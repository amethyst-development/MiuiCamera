package Tg;

import V3.InterfaceC1086o;
import v3.C3451C;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class p implements lf.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8698a;
    public final /* synthetic */ Object b;

    public /* synthetic */ p(Object obj, int i10) {
        this.f8698a = i10;
        this.b = obj;
    }

    @Override // lf.l
    public final Object invoke(Object obj) {
        switch (this.f8698a) {
            case 0:
                int iIntValue = ((Integer) obj).intValue();
                StringBuilder sb2 = new StringBuilder();
                t tVar = (t) this.b;
                sb2.append(tVar.e[iIntValue]);
                sb2.append(": ");
                sb2.append(tVar.d(iIntValue).h());
                return sb2.toString();
            default:
                InterfaceC1086o bottomPopupTips = (InterfaceC1086o) obj;
                kotlin.jvm.internal.l.f(bottomPopupTips, "bottomPopupTips");
                ((C3451C) this.b).getClass();
                bottomPopupTips.ib(20, false, false, new Object[0]);
                bottomPopupTips.ib(21, false, false, new Object[0]);
                return We.s.f9920a;
        }
    }
}
