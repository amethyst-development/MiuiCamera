package Of;

import A3.C0671c2;
import Bf.InterfaceC0749b;
import Bf.InterfaceC0755h;
import Bf.InterfaceC0758k;
import Bf.M;
import Ef.C0802e;
import ag.C1199f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kg.i;

/* JADX INFO: loaded from: classes6.dex */
public final class x extends y {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ int f6379p = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Rf.g f6380n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final e f6381o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(Nf.g gVar, Rf.g jClass, e eVar) {
        super(gVar, null);
        kotlin.jvm.internal.l.f(jClass, "jClass");
        this.f6380n = jClass;
        this.f6381o = eVar;
    }

    public static M v(M m4) {
        InterfaceC0749b.a kind = m4.getKind();
        kind.getClass();
        if (kind != InterfaceC0749b.a.b) {
            return m4;
        }
        Collection<? extends InterfaceC0749b> collectionK = m4.k();
        kotlin.jvm.internal.l.e(collectionK, "this.overriddenDescriptors");
        Collection<? extends InterfaceC0749b> collection = collectionK;
        ArrayList arrayList = new ArrayList(Xe.m.y(collection, 10));
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            M it2 = (M) it.next();
            kotlin.jvm.internal.l.e(it2, "it");
            arrayList.add(v(it2));
        }
        return (M) Xe.u.j0(Xe.u.s0(Xe.u.v0(arrayList)));
    }

    @Override // kg.j, kg.l
    public final InterfaceC0755h e(C1199f name, Jf.b location) {
        kotlin.jvm.internal.l.f(name, "name");
        kotlin.jvm.internal.l.f(location, "location");
        return null;
    }

    @Override // Of.o
    public final Set h(kg.d kindFilter, i.a.C0330a c0330a) {
        kotlin.jvm.internal.l.f(kindFilter, "kindFilter");
        return Xe.y.f10170a;
    }

    @Override // Of.o
    public final Set i(kg.d kindFilter, i.a.C0330a c0330a) {
        kotlin.jvm.internal.l.f(kindFilter, "kindFilter");
        Set setV0 = Xe.u.v0(this.e.invoke().b());
        e eVar = this.f6381o;
        x xVarO = Jg.i.o(eVar);
        Set<C1199f> setA = xVarO != null ? xVarO.a() : null;
        if (setA == null) {
            setA = Xe.y.f10170a;
        }
        setV0.addAll(setA);
        if (this.f6380n.v()) {
            setV0.addAll(Xe.m.A(yf.m.f30444c, yf.m.f30443a));
        }
        Nf.g gVar = this.b;
        setV0.addAll(gVar.f5867a.f5860x.e(gVar, eVar));
        return setV0;
    }

    @Override // Of.o
    public final void j(C1199f name, ArrayList arrayList) {
        kotlin.jvm.internal.l.f(name, "name");
        Nf.g gVar = this.b;
        Nf.c cVar = gVar.f5867a;
        cVar.f5860x.f(gVar, this.f6381o, name, arrayList);
    }

    @Override // Of.o
    public final b k() {
        return new a(this.f6380n, t.f6374a);
    }

    @Override // Of.o
    public final void m(LinkedHashSet linkedHashSet, C1199f name) {
        kotlin.jvm.internal.l.f(name, "name");
        e eVar = this.f6381o;
        x xVarO = Jg.i.o(eVar);
        Collection collectionW0 = xVarO == null ? Xe.y.f10170a : Xe.u.w0(xVarO.g(name, Jf.b.e));
        Nf.c cVar = this.b.f5867a;
        linkedHashSet.addAll(C0671c2.A(name, collectionW0, linkedHashSet, this.f6381o, cVar.f5842f, cVar.f5857u.e));
        if (this.f6380n.v()) {
            if (name.equals(yf.m.f30444c)) {
                linkedHashSet.add(dg.h.f(eVar));
            } else if (name.equals(yf.m.f30443a)) {
                linkedHashSet.add(dg.h.g(eVar));
            }
        }
    }

    @Override // Of.y, Of.o
    public final void n(C1199f name, ArrayList arrayList) {
        kotlin.jvm.internal.l.f(name, "name");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        C0802e c0802e = new C0802e(name, 1);
        e eVar = this.f6381o;
        Ag.b.b(Bg.l.q(eVar), s.f6373a, new w(eVar, linkedHashSet, c0802e));
        boolean zIsEmpty = arrayList.isEmpty();
        Nf.g gVar = this.b;
        if (zIsEmpty) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : linkedHashSet) {
                M mV = v((M) obj);
                Object arrayList2 = linkedHashMap.get(mV);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    linkedHashMap.put(mV, arrayList2);
                }
                ((List) arrayList2).add(obj);
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator it = linkedHashMap.entrySet().iterator();
            while (it.hasNext()) {
                Collection collection = (Collection) ((Map.Entry) it.next()).getValue();
                Nf.c cVar = gVar.f5867a;
                Xe.q.H(arrayList3, C0671c2.A(name, collection, arrayList, this.f6381o, cVar.f5842f, cVar.f5857u.e));
            }
            arrayList.addAll(arrayList3);
        } else {
            Nf.c cVar2 = gVar.f5867a;
            arrayList.addAll(C0671c2.A(name, linkedHashSet, arrayList, this.f6381o, cVar2.f5842f, cVar2.f5857u.e));
        }
        if (this.f6380n.v() && name.equals(yf.m.b)) {
            Ag.a.e(arrayList, dg.h.e(eVar));
        }
    }

    @Override // Of.o
    public final Set o(kg.d kindFilter) {
        kotlin.jvm.internal.l.f(kindFilter, "kindFilter");
        Set setV0 = Xe.u.v0(this.e.invoke().f());
        u uVar = u.f6375a;
        e eVar = this.f6381o;
        Ag.b.b(Bg.l.q(eVar), s.f6373a, new w(eVar, setV0, uVar));
        if (this.f6380n.v()) {
            setV0.add(yf.m.b);
        }
        return setV0;
    }

    @Override // Of.o
    public final InterfaceC0758k q() {
        return this.f6381o;
    }
}
