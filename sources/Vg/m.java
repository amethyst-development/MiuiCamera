package Vg;

import Rg.e;
import Rg.f;
import Vg.g;
import Xe.G;
import Xe.x;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes6.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g.a<Map<String, Integer>> f9435a = new g.a<>();

    public static final void a(LinkedHashMap linkedHashMap, Rg.d dVar, String str, int i10) {
        String str2 = kotlin.jvm.internal.l.a(dVar.getKind(), e.b.f8286a) ? "enum value" : "property";
        if (!linkedHashMap.containsKey(str)) {
            linkedHashMap.put(str, Integer.valueOf(i10));
            return;
        }
        String message = "The suggested name '" + str + "' for " + str2 + ' ' + dVar.f(i10) + " is already one of the names for " + str2 + ' ' + dVar.f(((Number) G.K(linkedHashMap, str)).intValue()) + " in " + dVar;
        kotlin.jvm.internal.l.f(message, "message");
        throw new k(message);
    }

    public static final int b(final Rg.d dVar, final Ug.b json, String name) {
        kotlin.jvm.internal.l.f(dVar, "<this>");
        kotlin.jvm.internal.l.f(json, "json");
        kotlin.jvm.internal.l.f(name, "name");
        Ug.d dVar2 = json.f8817a;
        boolean z4 = dVar2.f8828m;
        g.a<Map<String, Integer>> aVar = f9435a;
        g gVar = json.f8818c;
        if (z4 && kotlin.jvm.internal.l.a(dVar.getKind(), e.b.f8286a)) {
            String lowerCase = name.toLowerCase(Locale.ROOT);
            kotlin.jvm.internal.l.e(lowerCase, "toLowerCase(...)");
            InterfaceC2906a interfaceC2906a = new InterfaceC2906a() { // from class: Vg.l
                @Override // lf.InterfaceC2906a
                public final Object invoke() {
                    String lowerCase2;
                    String[] strArrNames;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    Ug.b bVar = json;
                    boolean z7 = bVar.f8817a.f8828m;
                    Rg.d dVar3 = dVar;
                    boolean z10 = z7 && kotlin.jvm.internal.l.a(dVar3.getKind(), e.b.f8286a);
                    m.c(dVar3, bVar);
                    int iE = dVar3.e();
                    for (int i10 = 0; i10 < iE; i10++) {
                        List<Annotation> listG = dVar3.g(i10);
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : listG) {
                            if (obj instanceof Ug.e) {
                                arrayList.add(obj);
                            }
                        }
                        Ug.e eVar = (Ug.e) Xe.u.l0(arrayList);
                        if (eVar != null && (strArrNames = eVar.names()) != null) {
                            for (String lowerCase3 : strArrNames) {
                                if (z10) {
                                    lowerCase3 = lowerCase3.toLowerCase(Locale.ROOT);
                                    kotlin.jvm.internal.l.e(lowerCase3, "toLowerCase(...)");
                                }
                                m.a(linkedHashMap, dVar3, lowerCase3, i10);
                            }
                        }
                        if (z10) {
                            lowerCase2 = dVar3.f(i10).toLowerCase(Locale.ROOT);
                            kotlin.jvm.internal.l.e(lowerCase2, "toLowerCase(...)");
                        } else {
                            lowerCase2 = null;
                        }
                        if (lowerCase2 != null) {
                            m.a(linkedHashMap, dVar3, lowerCase2, i10);
                        }
                    }
                    return linkedHashMap.isEmpty() ? x.f10169a : linkedHashMap;
                }
            };
            gVar.getClass();
            Object objA = gVar.a(dVar, aVar);
            if (objA == null) {
                objA = interfaceC2906a.invoke();
                ConcurrentHashMap concurrentHashMap = gVar.f9432a;
                Object concurrentHashMap2 = concurrentHashMap.get(dVar);
                if (concurrentHashMap2 == null) {
                    concurrentHashMap2 = new ConcurrentHashMap(2);
                    concurrentHashMap.put(dVar, concurrentHashMap2);
                }
                ((Map) concurrentHashMap2).put(aVar, objA);
            }
            Integer num = (Integer) ((Map) objA).get(lowerCase);
            if (num != null) {
                return num.intValue();
            }
            return -3;
        }
        c(dVar, json);
        int iC = dVar.c(name);
        if (iC != -3 || !dVar2.f8827l) {
            return iC;
        }
        InterfaceC2906a interfaceC2906a2 = new InterfaceC2906a() { // from class: Vg.l
            @Override // lf.InterfaceC2906a
            public final Object invoke() {
                String lowerCase2;
                String[] strArrNames;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Ug.b bVar = json;
                boolean z7 = bVar.f8817a.f8828m;
                Rg.d dVar3 = dVar;
                boolean z10 = z7 && kotlin.jvm.internal.l.a(dVar3.getKind(), e.b.f8286a);
                m.c(dVar3, bVar);
                int iE = dVar3.e();
                for (int i10 = 0; i10 < iE; i10++) {
                    List<Annotation> listG = dVar3.g(i10);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : listG) {
                        if (obj instanceof Ug.e) {
                            arrayList.add(obj);
                        }
                    }
                    Ug.e eVar = (Ug.e) Xe.u.l0(arrayList);
                    if (eVar != null && (strArrNames = eVar.names()) != null) {
                        for (String lowerCase3 : strArrNames) {
                            if (z10) {
                                lowerCase3 = lowerCase3.toLowerCase(Locale.ROOT);
                                kotlin.jvm.internal.l.e(lowerCase3, "toLowerCase(...)");
                            }
                            m.a(linkedHashMap, dVar3, lowerCase3, i10);
                        }
                    }
                    if (z10) {
                        lowerCase2 = dVar3.f(i10).toLowerCase(Locale.ROOT);
                        kotlin.jvm.internal.l.e(lowerCase2, "toLowerCase(...)");
                    } else {
                        lowerCase2 = null;
                    }
                    if (lowerCase2 != null) {
                        m.a(linkedHashMap, dVar3, lowerCase2, i10);
                    }
                }
                return linkedHashMap.isEmpty() ? x.f10169a : linkedHashMap;
            }
        };
        gVar.getClass();
        Object objA2 = gVar.a(dVar, aVar);
        if (objA2 == null) {
            objA2 = interfaceC2906a2.invoke();
            ConcurrentHashMap concurrentHashMap3 = gVar.f9432a;
            Object concurrentHashMap4 = concurrentHashMap3.get(dVar);
            if (concurrentHashMap4 == null) {
                concurrentHashMap4 = new ConcurrentHashMap(2);
                concurrentHashMap3.put(dVar, concurrentHashMap4);
            }
            ((Map) concurrentHashMap4).put(aVar, objA2);
        }
        Integer num2 = (Integer) ((Map) objA2).get(name);
        if (num2 != null) {
            return num2.intValue();
        }
        return -3;
    }

    public static final void c(Rg.d dVar, Ug.b json) {
        kotlin.jvm.internal.l.f(dVar, "<this>");
        kotlin.jvm.internal.l.f(json, "json");
        kotlin.jvm.internal.l.a(dVar.getKind(), f.a.f8287a);
    }
}
