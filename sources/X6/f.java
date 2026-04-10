package X6;

import A.N;
import J6.A;
import J6.AbstractC0891a;
import J6.B;
import J6.C;
import J6.InterfaceC0893c;
import J6.u;
import J6.v;
import J6.w;
import J6.x;
import R6.C1042d;
import R6.C1044f;
import R6.C1046h;
import R6.s;
import Z6.AbstractC1133d;
import Z6.C1132c;
import Z6.C1136g;
import Z6.C1137h;
import Z6.C1139j;
import Z6.C1140k;
import Z6.C1142m;
import Z6.C1143n;
import Z6.C1145p;
import Z6.C1146q;
import Z6.C1148t;
import Z6.C1150v;
import Z6.D;
import Z6.I;
import Z6.Q;
import Z6.T;
import Z6.U;
import Z6.V;
import a7.C1165a;
import b7.C1358d;
import b7.C1359e;
import b7.C1360f;
import b7.t;
import java.lang.annotation.Annotation;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicReference;
import y6.AbstractC3670K;
import y6.AbstractC3672M;
import y6.InterfaceC3664E;
import y6.InterfaceC3687k;
import y6.InterfaceC3692p;
import y6.InterfaceC3694r;
import y6.InterfaceC3695s;
import z6.AbstractC3745f;
import z6.AbstractC3748i;
import z6.AbstractC3758s;

/* JADX INFO: loaded from: classes2.dex */
public final class f extends b {
    public static final f d = new f(null);

