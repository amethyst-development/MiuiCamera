package kg;

import Bf.InterfaceC0748a;
import Bf.InterfaceC0758k;
import Bf.T;
import Xe.u;
import ag.C1199f;
import dg.s;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kg.i;
import kotlin.jvm.internal.Lambda;
import rg.AbstractC3250C;
import zg.C3793a;

/* JADX INFO: loaded from: classes6.dex */
public final class q extends kg.a {
    public final i b;

    public static final class a {
        public static i a(String message, Collection types) {
            kotlin.jvm.internal.l.f(message, "message");
            kotlin.jvm.internal.l.f(types, "types");
            Collection collection = types;
            ArrayList arrayList = new ArrayList(Xe.m.y(collection, 10));
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                arrayList.add(((AbstractC3250C) it.next()).l());
            }
            Ag.f fVarB = C3793a.b(arrayList);
            int i10 = fVarB.f981a;
            i bVar = i10 != 0 ? i10 != 1 ? new kg.b(message, (i[]) fVarB.toArray(new i[0])) : (i) fVarB.get(0) : i.b.b;
            return fVarB.f981a <= 1 ? bVar : new q(bVar);
        }
    }

    public static final class b extends Lambda implements lf.l<InterfaceC0748a, InterfaceC0748a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f23375a = new b(1);

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.l
        public final InterfaceC0748a invoke(InterfaceC0748a interfaceC0748a) {
            InterfaceC0748a selectMostSpecificInEachOverridableGroup = interfaceC0748a;
            kotlin.jvm.internal.l.f(selectMostSpecificInEachOverridableGroup, "$this$selectMostSpecificInEachOverridableGroup");
            return selectMostSpecificInEachOverridableGroup;
        }
    }

    public static final class c extends Lambda implements lf.l<T, InterfaceC0748a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f23376a = new c(1);

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.l
        public final InterfaceC0748a invoke(T t10) {
            T selectMostSpecificInEachOverridableGroup = t10;
            kotlin.jvm.internal.l.f(selectMostSpecificInEachOverridableGroup, "$this$selectMostSpecificInEachOverridableGroup");
            return selectMostSpecificInEachOverridableGroup;
        }
    }

    public q(i iVar) {
        this.b = iVar;
    }

    @Override // kg.a, kg.i
    public final Collection b(C1199f name, Jf.b bVar) {
        kotlin.jvm.internal.l.f(name, "name");
        return s.a(super.b(name, bVar), r.f23377a);
    }

    @Override // kg.a, kg.l
    public final Collection<InterfaceC0758k> d(d kindFilter, lf.l<? super C1199f, Boolean> nameFilter) {
        kotlin.jvm.internal.l.f(kindFilter, "kindFilter");
        kotlin.jvm.internal.l.f(nameFilter, "nameFilter");
        Collection<InterfaceC0758k> collectionD = super.d(kindFilter, nameFilter);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : collectionD) {
            if (((InterfaceC0758k) obj) instanceof InterfaceC0748a) {
                arrayList.add(obj);
            } else {
                arrayList2.add(obj);
            }
        }
        return u.h0(s.a(arrayList, b.f23375a), arrayList2);
    }

    @Override // kg.a, kg.i
    public final Collection<T> g(C1199f name, Jf.b bVar) {
        kotlin.jvm.internal.l.f(name, "name");
        return s.a(super.g(name, bVar), c.f23376a);
    }

    @Override // kg.a
    public final i i() {
        return this.b;
    }
}
