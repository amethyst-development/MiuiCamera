package yf;

import A3.s2;
import Bf.InterfaceC0752e;
import Bf.InterfaceC0755h;
import Cf.h;
import Xe.F;
import Xe.G;
import Xe.u;
import Xe.w;
import Xe.x;
import ag.C1196c;
import ag.C1197d;
import ag.C1199f;
import fg.AbstractC2610g;
import fg.v;
import hg.C2718b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import rg.AbstractC3250C;
import rg.C3251D;
import rg.J;
import rg.f0;
import yf.m;
import zf.EnumC3790c;

/* JADX INFO: loaded from: classes6.dex */
public final class f {
    /* JADX DEBUG: Multi-variable search result rejected for r1v7, resolved type: T */
    /* JADX WARN: Multi-variable type inference failed */
    public static final int a(AbstractC3250C abstractC3250C) {
        kotlin.jvm.internal.l.f(abstractC3250C, "<this>");
        Cf.c cVarA = abstractC3250C.getAnnotations().a(m.a.f30497q);
        if (cVarA == null) {
            return 0;
        }
        AbstractC2610g abstractC2610g = (AbstractC2610g) G.K(cVarA.b(), m.d);
        kotlin.jvm.internal.l.d(abstractC2610g, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.constants.IntValue");
        return ((Number) ((fg.m) abstractC2610g).f22162a).intValue();
    }

    public static final J b(j jVar, Cf.h hVar, AbstractC3250C abstractC3250C, List list, ArrayList arrayList, AbstractC3250C abstractC3250C2, boolean z4) {
        InterfaceC0752e interfaceC0752eJ;
        ArrayList arrayList2 = new ArrayList(list.size() + arrayList.size() + (abstractC3250C != null ? 1 : 0) + 1);
        List list2 = list;
        ArrayList arrayList3 = new ArrayList(Xe.m.y(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList3.add(s2.d((AbstractC3250C) it.next()));
        }
        arrayList2.addAll(arrayList3);
        Ag.a.e(arrayList2, abstractC3250C != null ? s2.d(abstractC3250C) : null);
        Iterator it2 = arrayList.iterator();
        int i10 = 0;
        while (true) {
            boolean zHasNext = it2.hasNext();
            Cf.h iVar = h.a.f1738a;
            if (!zHasNext) {
                arrayList2.add(s2.d(abstractC3250C2));
                int size = list.size() + arrayList.size() + (abstractC3250C == null ? 0 : 1);
                if (z4) {
                    interfaceC0752eJ = jVar.v(size);
                } else {
                    C1199f c1199f = m.f30443a;
                    interfaceC0752eJ = jVar.j("Function" + size);
                }
                if (abstractC3250C != null) {
                    C1196c c1196c = m.a.f30496p;
                    if (!hVar.e(c1196c)) {
                        ArrayList arrayListF0 = u.f0(hVar, new Cf.j(jVar, c1196c, x.f10169a));
                        hVar = arrayListF0.isEmpty() ? iVar : new Cf.i(arrayListF0);
                    }
                }
                if (!list.isEmpty()) {
                    int size2 = list.size();
                    C1196c c1196c2 = m.a.f30497q;
                    if (!hVar.e(c1196c2)) {
                        ArrayList arrayListF02 = u.f0(hVar, new Cf.j(jVar, c1196c2, F.I(new We.j(m.d, new fg.m(size2)))));
                        if (!arrayListF02.isEmpty()) {
                            iVar = new Cf.i(arrayListF02);
                        }
                        hVar = iVar;
                    }
                }
                return C3251D.d(Bg.l.w(hVar), interfaceC0752eJ, arrayList2);
            }
            Object next = it2.next();
            int i11 = i10 + 1;
            if (i10 < 0) {
                Xe.m.E();
                throw null;
            }
            arrayList2.add(s2.d((AbstractC3250C) next));
            i10 = i11;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v9, resolved type: T */
    /* JADX WARN: Multi-variable type inference failed */
    public static final C1199f c(AbstractC3250C abstractC3250C) {
        String str;
        Cf.c cVarA = abstractC3250C.getAnnotations().a(m.a.f30498r);
        if (cVarA == null) {
            return null;
        }
        Object objK0 = u.k0(cVarA.b().values());
        v vVar = objK0 instanceof v ? (v) objK0 : null;
        if (vVar != null && (str = (String) vVar.f22162a) != null) {
            if (!C1199f.h(str)) {
                str = null;
            }
            if (str != null) {
                return C1199f.f(str);
            }
        }
        return null;
    }

    public static final List<AbstractC3250C> d(AbstractC3250C abstractC3250C) {
        kotlin.jvm.internal.l.f(abstractC3250C, "<this>");
        h(abstractC3250C);
        int iA = a(abstractC3250C);
        if (iA == 0) {
            return w.f10168a;
        }
        List<f0> listSubList = abstractC3250C.B0().subList(0, iA);
        ArrayList arrayList = new ArrayList(Xe.m.y(listSubList, 10));
        Iterator<T> it = listSubList.iterator();
        while (it.hasNext()) {
            AbstractC3250C type = ((f0) it.next()).getType();
            kotlin.jvm.internal.l.e(type, "it.type");
            arrayList.add(type);
        }
        return arrayList;
    }

    public static final EnumC3790c e(InterfaceC0755h interfaceC0755h) {
        if (!(interfaceC0755h instanceof InterfaceC0752e) || !j.I(interfaceC0755h)) {
            return null;
        }
        C1197d c1197dH = C2718b.h(interfaceC0755h);
        if (!c1197dH.d() || c1197dH.f10867a.isEmpty()) {
            return null;
        }
        EnumC3790c.a aVar = EnumC3790c.f30799c;
        String strB = c1197dH.f().b();
        kotlin.jvm.internal.l.e(strB, "shortName().asString()");
        C1196c c1196cE = c1197dH.g().e();
        kotlin.jvm.internal.l.e(c1196cE, "toSafe().parent()");
        aVar.getClass();
        EnumC3790c.a.C0462a c0462aA = EnumC3790c.a.a(strB, c1196cE);
        if (c0462aA != null) {
            return c0462aA.f30804a;
        }
        return null;
    }

    public static final AbstractC3250C f(AbstractC3250C abstractC3250C) {
        kotlin.jvm.internal.l.f(abstractC3250C, "<this>");
        h(abstractC3250C);
        if (abstractC3250C.getAnnotations().a(m.a.f30496p) == null) {
            return null;
        }
        return abstractC3250C.B0().get(a(abstractC3250C)).getType();
    }

    public static final List<f0> g(AbstractC3250C abstractC3250C) {
        kotlin.jvm.internal.l.f(abstractC3250C, "<this>");
        h(abstractC3250C);
        List<f0> listB0 = abstractC3250C.B0();
        return listB0.subList(((!h(abstractC3250C) || abstractC3250C.getAnnotations().a(m.a.f30496p) == null) ? 0 : 1) + a(abstractC3250C), listB0.size() - 1);
    }

    public static final boolean h(AbstractC3250C abstractC3250C) {
        kotlin.jvm.internal.l.f(abstractC3250C, "<this>");
        InterfaceC0755h interfaceC0755hC = abstractC3250C.D0().c();
        if (interfaceC0755hC == null) {
            return false;
        }
        EnumC3790c enumC3790cE = e(interfaceC0755hC);
        return enumC3790cE == EnumC3790c.d || enumC3790cE == EnumC3790c.e;
    }

    public static final boolean i(AbstractC3250C abstractC3250C) {
        kotlin.jvm.internal.l.f(abstractC3250C, "<this>");
        InterfaceC0755h interfaceC0755hC = abstractC3250C.D0().c();
        return (interfaceC0755hC != null ? e(interfaceC0755hC) : null) == EnumC3790c.e;
    }
}
