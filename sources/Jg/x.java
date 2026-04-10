package Jg;

import Eg.F0;
import af.InterfaceC1191h;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class x implements lf.p {
    @Override // lf.p
    /* JADX INFO: renamed from: invoke */
    public final Object mo1invoke(Object obj, Object obj2) {
        InterfaceC1191h.a aVar = (InterfaceC1191h.a) obj2;
        if (!(aVar instanceof F0)) {
            return obj;
        }
        Integer num = obj instanceof Integer ? (Integer) obj : null;
        int iIntValue = num != null ? num.intValue() : 1;
        return iIntValue == 0 ? aVar : Integer.valueOf(iIntValue + 1);
    }
}
