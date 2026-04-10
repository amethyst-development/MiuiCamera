package M6;

import A.N2;
import N6.C0962b;
import N6.C0963c;
import N6.D;
import N6.E;
import N6.x;
import N6.z;
import b7.C;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import z6.AbstractC3748i;
import z6.EnumC3751l;

/* JADX INFO: loaded from: classes2.dex */
public class c extends d {

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public transient NullPointerException f5119V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public volatile transient b7.t f5120W;

    public static class a extends z.a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final J6.g f5121c;
        public final u d;
        public Object e;

        public a(J6.g gVar, v vVar, J6.i iVar, u uVar) {
            super(vVar, iVar);
            this.f5121c = gVar;
            this.d = uVar;
        }

        @Override // N6.z.a
        public final void a(Object obj, Object obj2) throws IOException {
            Object obj3 = this.e;
            u uVar = this.d;
            if (obj3 != null) {
                uVar.x(obj3, obj2);
            } else {
                this.f5121c.S(uVar, "Cannot resolve ObjectId forward reference using property '%s' (of type %s): Bean not yet resolved", uVar.f5171c.f4041a, uVar.l().getName());
                throw null;
            }
        }
    }

    public c() {
        throw null;
    }

    @Override // O6.B
    public final Object C(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
        J6.j<Object> jVar = this.f5125h;
        if (jVar != null || (jVar = this.f5124g) != null) {
            Object objU = this.f5123f.u(gVar, jVar.e(abstractC3748i, gVar));
            if (this.f5130m != null) {
                D0(gVar, objU);
            }
            return objU;
        }
        L6.b bVarM = gVar.m(a7.f.d, l(), L6.d.e);
        boolean zK = gVar.K(J6.h.UNWRAP_SINGLE_VALUE_ARRAYS);
        if (zK || bVarM != L6.b.f4764a) {
            EnumC3751l enumC3751lY = abstractC3748i.Y();
            EnumC3751l enumC3751l = EnumC3751l.END_ARRAY;
            if (enumC3751lY == enumC3751l) {
                int iOrdinal = bVarM.ordinal();
                if (iOrdinal == 1 || iOrdinal == 2) {
                    return null;
                }
                if (iOrdinal == 3) {
                    return j(gVar);
                }
                gVar.B(i0(gVar), EnumC3751l.START_ARRAY, abstractC3748i, null, new Object[0]);
                throw null;
            }
            if (zK) {
                EnumC3751l enumC3751l2 = EnumC3751l.START_ARRAY;
                if (enumC3751lY == enumC3751l2) {
                    J6.i iVarI0 = i0(gVar);
                    gVar.B(iVarI0, enumC3751l2, abstractC3748i, "Cannot deserialize value of type %s from deeply-nested Array: only single wrapper allowed with `%s`", b7.i.r(iVarI0), "DeserializationFeature.UNWRAP_SINGLE_VALUE_ARRAYS");
                    throw null;
                }
                Object objE = e(abstractC3748i, gVar);
                if (abstractC3748i.Y() == enumC3751l) {
                    return objE;
                }
                j0(gVar);
                throw null;
            }
        }
        gVar.A(i0(gVar), abstractC3748i);
        throw null;
    }

    @Override // M6.d
    public final d E0(C0963c c0963c) {
        return new c(this, c0963c);
    }

    @Override // M6.d
    public final d F0(Set set, Set set2) {
        return new c(this, set, set2);
    }

    @Override // M6.d
    public final d G0() {
        return new c(this, true);
    }

    @Override // M6.d
    public final d H0(N6.s sVar) {
        return new c(this, sVar);
    }

    public final Object K0(AbstractC3748i abstractC3748i, J6.g gVar, u uVar) throws IOException {
        try {
            return uVar.f(abstractC3748i, gVar);
        } catch (Exception e) {
            d.I0(gVar, e, this.d.f3983a, uVar.f5171c.f4041a);
            throw null;
        }
    }

    public final Object L0(AbstractC3748i abstractC3748i, J6.g gVar, Object obj, N6.g gVar2) throws IOException {
        if (this.f5135r) {
            gVar.getClass();
        }
        EnumC3751l enumC3751lE = abstractC3748i.e();
        while (enumC3751lE == EnumC3751l.FIELD_NAME) {
            String strD = abstractC3748i.d();
            EnumC3751l enumC3751lY = abstractC3748i.Y();
            u uVarF = this.f5129l.f(strD);
            if (uVarF != null) {
                if (enumC3751lY.f30636h) {
                    gVar2.f(gVar, obj, strD, abstractC3748i);
                }
                try {
                    uVarF.g(abstractC3748i, gVar, obj);
                } catch (Exception e) {
                    d.I0(gVar, e, obj, strD);
                    throw null;
                }
            } else if (b7.n.b(strD, this.f5132o, this.f5133p)) {
                y0(gVar, obj, strD, abstractC3748i);
            } else if (gVar2.e(gVar, obj, strD, abstractC3748i)) {
                continue;
            } else {
                t tVar = this.f5131n;
                if (tVar != null) {
                    try {
                        tVar.c(gVar, obj, strD, abstractC3748i);
                    } catch (Exception e2) {
                        d.I0(gVar, e2, obj, strD);
                        throw null;
                    }
                } else {
                    B0(gVar, obj, strD, abstractC3748i);
                }
            }
            enumC3751lE = abstractC3748i.Y();
        }
        gVar2.d(abstractC3748i, gVar, obj);
        return obj;
    }

    public Object M0(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
        Object objY;
        N6.s sVar = this.f5140x;
        if (sVar != null) {
            sVar.f5665c.getClass();
        }
        boolean z4 = this.f5127j;
        E[] eArr = this.f5130m;
        boolean z7 = this.f5135r;
        C0963c c0963c = this.f5129l;
        x xVar = this.f5123f;
        if (!z4) {
            Object objV = xVar.v(gVar);
            abstractC3748i.b0(objV);
            if (abstractC3748i.a() && (objY = abstractC3748i.y()) != null) {
                o0(abstractC3748i, gVar, objV, objY);
            }
            if (eArr != null) {
                D0(gVar, objV);
            }
            if (z7) {
                gVar.getClass();
            }
            if (abstractC3748i.Q()) {
                String strD = abstractC3748i.d();
                do {
                    abstractC3748i.Y();
                    u uVarF = c0963c.f(strD);
                    if (uVarF != null) {
                        try {
                            uVarF.g(abstractC3748i, gVar, objV);
                        } catch (Exception e) {
                            d.I0(gVar, e, objV, strD);
                            throw null;
                        }
                    } else {
                        C0(gVar, objV, strD, abstractC3748i);
                    }
                    strD = abstractC3748i.W();
                } while (strD != null);
            }
            return objV;
        }
        D d = this.f5138u;
        J6.i iVar = this.d;
        Set<String> set = this.f5132o;
        Set<String> set2 = this.f5133p;
        if (d == null) {
            N6.g gVar2 = this.f5139w;
            if (gVar2 == null) {
                return v0(abstractC3748i, gVar);
            }
            if (this.f5126i == null) {
                J6.j<Object> jVar = this.f5124g;
                if (jVar != null) {
                    return xVar.w(gVar, jVar.e(abstractC3748i, gVar));
                }
                Object objV2 = xVar.v(gVar);
                N0(abstractC3748i, gVar, objV2);
                return objV2;
            }
            N6.g gVar3 = new N6.g(gVar2);
            N6.v vVar = this.f5126i;
            N6.y yVarD = vVar.d(abstractC3748i, gVar, sVar);
            if (z7) {
                gVar.getClass();
            }
            EnumC3751l enumC3751lE = abstractC3748i.e();
            while (enumC3751lE == EnumC3751l.FIELD_NAME) {
                String strD2 = abstractC3748i.d();
                EnumC3751l enumC3751lY = abstractC3748i.Y();
                u uVarC = vVar.c(strD2);
                if (!yVarD.d(strD2) || uVarC != null) {
                    if (uVarC == null) {
                        u uVarF2 = c0963c.f(strD2);
                        if (uVarF2 != null) {
                            if (enumC3751lY.f30636h) {
                                gVar3.f(gVar, null, strD2, abstractC3748i);
                            }
                            yVarD.c(uVarF2, uVarF2.f(abstractC3748i, gVar));
                        } else if (!gVar3.e(gVar, null, strD2, abstractC3748i)) {
                            if (b7.n.b(strD2, set, set2)) {
                                y0(gVar, iVar.f3983a, strD2, abstractC3748i);
                            } else {
                                t tVar = this.f5131n;
                                if (tVar != null) {
                                    yVarD.f5681h = new x.a(yVarD.f5681h, tVar.b(abstractC3748i, gVar), tVar, strD2);
                                } else {
                                    B0(gVar, this.f6034a, strD2, abstractC3748i);
                                }
                            }
                        }
                    } else if (!gVar3.e(gVar, null, strD2, abstractC3748i) && yVarD.b(uVarC, K0(abstractC3748i, gVar, uVarC))) {
                        abstractC3748i.Y();
                        try {
                            Object objA = vVar.a(gVar, yVarD);
                            if (objA.getClass() == iVar.f3983a) {
                                L0(abstractC3748i, gVar, objA, gVar3);
                                return objA;
                            }
                            gVar.i(String.format("Cannot create polymorphic instances with external type ids (%s -> %s)", iVar, objA.getClass()));
                            throw null;
                        } catch (Exception e2) {
                            d.I0(gVar, e2, iVar.f3983a, strD2);
                            throw null;
                        }
                    }
                }
                enumC3751lE = abstractC3748i.Y();
            }
            try {
                return gVar3.c(abstractC3748i, gVar, yVarD, vVar);
            } catch (Exception e4) {
                J0(e4, gVar);
                throw null;
            }
        }
        J6.j<Object> jVar2 = this.f5124g;
        if (jVar2 != null) {
            return xVar.w(gVar, jVar2.e(abstractC3748i, gVar));
        }
        N6.v vVar2 = this.f5126i;
        if (vVar2 == null) {
            C cJ = gVar.j(abstractC3748i);
            cJ.L();
            Object objV3 = xVar.v(gVar);
            abstractC3748i.b0(objV3);
            if (eArr != null) {
                D0(gVar, objV3);
            }
            String strD3 = abstractC3748i.Q() ? abstractC3748i.d() : null;
            while (strD3 != null) {
                abstractC3748i.Y();
                u uVarF3 = c0963c.f(strD3);
                if (uVarF3 != null) {
                    try {
                        uVarF3.g(abstractC3748i, gVar, objV3);
                    } catch (Exception e7) {
                        d.I0(gVar, e7, objV3, strD3);
                        throw null;
                    }
                } else if (b7.n.b(strD3, set, set2)) {
                    y0(gVar, objV3, strD3, abstractC3748i);
                } else if (this.f5131n == null) {
                    cJ.r(strD3);
                    cJ.d0(abstractC3748i);
                } else {
                    C cJ2 = gVar.j(abstractC3748i);
                    cJ2.d0(abstractC3748i);
                    cJ.r(strD3);
                    cJ.a0(cJ2);
                    try {
                        t tVar2 = this.f5131n;
                        C.a aVarC0 = cJ2.c0(cJ2.b);
                        aVarC0.Y();
                        tVar2.c(gVar, objV3, strD3, aVarC0);
                    } catch (Exception e10) {
                        d.I0(gVar, e10, objV3, strD3);
                        throw null;
                    }
                }
                strD3 = abstractC3748i.W();
            }
            cJ.q();
            this.f5138u.a(gVar, objV3, cJ);
            return objV3;
        }
        N6.y yVarD2 = vVar2.d(abstractC3748i, gVar, sVar);
        C cJ3 = gVar.j(abstractC3748i);
        cJ3.L();
        EnumC3751l enumC3751lE2 = abstractC3748i.e();
        while (enumC3751lE2 == EnumC3751l.FIELD_NAME) {
            String strD4 = abstractC3748i.d();
            abstractC3748i.Y();
            u uVarC2 = vVar2.c(strD4);
            if (!yVarD2.d(strD4) || uVarC2 != null) {
                if (uVarC2 == null) {
                    u uVarF4 = c0963c.f(strD4);
                    if (uVarF4 != null) {
                        yVarD2.c(uVarF4, K0(abstractC3748i, gVar, uVarF4));
                    } else if (b7.n.b(strD4, set, set2)) {
                        y0(gVar, iVar.f3983a, strD4, abstractC3748i);
                    } else if (this.f5131n == null) {
                        cJ3.r(strD4);
                        cJ3.d0(abstractC3748i);
                    } else {
                        C cJ4 = gVar.j(abstractC3748i);
                        cJ4.d0(abstractC3748i);
                        cJ3.r(strD4);
                        cJ3.a0(cJ4);
                        try {
                            t tVar3 = this.f5131n;
                            C.a aVarC02 = cJ4.c0(cJ4.b);
                            aVarC02.Y();
                            yVarD2.f5681h = new x.a(yVarD2.f5681h, tVar3.b(aVarC02, gVar), tVar3, strD4);
                        } catch (Exception e11) {
                            d.I0(gVar, e11, iVar.f3983a, strD4);
                            throw null;
                        }
                    }
                } else if (yVarD2.b(uVarC2, K0(abstractC3748i, gVar, uVarC2))) {
                    EnumC3751l enumC3751lY2 = abstractC3748i.Y();
                    try {
                        Object objA2 = vVar2.a(gVar, yVarD2);
                        abstractC3748i.b0(objA2);
                        while (enumC3751lY2 == EnumC3751l.FIELD_NAME) {
                            cJ3.d0(abstractC3748i);
                            enumC3751lY2 = abstractC3748i.Y();
                        }
                        EnumC3751l enumC3751l = EnumC3751l.END_OBJECT;
                        if (enumC3751lY2 != enumC3751l) {
                            gVar.U(this, enumC3751l, "Attempted to unwrap '%s' value", iVar.f3983a.getName());
                            throw null;
                        }
                        cJ3.q();
                        if (objA2.getClass() == iVar.f3983a) {
                            this.f5138u.a(gVar, objA2, cJ3);
                            return objA2;
                        }
                        gVar.S(uVarC2, "Cannot create polymorphic instances with unwrapped values", new Object[0]);
                        throw null;
                    } catch (Exception e12) {
                        J0(e12, gVar);
                        throw null;
                    }
                }
            }
            enumC3751lE2 = abstractC3748i.Y();
        }
        try {
            Object objA3 = vVar2.a(gVar, yVarD2);
            this.f5138u.a(gVar, objA3, cJ3);
            return objA3;
        } catch (Exception e13) {
            J0(e13, gVar);
            throw null;
        }
    }

    public final Object N0(AbstractC3748i abstractC3748i, J6.g gVar, Object obj) throws IOException {
        N6.g gVar2 = this.f5139w;
        gVar2.getClass();
        L0(abstractC3748i, gVar, obj, new N6.g(gVar2));
        return obj;
    }

    public final Object O0(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
        Object objV = this.f5123f.v(gVar);
        abstractC3748i.b0(objV);
        if (abstractC3748i.Q()) {
            String strD = abstractC3748i.d();
            do {
                abstractC3748i.Y();
                u uVarF = this.f5129l.f(strD);
                if (uVarF != null) {
                    try {
                        uVarF.g(abstractC3748i, gVar, objV);
                    } catch (Exception e) {
                        d.I0(gVar, e, objV, strD);
                        throw null;
                    }
                } else {
                    C0(gVar, objV, strD, abstractC3748i);
                }
                strD = abstractC3748i.W();
            } while (strD != null);
        }
        return objV;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00a2  */
    @Override // J6.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
        Object objR;
        Object objM0;
        boolean zU = abstractC3748i.U();
        N6.s sVar = this.f5140x;
        if (zU) {
            if (this.f5128k) {
                abstractC3748i.Y();
                return O0(abstractC3748i, gVar);
            }
            abstractC3748i.Y();
            return sVar != null ? M0(abstractC3748i, gVar) : M0(abstractC3748i, gVar);
        }
        EnumC3751l enumC3751lE = abstractC3748i.e();
        if (enumC3751lE != null) {
            switch (enumC3751lE.ordinal()) {
                case 2:
                case 5:
                    return this.f5128k ? O0(abstractC3748i, gVar) : sVar != null ? M0(abstractC3748i, gVar) : M0(abstractC3748i, gVar);
                case 3:
                    return C(abstractC3748i, gVar);
                case 6:
                    if (sVar != null) {
                        return u0(abstractC3748i, gVar);
                    }
                    J6.j<Object> jVarL0 = l0();
                    if (jVarL0 != null) {
                        x xVar = this.f5123f;
                        if (xVar.h()) {
                            objR = abstractC3748i.r();
                            if (objR != null) {
                                Class<?> cls = objR.getClass();
                                J6.i iVar = this.d;
                                if (!iVar.D(cls)) {
                                    gVar.f3950c.getClass();
                                    for (K.a aVar = null; aVar != null; aVar = (K.a) aVar.b) {
                                        ((m) aVar.f4176a).getClass();
                                    }
                                    throw new P6.c(gVar.f3951f, N2.h("Cannot deserialize value of type ", b7.i.z(iVar.f3983a), " from native value (`JsonToken.VALUE_EMBEDDED_OBJECT`) of type ", b7.i.f(objR), ": incompatible types"), objR);
                                }
                            }
                        } else {
                            objR = xVar.w(gVar, jVarL0.e(abstractC3748i, gVar));
                            if (this.f5130m != null) {
                                D0(gVar, objR);
                            }
                        }
                    }
                    return objR;
                case 7:
                    return w0(abstractC3748i, gVar);
                case 8:
                    return t0(abstractC3748i, gVar);
                case 9:
                    return s0(abstractC3748i, gVar);
                case 10:
                case 11:
                    return r0(abstractC3748i, gVar);
                case 12:
                    if (!abstractC3748i.a0()) {
                        gVar.A(i0(gVar), abstractC3748i);
                        throw null;
                    }
                    C cJ = gVar.j(abstractC3748i);
                    cJ.q();
                    C.a aVarB0 = cJ.b0(abstractC3748i);
                    aVarB0.Y();
                    if (this.f5128k) {
                        EnumC3751l enumC3751l = EnumC3751l.NOT_AVAILABLE;
                        objM0 = O0(aVarB0, gVar);
                    } else {
                        objM0 = M0(aVarB0, gVar);
                    }
                    aVarB0.close();
                    return objM0;
            }
        }
        gVar.A(i0(gVar), abstractC3748i);
        throw null;
    }

    @Override // J6.j
    public final Object f(AbstractC3748i abstractC3748i, J6.g gVar, Object obj) throws IOException {
        String strD;
        abstractC3748i.b0(obj);
        if (this.f5130m != null) {
            D0(gVar, obj);
        }
        D d = this.f5138u;
        C0963c c0963c = this.f5129l;
        if (d == null) {
            if (this.f5139w != null) {
                N0(abstractC3748i, gVar, obj);
                return obj;
            }
            if (!abstractC3748i.U()) {
                if (abstractC3748i.Q()) {
                    strD = abstractC3748i.d();
                }
                return obj;
            }
            strD = abstractC3748i.W();
            if (strD == null) {
                return obj;
            }
            if (this.f5135r) {
                gVar.getClass();
            }
            do {
                abstractC3748i.Y();
                u uVarF = c0963c.f(strD);
                if (uVarF != null) {
                    try {
                        uVarF.g(abstractC3748i, gVar, obj);
                    } catch (Exception e) {
                        d.I0(gVar, e, obj, strD);
                        throw null;
                    }
                } else {
                    C0(gVar, obj, strD, abstractC3748i);
                }
                strD = abstractC3748i.W();
            } while (strD != null);
            return obj;
        }
        EnumC3751l enumC3751lE = abstractC3748i.e();
        if (enumC3751lE == EnumC3751l.START_OBJECT) {
            enumC3751lE = abstractC3748i.Y();
        }
        C cJ = gVar.j(abstractC3748i);
        cJ.L();
        while (enumC3751lE == EnumC3751l.FIELD_NAME) {
            String strD2 = abstractC3748i.d();
            u uVarF2 = c0963c.f(strD2);
            abstractC3748i.Y();
            if (uVarF2 != null) {
                try {
                    uVarF2.g(abstractC3748i, gVar, obj);
                } catch (Exception e2) {
                    d.I0(gVar, e2, obj, strD2);
                    throw null;
                }
            } else if (b7.n.b(strD2, this.f5132o, this.f5133p)) {
                y0(gVar, obj, strD2, abstractC3748i);
            } else if (this.f5131n == null) {
                cJ.r(strD2);
                cJ.d0(abstractC3748i);
            } else {
                C cJ2 = gVar.j(abstractC3748i);
                cJ2.d0(abstractC3748i);
                cJ.r(strD2);
                cJ.a0(cJ2);
                try {
                    t tVar = this.f5131n;
                    C.a aVarC0 = cJ2.c0(cJ2.b);
                    aVarC0.Y();
                    tVar.c(gVar, obj, strD2, aVarC0);
                } catch (Exception e4) {
                    d.I0(gVar, e4, obj, strD2);
                    throw null;
                }
            }
            enumC3751lE = abstractC3748i.Y();
        }
        cJ.q();
        this.f5138u.a(gVar, obj, cJ);
        return obj;
    }

    @Override // M6.d
    public final Object m0(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
        N6.v vVar = this.f5126i;
        N6.y yVarD = vVar.d(abstractC3748i, gVar, this.f5140x);
        if (this.f5135r) {
            gVar.getClass();
        }
        EnumC3751l enumC3751lE = abstractC3748i.e();
        ArrayList arrayList = null;
        C cJ = null;
        while (true) {
            EnumC3751l enumC3751l = EnumC3751l.FIELD_NAME;
            J6.i iVar = this.d;
            if (enumC3751lE != enumC3751l) {
                try {
                    Object objA = vVar.a(gVar, yVarD);
                    if (this.f5130m != null) {
                        D0(gVar, objA);
                    }
                    if (arrayList != null) {
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            ((a) it.next()).e = objA;
                        }
                    }
                    if (cJ != null) {
                        if (objA.getClass() != iVar.f3983a) {
                            return z0(null, gVar, objA, cJ);
                        }
                        A0(gVar, objA, cJ);
                    }
                    return objA;
                } catch (Exception e) {
                    J0(e, gVar);
                    throw null;
                }
            }
            String strD = abstractC3748i.d();
            abstractC3748i.Y();
            u uVarC = vVar.c(strD);
            if (!yVarD.d(strD) || uVarC != null) {
                if (uVarC == null) {
                    u uVarF = this.f5129l.f(strD);
                    if (uVarF != null) {
                        try {
                            yVarD.c(uVarF, K0(abstractC3748i, gVar, uVarF));
                        } catch (v e2) {
                            a aVar = new a(gVar, e2, uVarF.d, uVarF);
                            e2.e.a(aVar);
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            arrayList.add(aVar);
                        }
                    } else if (b7.n.b(strD, this.f5132o, this.f5133p)) {
                        y0(gVar, iVar.f3983a, strD, abstractC3748i);
                    } else {
                        t tVar = this.f5131n;
                        if (tVar != null) {
                            try {
                                yVarD.f5681h = new x.a(yVarD.f5681h, tVar.b(abstractC3748i, gVar), tVar, strD);
                            } catch (Exception e4) {
                                d.I0(gVar, e4, iVar.f3983a, strD);
                                throw null;
                            }
                        } else if (this.f5134q) {
                            abstractC3748i.c0();
                        } else {
                            if (cJ == null) {
                                cJ = gVar.j(abstractC3748i);
                            }
                            cJ.r(strD);
                            cJ.d0(abstractC3748i);
                        }
                    }
                } else if (yVarD.b(uVarC, K0(abstractC3748i, gVar, uVarC))) {
                    abstractC3748i.Y();
                    try {
                        Object objA2 = vVar.a(gVar, yVarD);
                        if (objA2 == null) {
                            Class<?> cls = iVar.f3983a;
                            if (this.f5119V == null) {
                                this.f5119V = new NullPointerException("JSON Creator returned null");
                            }
                            gVar.w(cls, this.f5119V);
                            throw null;
                        }
                        abstractC3748i.b0(objA2);
                        if (objA2.getClass() != iVar.f3983a) {
                            return z0(abstractC3748i, gVar, objA2, cJ);
                        }
                        if (cJ != null) {
                            A0(gVar, objA2, cJ);
                        }
                        f(abstractC3748i, gVar, objA2);
                        return objA2;
                    } catch (Exception e7) {
                        J0(e7, gVar);
                        throw null;
                    }
                }
            }
            enumC3751lE = abstractC3748i.Y();
        }
    }

    @Override // M6.d, J6.j
    public J6.j<Object> p(b7.t tVar) {
        if (getClass() != c.class || this.f5120W == tVar) {
            return this;
        }
        this.f5120W = tVar;
        try {
            return new c(this, tVar);
        } finally {
            this.f5120W = null;
        }
    }

    @Override // M6.d
    public final d q0() {
        return new C0962b(this, this.f5129l.f5626f);
    }
}
