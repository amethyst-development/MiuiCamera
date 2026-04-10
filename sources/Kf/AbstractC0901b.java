package Kf;

import Bf.InterfaceC0752e;
import ag.C1196c;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: Kf.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC0901b<TAnnotation> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final LinkedHashMap f4442c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w f4443a;
    public final ConcurrentHashMap<Object, TAnnotation> b;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (EnumC0902c enumC0902c : EnumC0902c.values()) {
            String str = enumC0902c.f4447a;
            if (linkedHashMap.get(str) == null) {
                linkedHashMap.put(str, enumC0902c);
            }
        }
        f4442c = linkedHashMap;
    }

    public AbstractC0901b(w javaTypeEnhancementState) {
        kotlin.jvm.internal.l.f(javaTypeEnhancementState, "javaTypeEnhancementState");
        this.f4443a = javaTypeEnhancementState;
        this.b = new ConcurrentHashMap<>();
    }

    public abstract ArrayList a(Object obj, boolean z4);

    /* JADX DEBUG: Multi-variable search result rejected for r7v5, resolved type: A */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x012a  */
    /* JADX WARN: Type inference failed for: r13v2, types: [java.lang.Object, java.util.Map] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final x b(x xVar, Cf.h annotations) {
        r rVar;
        F fJ;
        r rVar2;
        TAnnotation tannotationD;
        TAnnotation next;
        We.j jVar;
        boolean z4;
        Sf.l lVarC;
        r rVar3;
        kotlin.jvm.internal.l.f(annotations, "annotations");
        w wVar = this.f4443a;
        if (wVar.f4475c) {
            return xVar;
        }
        ArrayList<r> arrayList = new ArrayList();
        for (Cf.c cVar : annotations) {
            F f10 = F.WARN;
            F f11 = F.IGNORE;
            if (!wVar.f4475c && (rVar = (r) C0903d.f4451g.get(e(cVar))) != null) {
                C1196c c1196cE = e(cVar);
                if (c1196cE == null || !C0903d.f4450f.containsKey(c1196cE)) {
                    fJ = j(cVar);
                    if (fJ == null) {
                        fJ = wVar.f4474a.f4479a;
                    }
                } else {
                    fJ = (F) wVar.b.invoke(c1196cE);
                }
                if (fJ == f11) {
                    fJ = null;
                }
                if (fJ == null) {
                    rVar2 = null;
                } else {
                    Sf.l lVarA = Sf.l.a(rVar.f4466a, null, fJ == f10, 1);
                    Collection<EnumC0902c> qualifierApplicabilityTypes = rVar.b;
                    kotlin.jvm.internal.l.f(qualifierApplicabilityTypes, "qualifierApplicabilityTypes");
                    rVar2 = new r(lVarA, qualifierApplicabilityTypes, rVar.f4467c);
                }
            }
            if (rVar2 != null) {
                rVar3 = rVar2;
            } else if (!wVar.f4474a.d && (tannotationD = d(cVar, C0903d.f4449c)) != null) {
                Iterator<TAnnotation> it = g(cVar).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (k(next) != null) {
                        break;
                    }
                }
                if (next == null) {
                    jVar = null;
                } else {
                    ArrayList arrayListA = a(tannotationD, true);
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    Iterator it2 = arrayListA.iterator();
                    while (it2.hasNext()) {
                        EnumC0902c enumC0902c = (EnumC0902c) f4442c.get((String) it2.next());
                        if (enumC0902c != null) {
                            linkedHashSet.add(enumC0902c);
                        }
                    }
                    if (linkedHashSet.contains(EnumC0902c.TYPE_USE)) {
                        Set setV = Xe.k.V(EnumC0902c.values());
                        EnumC0902c enumC0902c2 = EnumC0902c.TYPE_PARAMETER_BOUNDS;
                        LinkedHashSet linkedHashSet2 = new LinkedHashSet(Xe.F.H(setV.size()));
                        boolean z7 = false;
                        for (Object obj : setV) {
                            if (z7 || !kotlin.jvm.internal.l.a(obj, enumC0902c2)) {
                                z4 = true;
                            } else {
                                z7 = true;
                                z4 = false;
                            }
                            if (z4) {
                                linkedHashSet2.add(obj);
                            }
                        }
                        linkedHashSet = Xe.I.B(linkedHashSet2, linkedHashSet);
                    }
                    jVar = new We.j(next, linkedHashSet);
                }
                if (jVar == null) {
                    rVar3 = null;
                } else {
                    Set set = (Set) jVar.b;
                    F fJ2 = j(cVar);
                    A a10 = jVar.f9910a;
                    if (fJ2 == null && (fJ2 = j(a10)) == null) {
                        fJ2 = wVar.f4474a.f4479a;
                    }
                    fJ2.getClass();
                    if (fJ2 != f11 && (lVarC = c(C0900a.f4441a, a10)) != null) {
                        rVar3 = new r(Sf.l.a(lVarC, null, fJ2 == f10, 1), set);
                    }
                }
            }
            if (rVar3 != null) {
                arrayList.add(rVar3);
            }
        }
        if (arrayList.isEmpty()) {
            return xVar;
        }
        EnumMap enumMap = xVar != null ? new EnumMap((EnumMap) xVar.f4477a) : new EnumMap(EnumC0902c.class);
        boolean z10 = false;
        for (r rVar4 : arrayList) {
            Iterator<EnumC0902c> it3 = rVar4.b.iterator();
            while (it3.hasNext()) {
                enumMap.put(it3.next(), rVar4);
                z10 = true;
            }
        }
        return !z10 ? xVar : new x(enumMap);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    public final Sf.l c(lf.l lVar, Object obj) {
        Sf.l lVarI;
        Sf.l lVarI2 = i(obj, ((Boolean) lVar.invoke(obj)).booleanValue());
        if (lVarI2 != null) {
            return lVarI2;
        }
        TAnnotation tannotationK = k(obj);
        if (tannotationK == null) {
            return null;
        }
        F fJ = j(obj);
        if (fJ == null) {
            fJ = this.f4443a.f4474a.f4479a;
        }
        fJ.getClass();
        if (fJ == F.IGNORE || (lVarI = i(tannotationK, ((Boolean) lVar.invoke(tannotationK)).booleanValue())) == null) {
            return null;
        }
        return Sf.l.a(lVarI, null, fJ == F.WARN, 1);
    }

    public final TAnnotation d(TAnnotation tannotation, C1196c c1196c) {
        for (TAnnotation tannotation2 : g(tannotation)) {
            if (kotlin.jvm.internal.l.a(e(tannotation2), c1196c)) {
                return tannotation2;
            }
        }
        return null;
    }

    public abstract C1196c e(TAnnotation tannotation);

    public abstract InterfaceC0752e f(Object obj);

    public abstract Iterable<TAnnotation> g(TAnnotation tannotation);

    public final boolean h(TAnnotation tannotation, C1196c c1196c) {
        Iterable<TAnnotation> iterableG = g(tannotation);
        if ((iterableG instanceof Collection) && ((Collection) iterableG).isEmpty()) {
            return false;
        }
        Iterator<TAnnotation> it = iterableG.iterator();
        while (it.hasNext()) {
            if (kotlin.jvm.internal.l.a(e(it.next()), c1196c)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0081, code lost:
    
        if (r9.equals("ALWAYS") != false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x008a, code lost:
    
        if (r9.equals("UNKNOWN") == false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0093, code lost:
    
        if (r9.equals("NEVER") == false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x009c, code lost:
    
        if (r9.equals("MAYBE") == false) goto L45;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Sf.l i(TAnnotation tannotation, boolean z4) {
        C1196c c1196cE = e(tannotation);
        if (c1196cE == null) {
            return null;
        }
        F f10 = (F) this.f4443a.b.invoke(c1196cE);
        f10.getClass();
        if (f10 == F.IGNORE) {
            return null;
        }
        boolean zContains = C.f4407g.contains(c1196cE);
        Sf.k kVar = Sf.k.b;
        boolean z7 = true;
        if (!zContains) {
            boolean zContains2 = C.f4410j.contains(c1196cE);
            Sf.k kVar2 = Sf.k.f8437c;
            if (!zContains2) {
                if (!(c1196cE.equals(C.f4404a) ? true : c1196cE.equals(C.d))) {
                    boolean zEquals = c1196cE.equals(C.b) ? true : c1196cE.equals(C.e);
                    Sf.k kVar3 = Sf.k.f8436a;
                    if (zEquals) {
                        kVar = kVar3;
                    } else if (c1196cE.equals(C.f4408h)) {
                        String str = (String) Xe.u.V(a(tannotation, false));
                        if (str != null) {
                            switch (str.hashCode()) {
                                case 73135176:
                                    break;
                                case 74175084:
                                    break;
                                case 433141802:
                                    break;
                                case 1933739535:
                                    break;
                            }
                            return null;
                        }
                        kVar = kVar2;
                    } else if (!c1196cE.equals(C.f4411k)) {
                        if (!c1196cE.equals(C.f4412l) && !c1196cE.equals(C.f4414n)) {
                            if (!c1196cE.equals(C.f4413m)) {
                                return null;
                            }
                        }
                    }
                }
            }
        }
        if (!(f10 == F.WARN) && !z4) {
            z7 = false;
        }
        return new Sf.l(kVar, z7);
    }

    public final F j(TAnnotation tannotation) {
        String str;
        w wVar = this.f4443a;
        F f10 = wVar.f4474a.f4480c.get(e(tannotation));
        if (f10 != null) {
            return f10;
        }
        TAnnotation tannotationD = d(tannotation, C0903d.d);
        if (tannotationD == null || (str = (String) Xe.u.V(a(tannotationD, false))) == null) {
            return null;
        }
        F f11 = wVar.f4474a.b;
        if (f11 != null) {
            return f11;
        }
        int iHashCode = str.hashCode();
        if (iHashCode == -2137067054) {
            if (str.equals("IGNORE")) {
                return F.IGNORE;
            }
            return null;
        }
        if (iHashCode == -1838656823) {
            if (str.equals("STRICT")) {
                return F.STRICT;
            }
            return null;
        }
        if (iHashCode == 2656902 && str.equals("WARN")) {
            return F.WARN;
        }
        return null;
    }

    public final TAnnotation k(TAnnotation annotation) {
        TAnnotation tannotationK;
        kotlin.jvm.internal.l.f(annotation, "annotation");
        if (this.f4443a.f4474a.d) {
            return null;
        }
        if (Xe.u.O(C0903d.f4452h, e(annotation)) || h(annotation, C0903d.b)) {
            return annotation;
        }
        if (!h(annotation, C0903d.f4448a)) {
            return null;
        }
        ConcurrentHashMap<Object, TAnnotation> concurrentHashMap = this.b;
        InterfaceC0752e interfaceC0752eF = f(annotation);
        TAnnotation tannotation = concurrentHashMap.get(interfaceC0752eF);
        if (tannotation != null) {
            return tannotation;
        }
        Iterator<TAnnotation> it = g(annotation).iterator();
        while (true) {
            if (!it.hasNext()) {
                tannotationK = null;
                break;
            }
            tannotationK = k(it.next());
            if (tannotationK != null) {
                break;
            }
        }
        if (tannotationK == null) {
            return null;
        }
        TAnnotation tannotationPutIfAbsent = concurrentHashMap.putIfAbsent(interfaceC0752eF, tannotationK);
        return tannotationPutIfAbsent == null ? tannotationK : tannotationPutIfAbsent;
    }
}