    /* JADX DEBUG: Multi-variable search result rejected for r19v0, resolved type: J6.C */
    /* JADX DEBUG: Multi-variable search result rejected for r4v1, resolved type: J6.n */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:141:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0204  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final c g(C c6, s sVar, k kVar, boolean z4, R6.j jVar) throws J6.k {
        Object objC;
        boolean z7;
        Object objC2;
        Class<?>[] clsArrK;
        Object objX;
        Object objB;
        boolean z10;
        x fullName = sVar.getFullName();
        J6.i iVarF = jVar.f();
        InterfaceC0893c.a aVar = new InterfaceC0893c.a(fullName, iVarF, sVar.t(), jVar, sVar.getMetadata());
        J6.n nVarE = b.e(c6, jVar);
        if (nVarE instanceof n) {
            ((n) nVarE).b(c6);
        }
        J6.n<?> nVarA = c6.A(nVarE, aVar);
        boolean zY = iVarF.y();
        InterfaceC3694r.b bVar = null;
        A a10 = c6.f3931a;
        if (zY || iVarF.c()) {
            J6.i iVarK = iVarF.k();
            U6.g<?> gVarE = a10.d().E(a10, jVar, iVarF);
            objC = gVarE == null ? c(a10, iVarK) : gVarE.b(a10, iVarK, a10.d.d(a10, jVar, iVarK));
        } else {
            objC = null;
        }
        U6.g<?> gVarM = a10.d().M(a10, jVar, iVarF);
        U6.h hVarC = gVarM == null ? c(a10, iVarF) : gVarM.b(a10, iVarF, a10.d.d(a10, jVar, iVarF));
        R6.q qVar = kVar.b;
        try {
            J6.i iVarA = kVar.a(jVar, z4, iVarF);
            if (objC != null) {
                if (iVarA == null) {
                    iVarA = iVarF;
                }
                if (iVarA.k() == null) {
                    c6.E(qVar, sVar, "serialization type " + iVarA + " has no content", new Object[0]);
                    throw null;
                }
                iVarA = iVarA.G(objC);
                iVarA.getClass();
            }
            J6.i iVar = iVarA == null ? iVarF : iVarA;
            R6.j jVarL = sVar.l();
            if (jVarL == null) {
                c6.E(qVar, sVar, "could not determine property type", new Object[0]);
                throw null;
            }
            Class<?> clsE = jVarL.e();
            Class<?> cls = iVar.f3983a;
            A a11 = kVar.f10071a;
            InterfaceC3694r.b bVar2 = a11.e(cls).f4771a;
            a11.e(clsE).getClass();
            InterfaceC3694r.b[] bVarArr = {kVar.e, bVar2, null};
            InterfaceC3694r.b bVar3 = InterfaceC3694r.b.e;
            for (int i10 = 0; i10 < 3; i10++) {
                InterfaceC3694r.b bVarB = bVarArr[i10];
                if (bVarB != null) {
                    if (bVar != null) {
                        bVarB = bVar.b(bVarB);
                    }
                    bVar = bVarB;
                }
            }
            InterfaceC3694r.b bVarB2 = bVar.b(sVar.h());
            InterfaceC3694r.a aVar2 = InterfaceC3694r.a.f30293g;
            InterfaceC3694r.a aVar3 = bVarB2.f30295a;
            if (aVar3 == aVar2) {
                aVar3 = InterfaceC3694r.a.f30290a;
            }
            int iOrdinal = aVar3.ordinal();
            InterfaceC3694r.a aVar4 = InterfaceC3694r.a.d;
            C1042d c1042d = qVar.e;
            if (iOrdinal != 1) {
                if (iOrdinal != 2) {
                    if (iOrdinal == 3) {
                        objC2 = aVar4;
                    } else if (iOrdinal != 4) {
                        if (iOrdinal != 5) {
                            z7 = false;
                        } else {
                            objC2 = c6.C(bVarB2.f30296c);
                            z7 = false;
                        }
                    } else if (kVar.f10073f) {
                        Object objO = kVar.d;
                        if (objO == null) {
                            boolean zK = a11.k(J6.p.CAN_OVERRIDE_ACCESS_MODIFIERS);
                            C1044f c1044f = c1042d.g().f8222a;
                            if (c1044f == null) {
                                objO = null;
                            } else {
                                if (zK) {
                                    c1044f.g(qVar.f8244c.k(J6.p.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
                                }
                                try {
                                    objO = c1044f.o();
                                } catch (Exception e) {
                                    e = e;
                                    while (e.getCause() != null) {
                                        e = e.getCause();
                                    }
                                    b7.i.C(e);
                                    b7.i.E(e);
                                    throw new IllegalArgumentException("Failed to instantiate bean of type " + c1042d.b.getName() + ": (" + e.getClass().getName() + ") " + b7.i.i(e), e);
                                }
                            }
                            if (objO == null) {
                                objO = Boolean.FALSE;
                            }
                            kVar.d = objO;
                        }
                        Object obj = objO == Boolean.FALSE ? null : kVar.d;
                        if (obj != null) {
                            if (a10.k(J6.p.CAN_OVERRIDE_ACCESS_MODIFIERS)) {
                                jVar.g(a11.k(J6.p.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
                            }
                            try {
                                objB = jVar.k(obj);
                                z10 = false;
                            } catch (Exception e2) {
                                e = e2;
                                String name = sVar.getName();
                                while (e.getCause() != null) {
                                    e = e.getCause();
                                }
                                b7.i.C(e);
                                b7.i.E(e);
                                StringBuilder sbI = N.i("Failed to get property '", name, "' of default ");
                                sbI.append(obj.getClass().getName());
                                sbI.append(" instance");
                                throw new IllegalArgumentException(sbI.toString());
                            }
                        }
                        if (objB != null) {
                        }
                    } else {
                        objB = C1360f.b(iVar);
                        z10 = true;
                        if (objB != null) {
                            objC2 = objB;
                        } else {
                            if (objB.getClass().isArray()) {
                                objB = C1358d.a(objB);
                            }
                            z7 = z10;
                            objC2 = objB;
                        }
                    }
                    z7 = true;
                } else {
                    if (!iVar.c()) {
                        objC2 = null;
                    }
                    z7 = true;
                }
                clsArrK = sVar.k();
                if (clsArrK == null) {
                    clsArrK = qVar.d();
                }
                c cVar = new c(sVar, jVar, c1042d.f8217j, iVarF, nVarA, hVarC, iVarA, z7, objC2, clsArrK);
                AbstractC0891a abstractC0891a = kVar.f10072c;
                objX = abstractC0891a.x(jVar);
                if (objX != null) {
                    cVar.f(c6.G(jVar, objX));
                }
                t tVarA0 = abstractC0891a.a0(jVar);
                return tVarA0 == null ? new Y6.s(cVar, tVarA0) : cVar;
            }
            z7 = true;
            objC2 = (!iVar.y() || a11.r(B.WRITE_EMPTY_JSON_ARRAYS)) ? null : aVar4;
            clsArrK = sVar.k();
            if (clsArrK == null) {
            }
            c cVar2 = new c(sVar, jVar, c1042d.f8217j, iVarF, nVarA, hVarC, iVarA, z7, objC2, clsArrK);
            AbstractC0891a abstractC0891a2 = kVar.f10072c;
            objX = abstractC0891a2.x(jVar);
            if (objX != null) {
            }
            t tVarA02 = abstractC0891a2.a0(jVar);
            if (tVarA02 == null) {
            }
        } catch (J6.k e4) {
            c6.E(qVar, sVar, b7.i.i(e4), new Object[0]);
            throw null;
        }
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:246:0x0464 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:302:0x0561 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:348:0x061c */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:380:0x06ac */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:400:0x06f7 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:748:0x017f */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:754:0x034e */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x0511  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0550  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x055b  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x061c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:350:0x0620  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x069d  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x06ae  */
    /* JADX WARN: Removed duplicated region for block: B:387:0x06ca  */
    /* JADX WARN: Removed duplicated region for block: B:390:0x06d6  */
    /* JADX WARN: Removed duplicated region for block: B:598:0x0adf  */
    /* JADX WARN: Removed duplicated region for block: B:600:0x0ae2  */
    /* JADX WARN: Removed duplicated region for block: B:606:0x0b38  */
    /* JADX WARN: Removed duplicated region for block: B:623:0x0b73  */
    /* JADX WARN: Removed duplicated region for block: B:625:0x0b7b  */
    /* JADX WARN: Removed duplicated region for block: B:674:0x0c54  */
    /* JADX WARN: Removed duplicated region for block: B:678:0x0c72  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:683:0x0c9f A[PHI: r4
      0x0c9f: PHI (r4v53 ??) = (r4v52 ??), (r4v55 ??) binds: [B:380:0x06ac, B:681:0x0c96] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x016b  */
    /* JADX WARN: Type inference failed for: r0v10, types: [X6.b] */
    /* JADX WARN: Type inference failed for: r0v11, types: [X6.b] */
    /* JADX WARN: Type inference failed for: r0v36 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r12v10, types: [J6.n] */
    /* JADX WARN: Type inference failed for: r12v48 */
    /* JADX WARN: Type inference failed for: r12v49 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6, types: [J6.n] */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r43v0, types: [X6.b, X6.f] */
    /* JADX WARN: Type inference failed for: r4v109 */
    /* JADX WARN: Type inference failed for: r4v111 */
    /* JADX WARN: Type inference failed for: r4v112 */
    /* JADX WARN: Type inference failed for: r4v113 */
    /* JADX WARN: Type inference failed for: r4v114 */
    /* JADX WARN: Type inference failed for: r4v115 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v31, types: [Z6.Q] */
    /* JADX WARN: Type inference failed for: r4v32 */
    /* JADX WARN: Type inference failed for: r4v33, types: [Z6.V] */
    /* JADX WARN: Type inference failed for: r4v34, types: [Z6.v] */
    /* JADX WARN: Type inference failed for: r4v35, types: [Z6.V] */
    /* JADX WARN: Type inference failed for: r4v36, types: [Z6.Q] */
    /* JADX WARN: Type inference failed for: r4v37, types: [Z6.Q] */
    /* JADX WARN: Type inference failed for: r4v38, types: [Z6.p] */
    /* JADX WARN: Type inference failed for: r4v39, types: [Z6.Q] */
    /* JADX WARN: Type inference failed for: r4v45, types: [Y6.i] */
    /* JADX WARN: Type inference failed for: r4v46 */
    /* JADX WARN: Type inference failed for: r4v48, types: [Z6.k] */
    /* JADX WARN: Type inference failed for: r4v49, types: [Z6.h] */
    /* JADX WARN: Type inference failed for: r4v52 */
    /* JADX WARN: Type inference failed for: r4v53 */
    /* JADX WARN: Type inference failed for: r4v54 */
    /* JADX WARN: Type inference failed for: r4v55 */
    /* JADX WARN: Type inference failed for: r4v58 */
    /* JADX WARN: Type inference failed for: r4v70 */
    /* JADX WARN: Type inference failed for: r4v93 */
    /* JADX WARN: Type inference failed for: r4v94 */
    /* JADX WARN: Type inference failed for: r4v96, types: [Z6.m] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final J6.n h(C c6, J6.i iVar, R6.q qVar, boolean z4) throws J6.k {
        C1042d c1042d;
        Class cls;
        Class<Map> cls2;
        A a10;
        Class cls3;
        InterfaceC3694r.a aVar;
        J6.n nVarA;
        boolean z7;
        boolean zD;
        Object objB;
        ?? Z10;
        ?? A10;
        ?? r02;
        Object objB2;
        Object obj;
        boolean zD2;
        C c10;
        J6.n<Object> rVar;
        boolean z10;
        ArrayList<c> arrayList;
        k kVar;
        boolean z11;
        ArrayList arrayList2;
        int i10;
        Class cls4;
        Y6.j jVarA;
        R6.j first;
        boolean zK;
        int size;
        int i11;
        boolean z12;
        boolean z13;
        Q rVar2;
        J6.i iVarO;
        Class<? extends J6.n<?>> cls5;
        Class cls6;
        A a11;
        InterfaceC3694r.a aVar2;
        J6.n d10;
        J6.n nVarD;
        J6.n c1139j;
        InterfaceC3687k.c cVar;
        J6.n nVarT;
        Set<String> setEmptySet;
        Object objB3;
        boolean zD3;
        A a12 = c6.f3931a;
        boolean zY = iVar.y();
        InterfaceC3687k.c cVar2 = InterfaceC3687k.c.e;
        InterfaceC3694r.a aVar3 = InterfaceC3694r.a.f30290a;
        InterfaceC3694r.a aVar4 = InterfaceC3694r.a.f30293g;
        C1042d c1042d2 = qVar.e;
        A a13 = c6.f3931a;
        Class<Map> cls7 = Map.class;
        L6.r rVar3 = this.f10047a;
        if (zY) {
            boolean zF = !z4 ? b.f(a12, qVar) : z4;
            boolean z14 = (zF || !iVar.e || (iVar.y() && iVar.k().A())) ? zF : true;
            U6.h hVarC = c(a13, iVar.k());
            boolean z15 = zF;
            if (hVarC != null) {
                z14 = false;
            }
            Object objD = a13.d().d(c1042d2);
            J6.n<Object> nVarG = objD != null ? c6.G(c1042d2, objD) : null;
            if (iVar.B()) {
                cls = ByteBuffer.class;
                a7.g gVar = (a7.g) iVar;
                cls6 = Enum.class;
                Object objS = a13.d().s(c1042d2);
                J6.n<Object> nVarG2 = objS != null ? c6.G(c1042d2, objS) : null;
                if (gVar instanceof a7.h) {
                    a7.h hVar = (a7.h) gVar;
                    if (qVar.e().b == cVar2) {
                        cVar = cVar2;
                        nVarD = null;
                    } else {
                        C1359e c1359eI = i();
                        while (c1359eI.hasNext()) {
                            ((q) c1359eI.next()).getClass();
                        }
                        J6.n nVarD2 = d(c6, hVar, qVar);
                        if (nVarD2 == null) {
                            Object objM = a13.d().m(c1042d2);
                            InterfaceC3692p.a aVarM = a13.m(cls7, c1042d2);
                            if (aVarM == null) {
                                cVar = cVar2;
                                setEmptySet = null;
                            } else {
                                cVar = cVar2;
                                setEmptySet = aVarM.f30289c ? Collections.emptySet() : aVarM.f30288a;
                            }
                            AbstractC0891a abstractC0891aD = a13.d();
                            InterfaceC3695s.a aVarK = abstractC0891aD == null ? null : abstractC0891aD.K(a13, c1042d2);
                            C1148t c1148tQ = C1148t.q(setEmptySet, aVarK == null ? null : aVarK.f30297a, hVar, z14, hVarC, nVarG2, nVarG, objM);
                            J6.i iVar2 = c1148tQ.f10474f;
                            InterfaceC3694r.b bVarA = b.a(c6, qVar, iVar2, cls7);
                            InterfaceC3694r.a aVar5 = bVarA.b;
                            if (aVar5 == aVar4 || aVar5 == aVar3) {
                                if (!a13.r(B.WRITE_NULL_MAP_VALUES)) {
                                    c1148tQ = c1148tQ.t(null, true);
                                }
                                nVarD = c1148tQ;
                                if (rVar3.a()) {
                                    C1359e c1359eB = rVar3.b();
                                    while (c1359eB.hasNext()) {
                                        ((g) c1359eB.next()).getClass();
                                    }
                                }
                            } else {
                                int iOrdinal = aVar5.ordinal();
                                if (iOrdinal != 2) {
                                    if (iOrdinal == 3) {
                                        objB3 = C1148t.f10472s;
                                    } else if (iOrdinal == 4) {
                                        objB3 = C1360f.b(iVar2);
                                        if (objB3 != null && objB3.getClass().isArray()) {
                                            objB3 = C1358d.a(objB3);
                                        }
                                    } else if (iOrdinal != 5) {
                                        objB3 = null;
                                    } else {
                                        objB3 = c6.C(bVarA.d);
                                        if (objB3 != null) {
                                            zD3 = c6.D(objB3);
                                        }
                                        nVarT = c1148tQ.t(objB3, zD3);
                                    }
                                    zD3 = true;
                                    nVarT = c1148tQ.t(objB3, zD3);
                                } else {
                                    if (iVar2.c()) {
                                        objB3 = C1148t.f10472s;
                                    }
                                    zD3 = true;
                                    nVarT = c1148tQ.t(objB3, zD3);
                                }
                            }
                        } else {
                            cVar = cVar2;
                            nVarT = nVarD2;
                        }
                        nVarD = nVarT;
                        if (rVar3.a()) {
                        }
                    }
                } else {
                    cVar = cVar2;
                    C1359e c1359eI2 = i();
                    while (c1359eI2.hasNext()) {
                        ((q) c1359eI2.next()).getClass();
                    }
                    nVarD = d(c6, iVar, qVar);
                    if (nVarD != null && rVar3.a()) {
                        C1359e c1359eB2 = rVar3.b();
                        while (c1359eB2.hasNext()) {
                            ((g) c1359eB2.next()).getClass();
                        }
                    }
                }
                c1042d = c1042d2;
                a11 = a13;
                cVar2 = cVar;
                aVar2 = aVar4;
            } else {
                cls6 = Enum.class;
                cls = ByteBuffer.class;
                if (iVar.w()) {
                    a7.d dVar = (a7.d) iVar;
                    if (dVar instanceof a7.e) {
                        a7.e eVar = (a7.e) dVar;
                        C1359e c1359eI3 = i();
                        while (c1359eI3.hasNext()) {
                            ((q) c1359eI3.next()).getClass();
                        }
                        J6.n nVarD3 = d(c6, eVar, qVar);
                        if (nVarD3 == null) {
                            cVar2 = cVar2;
                            if (qVar.e().b == cVar2) {
                                c1042d = c1042d2;
                                a11 = a13;
                                aVar2 = aVar4;
                                nVarD = null;
                            } else {
                                c1042d = c1042d2;
                                Class<?> cls8 = eVar.f3983a;
                                boolean zIsAssignableFrom = EnumSet.class.isAssignableFrom(cls8);
                                a11 = a13;
                                J6.i iVar3 = eVar.f10715j;
                                if (zIsAssignableFrom) {
                                    iVar3.getClass();
                                    Annotation[] annotationArr = b7.i.f11433a;
                                    Class<?> cls9 = iVar3.f3983a;
                                    c1139j = new C1143n(EnumSet.class, (!cls6.isAssignableFrom(cls9) || cls9 == cls6) ? null : iVar3, true, null, null);
                                    cls6 = cls6;
                                    aVar2 = aVar4;
                                } else {
                                    Class<?> cls10 = iVar3.f3983a;
                                    aVar2 = aVar4;
                                    if (RandomAccess.class.isAssignableFrom(cls8)) {
                                        c1139j = cls10 == String.class ? b7.i.v(nVarG) ? Y6.g.d : nVarD3 : new Y6.f(List.class, eVar.f10715j, z14, hVarC, nVarG);
                                        if (c1139j == null) {
                                            c1139j = new C1139j(iVar3, z14, hVarC, nVarG);
                                        }
                                    } else {
                                        if (cls10 == String.class && b7.i.v(nVarG)) {
                                            c1139j = Y6.o.d;
                                        }
                                        if (c1139j == null) {
                                        }
                                    }
                                }
                            }
                        } else {
                            c1042d = c1042d2;
                            a11 = a13;
                            cVar2 = cVar2;
                            aVar2 = aVar4;
                            c1139j = nVarD3;
                        }
                        if (rVar3.a()) {
                            C1359e c1359eB3 = rVar3.b();
                            while (c1359eB3.hasNext()) {
                                ((g) c1359eB3.next()).getClass();
                            }
                        }
                        nVarD = c1139j;
                    } else {
                        c1042d = c1042d2;
                        a11 = a13;
                        cVar2 = cVar2;
                        aVar2 = aVar4;
                        C1359e c1359eI4 = i();
                        while (c1359eI4.hasNext()) {
                            ((q) c1359eI4.next()).getClass();
                        }
                        nVarD = d(c6, iVar, qVar);
                        if (nVarD != null && rVar3.a()) {
                            C1359e c1359eB4 = rVar3.b();
                            while (c1359eB4.hasNext()) {
                                ((g) c1359eB4.next()).getClass();
                            }
                        }
                    }
                } else {
                    c1042d = c1042d2;
                    a11 = a13;
                    cVar2 = cVar2;
                    aVar2 = aVar4;
                    if (iVar instanceof C1165a) {
                        C1165a c1165a = (C1165a) iVar;
                        C1359e c1359eI5 = i();
                        while (c1359eI5.hasNext()) {
                            ((q) c1359eI5.next()).getClass();
                        }
                        if (nVarG == null || b7.i.v(nVarG)) {
                            Class<?> cls11 = c1165a.f3983a;
                            d10 = String[].class == cls11 ? Y6.n.f10284f : I.f10436a.get(cls11.getName());
                        } else {
                            d10 = null;
                        }
                        if (d10 == null) {
                            d10 = new D(c1165a.f10709j, z14, hVarC, nVarG);
                        }
                        nVarD = d10;
                        if (rVar3.a()) {
                            C1359e c1359eB5 = rVar3.b();
                            while (c1359eB5.hasNext()) {
                                ((g) c1359eB5.next()).getClass();
                            }
                        }
                    } else {
                        nVarD = null;
                    }
                }
            }
            if (nVarD != null) {
                return nVarD;
            }
            z7 = z15;
            cls2 = cls7;
            a10 = a11;
            cls3 = cls6;
            aVar = aVar2;
            Z10 = nVarD;
        } else {
            c1042d = c1042d2;
            A a14 = a13;
            Class cls12 = Enum.class;
            InterfaceC3694r.a aVar6 = aVar4;
            cls = ByteBuffer.class;
            if (iVar.c()) {
                a7.j jVar = (a7.j) iVar;
                J6.i iVar4 = jVar.f10732j;
                U6.h hVarC2 = (U6.h) iVar4.d;
                A a15 = c6.f3931a;
                if (hVarC2 == null) {
                    hVarC2 = c(a15, iVar4);
                }
                U6.h hVar2 = hVarC2;
                J6.n nVar = (J6.n) iVar4.f3984c;
                C1359e c1359eI6 = i();
                while (true) {
                    if (c1359eI6.hasNext()) {
                        cls2 = cls7;
                        U6.h hVar3 = hVar2;
                        a10 = a14;
                        J6.n nVar2 = nVar;
                        cls3 = cls12;
                        A a16 = a15;
                        aVar = aVar6;
                        nVarA = ((q) c1359eI6.next()).b(a15, jVar, qVar, hVar3, nVar2);
                        if (nVarA != null) {
                            break;
                        }
                        aVar6 = aVar;
                        a14 = a10;
                        cls7 = cls2;
                        hVar2 = hVar3;
                        nVar = nVar2;
                        a15 = a16;
                        cls12 = cls3;
                    } else {
                        U6.h hVar4 = hVar2;
                        J6.n nVar3 = nVar;
                        cls2 = cls7;
                        a10 = a14;
                        cls3 = cls12;
                        aVar = aVar6;
                        if (jVar.C(AtomicReference.class)) {
                            InterfaceC3694r.b bVarA2 = b.a(c6, qVar, iVar4, AtomicReference.class);
                            InterfaceC3694r.a aVar7 = bVarA2.b;
                            if (aVar7 == aVar || aVar7 == aVar3) {
                                zD = false;
                            } else {
                                int iOrdinal2 = aVar7.ordinal();
                                if (iOrdinal2 == 2) {
                                    objB = iVar4.c() ? C1148t.f10472s : null;
                                } else if (iOrdinal2 == 3) {
                                    objB = C1148t.f10472s;
                                } else if (iOrdinal2 == 4) {
                                    objB = C1360f.b(iVar4);
                                    if (objB != null && objB.getClass().isArray()) {
                                        objB = C1358d.a(objB);
                                    }
                                } else if (iOrdinal2 != 5) {
                                    zD = true;
                                } else {
                                    objB = c6.C(bVarA2.d);
                                    if (objB != null) {
                                        zD = c6.D(objB);
                                    }
                                    nVarA = new C1132c(jVar, hVar4, nVar3).s(objB, zD);
                                }
                                zD = true;
                                nVarA = new C1132c(jVar, hVar4, nVar3).s(objB, zD);
                            }
                            objB = null;
                            nVarA = new C1132c(jVar, hVar4, nVar3).s(objB, zD);
                        } else {
                            nVarA = null;
                        }
                    }
                }
            } else {
                cls2 = cls7;
                a10 = a14;
                cls3 = cls12;
                aVar = aVar6;
                C1359e c1359eI7 = i();
                nVarA = null;
                while (c1359eI7.hasNext() && (nVarA = ((q) c1359eI7.next()).a(a12, iVar, qVar)) == null) {
                }
            }
            J6.n nVar4 = nVarA;
            J6.n nVarD4 = nVar4;
            if (nVar4 == null) {
                nVarD4 = d(c6, iVar, qVar);
            }
            z7 = z4;
            Z10 = nVarD4;
        }
        if (Z10 == 0) {
            Class<?> cls13 = iVar.f3983a;
            String name = cls13.getName();
            J6.n<?> nVar5 = b.b.get(name);
            J6.n<?> nVar6 = (nVar5 != null || (cls5 = b.f10046c.get(name)) == null) ? nVar5 : (J6.n) b7.i.h(cls5, false);
            if (nVar6 != null) {
                Z10 = nVar6;
            } else if (iVar.z()) {
                InterfaceC3687k.d dVarE = qVar.e();
                if (dVarE.b == cVar2) {
                    Iterator<s> it = qVar.c().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        if (it.next().getName().equals("declaringClass")) {
                            it.remove();
                            break;
                        }
                    }
                    A10 = 0;
                    r02 = this;
                    if (A10 == 0) {
                        String strD = b7.i.d(cls13);
                        J6.i iVar5 = qVar.f3941a;
                        if (strD == null) {
                            String name2 = cls13.getName();
                            if (name2.startsWith("net.sf.cglib.proxy.") || name2.startsWith("org.hibernate.proxy.")) {
                                if (cls3.isAssignableFrom(cls13)) {
                                    if (iVar5.f3983a == Object.class) {
                                        rVar = c6.z(Object.class);
                                    } else {
                                        String strA = C1360f.a(iVar);
                                        rVar = (strA == null || a10.f4793c.a(cls13) != null) ? null : new Y6.r(iVar, strA);
                                        if (rVar == null) {
                                            if (J6.t.class.isAssignableFrom(cls13) || u.class.isAssignableFrom(cls13) || v.class.isAssignableFrom(cls13) || J6.d.class.isAssignableFrom(cls13) || AbstractC3758s.class.isAssignableFrom(cls13) || AbstractC3748i.class.isAssignableFrom(cls13) || AbstractC3745f.class.isAssignableFrom(cls13)) {
                                                c10 = c6;
                                                A10 = new U(iVar);
                                            } else {
                                                e eVar2 = new e(qVar);
                                                eVar2.b = a10;
                                                List<s> listC = qVar.c();
                                                AbstractC0891a abstractC0891aD2 = a10.d();
                                                HashMap map = new HashMap();
                                                Iterator<s> it2 = listC.iterator();
                                                while (it2.hasNext()) {
                                                    s next = it2.next();
                                                    if (next.l() == null) {
                                                        it2.remove();
                                                    } else {
                                                        Class<?> clsR = next.r();
                                                        Boolean boolO0 = (Boolean) map.get(clsR);
                                                        if (boolO0 == null) {
                                                            a10.e(clsR).getClass();
                                                            boolO0 = abstractC0891aD2.o0(a10.j(clsR).e);
                                                            if (boolO0 == null) {
                                                                boolO0 = Boolean.FALSE;
                                                            }
                                                            map.put(clsR, boolO0);
                                                        }
                                                        if (boolO0.booleanValue()) {
                                                            it2.remove();
                                                        }
                                                    }
                                                }
                                                if (a10.k(J6.p.REQUIRE_SETTERS_FOR_GETTERS)) {
                                                    Iterator<s> it3 = listC.iterator();
                                                    while (it3.hasNext()) {
                                                        s next2 = it3.next();
                                                        if (!next2.e() && !next2.y()) {
                                                            it3.remove();
                                                        }
                                                    }
                                                }
                                                if (listC.isEmpty()) {
                                                    z10 = z7;
                                                    arrayList = null;
                                                } else {
                                                    boolean zF2 = b.f(a10, qVar);
                                                    k kVar2 = new k(a10, qVar);
                                                    ArrayList arrayList3 = new ArrayList(listC.size());
                                                    for (s sVar : listC) {
                                                        R6.j jVarL = sVar.l();
                                                        if (!sVar.A()) {
                                                            AbstractC0891a.C0054a c0054aJ = sVar.j();
                                                            if (c0054aJ != null) {
                                                                if (c0054aJ.f3938a == AbstractC0891a.C0054a.EnumC0055a.b) {
                                                                }
                                                            }
                                                            if (jVarL instanceof R6.k) {
                                                                z11 = z7;
                                                                arrayList2 = arrayList3;
                                                                kVar = kVar2;
                                                                arrayList2.add(g(c6, sVar, kVar2, zF2, (R6.k) jVarL));
                                                            } else {
                                                                kVar = kVar2;
                                                                z11 = z7;
                                                                arrayList2 = arrayList3;
                                                                arrayList2.add(g(c6, sVar, kVar, zF2, (C1046h) jVarL));
                                                            }
                                                            arrayList3 = arrayList2;
                                                            kVar2 = kVar;
                                                            z7 = z11;
                                                        } else if (jVarL == null) {
                                                            continue;
                                                        } else {
                                                            if (eVar2.f10066g != null) {
                                                                throw new IllegalArgumentException("Multiple type ids specified with " + eVar2.f10066g + " and " + jVarL);
                                                            }
                                                            eVar2.f10066g = jVarL;
                                                        }
                                                    }
                                                    z10 = z7;
                                                    arrayList = arrayList3;
                                                }
                                                if (arrayList == null) {
                                                    arrayList = new ArrayList();
                                                } else {
                                                    int size2 = arrayList.size();
                                                    int i12 = 0;
                                                    while (i12 < size2) {
                                                        c cVar3 = (c) arrayList.get(i12);
                                                        U6.h hVar5 = cVar3.f10056m;
                                                        if (hVar5 == null || hVar5.c() != InterfaceC3664E.a.d) {
                                                            i10 = size2;
                                                        } else {
                                                            x xVarA = x.a(hVar5.b());
                                                            for (c cVar4 : arrayList) {
                                                                i10 = size2;
                                                                if (cVar4 != cVar3) {
                                                                    x xVar = cVar4.d;
                                                                    if (xVar != null ? xVar.equals(xVarA) : xVarA.f4041a.equals(cVar4.f10048c.f1691a) && xVarA.b == null) {
                                                                        cVar3.f10056m = null;
                                                                        break;
                                                                    }
                                                                }
                                                                size2 = i10;
                                                            }
                                                            i10 = size2;
                                                        }
                                                        i12++;
                                                        size2 = i10;
                                                    }
                                                }
                                                C1042d c1042d3 = c1042d;
                                                a10.d().a(a10, c1042d3, arrayList);
                                                if (rVar3.a()) {
                                                    C1359e c1359eB6 = rVar3.b();
                                                    while (c1359eB6.hasNext()) {
                                                        ((g) c1359eB6.next()).getClass();
                                                    }
                                                }
                                                if (iVar5.C(CharSequence.class) && arrayList.size() == 1) {
                                                    R6.j jVar2 = ((c) arrayList.get(0)).f10051h;
                                                    if (jVar2 instanceof R6.k) {
                                                        R6.k kVar3 = (R6.k) jVar2;
                                                        if ("isEmpty".equals(kVar3.d.getName()) && kVar3.d.getDeclaringClass() == CharSequence.class) {
                                                            arrayList.remove(0);
                                                        }
                                                    }
                                                }
                                                InterfaceC3692p.a aVarM2 = a10.m(iVar5.f3983a, c1042d3);
                                                Set<String> setEmptySet2 = aVarM2 != null ? aVarM2.f30289c ? Collections.emptySet() : aVarM2.f30288a : null;
                                                AbstractC0891a abstractC0891aD3 = a10.d();
                                                InterfaceC3695s.a aVarK2 = abstractC0891aD3 == null ? null : abstractC0891aD3.K(a10, c1042d3);
                                                Set<String> set = aVarK2 != null ? aVarK2.f30297a : null;
                                                if (set != null || (setEmptySet2 != null && !setEmptySet2.isEmpty())) {
                                                    Iterator it4 = arrayList.iterator();
                                                    while (it4.hasNext()) {
                                                        if (b7.n.b(((c) it4.next()).f10048c.f1691a, setEmptySet2, set)) {
                                                            it4.remove();
                                                        }
                                                    }
                                                }
                                                if (rVar3.a()) {
                                                    C1359e c1359eB7 = rVar3.b();
                                                    while (c1359eB7.hasNext()) {
                                                        ((g) c1359eB7.next()).getClass();
                                                    }
                                                }
                                                R6.B b = qVar.f8248i;
                                                if (b == null) {
                                                    cls4 = CharSequence.class;
                                                    jVarA = null;
                                                } else {
                                                    boolean z16 = b.e;
                                                    x xVar2 = b.f8167a;
                                                    cls4 = CharSequence.class;
                                                    Class<? extends AbstractC3670K<?>> cls14 = b.b;
                                                    if (cls14 == AbstractC3672M.class) {
                                                        String str = xVar2.f4041a;
                                                        int size3 = arrayList.size();
                                                        int i13 = 0;
                                                        while (i13 != size3) {
                                                            int i14 = size3;
                                                            c cVar5 = (c) arrayList.get(i13);
                                                            if (str.equals(cVar5.f10048c.f1691a)) {
                                                                if (i13 > 0) {
                                                                    arrayList.remove(i13);
                                                                    arrayList.add(0, cVar5);
                                                                }
                                                                jVarA = Y6.j.a(cVar5.e, null, new Y6.k(cVar5, b.d), z16);
                                                            } else {
                                                                i13++;
                                                                size3 = i14;
                                                            }
                                                        }
                                                        throw new IllegalArgumentException(N.g("Invalid Object Id definition for ", b7.i.r(iVar5), ": cannot find property with name ", b7.i.y(str)));
                                                    }
                                                    J6.i iVarK = cls14 == null ? null : c6.e().k(cls14);
                                                    c6.e().getClass();
                                                    jVarA = Y6.j.a(a7.o.m(iVarK, AbstractC3670K.class)[0], xVar2, c6.f(b), z16);
                                                }
                                                eVar2.f10067h = jVarA;
                                                eVar2.f10064c = arrayList;
                                                eVar2.f10065f = a10.d().m(c1042d3);
                                                R6.C c11 = qVar.b;
                                                if (c11 == null) {
                                                    first = null;
                                                    if (first != null) {
                                                        J6.i iVarF = first.f();
                                                        J6.i iVarK2 = iVarF.k();
                                                        U6.h hVarC3 = r02.c(a10, iVarK2);
                                                        J6.n nVarE = b.e(c6, first);
                                                        if (nVarE == null) {
                                                            nVarE = C1148t.q(null, null, iVarF, a10.k(J6.p.USE_STATIC_TYPING), hVarC3, null, null, null);
                                                        }
                                                        eVar2.e = new a(new InterfaceC0893c.a(x.a(first.d()), iVarK2, null, first, w.f4034i), first, nVarE);
                                                    }
                                                    List<c> list = eVar2.f10064c;
                                                    zK = a10.k(J6.p.DEFAULT_VIEW_INCLUSION);
                                                    size = list.size();
                                                    c[] cVarArr = new c[size];
                                                    i11 = 0;
                                                    int i15 = 0;
                                                    while (i11 < size) {
                                                        c cVar6 = list.get(i11);
                                                        List<c> list2 = list;
                                                        Class<?>[] clsArr = cVar6.f10060q;
                                                        if (clsArr != null && clsArr.length != 0) {
                                                            int i16 = i15 + 1;
                                                            cVarArr[i11] = clsArr.length == 1 ? new Y6.e(cVar6, clsArr[0]) : new Y6.d(cVar6, clsArr);
                                                            i15 = i16;
                                                        } else if (zK) {
                                                            cVarArr[i11] = cVar6;
                                                        }
                                                        i11++;
                                                        list = list2;
                                                    }
                                                    if (zK || i15 != 0) {
                                                        if (size == eVar2.f10064c.size()) {
                                                            throw new IllegalArgumentException(String.format("Trying to set %d filtered properties; must match length of non-filtered `properties` (%d)", Integer.valueOf(size), Integer.valueOf(eVar2.f10064c.size())));
                                                        }
                                                        eVar2.d = cVarArr;
                                                    }
                                                    if (rVar3.a()) {
                                                        C1359e c1359eB8 = rVar3.b();
                                                        while (c1359eB8.hasNext()) {
                                                            ((g) c1359eB8.next()).getClass();
                                                        }
                                                    }
                                                    try {
                                                        Q qA = eVar2.a();
                                                        if (qA == null) {
                                                            boolean zX = b7.i.x(cls13);
                                                            R6.q qVar2 = eVar2.f10063a;
                                                            if (!zX || b7.v.a(cls13)) {
                                                                boolean zIsAssignableFrom2 = Iterator.class.isAssignableFrom(cls13);
                                                                L6.a aVar8 = a10.b;
                                                                if (zIsAssignableFrom2) {
                                                                    aVar8.f4760a.getClass();
                                                                    J6.i[] iVarArrM = a7.o.m(iVar, Iterator.class);
                                                                    J6.i iVarO2 = (iVarArrM == null || iVarArrM.length != 1) ? a7.o.o() : iVarArrM[0];
                                                                    rVar2 = new Y6.h(Iterator.class, iVarO2, z10, r02.c(a10, iVarO2), null);
                                                                    z12 = true;
                                                                    z13 = false;
                                                                } else if (Iterable.class.isAssignableFrom(cls13)) {
                                                                    aVar8.f4760a.getClass();
                                                                    J6.i[] iVarArrM2 = a7.o.m(iVar, Iterable.class);
                                                                    if (iVarArrM2 != null) {
                                                                        z12 = true;
                                                                        if (iVarArrM2.length == 1) {
                                                                            z13 = false;
                                                                            iVarO = iVarArrM2[0];
                                                                        }
                                                                        J6.i iVar6 = iVarO;
                                                                        rVar2 = new Z6.r(Iterable.class, iVar6, z10, r02.c(a10, iVar6), null);
                                                                    } else {
                                                                        z12 = true;
                                                                    }
                                                                    z13 = false;
                                                                    iVarO = a7.o.o();
                                                                    J6.i iVar62 = iVarO;
                                                                    rVar2 = new Z6.r(Iterable.class, iVar62, z10, r02.c(a10, iVar62), null);
                                                                } else {
                                                                    z12 = true;
                                                                    z13 = false;
                                                                    rVar2 = cls4.isAssignableFrom(cls13) ? V.f10443c : null;
                                                                }
                                                                if (rVar2 != null) {
                                                                    qA = rVar2;
                                                                } else if (c1042d3.f8217j.size() > 0 ? z12 : z13) {
                                                                    qA = new d(qVar2.f3941a, eVar2, AbstractC1133d.f10451k, null);
                                                                }
                                                            } else {
                                                                qA = new d(qVar2.f3941a, eVar2, AbstractC1133d.f10451k, null);
                                                            }
                                                        }
                                                        c10 = c6;
                                                        A10 = qA;
                                                    } catch (RuntimeException e) {
                                                        c6.F(qVar, "Failed to construct BeanSerializer for %s: (%s) %s", iVar5, e.getClass().getName(), e.getMessage());
                                                        throw null;
                                                    }
                                                } else {
                                                    if (!c11.f8174i) {
                                                        c11.g();
                                                    }
                                                    LinkedList<R6.j> linkedList = c11.f8178m;
                                                    if (linkedList == null) {
                                                        first = null;
                                                    } else {
                                                        if (linkedList.size() > 1) {
                                                            c11.h("Multiple 'any-getter' methods defined (%s vs %s)", c11.f8178m.get(0), c11.f8178m.get(1));
                                                            throw null;
                                                        }
                                                        first = c11.f8178m.getFirst();
                                                    }
                                                    if (first == null) {
                                                        Class<Map> cls15 = cls2;
                                                        if (!c11.f8174i) {
                                                            c11.g();
                                                        }
                                                        LinkedList<R6.j> linkedList2 = c11.f8179n;
                                                        if (linkedList2 == null) {
                                                            first = null;
                                                        } else {
                                                            if (linkedList2.size() > 1) {
                                                                c11.h("Multiple 'any-getter' fields defined (%s vs %s)", c11.f8179n.get(0), c11.f8179n.get(1));
                                                                throw null;
                                                            }
                                                            first = c11.f8179n.getFirst();
                                                        }
                                                        if (first != null) {
                                                            if (!cls15.isAssignableFrom(first.e())) {
                                                                throw new IllegalArgumentException(A.Q.e("Invalid 'any-getter' annotation on field '", first.d(), "': type is not instance of java.util.Map"));
                                                            }
                                                        }
                                                    } else if (!cls2.isAssignableFrom(first.e())) {
                                                        throw new IllegalArgumentException(A.Q.e("Invalid 'any-getter' annotation on method ", first.d(), "(): return type is not instance of java.util.Map"));
                                                    }
                                                    if (first != null) {
                                                    }
                                                    List<c> list3 = eVar2.f10064c;
                                                    zK = a10.k(J6.p.DEFAULT_VIEW_INCLUSION);
                                                    size = list3.size();
                                                    c[] cVarArr2 = new c[size];
                                                    i11 = 0;
                                                    int i152 = 0;
                                                    while (i11 < size) {
                                                    }
                                                    if (zK) {
                                                        if (size == eVar2.f10064c.size()) {
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    c10 = c6;
                                    A10 = rVar;
                                } else {
                                    c10 = c6;
                                    A10 = 0;
                                }
                                Z10 = A10 == 0 ? c10.z(iVar5.f3983a) : A10;
                            }
                        }
                    }
                } else {
                    A10 = new C1142m(b7.m.a(a10, cls13), C1142m.o(cls13, dVarE, true, null));
                    if (rVar3.a()) {
                        C1359e c1359eB9 = rVar3.b();
                        while (c1359eB9.hasNext()) {
                            ((g) c1359eB9.next()).getClass();
                        }
                    }
                    r02 = this;
                    if (A10 == 0) {
                    }
                }
            } else {
                Q6.g gVar2 = Q6.g.f8022f;
                gVar2.getClass();
                Class<?> cls16 = Q6.g.f8021c;
                if (cls16 == null || !cls16.isAssignableFrom(cls13)) {
                    Q6.a aVar9 = Q6.g.e;
                    if (aVar9 != null) {
                        Q6.f fVarB = aVar9.b(cls13);
                        A10 = fVarB;
                        if (fVarB == null) {
                            String name3 = cls13.getName();
                            Object obj2 = gVar2.b.get(name3);
                            if (obj2 != null) {
                                A10 = obj2 instanceof J6.n ? (J6.n) obj2 : (J6.n) Q6.g.b(iVar, (String) obj2);
                            } else if (name3.startsWith("javax.xml.")) {
                                Object objB4 = Q6.g.b(iVar, "com.fasterxml.jackson.databind.ext.CoreXMLSerializers");
                                if (objB4 != null) {
                                }
                            } else {
                                for (Class<? super Object> superclass = cls13.getSuperclass(); superclass != null && superclass != Object.class; superclass = superclass.getSuperclass()) {
                                    if (superclass.getName().startsWith("javax.xml.")) {
                                        Object objB42 = Q6.g.b(iVar, "com.fasterxml.jackson.databind.ext.CoreXMLSerializers");
                                        A10 = objB42 != null ? 0 : ((q) objB42).a(a10, iVar, qVar);
                                    }
                                }
                            }
                        }
                    }
                } else {
                    A10 = (J6.n) Q6.g.b(iVar, "com.fasterxml.jackson.databind.ext.DOMSerializer");
                }
                if (A10 == 0) {
                    if (Calendar.class.isAssignableFrom(cls13)) {
                        A10 = C1137h.f10460f;
                    } else if (Date.class.isAssignableFrom(cls13)) {
                        A10 = C1140k.f10461f;
                    } else {
                        if (Map.Entry.class.isAssignableFrom(cls13)) {
                            J6.i iVarI = iVar.i(Map.Entry.class);
                            J6.i iVarH = iVarI.h(0);
                            J6.i iVarH2 = iVarI.h(1);
                            InterfaceC3687k.d dVarF = a10.f(Map.Entry.class);
                            InterfaceC3687k.d dVarE2 = qVar.e();
                            InterfaceC3687k.d dVar2 = InterfaceC3687k.d.f30282h;
                            if (dVarE2 != null) {
                                dVarF = dVarE2.e(dVarF);
                            }
                            if (dVarF.b != cVar2) {
                                InterfaceC3694r.a aVar10 = aVar;
                                r02 = this;
                                A10 = new Y6.i(iVarH2, iVarH, iVarH2, z7, r02.c(a10, iVarH2), null);
                                J6.i iVar7 = A10.f10265f;
                                InterfaceC3694r.b bVarA3 = b.a(c6, qVar, iVar7, Map.Entry.class);
                                InterfaceC3694r.a aVar11 = bVarA3.b;
                                if (aVar11 != aVar10 && aVar11 != aVar3) {
                                    int iOrdinal3 = aVar11.ordinal();
                                    if (iOrdinal3 == 2) {
                                        objB2 = iVar7.c() ? C1148t.f10472s : null;
                                    } else if (iOrdinal3 == 3) {
                                        objB2 = C1148t.f10472s;
                                    } else if (iOrdinal3 == 4) {
                                        objB2 = C1360f.b(iVar7);
                                        if (objB2 != null && objB2.getClass().isArray()) {
                                            objB2 = C1358d.a(objB2);
                                        }
                                    } else if (iOrdinal3 != 5) {
                                        obj = null;
                                        zD2 = true;
                                        if (obj != null || zD2) {
                                            A10 = new Y6.i(A10, A10.f10266g, A10.f10267h, obj, zD2);
                                        }
                                    } else {
                                        objB2 = c6.C(bVarA3.d);
                                        if (objB2 != null) {
                                            obj = objB2;
                                            zD2 = c6.D(objB2);
                                            if (obj != null) {
                                                A10 = new Y6.i(A10, A10.f10266g, A10.f10267h, obj, zD2);
                                            }
                                        }
                                    }
                                    obj = objB2;
                                    zD2 = true;
                                    if (obj != null) {
                                    }
                                }
                            }
                            A10 = 0;
                        } else {
                            r02 = this;
                            Class cls17 = cls;
                            if (cls17.isAssignableFrom(cls13)) {
                                A10 = new C1136g(cls17);
                            } else if (InetAddress.class.isAssignableFrom(cls13)) {
                                A10 = new C1145p(false);
                            } else if (InetSocketAddress.class.isAssignableFrom(cls13)) {
                                A10 = new C1146q(InetSocketAddress.class);
                            } else if (TimeZone.class.isAssignableFrom(cls13)) {
                                A10 = new T(TimeZone.class);
                            } else if (Charset.class.isAssignableFrom(cls13)) {
                                A10 = V.f10443c;
                            } else if (Number.class.isAssignableFrom(cls13)) {
                                int iOrdinal4 = qVar.e().b.ordinal();
                                A10 = (iOrdinal4 == 3 || iOrdinal4 == 4) ? 0 : iOrdinal4 != 8 ? C1150v.f10487c : V.f10443c;
                            } else if (ClassLoader.class.isAssignableFrom(cls13)) {
                                A10 = new U(iVar);
                            }
                        }
                        if (A10 == 0) {
                        }
                    }
                    r02 = this;
                    if (A10 == 0) {
                    }
                } else {
                    r02 = this;
                    if (A10 == 0) {
                    }
                }
            }
        }
        if (Z10 != 0 && rVar3.a()) {
            C1359e c1359eB10 = rVar3.b();
            while (c1359eB10.hasNext()) {
                ((g) c1359eB10.next()).getClass();
            }
        }
        return Z10;
    }

    public final C1359e i() {
        return new C1359e(this.f10047a.f4798a);
    }
}
