package yf;

import Bf.E;
import Bf.InterfaceC0755h;
import Bf.InterfaceC0758k;
import Xe.F;
import Xe.G;
import Xe.u;
import ag.C1195b;
import ag.C1199f;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import rg.AbstractC3250C;
import rg.o0;

/* JADX INFO: loaded from: classes6.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Set<C1199f> f30513a;
    public static final HashMap<C1195b, C1195b> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final HashMap<C1195b, C1195b> f30514c;
    public static final LinkedHashSet d;

    static {
        p[] pVarArrValues = p.values();
        ArrayList arrayList = new ArrayList(pVarArrValues.length);
        for (p pVar : pVarArrValues) {
            arrayList.add(pVar.b);
        }
        f30513a = u.w0(arrayList);
        o[] oVarArrValues = o.values();
        ArrayList arrayList2 = new ArrayList(oVarArrValues.length);
        for (o oVar : oVarArrValues) {
            arrayList2.add(oVar.f30510a);
        }
        u.w0(arrayList2);
        b = new HashMap<>();
        f30514c = new HashMap<>();
        G.O(new HashMap(F.H(4)), new We.j[]{new We.j(o.UBYTEARRAY, C1199f.f("ubyteArrayOf")), new We.j(o.USHORTARRAY, C1199f.f("ushortArrayOf")), new We.j(o.UINTARRAY, C1199f.f("uintArrayOf")), new We.j(o.ULONGARRAY, C1199f.f("ulongArrayOf"))});
        p[] pVarArrValues2 = p.values();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (p pVar2 : pVarArrValues2) {
            linkedHashSet.add(pVar2.f30512c.i());
        }
        d = linkedHashSet;
        for (p pVar3 : p.values()) {
            HashMap<C1195b, C1195b> map = b;
            C1195b c1195b = pVar3.f30512c;
            C1195b c1195b2 = pVar3.f30511a;
            map.put(c1195b, c1195b2);
            f30514c.put(c1195b2, pVar3.f30512c);
        }
    }

    public static final boolean a(AbstractC3250C abstractC3250C) {
        InterfaceC0755h interfaceC0755hC;
        if (o0.n(abstractC3250C) || (interfaceC0755hC = abstractC3250C.D0().c()) == null) {
            return false;
        }
        InterfaceC0758k interfaceC0758kD = interfaceC0755hC.d();
        return (interfaceC0758kD instanceof E) && kotlin.jvm.internal.l.a(((E) interfaceC0758kD).c(), m.f30450k) && f30513a.contains(interfaceC0755hC.getName());
    }
}
