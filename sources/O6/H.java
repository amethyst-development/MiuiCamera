package O6;

import J6.InterfaceC0893c;
import java.io.IOException;
import java.util.Collection;
import java.util.Objects;
import y6.InterfaceC3687k;
import z6.AbstractC3748i;
import z6.EnumC3751l;

/* JADX INFO: loaded from: classes2.dex */
@K6.a
public final class H extends AbstractC0978i<Collection<String>> implements M6.i {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final J6.j<String> f6059h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final M6.x f6060i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final J6.j<Object> f6061j;

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: J6.j<?> */
    /* JADX WARN: Multi-variable type inference failed */
    public H(J6.i iVar, M6.x xVar, J6.j<?> jVar, J6.j<?> jVar2, M6.r rVar, Boolean bool) {
        super(iVar, rVar, bool);
        this.f6059h = jVar2;
        this.f6060i = xVar;
        this.f6061j = jVar;
    }

    @Override // M6.i
    public final J6.j<?> a(J6.g gVar, InterfaceC0893c interfaceC0893c) throws J6.k {
        J6.j<Object> jVar;
        J6.j<?> jVarZ;
        J6.j<Object> jVarO;
        M6.x xVar = this.f6060i;
        if (xVar == null) {
            jVar = null;
        } else {
            if (xVar.x() != null) {
                J6.f fVar = gVar.f3950c;
                jVarO = gVar.o(xVar.y(), interfaceC0893c);
            } else {
                if (xVar.A() != null) {
                    J6.f fVar2 = gVar.f3950c;
                    jVarO = gVar.o(xVar.B(), interfaceC0893c);
                }
                jVar = null;
            }
            jVar = jVarO;
        }
        J6.i iVarK = this.d.k();
        J6.j<String> jVar2 = this.f6059h;
        if (jVar2 == null) {
            jVarZ = B.d0(gVar, interfaceC0893c, jVar2);
            if (jVarZ == null) {
                jVarZ = gVar.o(iVarK, interfaceC0893c);
            }
        } else {
            jVarZ = gVar.z(jVar2, interfaceC0893c, iVarK);
        }
        Boolean boolE0 = B.e0(gVar, interfaceC0893c, Collection.class, InterfaceC3687k.a.f30270a);
        M6.r rVarC0 = B.c0(gVar, interfaceC0893c, jVarZ);
        J6.j<?> jVar3 = b7.i.v(jVarZ) ? null : jVarZ;
        return (Objects.equals(this.f6083g, boolE0) && this.e == rVarC0 && jVar2 == jVar3 && this.f6061j == jVar) ? this : new H(this.d, this.f6060i, jVar, jVar3, rVarC0, boolE0);
    }

    @Override // J6.j
    public final Object e(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
        M6.x xVar = this.f6060i;
        J6.j<Object> jVar = this.f6061j;
        return jVar != null ? (Collection) xVar.w(gVar, jVar.e(abstractC3748i, gVar)) : f(abstractC3748i, gVar, (Collection) xVar.v(gVar));
    }

    @Override // O6.B, J6.j
    public final Object g(AbstractC3748i abstractC3748i, J6.g gVar, U6.e eVar) throws IOException {
        return eVar.c(abstractC3748i, gVar);
    }

    @Override // O6.B
    public final M6.x g0() {
        return this.f6060i;
    }

    @Override // O6.AbstractC0978i
    public final J6.j<Object> l0() {
        return this.f6059h;
    }

    @Override // J6.j
    public final boolean m() {
        return this.f6059h == null && this.f6061j == null;
    }

    @Override // J6.j
    public final a7.f n() {
        return a7.f.b;
    }

    /* JADX DEBUG: Method merged with bridge method: f(Lz6/i;LJ6/g;Ljava/lang/Object;)Ljava/lang/Object; */
    @Override // J6.j
    /* JADX INFO: renamed from: n0, reason: merged with bridge method [inline-methods] */
    public final Collection<String> f(AbstractC3748i abstractC3748i, J6.g gVar, Collection<String> collection) throws IOException {
        String strX;
        String strE;
        String strX2;
        L6.b bVarN;
        boolean zT = abstractC3748i.T();
        J6.j<String> jVar = this.f6059h;
        boolean z4 = this.f6082f;
        M6.r rVar = this.e;
        if (!zT) {
            Boolean bool = Boolean.TRUE;
            Boolean bool2 = this.f6083g;
            if (bool2 != bool && (bool2 != null || !gVar.K(J6.h.ACCEPT_SINGLE_VALUE_AS_ARRAY))) {
                if (abstractC3748i.P(EnumC3751l.VALUE_STRING)) {
                    return E(abstractC3748i, gVar);
                }
                gVar.A(this.d, abstractC3748i);
                throw null;
            }
            if (abstractC3748i.e() != EnumC3751l.VALUE_NULL) {
                if (abstractC3748i.P(EnumC3751l.VALUE_STRING)) {
                    String strC = abstractC3748i.C();
                    boolean zIsEmpty = strC.isEmpty();
                    L6.b bVar = L6.b.f4764a;
                    a7.f fVar = a7.f.b;
                    Class<?> cls = this.f6034a;
                    if (zIsEmpty) {
                        L6.b bVarM = gVar.m(fVar, cls, L6.d.f4769f);
                        if (bVarM != bVar) {
                            return (Collection) D(gVar, bVarM);
                        }
                    } else if (B.G(strC) && (bVarN = gVar.n(fVar, cls)) != bVar) {
                        return (Collection) D(gVar, bVarN);
                    }
                }
                try {
                    strX2 = jVar == null ? X(abstractC3748i, gVar, rVar) : jVar.e(abstractC3748i, gVar);
                } catch (Exception e) {
                    throw J6.k.h(collection.size(), collection, e);
                }
            } else {
                if (z4) {
                    return collection;
                }
                strX2 = (String) rVar.d(gVar);
            }
            collection.add(strX2);
            return collection;
        }
        if (jVar != null) {
            while (true) {
                try {
                    if (abstractC3748i.X() == null) {
                        EnumC3751l enumC3751lE = abstractC3748i.e();
                        if (enumC3751lE == EnumC3751l.END_ARRAY) {
                            return collection;
                        }
                        if (enumC3751lE != EnumC3751l.VALUE_NULL) {
                            strE = jVar.e(abstractC3748i, gVar);
                        } else if (!z4) {
                            strE = (String) rVar.d(gVar);
                        }
                    } else {
                        strE = jVar.e(abstractC3748i, gVar);
                    }
                    collection.add(strE);
                } catch (Exception e2) {
                    throw J6.k.h(collection.size(), collection, e2);
                }
            }
        } else {
            while (true) {
                try {
                    String strX3 = abstractC3748i.X();
                    if (strX3 != null) {
                        collection.add(strX3);
                    } else {
                        EnumC3751l enumC3751lE2 = abstractC3748i.e();
                        if (enumC3751lE2 == EnumC3751l.END_ARRAY) {
                            return collection;
                        }
                        if (enumC3751lE2 != EnumC3751l.VALUE_NULL) {
                            strX = X(abstractC3748i, gVar, rVar);
                        } else if (!z4) {
                            strX = (String) rVar.d(gVar);
                        }
                        collection.add(strX);
                    }
                } catch (Exception e4) {
                    throw J6.k.h(collection.size(), collection, e4);
                }
            }
        }
    }
}
