package Ig;

import Eg.C;
import Hg.InterfaceC0882e;
import af.C1192i;
import af.InterfaceC1191h;

/* JADX INFO: loaded from: classes6.dex */
public interface k<T> extends InterfaceC0882e<T> {

    public static final class a {
        public static /* synthetic */ InterfaceC0882e a(k kVar, C c6, int i10, Gg.a aVar, int i11) {
            InterfaceC1191h interfaceC1191h = c6;
            if ((i11 & 1) != 0) {
                interfaceC1191h = C1192i.f10857a;
            }
            if ((i11 & 2) != 0) {
                i10 = -3;
            }
            if ((i11 & 4) != 0) {
                aVar = Gg.a.f3157a;
            }
            return kVar.a(interfaceC1191h, i10, aVar);
        }
    }

    InterfaceC0882e<T> a(InterfaceC1191h interfaceC1191h, int i10, Gg.a aVar);
}
