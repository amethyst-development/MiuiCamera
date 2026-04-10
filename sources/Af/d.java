package Af;

import Bf.InterfaceC0752e;
import ag.C1195b;
import ag.C1196c;
import ag.C1197d;
import hg.C2718b;

/* JADX INFO: loaded from: classes6.dex */
public final class d {
    public static InterfaceC0752e a(InterfaceC0752e interfaceC0752e) {
        C1197d c1197dG = dg.i.g(interfaceC0752e);
        String str = c.f923a;
        C1196c c1196c = c.f930k.get(c1197dG);
        if (c1196c != null) {
            return C2718b.e(interfaceC0752e).i(c1196c);
        }
        throw new IllegalArgumentException("Given class " + interfaceC0752e + " is not a read-only collection");
    }

    public static InterfaceC0752e b(C1196c c1196c, yf.j builtIns) {
        kotlin.jvm.internal.l.f(builtIns, "builtIns");
        String str = c.f923a;
        C1195b c1195b = c.f927h.get(c1196c.i());
        if (c1195b != null) {
            return builtIns.i(c1195b.b());
        }
        return null;
    }
}
