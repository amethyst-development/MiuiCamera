package G7;

import Bf.InterfaceC0749b;
import Bf.InterfaceC0767u;
import Xe.q;
import Xe.u;
import Xe.w;
import ag.C1199f;
import dg.m;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kg.l;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.l;
import lf.InterfaceC2906a;
import rg.AbstractC3250C;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends Lambda implements InterfaceC2906a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3067a;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(Object obj, int i10) {
        super(0);
        this.f3067a = i10;
        this.b = obj;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:62:0x013a */
    /* JADX DEBUG: Type inference failed for r4v4. Raw type applied. Possible types: java.util.Iterator<T>, java.util.Iterator */
    /* JADX DEBUG: Type inference failed for r6v10. Raw type applied. Possible types: java.util.Iterator<T>, java.util.Iterator */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r7v4, types: [Xe.w] */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v7, types: [java.util.ArrayList] */
    @Override // lf.InterfaceC2906a
    public final Object invoke() {
        ?? arrayList;
        switch (this.f3067a) {
            case 0:
                return new T7.b(((f) this.b).f3074a);
            default:
                kg.f fVar = (kg.f) this.b;
                List<InterfaceC0767u> listH = fVar.h();
                List<InterfaceC0767u> list = listH;
                ArrayList arrayList2 = new ArrayList(3);
                Collection<AbstractC3250C> collectionG = fVar.b.i().g();
                l.e(collectionG, "containingClass.typeConstructor.supertypes");
                ArrayList arrayList3 = new ArrayList();
                Iterator it = collectionG.iterator();
                while (it.hasNext()) {
                    q.H(arrayList3, l.a.a(((AbstractC3250C) it.next()).l(), null, 3));
                }
                ArrayList arrayList4 = new ArrayList();
                for (Object obj : arrayList3) {
                    if (obj instanceof InterfaceC0749b) {
                        arrayList4.add(obj);
                    }
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Object obj2 : arrayList4) {
                    C1199f name = ((InterfaceC0749b) obj2).getName();
                    Object arrayList5 = linkedHashMap.get(name);
                    if (arrayList5 == null) {
                        arrayList5 = new ArrayList();
                        linkedHashMap.put(name, arrayList5);
                    }
                    ((List) arrayList5).add(obj2);
                }
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    C1199f c1199f = (C1199f) entry.getKey();
                    List list2 = (List) entry.getValue();
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    for (Object obj3 : list2) {
                        Boolean boolValueOf = Boolean.valueOf(((InterfaceC0749b) obj3) instanceof InterfaceC0767u);
                        Object arrayList6 = linkedHashMap2.get(boolValueOf);
                        if (arrayList6 == null) {
                            arrayList6 = new ArrayList();
                            linkedHashMap2.put(boolValueOf, arrayList6);
                        }
                        ((List) arrayList6).add(obj3);
                    }
                    for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
                        boolean zBooleanValue = ((Boolean) entry2.getKey()).booleanValue();
                        List list3 = (List) entry2.getValue();
                        m mVar = m.e;
                        List list4 = list3;
                        if (zBooleanValue) {
                            arrayList = new ArrayList();
                            for (Object obj4 : listH) {
                                if (kotlin.jvm.internal.l.a(((InterfaceC0767u) obj4).getName(), c1199f)) {
                                    arrayList.add(obj4);
                                }
                            }
                        } else {
                            arrayList = w.f10168a;
                        }
                        mVar.h(c1199f, list4, (Collection) arrayList, fVar.b, new kg.e(arrayList2, fVar));
                    }
                }
                return u.h0(list, Ag.a.h(arrayList2));
        }
    }
}
