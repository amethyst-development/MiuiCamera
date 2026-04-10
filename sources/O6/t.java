package O6;

import J6.InterfaceC0893c;
import java.io.IOException;
import java.util.AbstractMap;
import java.util.Map;
import z6.AbstractC3748i;
import z6.EnumC3751l;

/* JADX INFO: loaded from: classes2.dex */
@K6.a
public final class t extends AbstractC0978i<Map.Entry<Object, Object>> implements M6.i {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final J6.o f6126h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final J6.j<Object> f6127i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final U6.e f6128j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public t(J6.i iVar, J6.o oVar, J6.j<Object> jVar, U6.e eVar) {
        super(iVar, (M6.r) null, (Boolean) null);
        if (iVar.g() != 2) {
            throw new IllegalArgumentException("Missing generic type information for " + iVar);
        }
        this.f6126h = oVar;
        this.f6127i = jVar;
        this.f6128j = eVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v5, types: [J6.o] */
    /* JADX WARN: Type inference failed for: r2v9 */
    @Override // M6.i
    public final J6.j<?> a(J6.g gVar, InterfaceC0893c interfaceC0893c) throws J6.k {
        J6.i iVar = this.d;
        Object obj = this.f6126h;
        ?? Q10 = obj == null ? gVar.q(iVar.e(0), interfaceC0893c) : obj instanceof M6.j ? ((M6.j) obj).a() : obj;
        J6.j<?> jVar = this.f6127i;
        J6.j<?> jVarD0 = B.d0(gVar, interfaceC0893c, jVar);
        J6.i iVarE = iVar.e(1);
        J6.j<?> jVarO = jVarD0 == null ? gVar.o(iVarE, interfaceC0893c) : gVar.z(jVarD0, interfaceC0893c, iVarE);
        U6.e eVar = this.f6128j;
        U6.e eVarF = eVar != null ? eVar.f(interfaceC0893c) : eVar;
        return (obj == Q10 && jVar == jVarO && eVar == eVarF) ? this : new t(this, (J6.o) Q10, jVarO, eVarF);
    }

    @Override // J6.j
    public final Object e(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
        Object objE;
        EnumC3751l enumC3751lE = abstractC3748i.e();
        if (enumC3751lE == EnumC3751l.START_OBJECT) {
            enumC3751lE = abstractC3748i.Y();
        } else if (enumC3751lE != EnumC3751l.FIELD_NAME && enumC3751lE != EnumC3751l.END_OBJECT) {
            if (enumC3751lE == EnumC3751l.START_ARRAY) {
                return C(abstractC3748i, gVar);
            }
            gVar.A(i0(gVar), abstractC3748i);
            throw null;
        }
        EnumC3751l enumC3751l = EnumC3751l.FIELD_NAME;
        if (enumC3751lE != enumC3751l) {
            if (enumC3751lE == EnumC3751l.END_OBJECT) {
                gVar.T(this, "Cannot deserialize a Map.Entry out of empty JSON Object", new Object[0]);
                throw null;
            }
            gVar.C(this.f6034a, abstractC3748i);
            throw null;
        }
        String strD = abstractC3748i.d();
        Object objA = this.f6126h.a(gVar, strD);
        EnumC3751l enumC3751lY = abstractC3748i.Y();
        try {
            EnumC3751l enumC3751l2 = EnumC3751l.VALUE_NULL;
            J6.j<Object> jVar = this.f6127i;
            if (enumC3751lY == enumC3751l2) {
                objE = jVar.d(gVar);
            } else {
                U6.e eVar = this.f6128j;
                objE = eVar == null ? jVar.e(abstractC3748i, gVar) : jVar.g(abstractC3748i, gVar, eVar);
            }
            EnumC3751l enumC3751lY2 = abstractC3748i.Y();
            if (enumC3751lY2 == EnumC3751l.END_OBJECT) {
                return new AbstractMap.SimpleEntry(objA, objE);
            }
            if (enumC3751lY2 == enumC3751l) {
                gVar.T(this, "Problem binding JSON into Map.Entry: more than one entry in JSON (second field: '%s')", abstractC3748i.d());
                throw null;
            }
            gVar.T(this, "Problem binding JSON into Map.Entry: unexpected content after JSON Object entry: " + enumC3751lY2, new Object[0]);
            throw null;
        } catch (Exception e) {
            AbstractC0978i.m0(gVar, e, Map.Entry.class, strD);
            throw null;
        }
    }

    @Override // J6.j
    public final Object f(AbstractC3748i abstractC3748i, J6.g gVar, Object obj) throws IOException {
        throw new IllegalStateException("Cannot update Map.Entry values");
    }

    @Override // O6.B, J6.j
    public final Object g(AbstractC3748i abstractC3748i, J6.g gVar, U6.e eVar) throws IOException {
        return eVar.d(abstractC3748i, gVar);
    }

    @Override // O6.AbstractC0978i
    public final J6.j<Object> l0() {
        return this.f6127i;
    }

    @Override // J6.j
    public final a7.f n() {
        return a7.f.f10717c;
    }

    public t(t tVar, J6.o oVar, J6.j<Object> jVar, U6.e eVar) {
        super(tVar, tVar.e, tVar.f6083g);
        this.f6126h = oVar;
        this.f6127i = jVar;
        this.f6128j = eVar;
    }
}
