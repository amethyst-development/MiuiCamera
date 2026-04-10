package Kf;

import ag.C1195b;
import ag.C1196c;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final LinkedHashMap f4464a;
    public static final Map<C1196c, C1196c> b;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        f4464a = linkedHashMap;
        b(ag.i.f10888q, a("java.util.ArrayList", "java.util.LinkedList"));
        b(ag.i.f10889r, a("java.util.HashSet", "java.util.TreeSet", "java.util.LinkedHashSet"));
        b(ag.i.f10890s, a("java.util.HashMap", "java.util.TreeMap", "java.util.LinkedHashMap", "java.util.concurrent.ConcurrentHashMap", "java.util.concurrent.ConcurrentSkipListMap"));
        b(C1195b.j(new C1196c("java.util.function.Function")), a("java.util.function.UnaryOperator"));
        b(C1195b.j(new C1196c("java.util.function.BiFunction")), a("java.util.function.BinaryOperator"));
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            arrayList.add(new We.j(((C1195b) entry.getKey()).b(), ((C1195b) entry.getValue()).b()));
        }
        b = Xe.G.P(arrayList);
    }

    public static ArrayList a(String... strArr) {
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(C1195b.j(new C1196c(str)));
        }
        return arrayList;
    }

    public static void b(C1195b c1195b, ArrayList arrayList) {
        for (Object obj : arrayList) {
            f4464a.put(obj, c1195b);
        }
    }
}
