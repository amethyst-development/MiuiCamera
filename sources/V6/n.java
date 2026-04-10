package V6;

import J6.AbstractC0891a;
import R6.C1042d;
import R6.C1043e;
import java.io.Serializable;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class n extends U6.d implements Serializable {
    public static void a(C1042d c1042d, U6.b bVar, L6.n nVar, AbstractC0891a abstractC0891a, HashMap map) {
        String strY;
        if (!bVar.a() && (strY = abstractC0891a.Y(c1042d)) != null) {
            bVar = new U6.b(bVar.f8774a, strY);
        }
        U6.b bVar2 = new U6.b(bVar.f8774a, null);
        if (map.containsKey(bVar2)) {
            if (!bVar.a() || ((U6.b) map.get(bVar2)).a()) {
                return;
            }
            map.put(bVar2, bVar);
            return;
        }
        map.put(bVar2, bVar);
        List<U6.b> listX = abstractC0891a.X(c1042d);
        if (listX == null || listX.isEmpty()) {
            return;
        }
        for (U6.b bVar3 : listX) {
            a(C1043e.g(nVar, bVar3.f8774a), bVar3, nVar, abstractC0891a, map);
        }
    }

    public static void b(C1042d c1042d, U6.b bVar, L6.n nVar, HashSet hashSet, LinkedHashMap linkedHashMap) {
        List<U6.b> listX;
        String strY;
        AbstractC0891a abstractC0891aD = nVar.d();
        if (!bVar.a() && (strY = abstractC0891aD.Y(c1042d)) != null) {
            bVar = new U6.b(bVar.f8774a, strY);
        }
        if (bVar.a()) {
            linkedHashMap.put(bVar.f8775c, bVar);
        }
        if (!hashSet.add(bVar.f8774a) || (listX = abstractC0891aD.X(c1042d)) == null || listX.isEmpty()) {
            return;
        }
        for (U6.b bVar2 : listX) {
            b(C1043e.g(nVar, bVar2.f8774a), bVar2, nVar, hashSet, linkedHashMap);
        }
    }

    public static ArrayList c(Class cls, HashSet hashSet, LinkedHashMap linkedHashMap) {
        ArrayList arrayList = new ArrayList(linkedHashMap.values());
        Iterator it = linkedHashMap.values().iterator();
        while (it.hasNext()) {
            hashSet.remove(((U6.b) it.next()).f8774a);
        }
        Iterator it2 = hashSet.iterator();
        while (it2.hasNext()) {
            Class cls2 = (Class) it2.next();
            if (cls2 != cls || !Modifier.isAbstract(cls2.getModifiers())) {
                arrayList.add(new U6.b(cls2, null));
            }
        }
        return arrayList;
    }

    public final ArrayList d(L6.n nVar, R6.j jVar, J6.i iVar) {
        Class<?> clsE;
        List<U6.b> listX;
        AbstractC0891a abstractC0891aD = nVar.d();
        if (iVar != null) {
            clsE = iVar.f3983a;
        } else {
            if (jVar == null) {
                throw new IllegalArgumentException("Both property and base type are nulls");
            }
            clsE = jVar.e();
        }
        HashMap map = new HashMap();
        if (jVar != null && (listX = abstractC0891aD.X(jVar)) != null) {
            for (U6.b bVar : listX) {
                a(C1043e.g(nVar, bVar.f8774a), bVar, nVar, abstractC0891aD, map);
            }
        }
        a(C1043e.g(nVar, clsE), new U6.b(clsE, null), nVar, abstractC0891aD, map);
        return new ArrayList(map.values());
    }

    public final ArrayList e(L6.n nVar, C1042d c1042d) {
        Class<?> cls = c1042d.b;
        HashSet hashSet = new HashSet();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        b(c1042d, new U6.b(cls, null), nVar, hashSet, linkedHashMap);
        return c(cls, hashSet, linkedHashMap);
    }

    public final ArrayList f(L6.n nVar, R6.j jVar, J6.i iVar) {
        List<U6.b> listX;
        AbstractC0891a abstractC0891aD = nVar.d();
        Class<?> cls = iVar.f3983a;
        HashSet hashSet = new HashSet();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        b(C1043e.g(nVar, cls), new U6.b(cls, null), nVar, hashSet, linkedHashMap);
        if (jVar != null && (listX = abstractC0891aD.X(jVar)) != null) {
            for (U6.b bVar : listX) {
                b(C1043e.g(nVar, bVar.f8774a), bVar, nVar, hashSet, linkedHashMap);
            }
        }
        return c(cls, hashSet, linkedHashMap);
    }
}
