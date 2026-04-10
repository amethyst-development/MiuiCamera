package M6;

import A.C0565g3;
import A.N2;
import A.P;
import J6.AbstractC0891a;
import J6.j;
import K6.e;
import M6.b;
import N6.C0963c;
import O6.A;
import O6.C;
import O6.C0971b;
import O6.C0972c;
import O6.C0973d;
import O6.C0974e;
import O6.C0976g;
import O6.C0979j;
import O6.C0980k;
import O6.C0981l;
import O6.C0983n;
import O6.D;
import O6.F;
import O6.G;
import O6.I;
import O6.J;
import O6.K;
import O6.L;
import O6.M;
import O6.r;
import O6.v;
import O6.x;
import O6.z;
import R6.C;
import R6.C1041c;
import R6.C1042d;
import R6.C1044f;
import a7.C1165a;
import b7.C1354A;
import b7.C1359e;
import b7.C1360f;
import com.android.camera.module.LongExposureModule;
import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.EnumMap;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.apache.poi.hssf.record.BOFRecord;
import y6.InterfaceC3684h;
import y6.InterfaceC3687k;
import y6.InterfaceC3692p;
import y6.InterfaceC3695s;

/* JADX INFO: loaded from: classes2.dex */
public final class n implements Serializable {
    public final HashMap<J6.i, J6.j<Object>> b = new HashMap<>(8);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b7.o<J6.i, J6.j<Object>> f5162a = new b7.o<>(Math.min(64, LongExposureModule.NEXT_UPDATE_DELAY), 2000);

