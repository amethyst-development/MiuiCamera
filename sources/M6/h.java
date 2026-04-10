package M6;

import N6.C0961a;
import N6.C0963c;
import N6.E;
import N6.x;
import b7.C;
import java.io.IOException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import z6.AbstractC3748i;
import z6.EnumC3751l;

/* JADX INFO: loaded from: classes2.dex */
public final class h extends d {

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final R6.k f5152V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final J6.i f5153W;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public h(e eVar, R6.q qVar, J6.i iVar, C0963c c0963c, HashMap map, HashSet hashSet, boolean z4, HashSet hashSet2, boolean z7) {
        super(eVar, qVar, c0963c, map, hashSet, z4, hashSet2, z7);
        this.f5153W = iVar;
        this.f5152V = eVar.f5150m;
        if (this.f5140x == null) {
            return;
        }
        throw new IllegalArgumentException("Cannot use Object Id with Builder-based deserialization (type " + qVar.f3941a + ")");
    }

    @Override // O6.B
    public final Object C(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
        J6.j<Object> jVar = this.f5125h;
        if (jVar != null || (jVar = this.f5124g) != null) {
            Object objU = this.f5123f.u(gVar, jVar.e(abstractC3748i, gVar));
            if (this.f5130m != null) {
                D0(gVar, objU);
            }
            return N0(gVar, objU);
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
        return new h(this, c0963c);
    }

    @Override // M6.d
    public final d F0(Set<String> set, Set<String> set2) {
        return new h(this, set, set2);
    }

    @Override // M6.d
    public final d G0() {
        return new h(this);
    }

    @Override // M6.d
    public final d H0(N6.s sVar) {
        return new h(this, sVar);
    }

    public final Object K0(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
        boolean z4 = this.f5127j;
        E[] eArr = this.f5130m;
        C0963c c0963c = this.f5129l;
        x xVar = this.f5123f;
        if (!z4) {
            Object objV = xVar.v(gVar);
            if (eArr != null) {
                D0(gVar, objV);
            }
            if (this.f5135r) {
                gVar.getClass();
            }
            while (abstractC3748i.e() == EnumC3751l.FIELD_NAME) {
                String strD = abstractC3748i.d();
                abstractC3748i.Y();
                u uVarF = c0963c.f(strD);
                if (uVarF != null) {
                    try {
                        objV = uVarF.h(abstractC3748i, gVar, objV);
                    } catch (Exception e) {
                        d.I0(gVar, e, objV, strD);
                        throw null;
                    }
                } else {
                    C0(gVar, objV, strD, abstractC3748i);
                }
                abstractC3748i.Y();
            }
            return objV;
        }
        if (this.f5138u == null) {
            if (this.f5139w == null) {
                return v0(abstractC3748i, gVar);
            }
            if (this.f5126i == null) {
                return L0(abstractC3748i, gVar, xVar.v(gVar));
            }
            gVar.i(String.format("Deserialization (of %s) with Builder, External type id, @JsonCreator not yet implemented", this.f5153W));
            throw null;
        }
        J6.j<Object> jVar = this.f5124g;
        if (jVar != null) {
            return xVar.w(gVar, jVar.e(abstractC3748i, gVar));
        }
        N6.v vVar = this.f5126i;
        Set<String> set = this.f5133p;
        Set<String> set2 = this.f5132o;
        if (vVar == null) {
            C cJ = gVar.j(abstractC3748i);
            cJ.L();
            Object objV2 = xVar.v(gVar);
            if (eArr != null) {
                D0(gVar, objV2);
            }
            while (abstractC3748i.e() == EnumC3751l.FIELD_NAME) {
                String strD2 = abstractC3748i.d();
                abstractC3748i.Y();
                u uVarF2 = c0963c.f(strD2);
                if (uVarF2 != null) {
                    try {
                        objV2 = uVarF2.h(abstractC3748i, gVar, objV2);
                    } catch (Exception e2) {
                        d.I0(gVar, e2, objV2, strD2);
                        throw null;
                    }
                } else if (b7.n.b(strD2, set2, set)) {
                    y0(gVar, objV2, strD2, abstractC3748i);
                } else {
                    cJ.r(strD2);
                    cJ.d0(abstractC3748i);
                    t tVar = this.f5131n;
                    if (tVar != null) {
                        try {
                            tVar.c(gVar, objV2, strD2, abstractC3748i);
                        } catch (Exception e4) {
                            d.I0(gVar, e4, objV2, strD2);
                            throw null;
                        }
                    } else {
                        continue;
                    }
                }
                abstractC3748i.Y();
            }
            cJ.q();
            this.f5138u.a(gVar, objV2, cJ);
            return objV2;
        }
        N6.y yVarD = vVar.d(abstractC3748i, gVar, this.f5140x);
        C cJ2 = gVar.j(abstractC3748i);
        cJ2.L();
        EnumC3751l enumC3751lE = abstractC3748i.e();
        while (enumC3751lE == EnumC3751l.FIELD_NAME) {
            String strD3 = abstractC3748i.d();
            abstractC3748i.Y();
            u uVarC = vVar.c(strD3);
            if (!yVarD.d(strD3) || uVarC != null) {
                J6.i iVar = this.d;
                if (uVarC == null) {
                    u uVarF3 = c0963c.f(strD3);
                    if (uVarF3 != null) {
                        yVarD.c(uVarF3, uVarF3.f(abstractC3748i, gVar));
                    } else if (b7.n.b(strD3, set2, set)) {
                        y0(gVar, iVar.f3983a, strD3, abstractC3748i);
                    } else {
                        cJ2.r(strD3);
                        cJ2.d0(abstractC3748i);
                        t tVar2 = this.f5131n;
                        if (tVar2 != null) {
                            yVarD.f5681h = new x.a(yVarD.f5681h, tVar2.b(abstractC3748i, gVar), tVar2, strD3);
                        }
                    }
                } else if (yVarD.b(uVarC, uVarC.f(abstractC3748i, gVar))) {
                    abstractC3748i.Y();
                    try {
                        Object objA = vVar.a(gVar, yVarD);
                        return objA.getClass() != iVar.f3983a ? z0(abstractC3748i, gVar, objA, cJ2) : M0(abstractC3748i, gVar, objA, cJ2);
                    } catch (Exception e7) {
                        d.I0(gVar, e7, iVar.f3983a, strD3);
                        throw null;
                    }
                }
            }
            enumC3751lE = abstractC3748i.Y();
        }
        cJ2.q();
        try {
            Object objA2 = vVar.a(gVar, yVarD);
            this.f5138u.a(gVar, objA2, cJ2);
            return objA2;
        } catch (Exception e10) {
            J0(e10, gVar);
            throw null;
        }
    }

    public final Object L0(AbstractC3748i abstractC3748i, J6.g gVar, Object obj) throws IOException {
        if (this.f5135r) {
            gVar.getClass();
        }
        N6.g gVar2 = this.f5139w;
        gVar2.getClass();
        N6.g gVar3 = new N6.g(gVar2);
        EnumC3751l enumC3751lE = abstractC3748i.e();
        while (enumC3751lE == EnumC3751l.FIELD_NAME) {
            String strD = abstractC3748i.d();
            EnumC3751l enumC3751lY = abstractC3748i.Y();
            u uVarF = this.f5129l.f(strD);
            if (uVarF != null) {
                if (enumC3751lY.f30636h) {
                    gVar3.f(gVar, obj, strD, abstractC3748i);
                }
                try {
                    obj = uVarF.h(abstractC3748i, gVar, obj);
                } catch (Exception e) {
                    d.I0(gVar, e, obj, strD);
                    throw null;
                }
            } else if (b7.n.b(strD, this.f5132o, this.f5133p)) {
                y0(gVar, obj, strD, abstractC3748i);
            } else if (gVar3.e(gVar, obj, strD, abstractC3748i)) {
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
        gVar3.d(abstractC3748i, gVar, obj);
        return obj;
    }

    public final Object M0(AbstractC3748i abstractC3748i, J6.g gVar, Object obj, C c6) throws IOException {
        if (this.f5135r) {
            gVar.getClass();
        }
        EnumC3751l enumC3751lE = abstractC3748i.e();
        while (enumC3751lE == EnumC3751l.FIELD_NAME) {
            String strD = abstractC3748i.d();
            u uVarF = this.f5129l.f(strD);
            abstractC3748i.Y();
            if (uVarF != null) {
                try {
                    obj = uVarF.h(abstractC3748i, gVar, obj);
                } catch (Exception e) {
                    d.I0(gVar, e, obj, strD);
                    throw null;
                }
            } else if (b7.n.b(strD, this.f5132o, this.f5133p)) {
                y0(gVar, obj, strD, abstractC3748i);
            } else {
                c6.r(strD);
                c6.d0(abstractC3748i);
                t tVar = this.f5131n;
                if (tVar != null) {
                    tVar.c(gVar, obj, strD, abstractC3748i);
                }
            }
            enumC3751lE = abstractC3748i.Y();
        }
        c6.q();
        this.f5138u.a(gVar, obj, c6);
        return obj;
    }

    public final Object N0(J6.g gVar, Object obj) throws IOException {
        R6.k kVar = this.f5152V;
        if (kVar == null) {
            return obj;
        }
        try {
            return kVar.d.invoke(obj, null);
        } catch (Exception e) {
            this.J0(e, gVar);
            throw null;
        }
    }

    @Override // J6.j
    public final Object e(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
        if (!abstractC3748i.U()) {
            switch (abstractC3748i.f()) {
                case 2:
                case 5:
                    return N0(gVar, K0(abstractC3748i, gVar));
                case 3:
                    return C(abstractC3748i, gVar);
                case 4:
                case 11:
                default:
                    gVar.A(i0(gVar), abstractC3748i);
                    throw null;
                case 6:
                    return N0(gVar, w0(abstractC3748i, gVar));
                case 7:
                    return N0(gVar, t0(abstractC3748i, gVar));
                case 8:
                    return N0(gVar, s0(abstractC3748i, gVar));
                case 9:
                case 10:
                    return N0(gVar, r0(abstractC3748i, gVar));
                case 12:
                    return abstractC3748i.r();
            }
        }
        abstractC3748i.Y();
        if (!this.f5128k) {
            return N0(gVar, K0(abstractC3748i, gVar));
        }
        Object objV = this.f5123f.v(gVar);
        while (abstractC3748i.e() == EnumC3751l.FIELD_NAME) {
            String strD = abstractC3748i.d();
            abstractC3748i.Y();
            u uVarF = this.f5129l.f(strD);
            if (uVarF != null) {
                try {
                    objV = uVarF.h(abstractC3748i, gVar, objV);
                } catch (Exception e) {
                    d.I0(gVar, e, objV, strD);
                    throw null;
                }
            } else {
                C0(gVar, objV, strD, abstractC3748i);
            }
            abstractC3748i.Y();
        }
        return N0(gVar, objV);
    }

    @Override // J6.j
    public final Object f(AbstractC3748i abstractC3748i, J6.g gVar, Object obj) throws IOException {
        Class<?> cls = this.d.f3983a;
        Class<?> cls2 = obj.getClass();
        boolean zIsAssignableFrom = cls.isAssignableFrom(cls2);
        J6.i iVar = this.f5153W;
        if (zIsAssignableFrom) {
            gVar.i(String.format("Deserialization of %s by passing existing Builder (%s) instance not supported", iVar, cls.getName()));
            throw null;
        }
        gVar.i(String.format("Deserialization of %s by passing existing instance (of %s) not supported", iVar, cls2.getName()));
        throw null;
    }

    @Override // M6.d
    public final Object m0(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
        N6.v vVar = this.f5126i;
        N6.y yVarD = vVar.d(abstractC3748i, gVar, this.f5140x);
        boolean z4 = this.f5135r;
        if (z4) {
            gVar.getClass();
        }
        EnumC3751l enumC3751lE = abstractC3748i.e();
        C cJ = null;
        while (true) {
            EnumC3751l enumC3751l = EnumC3751l.FIELD_NAME;
            J6.i iVar = this.d;
            if (enumC3751lE != enumC3751l) {
                try {
                    Object objA = vVar.a(gVar, yVarD);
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
                C0963c c0963c = this.f5129l;
                if (uVarC == null) {
                    u uVarF = c0963c.f(strD);
                    if (uVarF != null) {
                        yVarD.c(uVarF, uVarF.f(abstractC3748i, gVar));
                    } else if (b7.n.b(strD, this.f5132o, this.f5133p)) {
                        y0(gVar, iVar.f3983a, strD, abstractC3748i);
                    } else {
                        t tVar = this.f5131n;
                        if (tVar != null) {
                            yVarD.f5681h = new x.a(yVarD.f5681h, tVar.b(abstractC3748i, gVar), tVar, strD);
                        } else {
                            if (cJ == null) {
                                cJ = gVar.j(abstractC3748i);
                            }
                            cJ.r(strD);
                            cJ.d0(abstractC3748i);
                        }
                    }
                } else if (yVarD.b(uVarC, uVarC.f(abstractC3748i, gVar))) {
                    abstractC3748i.Y();
                    try {
                        Object objA2 = vVar.a(gVar, yVarD);
                        if (objA2.getClass() != iVar.f3983a) {
                            return z0(abstractC3748i, gVar, objA2, cJ);
                        }
                        if (cJ != null) {
                            A0(gVar, objA2, cJ);
                        }
                        if (this.f5130m != null) {
                            D0(gVar, objA2);
                        }
                        if (this.f5138u != null) {
                            if (abstractC3748i.P(EnumC3751l.START_OBJECT)) {
                                abstractC3748i.Y();
                            }
                            C cJ2 = gVar.j(abstractC3748i);
                            cJ2.L();
                            return M0(abstractC3748i, gVar, objA2, cJ2);
                        }
                        if (this.f5139w != null) {
                            return L0(abstractC3748i, gVar, objA2);
                        }
                        if (z4) {
                            gVar.getClass();
                        }
                        EnumC3751l enumC3751lE2 = abstractC3748i.e();
                        if (enumC3751lE2 == EnumC3751l.START_OBJECT) {
                            enumC3751lE2 = abstractC3748i.Y();
                        }
                        while (enumC3751lE2 == EnumC3751l.FIELD_NAME) {
                            String strD2 = abstractC3748i.d();
                            abstractC3748i.Y();
                            u uVarF2 = c0963c.f(strD2);
                            if (uVarF2 != null) {
                                try {
                                    objA2 = uVarF2.h(abstractC3748i, gVar, objA2);
                                } catch (Exception e2) {
                                    d.I0(gVar, e2, objA2, strD2);
                                    throw null;
                                }
                            } else {
                                C0(gVar, objA2, strD2, abstractC3748i);
                            }
                            enumC3751lE2 = abstractC3748i.Y();
                        }
                        return objA2;
                    } catch (Exception e4) {
                        d.I0(gVar, e4, iVar.f3983a, strD);
                        throw null;
                    }
                }
            }
            enumC3751lE = abstractC3748i.Y();
        }
    }

    @Override // M6.d, J6.j
    public final Boolean o(J6.f fVar) {
        return Boolean.FALSE;
    }

    @Override // M6.d, J6.j
    public final J6.j<Object> p(b7.t tVar) {
        return new h(this, tVar);
    }

    @Override // M6.d
    public final d q0() {
        return new C0961a(this, this.f5153W, this.f5129l.f5626f, this.f5152V);
    }

    public h(h hVar) {
        super((d) hVar, true);
        this.f5152V = hVar.f5152V;
        this.f5153W = hVar.f5153W;
    }

    public h(h hVar, b7.t tVar) {
        super(hVar, tVar);
        this.f5152V = hVar.f5152V;
        this.f5153W = hVar.f5153W;
    }

    public h(h hVar, N6.s sVar) {
        super(hVar, sVar);
        this.f5152V = hVar.f5152V;
        this.f5153W = hVar.f5153W;
    }

    public h(h hVar, Set<String> set, Set<String> set2) {
        super(hVar, set, set2);
        this.f5152V = hVar.f5152V;
        this.f5153W = hVar.f5153W;
    }

    public h(h hVar, C0963c c0963c) {
        super(hVar, c0963c);
        this.f5152V = hVar.f5152V;
        this.f5153W = hVar.f5153W;
    }
}
