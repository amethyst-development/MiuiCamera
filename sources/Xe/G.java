package Xe;

import java.util.AbstractMap;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public class G extends F {
    public static <K, V> V K(Map<K, ? extends V> map, K k10) {
        kotlin.jvm.internal.l.f(map, "<this>");
        if (map instanceof E) {
            return (V) ((E) map).b();
        }
        V v2 = map.get(k10);
        if (v2 != null || map.containsKey(k10)) {
            return v2;
        }
        throw new NoSuchElementException("Key " + k10 + " is missing in the map.");
    }

    public static <K, V> Map<K, V> L(We.j<? extends K, ? extends V>... jVarArr) {
        if (jVarArr.length <= 0) {
            return x.f10169a;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(F.H(jVarArr.length));
        O(linkedHashMap, jVarArr);
        return linkedHashMap;
    }

    public static Map M(Map map, Set set) {
        LinkedHashMap linkedHashMapS = S(map);
        Set setKeySet = linkedHashMapS.keySet();
        kotlin.jvm.internal.l.f(setKeySet, "<this>");
        setKeySet.removeAll(set);
        int size = linkedHashMapS.size();
        return size != 0 ? size != 1 ? linkedHashMapS : F.J(linkedHashMapS) : x.f10169a;
    }

    public static LinkedHashMap N(We.j... jVarArr) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(F.H(jVarArr.length));
        O(linkedHashMap, jVarArr);
        return linkedHashMap;
    }

    public static final void O(AbstractMap abstractMap, We.j[] jVarArr) {
        for (We.j jVar : jVarArr) {
            abstractMap.put(jVar.f9910a, jVar.b);
        }
    }

    public static Map P(List list) {
        boolean z4 = list instanceof Collection;
        x xVar = x.f10169a;
        if (!z4) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            R(list, linkedHashMap);
            int size = linkedHashMap.size();
            return size != 0 ? size != 1 ? linkedHashMap : F.J(linkedHashMap) : xVar;
        }
        List list2 = list;
        int size2 = list2.size();
        if (size2 == 0) {
            return xVar;
        }
        if (size2 == 1) {
            return F.I((We.j) (list instanceof List ? list.get(0) : list2.iterator().next()));
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(F.H(list2.size()));
        R(list, linkedHashMap2);
        return linkedHashMap2;
    }

    public static <K, V> Map<K, V> Q(Map<? extends K, ? extends V> map) {
        kotlin.jvm.internal.l.f(map, "<this>");
        int size = map.size();
        return size != 0 ? size != 1 ? S(map) : F.J(map) : x.f10169a;
    }

    public static final void R(List list, LinkedHashMap linkedHashMap) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            We.j jVar = (We.j) it.next();
            linkedHashMap.put(jVar.f9910a, jVar.b);
        }
    }

    public static LinkedHashMap S(Map map) {
        kotlin.jvm.internal.l.f(map, "<this>");
        return new LinkedHashMap(map);
    }
}
