package yf;

import Xe.u;
import ag.C1195b;
import ag.C1196c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import yf.m;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final LinkedHashSet f30420a;

    static {
        Set<k> set = k.e;
        ArrayList arrayList = new ArrayList(Xe.m.y(set, 10));
        for (k primitiveType : set) {
            kotlin.jvm.internal.l.f(primitiveType, "primitiveType");
            arrayList.add(m.f30450k.c(primitiveType.f30437a));
        }
        C1196c c1196cG = m.a.f30486f.g();
        kotlin.jvm.internal.l.e(c1196cG, "string.toSafe()");
        ArrayList arrayListG0 = u.g0(c1196cG, arrayList);
        C1196c c1196cG2 = m.a.f30488h.g();
        kotlin.jvm.internal.l.e(c1196cG2, "_boolean.toSafe()");
        ArrayList arrayListG02 = u.g0(c1196cG2, arrayListG0);
        C1196c c1196cG3 = m.a.f30490j.g();
        kotlin.jvm.internal.l.e(c1196cG3, "_enum.toSafe()");
        ArrayList arrayListG03 = u.g0(c1196cG3, arrayListG02);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = arrayListG03.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(C1195b.j((C1196c) it.next()));
        }
        f30420a = linkedHashSet;
    }
}