    public static J6.j b(J6.g gVar, f fVar, J6.i iVar) throws J6.k {
        J6.j jVarL;
        J6.i iVarQ0;
        Object objC;
        J6.j jVarL2;
        J6.i iVarO;
        Object objR;
        J6.o oVarM;
        J6.i iVarK;
        boolean z4;
        J6.i iVar2 = iVar;
        J6.f fVar2 = gVar.f3950c;
        if (iVar.v() || iVar.B() || iVar.w()) {
            fVar.o(iVar);
        }
        R6.q qVarP = fVar2.p(iVar2);
        J6.f fVar3 = gVar.f3950c;
        AbstractC0891a abstractC0891aD = fVar3.d();
        C1042d c1042d = qVarP.e;
        Object objJ = abstractC0891aD.j(c1042d);
        if (objJ == null) {
            jVarL = null;
        } else {
            jVarL = gVar.l(objJ);
            Object objI = fVar3.d().i(c1042d);
            b7.k kVarC = objI == null ? null : gVar.c(objI);
            if (kVarC != null) {
                gVar.e();
                jVarL = new A(kVarC, kVarC.getInputType(), jVarL);
            }
        }
        if (jVarL != null) {
            return jVarL;
        }
        AbstractC0891a abstractC0891aD2 = fVar3.d();
        if (abstractC0891aD2 == null) {
            iVarQ0 = iVar2;
        } else {
            J6.i iVarS = (!iVar.B() || (iVarO = iVar.o()) == null || iVarO.f3984c != null || (objR = abstractC0891aD2.r(c1042d)) == null || (oVarM = gVar.M(objR)) == null) ? iVar2 : ((a7.g) iVar2).S(oVarM);
            J6.i iVarK2 = iVarS.k();
            if (iVarK2 != null && iVarK2.f3984c == null && (objC = abstractC0891aD2.c(c1042d)) != null) {
                if (objC instanceof J6.j) {
                    jVarL2 = (J6.j) objC;
                } else {
                    if (!(objC instanceof Class)) {
                        throw new IllegalStateException("AnnotationIntrospector.findContentDeserializer() returned value of type " + objC.getClass().getName() + ": expected type JsonSerializer or Class<JsonSerializer> instead");
                    }
                    Class cls = (Class) objC;
                    if (cls == j.a.class || b7.i.t(cls)) {
                        cls = null;
                    }
                    jVarL2 = cls != null ? gVar.l(cls) : null;
                }
                if (jVarL2 != null) {
                    iVarS = iVarS.Q(jVarL2);
                }
            }
            iVarQ0 = abstractC0891aD2.q0(fVar3, c1042d, iVarS);
        }
        if (iVarQ0 != iVar2) {
            qVarP = fVar2.p(iVarQ0);
            iVar2 = iVarQ0;
        }
        C1042d c1042d2 = qVarP.e;
        AbstractC0891a abstractC0891a = qVarP.d;
        Class<?> clsA = abstractC0891a == null ? null : abstractC0891a.A(c1042d2);
        Class<?> cls2 = iVar2.f3983a;
        if (clsA == null) {
            b7.k<Object, Object> kVarB = abstractC0891a != null ? qVarP.b(abstractC0891a.i(c1042d2)) : null;
            if (kVarB == null) {
                return c(gVar, fVar, iVar2, qVarP);
            }
            gVar.e();
            J6.i inputType = kVarB.getInputType();
            if (!inputType.u(cls2)) {
                qVarP = fVar2.p(inputType);
            }
            return new A(kVarB, inputType, c(gVar, fVar, inputType, qVarP));
        }
        fVar.getClass();
        if (fVar3.k(J6.p.INFER_BUILDER_TYPE_BINDINGS)) {
            a7.o oVarE = gVar.e();
            iVarK = oVarE.a(clsA, oVarE.d(null, clsA, iVar2.j()));
        } else {
            iVarK = gVar.k(clsA);
        }
        J6.i iVar3 = iVarK;
        fVar3.b.b.getClass();
        C1042d c1042dC = R6.r.c(fVar3, iVar3, fVar3);
        AbstractC0891a abstractC0891aD3 = fVar3.k(J6.p.USE_ANNOTATIONS) ? fVar3.d() : null;
        e.a aVarB = abstractC0891aD3 == null ? null : abstractC0891aD3.B(c1042dC);
        R6.q qVar = new R6.q(new C(fVar3, false, iVar3, c1042dC, new R6.w(fVar3, aVarB == null ? "with" : aVarB.b)));
        try {
            x xVarN = fVar.n(gVar, qVar);
            e eVar = new e(qVar, gVar);
            eVar.f5146i = xVarN;
            fVar.s(gVar, qVar, eVar);
            f.u(gVar, qVar, eVar);
            fVar.r(gVar, qVar, eVar);
            f.t(qVar, eVar);
            C1042d c1042d3 = qVar.e;
            AbstractC0891a abstractC0891a2 = qVar.d;
            e.a aVarB2 = abstractC0891a2 == null ? null : abstractC0891a2.B(c1042d3);
            String str = aVarB2 == null ? "build" : aVarB2.f4252a;
            LinkedHashMap linkedHashMap = c1042d3.h().f8235a;
            R6.k kVar = linkedHashMap == null ? null : (R6.k) linkedHashMap.get(new R6.y(str, null));
            if (kVar != null && fVar3.k(J6.p.CAN_OVERRIDE_ACCESS_MODIFIERS)) {
                b7.i.e(kVar.d, fVar3.k(J6.p.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
            }
            eVar.f5150m = kVar;
            L6.k kVar2 = fVar.b;
            if (kVar2.c()) {
                C1359e c1359eA = kVar2.a();
                while (c1359eA.hasNext()) {
                    ((g) c1359eA.next()).getClass();
                }
            }
            R6.k kVar3 = eVar.f5150m;
            R6.q qVar2 = eVar.f5142c;
            J6.g gVar2 = eVar.b;
            if (kVar3 != null) {
                Class<?> returnType = kVar3.d.getReturnType();
                if (returnType != cls2 && !returnType.isAssignableFrom(cls2) && !cls2.isAssignableFrom(returnType)) {
                    J6.i iVar4 = qVar2.f3941a;
                    String strI = eVar.f5150m.i();
                    String strM = b7.i.m(returnType);
                    String strR = b7.i.r(iVar2);
                    StringBuilder sbG = P.g("Build method `", strI, "` has wrong return type (", strM, "), not compatible with POJO type (");
                    sbG.append(strR);
                    sbG.append(")");
                    gVar2.i(sbG.toString());
                    throw null;
                }
            } else if (!str.isEmpty()) {
                gVar2.i(N2.h("Builder class ", b7.i.r(qVar2.f3941a), " does not have build method (name: '", str, "')"));
                throw null;
            }
            Collection<u> collectionValues = eVar.d.values();
            eVar.b(collectionValues);
            Map<String, List<J6.x>> mapA = eVar.a(collectionValues);
            Boolean boolB = qVar2.e().b(InterfaceC3687k.a.b);
            J6.f fVar4 = eVar.f5141a;
            C0963c c0963c = new C0963c(boolB == null ? fVar4.k(J6.p.ACCEPT_CASE_INSENSITIVE_PROPERTIES) : boolB.booleanValue(), collectionValues, mapA, fVar4.b.f4762f);
            c0963c.d();
            boolean zK = fVar4.k(J6.p.DEFAULT_VIEW_INCLUSION);
            boolean z7 = !zK;
            if (zK) {
                Iterator<u> it = collectionValues.iterator();
                while (it.hasNext()) {
                    if (it.next().t()) {
                        z4 = true;
                        break;
                    }
                }
                z4 = z7;
            } else {
                z4 = z7;
            }
            h hVar = new h(eVar, eVar.f5142c, iVar2, eVar.f5147j != null ? c0963c.j(new N6.u(eVar.f5147j, J6.w.f4033h)) : c0963c, eVar.f5143f, eVar.f5144g, eVar.f5149l, eVar.f5145h, z4);
            if (!kVar2.c()) {
                return hVar;
            }
            C1359e c1359eA2 = kVar2.a();
            while (c1359eA2.hasNext()) {
                ((g) c1359eA2.next()).a(fVar3, qVar, hVar);
            }
            return hVar;
        } catch (IllegalArgumentException e) {
            throw new P6.b(gVar.f3951f, b7.i.i(e));
        } catch (NoClassDefFoundError e2) {
            return new N6.f(e2);
        }
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:116:0x0255 */
    /* JADX WARN: Code restructure failed: missing block: B:570:0x0959, code lost:
    
        if (r5.endsWith("DataSource") != false) goto L605;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:436:0x075c  */
    /* JADX WARN: Removed duplicated region for block: B:447:0x0780  */
    /* JADX WARN: Removed duplicated region for block: B:448:0x0783 A[PHI: r14
      0x0783: PHI (r14v34 J6.j) = (r14v33 J6.j), (r14v43 J6.j), (r14v44 J6.j) binds: [B:435:0x075a, B:443:0x0772, B:440:0x0768] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:450:0x0786  */
    /* JADX WARN: Removed duplicated region for block: B:481:0x0801  */
    /* JADX WARN: Removed duplicated region for block: B:485:0x080c  */
    /* JADX WARN: Removed duplicated region for block: B:510:0x0874  */
    /* JADX WARN: Removed duplicated region for block: B:530:0x08bc A[LOOP:18: B:528:0x08b6->B:530:0x08bc, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:533:0x08ca  */
    /* JADX WARN: Removed duplicated region for block: B:546:0x0903  */
    /* JADX WARN: Removed duplicated region for block: B:550:0x090a  */
    /* JADX WARN: Removed duplicated region for block: B:665:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:674:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r25v0, types: [M6.b, M6.f, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v37 */
    /* JADX WARN: Type inference failed for: r5v38 */
    /* JADX WARN: Type inference failed for: r5v39 */
    /* JADX WARN: Type inference failed for: r5v42 */
    /* JADX WARN: Type inference failed for: r5v43 */
    /* JADX WARN: Type inference failed for: r5v44, types: [O6.s] */
    /* JADX WARN: Type inference failed for: r5v53 */
    /* JADX WARN: Type inference failed for: r5v82 */
    /* JADX WARN: Type inference failed for: r5v83 */
    /* JADX WARN: Type inference failed for: r5v84 */
    /* JADX WARN: Type inference failed for: r5v85 */
    /* JADX WARN: Type inference failed for: r6v34, types: [J6.j] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static J6.j c(J6.g gVar, f fVar, J6.i iVar, R6.q qVar) throws J6.k {
        J6.j jVarA;
        L6.k kVar;
        J6.i iVarC;
        J6.i iVarC2;
        J6.j m4;
        Class<?> cls;
        J6.j tVar;
        String str;
        J6.j fVar2;
        C1359e c1359eA;
        J6.j aVar;
        J6.j jVarA2;
        J6.j c0976g;
        Q6.e eVarA;
        J6.j jVarB;
        ?? sVar;
        R6.q qVarQ;
        ?? aVar2;
        a7.h hVar;
        N6.l lVar;
        A a10;
        J6.f fVar3 = gVar.f3950c;
        boolean z4 = iVar.z();
        C0983n c0983n = null;
        J6.f fVar4 = gVar.f3950c;
        if (z4) {
            fVar.getClass();
            L6.k kVar2 = fVar.b;
            C1359e c1359eB = kVar2.b();
            while (c1359eB.hasNext()) {
                ((p) c1359eB.next()).getClass();
            }
            Class<?> cls2 = iVar.f3983a;
            if (cls2 == Enum.class) {
                return new a(qVar);
            }
            F fE = fVar.e(gVar, qVar);
            u[] uVarArr = fE.e;
            Iterator<R6.k> it = qVar.a().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                R6.k next = it.next();
                if (b.g(gVar, next)) {
                    int parameterCount = next.d.getParameterCount();
                    Method method = next.d;
                    if (parameterCount == 0) {
                        int i10 = C0980k.f6087j;
                        fVar4.getClass();
                        if (fVar4.k(J6.p.CAN_OVERRIDE_ACCESS_MODIFIERS)) {
                            b7.i.e(method, fVar4.k(J6.p.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
                        }
                        c0983n = new C0983n(cls2, next);
                    } else {
                        if (!method.getReturnType().isAssignableFrom(cls2)) {
                            gVar.i("Invalid `@JsonCreator` annotated Enum factory method [" + next.toString() + "]: needs to return compatible type");
                            throw null;
                        }
                        int i11 = C0980k.f6087j;
                        fVar4.getClass();
                        if (fVar4.k(J6.p.CAN_OVERRIDE_ACCESS_MODIFIERS)) {
                            b7.i.e(method, fVar4.k(J6.p.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
                        }
                        c0983n = new C0983n(cls2, next, next.t(0), fE, uVarArr);
                    }
                }
            }
            J6.j c0980k = c0983n == null ? new C0980k(b.i(cls2, fVar4, qVar.f()), Boolean.valueOf(fVar4.k(J6.p.ACCEPT_CASE_INSENSITIVE_ENUMS))) : c0983n;
            if (!kVar2.c()) {
                return c0980k;
            }
            C1359e c1359eA2 = kVar2.a();
            while (c1359eA2.hasNext()) {
                ((g) c1359eA2.next()).getClass();
            }
            return c0980k;
        }
        if (iVar.y()) {
            if (iVar instanceof C1165a) {
                C1165a c1165a = (C1165a) iVar;
                fVar.getClass();
                J6.i iVar2 = c1165a.f10709j;
                J6.j jVar = (J6.j) iVar2.f3984c;
                U6.e eVarM = (U6.e) iVar2.d;
                if (eVarM == null) {
                    eVarM = fVar.m(fVar4, iVar2);
                }
                L6.k kVar3 = fVar.b;
                C1359e c1359eB2 = kVar3.b();
                while (c1359eB2.hasNext()) {
                    ((p) c1359eB2.next()).getClass();
                }
                if (jVar == null) {
                    Class<?> cls3 = iVar2.f3983a;
                    if (cls3.isPrimitive()) {
                        int i12 = O6.x.f6153g;
                        if (cls3 == Integer.TYPE) {
                            return x.f.f6155h;
                        }
                        if (cls3 == Long.TYPE) {
                            return x.g.f6156h;
                        }
                        if (cls3 == Byte.TYPE) {
                            return new x.b(byte[].class);
                        }
                        if (cls3 == Short.TYPE) {
                            return new x.h(short[].class);
                        }
                        if (cls3 == Float.TYPE) {
                            return new x.e(float[].class);
                        }
                        if (cls3 == Double.TYPE) {
                            return new x.d(double[].class);
                        }
                        if (cls3 == Boolean.TYPE) {
                            return new x.a(boolean[].class);
                        }
                        if (cls3 == Character.TYPE) {
                            return new x.c(char[].class);
                        }
                        throw new IllegalStateException();
                    }
                    if (cls3 == String.class) {
                        return G.f6056i;
                    }
                }
                O6.w wVar = new O6.w(c1165a, jVar, eVarM);
                if (kVar3.c()) {
                    C1359e c1359eA3 = kVar3.a();
                    while (c1359eA3.hasNext()) {
                        ((g) c1359eA3.next()).getClass();
                    }
                }
                return wVar;
            }
            boolean zB = iVar.B();
            InterfaceC3687k.c cVar = InterfaceC3687k.c.e;
            if (zB && qVar.e().b != cVar) {
                a7.g gVar2 = (a7.g) iVar;
                if (!(gVar2 instanceof a7.h)) {
                    fVar.getClass();
                    J6.i iVar3 = gVar2.f10728k;
                    if (((U6.e) iVar3.d) == null) {
                        fVar.m(fVar4, iVar3);
                    }
                    C1359e c1359eB3 = fVar.b.b();
                    while (c1359eB3.hasNext()) {
                        ((p) c1359eB3.next()).getClass();
                    }
                    return null;
                }
                a7.h hVar2 = (a7.h) gVar2;
                fVar.getClass();
                J6.i iVar4 = hVar2.f10728k;
                J6.j jVar2 = (J6.j) iVar4.f3984c;
                J6.i iVar5 = hVar2.f10727j;
                J6.o oVar = (J6.o) iVar5.f3984c;
                U6.e eVar = (U6.e) iVar4.d;
                U6.e eVarM2 = eVar == null ? fVar.m(fVar4, iVar4) : eVar;
                L6.k kVar4 = fVar.b;
                C1359e c1359eB4 = kVar4.b();
                while (c1359eB4.hasNext()) {
                    ((p) c1359eB4.next()).getClass();
                }
                Class<?> cls4 = hVar2.f3983a;
                if (EnumMap.class.isAssignableFrom(cls4)) {
                    x xVarN = cls4 == EnumMap.class ? null : fVar.n(gVar, qVar);
                    Annotation[] annotationArr = b7.i.f11433a;
                    Class<?> cls5 = iVar5.f3983a;
                    if (!Enum.class.isAssignableFrom(cls5) || cls5 == Enum.class) {
                        throw new IllegalArgumentException("Cannot construct EnumMap; generic (key) type not available");
                    }
                    sVar = new C0981l(hVar2, xVarN, jVar2, eVarM2);
                } else {
                    sVar = 0;
                }
                if (sVar == 0) {
                    if (cls4.isInterface() || hVar2.v()) {
                        Class<? extends Map> cls6 = b.a.b.get(cls4.getName());
                        a7.h hVar3 = cls6 != null ? (a7.h) fVar4.b.f4760a.j(hVar2, cls6, true) : null;
                        if (hVar3 != null) {
                            qVarQ = fVar4.q(hVar3);
                            aVar2 = sVar;
                        } else {
                            if (hVar2.d == null) {
                                throw new IllegalArgumentException("Cannot find a deserializer for non-concrete Map type " + hVar2);
                            }
                            hVar3 = hVar2;
                            qVarQ = qVar;
                            aVar2 = new a(qVar);
                        }
                        hVar = hVar3;
                        sVar = aVar2;
                    } else {
                        String name = cls4.getName();
                        String strSubstring = name.startsWith("java.util.Collections$") ? name.substring(22) : null;
                        if (strSubstring != null) {
                            String strSubstring2 = strSubstring.startsWith("Unmodifiable") ? strSubstring.substring(12) : null;
                            if (strSubstring2 != null) {
                                lVar = strSubstring2.contains("Map") ? new N6.l(6, hVar2.i(Map.class)) : null;
                                a10 = lVar != null ? null : new A(lVar);
                                if (a10 == null) {
                                    return a10;
                                }
                                hVar = hVar2;
                                qVarQ = qVar;
                                sVar = a10;
                            } else {
                                String strSubstring3 = strSubstring.startsWith("Singleton") ? strSubstring.substring(9) : null;
                                if (strSubstring3 != null) {
                                    if (strSubstring3.contains("Map")) {
                                        lVar = new N6.l(3, hVar2.i(Map.class));
                                    }
                                    if (lVar != null) {
                                    }
                                    if (a10 == null) {
                                    }
                                } else {
                                    String strSubstring4 = strSubstring.startsWith("Synchronized") ? strSubstring.substring(12) : null;
                                    if (strSubstring4 != null && strSubstring4.contains("Map")) {
                                        lVar = new N6.l(10, hVar2.i(Map.class));
                                    }
                                    if (lVar != null) {
                                    }
                                    if (a10 == null) {
                                    }
                                }
                            }
                        } else {
                            String strSubstring5 = name.startsWith("java.util.ImmutableCollections$") ? name.substring(31) : null;
                            if (strSubstring5 != null && strSubstring5.contains("Map")) {
                                lVar = new N6.l(6, hVar2.i(Map.class));
                            }
                            if (lVar != null) {
                            }
                            if (a10 == null) {
                            }
                        }
                    }
                    if (sVar == 0) {
                        sVar = new O6.s(hVar, fVar.n(gVar, qVarQ), oVar, jVar2, eVarM2);
                        C1042d c1042d = qVarQ.e;
                        InterfaceC3692p.a aVarM = fVar4.m(Map.class, c1042d);
                        Set<String> setEmptySet = aVarM == null ? null : aVarM.d ? Collections.emptySet() : aVarM.f30288a;
                        if (setEmptySet == null || setEmptySet.isEmpty()) {
                            setEmptySet = null;
                        }
                        sVar.f6119p = setEmptySet;
                        sVar.f6121r = b7.n.a(setEmptySet, sVar.f6120q);
                        AbstractC0891a abstractC0891aD = fVar4.d();
                        InterfaceC3695s.a aVarK = abstractC0891aD == null ? null : abstractC0891aD.K(fVar4, c1042d);
                        Set<String> set = aVarK == null ? null : aVarK.f30297a;
                        sVar.f6120q = set;
                        sVar.f6121r = b7.n.a(sVar.f6119p, set);
                    }
                }
                if (kVar4.c()) {
                    C1359e c1359eA4 = kVar4.a();
                    while (c1359eA4.hasNext()) {
                        ((g) c1359eA4.next()).getClass();
                    }
                }
                return sVar;
            }
            if (iVar.w() && qVar.e().b != cVar) {
                a7.d dVar = (a7.d) iVar;
                if (dVar instanceof a7.e) {
                    return fVar.j(gVar, (a7.e) dVar, qVar);
                }
                fVar.getClass();
                J6.i iVar6 = dVar.f10715j;
                if (((U6.e) iVar6.d) == null) {
                    fVar.m(fVar4, iVar6);
                }
                C1359e c1359eB5 = fVar.b.b();
                while (c1359eB5.hasNext()) {
                    ((p) c1359eB5.next()).getClass();
                }
                return null;
            }
        }
        if (iVar.c()) {
            a7.j jVar3 = (a7.j) iVar;
            fVar.getClass();
            J6.i iVar7 = jVar3.f10732j;
            J6.j jVar4 = (J6.j) iVar7.f3984c;
            U6.e eVarM3 = (U6.e) iVar7.d;
            if (eVarM3 == null) {
                eVarM3 = fVar.m(fVar4, iVar7);
            }
            L6.k kVar5 = fVar.b;
            C1359e c1359eB6 = kVar5.b();
            while (true) {
                if (!c1359eB6.hasNext()) {
                    jVarB = null;
                    break;
                }
                jVarB = ((p) c1359eB6.next()).b(jVar3, eVarM3, jVar4);
                if (jVarB != null) {
                    break;
                }
            }
            if (jVarB == null && jVar3.C(AtomicReference.class)) {
                return new C0974e(jVar3, jVar3.f3983a == AtomicReference.class ? null : fVar.n(gVar, qVar), eVarM3, jVar4);
            }
            if (jVarB == null || !kVar5.c()) {
                return jVarB;
            }
            C1359e c1359eA5 = kVar5.a();
            while (c1359eA5.hasNext()) {
                ((g) c1359eA5.next()).getClass();
            }
            return jVarB;
        }
        Class<?> cls7 = iVar.f3983a;
        if (J6.l.class.isAssignableFrom(cls7)) {
            fVar.getClass();
            C1359e c1359eB7 = fVar.b.b();
            while (c1359eB7.hasNext()) {
                ((p) c1359eB7.next()).getClass();
            }
            O6.r rVar = O6.r.f6108g;
            return cls7 == W6.s.class ? r.b.f6110g : cls7 == W6.a.class ? r.a.f6109g : O6.r.f6108g;
        }
        fVar.getClass();
        L6.k kVar6 = fVar.b;
        C1359e c1359eB8 = kVar6.b();
        while (true) {
            if (!c1359eB8.hasNext()) {
                jVarA = null;
                break;
            }
            C1359e c1359e = c1359eB8;
            jVarA = ((p) c1359eB8.next()).a(iVar);
            if (jVarA != null) {
                break;
            }
            c1359eB8 = c1359e;
        }
        if (jVarA != null) {
            if (!kVar6.c()) {
                return jVarA;
            }
            C1359e c1359eA6 = kVar6.a();
            while (c1359eA6.hasNext()) {
                ((g) c1359eA6.next()).a(fVar4, qVar, jVarA);
            }
            return jVarA;
        }
        if (Throwable.class.isAssignableFrom(cls7)) {
            e eVar2 = new e(qVar, gVar);
            eVar2.f5146i = fVar.n(gVar, qVar);
            fVar.s(gVar, qVar, eVar2);
            LinkedHashMap linkedHashMap = eVar2.d;
            Iterator it2 = linkedHashMap.values().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                if ("setCause".equals(((u) it2.next()).a().d())) {
                    it2.remove();
                    break;
                }
            }
            Class<?>[] clsArr = f.f5151c;
            LinkedHashMap linkedHashMap2 = qVar.e.h().f8235a;
            R6.k kVar7 = linkedHashMap2 == null ? null : (R6.k) linkedHashMap2.get(new R6.y("initCause", clsArr));
            if (kVar7 != null) {
                fVar4.b.getClass();
                u uVarV = fVar.v(gVar, qVar, new C1354A(fVar4.d(), kVar7, new J6.x("cause", null), null, R6.s.f8251a), kVar7.t(0));
                if (uVarV != null) {
                    linkedHashMap.put(uVarV.f5171c.f4041a, uVarV);
                }
            }
            if (kVar6.c()) {
                C1359e c1359eA7 = kVar6.a();
                while (c1359eA7.hasNext()) {
                    ((g) c1359eA7.next()).getClass();
                }
            }
            c cVarF = eVar2.f();
            J j10 = new J(cVarF, cVarF.f5134q);
            j10.f5128k = false;
            if (!kVar6.c()) {
                return j10;
            }
            C1359e c1359eA8 = kVar6.a();
            while (c1359eA8.hasNext()) {
                ((g) c1359eA8.next()).a(fVar4, qVar, j10);
            }
            return j10;
        }
        boolean zV = iVar.v();
        Cc.b[] bVarArr = kVar6.d;
        if (!zV || cls7.isPrimitive() || iVar.z()) {
            kVar = kVar6;
        } else {
            kVar = kVar6;
            int i13 = 0;
            while (true) {
                if (!(i13 < bVarArr.length)) {
                    break;
                }
                if (i13 >= bVarArr.length) {
                    throw new NoSuchElementException();
                }
                bVarArr[i13].getClass();
                i13++;
            }
        }
        if (cls7 == Object.class || cls7 == Serializable.class) {
            if (bVarArr.length > 0) {
                iVarC = fVar4.c(List.class);
                fVar.o(iVarC);
                if (iVarC.u(List.class)) {
                    cls = Map.class;
                    iVarC = null;
                } else {
                    cls = Map.class;
                }
                iVarC2 = fVar4.c(cls);
                fVar.o(iVarC2);
                if (iVarC2.u(cls)) {
                }
                m4 = new M(iVarC, iVarC2);
            } else {
                iVarC = null;
            }
            iVarC2 = null;
            m4 = new M(iVarC, iVarC2);
        } else if (cls7 == String.class || cls7 == CharSequence.class) {
            m4 = I.d;
        } else {
            if (cls7 != Iterable.class) {
                if (cls7 == Map.Entry.class) {
                    J6.i iVarH = iVar.h(0);
                    J6.i iVarH2 = iVar.h(1);
                    U6.e eVarM4 = (U6.e) iVarH2.d;
                    if (eVarM4 == null) {
                        eVarM4 = fVar.m(fVar4, iVarH2);
                    }
                    tVar = new O6.t(iVar, (J6.o) iVarH.f3984c, (J6.j<Object>) iVarH2.f3984c, eVarM4);
                } else {
                    String name2 = cls7.getName();
                    if (cls7.isPrimitive() || name2.startsWith("java.")) {
                        HashSet<String> hashSet = O6.v.f6129a;
                        if (cls7.isPrimitive()) {
                            if (cls7 == Integer.TYPE) {
                                aVar = v.h.f6140h;
                            } else if (cls7 == Boolean.TYPE) {
                                aVar = v.c.f6130h;
                            } else if (cls7 == Long.TYPE) {
                                aVar = v.i.f6142h;
                            } else if (cls7 == Double.TYPE) {
                                aVar = v.f.f6136h;
                            } else if (cls7 == Character.TYPE) {
                                aVar = v.e.f6134h;
                            } else if (cls7 == Byte.TYPE) {
                                aVar = v.d.f6132h;
                            } else if (cls7 == Short.TYPE) {
                                aVar = v.l.f6146h;
                            } else {
                                if (cls7 != Float.TYPE) {
                                    if (cls7 == Void.TYPE) {
                                        aVar = O6.u.d;
                                    }
                                    throw new IllegalArgumentException("Internal error: can't find deserializer for ".concat(cls7.getName()));
                                }
                                aVar = v.g.f6138h;
                            }
                            if (aVar != null) {
                                if (aVar == null) {
                                    tVar = aVar;
                                }
                            } else if (C0979j.f6084a.contains(name2)) {
                                if (cls7 == Calendar.class) {
                                    aVar = new C0979j.a();
                                } else if (cls7 == Date.class) {
                                    aVar = C0979j.c.f6086f;
                                } else {
                                    if (cls7 == GregorianCalendar.class) {
                                        aVar = new C0979j.a(0);
                                    }
                                    if (aVar == null) {
                                    }
                                }
                                if (aVar == null) {
                                }
                            } else {
                                aVar = null;
                                if (aVar == null) {
                                }
                            }
                        } else {
                            if (!O6.v.f6129a.contains(name2)) {
                                aVar = null;
                            } else if (cls7 == Integer.class) {
                                aVar = v.h.f6141i;
                            } else if (cls7 == Boolean.class) {
                                aVar = v.c.f6131i;
                            } else if (cls7 == Long.class) {
                                aVar = v.i.f6143i;
                            } else if (cls7 == Double.class) {
                                aVar = v.f.f6137i;
                            } else if (cls7 == Character.class) {
                                aVar = v.e.f6135i;
                            } else if (cls7 == Byte.class) {
                                aVar = v.d.f6133i;
                            } else if (cls7 == Short.class) {
                                aVar = v.l.f6147i;
                            } else if (cls7 == Float.class) {
                                aVar = v.g.f6139i;
                            } else if (cls7 == Number.class) {
                                aVar = v.j.d;
                            } else {
                                if (cls7 != BigDecimal.class) {
                                    if (cls7 == BigInteger.class) {
                                        aVar = v.b.d;
                                    }
                                    throw new IllegalArgumentException("Internal error: can't find deserializer for ".concat(cls7.getName()));
                                }
                                aVar = v.a.d;
                            }
                            if (aVar != null) {
                            }
                        }
                    }
                    if (cls7 == b7.C.class) {
                        m4 = new K(b7.C.class);
                    } else {
                        Q6.g gVar3 = Q6.g.f8022f;
                        gVar3.getClass();
                        Q6.a aVar3 = Q6.g.e;
                        if (aVar3 == null || (eVarA = aVar3.a(cls7)) == null) {
                            Class<?> cls8 = Q6.g.f8021c;
                            if (cls8 == null || !cls8.isAssignableFrom(cls7)) {
                                Class<?> cls9 = Q6.g.d;
                                if (cls9 == null || !cls9.isAssignableFrom(cls7)) {
                                    String name3 = cls7.getName();
                                    String str2 = (String) gVar3.f8023a.get(name3);
                                    if (str2 != null) {
                                        jVarA2 = (J6.j) Q6.g.b(iVar, str2);
                                    } else if (name3.startsWith("javax.xml.")) {
                                        Object objB = Q6.g.b(iVar, "com.fasterxml.jackson.databind.ext.CoreXMLDeserializers");
                                        if (objB != null) {
                                        }
                                    } else {
                                        for (Class<? super Object> superclass = cls7.getSuperclass(); superclass != null && superclass != Object.class; superclass = superclass.getSuperclass()) {
                                            if (superclass.getName().startsWith("javax.xml.")) {
                                                Object objB2 = Q6.g.b(iVar, "com.fasterxml.jackson.databind.ext.CoreXMLDeserializers");
                                                jVarA2 = objB2 != null ? null : ((p) objB2).a(iVar);
                                            }
                                        }
                                    }
                                } else {
                                    jVarA2 = (J6.j) Q6.g.b(iVar, "com.fasterxml.jackson.databind.ext.DOMDeserializer$DocumentDeserializer");
                                }
                            } else {
                                jVarA2 = (J6.j) Q6.g.b(iVar, "com.fasterxml.jackson.databind.ext.DOMDeserializer$NodeDeserializer");
                            }
                        } else {
                            jVarA2 = eVarA;
                        }
                        if (jVarA2 != null) {
                            tVar = jVarA2;
                        } else if (O6.p.f6107a.contains(name2)) {
                            O6.o<?> oVarQ0 = O6.o.q0(cls7);
                            if (oVarQ0 != null) {
                                m4 = oVarQ0;
                            } else if (cls7 == UUID.class) {
                                m4 = new L(UUID.class);
                            } else {
                                if (cls7 == StackTraceElement.class) {
                                    int i14 = z.e;
                                    c0976g = new z(gVar.r(gVar.k(z.a.class)));
                                } else if (cls7 == AtomicBoolean.class) {
                                    m4 = new C0971b(AtomicBoolean.class);
                                } else if (cls7 == AtomicInteger.class) {
                                    m4 = new C0972c(AtomicInteger.class);
                                } else if (cls7 == AtomicLong.class) {
                                    m4 = new C0973d(AtomicLong.class);
                                } else if (cls7 == ByteBuffer.class) {
                                    c0976g = new C0976g(ByteBuffer.class);
                                } else if (cls7 == Void.class) {
                                    m4 = O6.u.d;
                                }
                                m4 = c0976g;
                            }
                        } else {
                            m4 = null;
                        }
                    }
                }
                if (tVar != null && kVar.c()) {
                    c1359eA = kVar.a();
                    while (c1359eA.hasNext()) {
                        ((g) c1359eA.next()).a(fVar4, qVar, tVar);
                    }
                }
                if (tVar == null) {
                    return tVar;
                }
                String strD = b7.i.d(cls7);
                if (strD != null) {
                    throw new IllegalArgumentException("Cannot deserialize Class " + cls7.getName() + " (of type " + strD + ") as a Bean");
                }
                String name4 = cls7.getName();
                if (name4.startsWith("net.sf.cglib.proxy.") || name4.startsWith("org.hibernate.proxy.")) {
                    throw new IllegalArgumentException(N2.f(cls7, new StringBuilder("Cannot deserialize Proxy class "), " as a Bean"));
                }
                if (Modifier.isStatic(cls7.getModifiers())) {
                    str = null;
                } else if (!b7.i.w(cls7)) {
                    boolean z7 = cls7.getEnclosingMethod() != null;
                    if (z7) {
                        str = "local/anonymous";
                    }
                }
                if (str != null) {
                    throw new IllegalArgumentException("Cannot deserialize Class " + cls7.getName() + " (of type " + str + ") as a Bean");
                }
                V6.p pVar = V6.p.b;
                pVar.getClass();
                String name5 = cls7.getName();
                if (!pVar.f8994a.contains(name5)) {
                    if (!cls7.isInterface()) {
                        if (name5.startsWith("org.springframework.")) {
                            for (Class<?> superclass2 = cls7; superclass2 != null && superclass2 != Object.class; superclass2 = superclass2.getSuperclass()) {
                                String simpleName = superclass2.getSimpleName();
                                if (!"AbstractPointcutAdvisor".equals(simpleName) && !"AbstractApplicationContext".equals(simpleName)) {
                                }
                            }
                        } else if (name5.startsWith("com.mchange.v2.c3p0.")) {
                        }
                    }
                    String strA = C1360f.a(iVar);
                    N6.C c6 = (strA == null || fVar4.f4793c.a(cls7) != null) ? null : new N6.C(iVar, strA);
                    if (c6 != null) {
                        return c6;
                    }
                    try {
                        x xVarN2 = fVar.n(gVar, qVar);
                        e eVar3 = new e(qVar, gVar);
                        eVar3.f5146i = xVarN2;
                        fVar.s(gVar, qVar, eVar3);
                        f.u(gVar, qVar, eVar3);
                        fVar.r(gVar, qVar, eVar3);
                        f.t(qVar, eVar3);
                        if (kVar.c()) {
                            C1359e c1359eA9 = kVar.a();
                            while (c1359eA9.hasNext()) {
                                ((g) c1359eA9.next()).getClass();
                            }
                        }
                        fVar2 = (!iVar.v() || xVarN2.l()) ? eVar3.f() : new a(eVar3, eVar3.f5142c, eVar3.f5143f, eVar3.d);
                        if (kVar.c()) {
                            C1359e c1359eA10 = kVar.a();
                            while (c1359eA10.hasNext()) {
                                ((g) c1359eA10.next()).a(fVar4, qVar, fVar2);
                            }
                        }
                    } catch (IllegalArgumentException e) {
                        P6.b bVar = new P6.b(gVar.f3951f, b7.i.i(e));
                        bVar.initCause(e);
                        throw bVar;
                    } catch (NoClassDefFoundError e2) {
                        fVar2 = new N6.f(e2);
                    }
                    return fVar2;
                }
                gVar.R(qVar, "Illegal type (%s) to deserialize: prevented for security reasons", name5);
                throw null;
            }
            a7.o oVarE = gVar.e();
            oVarE.getClass();
            J6.i[] iVarArrM = a7.o.m(iVar, Iterable.class);
            m4 = fVar.j(gVar, oVarE.g((iVarArrM == null || iVarArrM.length != 1) ? a7.o.o() : iVarArrM[0], Collection.class), qVar);
        }
        tVar = m4;
        if (tVar != null) {
            c1359eA = kVar.a();
            while (c1359eA.hasNext()) {
            }
        }
        if (tVar == null) {
        }
    }

    public static boolean d(J6.i iVar) {
        if (!iVar.y()) {
            return false;
        }
        J6.i iVarK = iVar.k();
        if (iVarK == null || (iVarK.f3984c == null && iVarK.d == null)) {
            return iVar.B() && iVar.o().f3984c != null;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x00e0, code lost:
    
        r1 = new java.lang.StringBuilder("Unsuitable method (");
        r1.append(r11);
        r1.append(") decorated with @JsonCreator (for Enum type ");
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00fa, code lost:
    
        throw new java.lang.IllegalArgumentException(A.N2.f(r10, r1, ")"));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static J6.o e(J6.g gVar, f fVar, J6.i iVar) throws J6.k {
        R6.q qVarJ;
        J6.o oVarL;
        List listEmptyList;
        C1041c c1041c;
        List<C1041c> listEmptyList2;
        R6.q qVar;
        Iterator<R6.k> it;
        boolean z4;
        Class<?> clsU;
        C1041c c1041c2;
        J6.o oVarB;
        fVar.getClass();
        J6.f fVar2 = gVar.f3950c;
        L6.k kVar = fVar.b;
        if (kVar.b.length > 0) {
            qVarJ = fVar2.i(iVar);
            oVarL = null;
            int i10 = 0;
            while (true) {
                q[] qVarArr = kVar.b;
                if (i10 >= qVarArr.length) {
                    break;
                }
                if (i10 >= qVarArr.length) {
                    throw new NoSuchElementException();
                }
                int i11 = i10 + 1;
                O6.C cA = qVarArr[i10].a(iVar);
                if (cA != null) {
                    oVarL = cA;
                    break;
                }
                i10 = i11;
                oVarL = cA;
            }
        } else {
            qVarJ = null;
            oVarL = null;
        }
        if (oVarL == null) {
            if (qVarJ == null) {
                qVarJ = fVar2.j(iVar.f3983a);
            }
            oVarL = b.l(gVar, qVarJ.e);
            if (oVarL == null) {
                boolean z7 = true;
                if (iVar.z()) {
                    J6.f fVar3 = gVar.f3950c;
                    R6.q qVarP = fVar3.p(iVar);
                    C1042d c1042d = qVarP.e;
                    J6.o oVarL2 = b.l(gVar, c1042d);
                    if (oVarL2 != null) {
                        oVarL = oVarL2;
                    } else {
                        C1359e c1359eB = kVar.b();
                        while (c1359eB.hasNext()) {
                            ((p) c1359eB.next()).getClass();
                        }
                        J6.j jVarK = b.k(gVar, c1042d);
                        Class<?> cls = iVar.f3983a;
                        if (jVarK == null) {
                            b7.l lVarI = b.i(cls, fVar3, qVarP.f());
                            Iterator<R6.k> it2 = qVarP.a().iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    oVarB = new C.b(lVarI, null);
                                    break;
                                }
                                R6.k next = it2.next();
                                if (b.g(gVar, next)) {
                                    if (next.d.getParameterCount() != 1) {
                                        break;
                                    }
                                    Method method = next.d;
                                    if (!method.getReturnType().isAssignableFrom(cls)) {
                                        break;
                                    }
                                    if (next.u(0) == String.class) {
                                        if (fVar3.k(J6.p.CAN_OVERRIDE_ACCESS_MODIFIERS)) {
                                            b7.i.e(method, fVar3.k(J6.p.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
                                        }
                                        oVarB = new C.b(lVarI, next);
                                    }
                                }
                            }
                        } else {
                            oVarB = new C.a(cls, jVarK);
                        }
                        oVarL = oVarB;
                    }
                } else {
                    R6.q qVarQ = fVar2.q(iVar);
                    C1042d c1042d2 = qVarQ.e;
                    List<C1044f> list = c1042d2.g().b;
                    boolean zIsEmpty = list.isEmpty();
                    InterfaceC3684h.a aVar = InterfaceC3684h.a.d;
                    L6.n<?> nVar = qVarQ.f8244c;
                    AbstractC0891a abstractC0891a = qVarQ.d;
                    if (zIsEmpty) {
                        listEmptyList = Collections.emptyList();
                    } else {
                        ArrayList arrayList = new ArrayList();
                        for (C1044f c1044f : list) {
                            InterfaceC3684h.a aVarE = abstractC0891a.e(nVar, c1044f);
                            if (aVarE != aVar) {
                                arrayList.add(new C1041c(c1044f, aVarE));
                            }
                        }
                        listEmptyList = arrayList;
                    }
                    Iterator it3 = listEmptyList.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            c1041c = null;
                            break;
                        }
                        c1041c = (C1041c) it3.next();
                        C1044f c1044f2 = (C1044f) c1041c.f8209a;
                        if (c1044f2.d.getParameterCount() == 1 && String.class == c1044f2.u(0)) {
                            break;
                        }
                    }
                    if (c1041c == null || c1041c.b == null) {
                        List<R6.k> list2 = c1042d2.g().f8223c;
                        if (list2.isEmpty()) {
                            listEmptyList2 = Collections.emptyList();
                        } else {
                            ArrayList arrayList2 = null;
                            for (Iterator<R6.k> it4 = list2.iterator(); it4.hasNext(); it4 = it) {
                                R6.k next2 = it4.next();
                                if (qVarQ.f3941a.f3983a.isAssignableFrom(next2.d.getReturnType())) {
                                    InterfaceC3684h.a aVarE2 = abstractC0891a.e(nVar, next2);
                                    if (aVarE2 != null) {
                                        if (aVarE2 != aVar) {
                                            c1041c2 = new C1041c(next2, aVarE2);
                                            qVar = qVarQ;
                                            it = it4;
                                            z4 = z7;
                                        }
                                        qVar = qVarQ;
                                        it = it4;
                                        z4 = z7;
                                        c1041c2 = null;
                                    } else {
                                        Method method2 = next2.d;
                                        String name = method2.getName();
                                        qVar = qVarQ;
                                        if ("valueOf".equals(name)) {
                                            it = it4;
                                            if (method2.getParameterCount() == 1) {
                                                c1041c2 = new C1041c(next2, aVarE2);
                                                z4 = true;
                                            }
                                        } else {
                                            it = it4;
                                        }
                                        if ("fromString".equals(name)) {
                                            z4 = true;
                                            if (method2.getParameterCount() == 1 && ((clsU = next2.u(0)) == String.class || CharSequence.class.isAssignableFrom(clsU))) {
                                                c1041c2 = new C1041c(next2, aVarE2);
                                            }
                                        } else {
                                            z4 = true;
                                        }
                                        c1041c2 = null;
                                    }
                                } else {
                                    qVar = qVarQ;
                                    it = it4;
                                    z4 = z7;
                                    c1041c2 = null;
                                }
                                if (c1041c2 != null) {
                                    if (arrayList2 == null) {
                                        arrayList2 = new ArrayList();
                                    }
                                    arrayList2.add(c1041c2);
                                }
                                z7 = z4;
                                qVarQ = qVar;
                            }
                            listEmptyList2 = arrayList2 == null ? Collections.emptyList() : arrayList2;
                        }
                        listEmptyList2.removeIf(new C0565g3(4));
                        R6.k kVar2 = null;
                        for (C1041c c1041c3 : listEmptyList2) {
                            if (c1041c3.b != null) {
                                R6.o oVar = c1041c3.f8209a;
                                if (kVar2 != null) {
                                    throw new IllegalArgumentException("Multiple suitable annotated Creator factory methods to be used as the Key deserializer for type " + b7.i.z(((R6.k) oVar).d.getDeclaringClass()));
                                }
                                kVar2 = (R6.k) oVar;
                            }
                        }
                        if (kVar2 != null) {
                            oVarB = D.b(fVar2, kVar2);
                        } else if (c1041c != null) {
                            oVarB = D.b(fVar2, c1041c.f8209a);
                        } else if (listEmptyList2.isEmpty()) {
                            oVarL = null;
                        } else {
                            oVarB = D.b(fVar2, ((C1041c) listEmptyList2.get(0)).f8209a);
                        }
                    } else {
                        oVarB = D.b(fVar2, c1041c.f8209a);
                    }
                    oVarL = oVarB;
                }
            }
        }
        if (oVarL != null && kVar.c()) {
            C1359e c1359eA = kVar.a();
            while (c1359eA.hasNext()) {
                ((g) c1359eA.next()).getClass();
            }
        }
        if (oVarL != null) {
            if (oVarL instanceof s) {
                ((s) oVarL).c(gVar);
            }
            return oVarL;
        }
        gVar.i("Cannot find a (Map) Key deserializer for type " + iVar);
        throw null;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v1, resolved type: java.util.HashMap<J6.i, J6.j<java.lang.Object>> */
    /* JADX DEBUG: Multi-variable search result rejected for r4v4, resolved type: c7.c<J6.i, J6.j<java.lang.Object>> */
    /* JADX DEBUG: Multi-variable search result rejected for r6v1, resolved type: J6.j */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*  JADX ERROR: JadxRuntimeException in pass: FinishTypeInference
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r7v1 boolean
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.dex.visitors.typeinference.FinishTypeInference.lambda$visit$0(FinishTypeInference.java:27)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.typeinference.FinishTypeInference.visit(FinishTypeInference.java:22)
        */
    public final J6.j a(J6.g r5, M6.f r6, J6.i r7) throws J6.k {
        /*
            r4 = this;
            r0 = 0
            J6.j r6 = b(r5, r6, r7)     // Catch: java.lang.IllegalArgumentException -> L34
            if (r6 != 0) goto L8
            return r0
        L8:
            boolean r0 = d(r7)
            r1 = 0
            if (r0 != 0) goto L17
            boolean r0 = r6.m()
            if (r0 == 0) goto L17
            r0 = 1
            goto L18
        L17:
            r0 = r1
        L18:
            boolean r2 = r6 instanceof M6.s
            if (r2 == 0) goto L2a
            java.util.HashMap<J6.i, J6.j<java.lang.Object>> r2 = r4.b
            r2.put(r7, r6)
            r3 = r6
            M6.s r3 = (M6.s) r3
            r3.c(r5)
            r2.remove(r7)
        L2a:
            if (r0 == 0) goto L33
            b7.o<J6.i, J6.j<java.lang.Object>> r4 = r4.f5162a
            c7.c<K, V> r4 = r4.f11446a
            r4.g(r7, r6, r1)
        L33:
            return r6
        L34:
            r4 = move-exception
            java.lang.String r4 = b7.i.i(r4)
            r5.i(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: M6.n.a(J6.g, M6.f, J6.i):J6.j");
    }

    public final J6.j f(J6.g gVar, f fVar, J6.i iVar) throws J6.k {
        J6.j<Object> jVar;
        if (iVar == null) {
            throw new IllegalArgumentException("Null JavaType passed");
        }
        J6.j<Object> jVarA = d(iVar) ? null : this.f5162a.f11446a.get(iVar);
        if (jVarA == null) {
            synchronized (this.b) {
                try {
                    jVarA = d(iVar) ? null : this.f5162a.f11446a.get(iVar);
                    if (jVarA == null) {
                        int size = this.b.size();
                        if (size <= 0 || (jVar = this.b.get(iVar)) == null) {
                            try {
                                jVarA = a(gVar, fVar, iVar);
                            } finally {
                                if (size == 0 && this.b.size() > 0) {
                                    this.b.clear();
                                }
                            }
                        } else {
                            jVarA = jVar;
                        }
                    }
                } finally {
                }
            }
            if (jVarA == null) {
                Class<?> cls = iVar.f3983a;
                Annotation[] annotationArr = b7.i.f11433a;
                if ((cls.getModifiers() & BOFRecord.VERSION) == 0) {
                    gVar.i("Cannot find a Value deserializer for type " + iVar);
                    throw null;
                }
                gVar.i("Cannot find a Value deserializer for abstract type " + iVar);
                throw null;
            }
        }
        return jVarA;
    }
}
