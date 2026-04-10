package Af;

import A3.s2;
import Bf.InterfaceC0752e;
import Bf.Z;
import Xe.G;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import rg.J;
import rg.b0;
import rg.c0;

/* JADX INFO: loaded from: classes6.dex */
public final class x {
    public static final b0 a(InterfaceC0752e from, InterfaceC0752e to) {
        kotlin.jvm.internal.l.f(from, "from");
        kotlin.jvm.internal.l.f(to, "to");
        from.n().size();
        to.n().size();
        c0.a aVar = c0.b;
        List<Z> listN = from.n();
        kotlin.jvm.internal.l.e(listN, "from.declaredTypeParameters");
        List<Z> list = listN;
        ArrayList arrayList = new ArrayList(Xe.m.y(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((Z) it.next()).i());
        }
        List<Z> listN2 = to.n();
        kotlin.jvm.internal.l.e(listN2, "to.declaredTypeParameters");
        List<Z> list2 = listN2;
        ArrayList arrayList2 = new ArrayList(Xe.m.y(list2, 10));
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            J jM = ((Z) it2.next()).m();
            kotlin.jvm.internal.l.e(jM, "it.defaultType");
            arrayList2.add(s2.d(jM));
        }
        return new b0(G.P(Xe.u.y0(arrayList, arrayList2)), false);
    }
}
