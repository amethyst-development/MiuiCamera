package Jg;

import Eg.F0;
import af.InterfaceC1191h;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class z implements lf.p {
    @Override // lf.p
    /* JADX INFO: renamed from: invoke */
    public final Object mo1invoke(Object obj, Object obj2) {
        F f10 = (F) obj;
        InterfaceC1191h.a aVar = (InterfaceC1191h.a) obj2;
        if (aVar instanceof F0) {
            F0<Object> f02 = (F0) aVar;
            Object objM = f02.m(f10.f4093a);
            int i10 = f10.d;
            f10.b[i10] = objM;
            f10.d = i10 + 1;
            f10.f4094c[i10] = f02;
        }
        return f10;
    }
}
