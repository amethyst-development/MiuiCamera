package O6;

import J6.InterfaceC0893c;
import N6.x;
import java.io.IOException;
import java.util.EnumMap;
import z6.AbstractC3748i;
import z6.EnumC3751l;

/* JADX INFO: renamed from: O6.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0981l extends AbstractC0978i<EnumMap<?, ?>> implements M6.i, M6.s {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Class<?> f6092h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final J6.o f6093i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final J6.j<Object> f6094j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final U6.e f6095k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final M6.x f6096l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public J6.j<Object> f6097m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public N6.v f6098n;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C0981l(a7.h hVar, M6.x xVar, J6.j jVar, U6.e eVar) {
        super(hVar, (M6.r) null, (Boolean) null);
        this.f6092h = hVar.f10727j.f3983a;
        this.f6093i = null;
        this.f6094j = jVar;
        this.f6095k = eVar;
        this.f6096l = xVar;
    }

    @Override // M6.i
    public final J6.j<?> a(J6.g gVar, InterfaceC0893c interfaceC0893c) throws J6.k {
        J6.o oVar = this.f6093i;
        J6.i iVar = this.d;
        J6.o oVarQ = oVar == null ? gVar.q(iVar.o(), interfaceC0893c) : oVar;
        J6.i iVarK = iVar.k();
        J6.j<?> jVar = this.f6094j;
        J6.j<?> jVarO = jVar == null ? gVar.o(iVarK, interfaceC0893c) : gVar.z(jVar, interfaceC0893c, iVarK);
        U6.e eVar = this.f6095k;
        U6.e eVarF = eVar != null ? eVar.f(interfaceC0893c) : eVar;
        M6.r rVarC0 = B.c0(gVar, interfaceC0893c, jVarO);
        return (oVarQ == oVar && rVarC0 == this.e && jVarO == jVar && eVarF == eVar) ? this : new C0981l(this, oVarQ, jVarO, eVarF, rVarC0);
    }

    @Override // M6.s
    public final void c(J6.g gVar) throws J6.k {
        M6.x xVar = this.f6096l;
        if (xVar != null) {
            boolean zK = xVar.k();
            J6.i iVar = this.d;
            if (zK) {
                J6.f fVar = gVar.f3950c;
                J6.i iVarB = xVar.B();
                if (iVarB != null) {
                    this.f6097m = gVar.o(iVarB, null);
                    return;
                } else {
                    gVar.i(String.format("Invalid delegate-creator definition for %s: value instantiator (%s) returned true for 'canCreateUsingDelegate()', but null for 'getDelegateType()'", iVar, xVar.getClass().getName()));
                    throw null;
                }
            }
            if (!xVar.i()) {
                if (xVar.g()) {
                    this.f6098n = N6.v.b(gVar, xVar, xVar.C(gVar.f3950c), gVar.f3950c.k(J6.p.ACCEPT_CASE_INSENSITIVE_PROPERTIES));
                    return;
                }
                return;
            }
            J6.f fVar2 = gVar.f3950c;
            J6.i iVarY = xVar.y();
            if (iVarY != null) {
                this.f6097m = gVar.o(iVarY, null);
            } else {
                gVar.i(String.format("Invalid delegate-creator definition for %s: value instantiator (%s) returned true for 'canCreateUsingArrayDelegate()', but null for 'getArrayDelegateType()'", iVar, xVar.getClass().getName()));
                throw null;
            }
        }
    }

    @Override // J6.j
    public final Object e(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
        Object objE;
        N6.v vVar = this.f6098n;
        if (vVar == null) {
            J6.j<Object> jVar = this.f6097m;
            if (jVar != null) {
                return (EnumMap) this.f6096l.w(gVar, jVar.e(abstractC3748i, gVar));
            }
            int iF = abstractC3748i.f();
            if (iF != 1 && iF != 2) {
                if (iF == 3) {
                    return C(abstractC3748i, gVar);
                }
                if (iF != 5) {
                    if (iF == 6) {
                        return E(abstractC3748i, gVar);
                    }
                    gVar.A(i0(gVar), abstractC3748i);
                    throw null;
                }
            }
            EnumMap<?, ?> enumMapN0 = n0(gVar);
            o0(abstractC3748i, gVar, enumMapN0);
            return enumMapN0;
        }
        N6.y yVarD = vVar.d(abstractC3748i, gVar, null);
        String strW = abstractC3748i.U() ? abstractC3748i.W() : abstractC3748i.P(EnumC3751l.FIELD_NAME) ? abstractC3748i.d() : null;
        while (true) {
            J6.i iVar = this.d;
            if (strW == null) {
                try {
                    return (EnumMap) vVar.a(gVar, yVarD);
                } catch (Exception e) {
                    AbstractC0978i.m0(gVar, e, iVar.f3983a, strW);
                    throw null;
                }
            }
            EnumC3751l enumC3751lY = abstractC3748i.Y();
            M6.u uVarC = vVar.c(strW);
            if (uVarC == null) {
                Enum r62 = (Enum) this.f6093i.a(gVar, strW);
                if (r62 != null) {
                    try {
                        if (enumC3751lY != EnumC3751l.VALUE_NULL) {
                            U6.e eVar = this.f6095k;
                            J6.j<Object> jVar2 = this.f6094j;
                            objE = eVar == null ? jVar2.e(abstractC3748i, gVar) : jVar2.g(abstractC3748i, gVar, eVar);
                        } else if (!this.f6082f) {
                            objE = this.e.d(gVar);
                        }
                        yVarD.f5681h = new x.b(yVarD.f5681h, objE, r62);
                    } catch (Exception e2) {
                        AbstractC0978i.m0(gVar, e2, iVar.f3983a, strW);
                        throw null;
                    }
                } else {
                    if (!gVar.K(J6.h.READ_UNKNOWN_ENUM_VALUES_AS_NULL)) {
                        gVar.G(this.f6092h, strW, "value not one of declared Enum instance names for %s", iVar.o());
                        throw null;
                    }
                    abstractC3748i.Y();
                    abstractC3748i.c0();
                }
            } else if (yVarD.b(uVarC, uVarC.f(abstractC3748i, gVar))) {
                abstractC3748i.Y();
                try {
                    EnumMap enumMap = (EnumMap) vVar.a(gVar, yVarD);
                    o0(abstractC3748i, gVar, enumMap);
                    return enumMap;
                } catch (Exception e4) {
                    AbstractC0978i.m0(gVar, e4, iVar.f3983a, strW);
                    throw null;
                }
            }
            strW = abstractC3748i.W();
        }
    }

    @Override // J6.j
    public final /* bridge */ /* synthetic */ Object f(AbstractC3748i abstractC3748i, J6.g gVar, Object obj) throws IOException {
        EnumMap enumMap = (EnumMap) obj;
        o0(abstractC3748i, gVar, enumMap);
        return enumMap;
    }

    @Override // O6.B, J6.j
    public final Object g(AbstractC3748i abstractC3748i, J6.g gVar, U6.e eVar) throws IOException {
        return eVar.d(abstractC3748i, gVar);
    }

    @Override // O6.B
    public final M6.x g0() {
        return this.f6096l;
    }

    @Override // O6.AbstractC0978i, J6.j
    public final Object j(J6.g gVar) throws J6.k {
        return n0(gVar);
    }

    @Override // O6.AbstractC0978i
    public final J6.j<Object> l0() {
        return this.f6094j;
    }

    @Override // J6.j
    public final boolean m() {
        return this.f6094j == null && this.f6093i == null && this.f6095k == null;
    }

    @Override // J6.j
    public final a7.f n() {
        return a7.f.f10717c;
    }

    public final EnumMap<?, ?> n0(J6.g gVar) throws J6.k {
        M6.x xVar = this.f6096l;
        if (xVar == null) {
            return new EnumMap<>(this.f6092h);
        }
        try {
            if (xVar.j()) {
                return (EnumMap) xVar.v(gVar);
            }
            gVar.x(this.f6034a, xVar, "no default constructor found", new Object[0]);
            throw null;
        } catch (IOException e) {
            b7.i.B(gVar, e);
            throw null;
        }
    }

    public final void o0(AbstractC3748i abstractC3748i, J6.g gVar, EnumMap enumMap) throws IOException {
        String strD;
        Object objE;
        abstractC3748i.b0(enumMap);
        if (abstractC3748i.U()) {
            strD = abstractC3748i.W();
        } else {
            EnumC3751l enumC3751lE = abstractC3748i.e();
            EnumC3751l enumC3751l = EnumC3751l.FIELD_NAME;
            if (enumC3751lE != enumC3751l) {
                if (enumC3751lE == EnumC3751l.END_OBJECT) {
                    return;
                }
                gVar.U(this, enumC3751l, null, new Object[0]);
                throw null;
            }
            strD = abstractC3748i.d();
        }
        while (strD != null) {
            Enum r22 = (Enum) this.f6093i.a(gVar, strD);
            EnumC3751l enumC3751lY = abstractC3748i.Y();
            if (r22 != null) {
                try {
                    if (enumC3751lY != EnumC3751l.VALUE_NULL) {
                        J6.j<Object> jVar = this.f6094j;
                        U6.e eVar = this.f6095k;
                        objE = eVar == null ? jVar.e(abstractC3748i, gVar) : jVar.g(abstractC3748i, gVar, eVar);
                    } else if (!this.f6082f) {
                        objE = this.e.d(gVar);
                    }
                    enumMap.put(r22, objE);
                } catch (Exception e) {
                    AbstractC0978i.m0(gVar, e, enumMap, strD);
                    throw null;
                }
            } else {
                if (!gVar.K(J6.h.READ_UNKNOWN_ENUM_VALUES_AS_NULL)) {
                    gVar.G(this.f6092h, strD, "value not one of declared Enum instance names for %s", this.d.o());
                    throw null;
                }
                abstractC3748i.c0();
            }
            strD = abstractC3748i.W();
        }
    }

    public C0981l(C0981l c0981l, J6.o oVar, J6.j<?> jVar, U6.e eVar, M6.r rVar) {
        super(c0981l, rVar, c0981l.f6083g);
        this.f6092h = c0981l.f6092h;
        this.f6093i = oVar;
        this.f6094j = jVar;
        this.f6095k = eVar;
        this.f6096l = c0981l.f6096l;
        this.f6097m = c0981l.f6097m;
        this.f6098n = c0981l.f6098n;
    }
}
