package Ig;

import Eg.C;
import Hg.InterfaceC0882e;
import af.C1192i;
import af.InterfaceC1191h;

/* JADX INFO: loaded from: classes6.dex */
public final class i<T> extends h<T, T> {
    public i(InterfaceC0882e interfaceC0882e, C c6, int i10, Gg.a aVar, int i11) {
        super(interfaceC0882e, (i11 & 2) != 0 ? C1192i.f10857a : c6, (i11 & 4) != 0 ? -3 : i10, (i11 & 8) != 0 ? Gg.a.f3157a : aVar);
    }

    @Override // Ig.f
    public final f<T> c(InterfaceC1191h interfaceC1191h, int i10, Gg.a aVar) {
        return new i(this.d, interfaceC1191h, i10, aVar);
    }
}
