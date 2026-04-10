package Kf;

import Bf.InterfaceC0748a;
import Bf.InterfaceC0752e;
import Bf.M;
import dg.j;

/* JADX INFO: loaded from: classes6.dex */
public final class p implements dg.j {
    @Override // dg.j
    public j.b a(InterfaceC0748a superDescriptor, InterfaceC0748a subDescriptor, InterfaceC0752e interfaceC0752e) {
        kotlin.jvm.internal.l.f(superDescriptor, "superDescriptor");
        kotlin.jvm.internal.l.f(subDescriptor, "subDescriptor");
        boolean z4 = subDescriptor instanceof M;
        j.b bVar = j.b.f21530c;
        if (!z4 || !(superDescriptor instanceof M)) {
            return bVar;
        }
        M m4 = (M) subDescriptor;
        M m10 = (M) superDescriptor;
        return !kotlin.jvm.internal.l.a(m4.getName(), m10.getName()) ? bVar : (Ag.c.w(m4) && Ag.c.w(m10)) ? j.b.f21529a : (Ag.c.w(m4) || Ag.c.w(m10)) ? j.b.b : bVar;
    }

    @Override // dg.j
    public j.a b() {
        return j.a.f21528c;
    }
}
