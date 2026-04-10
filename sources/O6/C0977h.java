package O6;

import A3.H2;
import J6.InterfaceC0893c;
import N6.z;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;
import y6.InterfaceC3687k;
import z6.AbstractC3748i;
import z6.EnumC3751l;

/* JADX INFO: renamed from: O6.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@K6.a
public class C0977h extends AbstractC0978i<Collection<Object>> implements M6.i {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final J6.j<Object> f6075h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final U6.e f6076i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final M6.x f6077j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final J6.j<Object> f6078k;

    /* JADX INFO: renamed from: O6.h$a */
    public static final class a extends z.a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final b f6079c;
        public final ArrayList d;

        public a(b bVar, M6.v vVar, Class<?> cls) {
            super(vVar, cls);
            this.d = new ArrayList();
            this.f6079c = bVar;
        }

        @Override // N6.z.a
        public final void a(Object obj, Object obj2) throws IOException {
            b bVar = this.f6079c;
            Iterator it = bVar.f6081c.iterator();
            Collection<Object> collection = bVar.b;
            while (it.hasNext()) {
                a aVar = (a) it.next();
                boolean zEquals = obj.equals(aVar.f5685a.e.b.f30257c);
                ArrayList arrayList = aVar.d;
                if (zEquals) {
                    it.remove();
                    collection.add(obj2);
                    collection.addAll(arrayList);
                    return;
                }
                collection = arrayList;
            }
            throw new IllegalArgumentException("Trying to resolve a forward reference with id [" + obj + "] that wasn't previously seen as unresolved.");
        }
    }

    /* JADX INFO: renamed from: O6.h$b */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Class<?> f6080a;
        public final Collection<Object> b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ArrayList f6081c = new ArrayList();

        public b(Collection collection, Class cls) {
            this.f6080a = cls;
            this.b = collection;
        }

        public final void a(Object obj) {
            ArrayList arrayList = this.f6081c;
            if (arrayList.isEmpty()) {
                this.b.add(obj);
            } else {
                ((a) H2.f(1, arrayList)).d.add(obj);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C0977h(a7.e eVar, J6.j jVar, U6.e eVar2, M6.x xVar) {
        this(eVar, jVar, eVar2, xVar, null, null, null);
    }

    @Override // M6.i
    public final J6.j a(J6.g gVar, InterfaceC0893c interfaceC0893c) throws J6.k {
        J6.j<Object> jVarO = null;
        J6.i iVar = this.d;
        M6.x xVar = this.f6077j;
        if (xVar != null) {
            if (xVar.k()) {
                J6.f fVar = gVar.f3950c;
                J6.i iVarB = xVar.B();
                if (iVarB == null) {
                    gVar.i(String.format("Invalid delegate-creator definition for %s: value instantiator (%s) returned true for 'canCreateUsingDelegate()', but null for 'getDelegateType()'", iVar, xVar.getClass().getName()));
                    throw null;
                }
                jVarO = gVar.o(iVarB, interfaceC0893c);
            } else if (xVar.i()) {
                J6.f fVar2 = gVar.f3950c;
                J6.i iVarY = xVar.y();
                if (iVarY == null) {
                    gVar.i(String.format("Invalid delegate-creator definition for %s: value instantiator (%s) returned true for 'canCreateUsingArrayDelegate()', but null for 'getArrayDelegateType()'", iVar, xVar.getClass().getName()));
                    throw null;
                }
                jVarO = gVar.o(iVarY, interfaceC0893c);
            }
        }
        J6.j<Object> jVar = jVarO;
        Boolean boolE0 = B.e0(gVar, interfaceC0893c, Collection.class, InterfaceC3687k.a.f30270a);
        J6.j<?> jVar2 = this.f6075h;
        J6.j<?> jVarD0 = B.d0(gVar, interfaceC0893c, jVar2);
        J6.i iVarK = iVar.k();
        J6.j<?> jVarO2 = jVarD0 == null ? gVar.o(iVarK, interfaceC0893c) : gVar.z(jVarD0, interfaceC0893c, iVarK);
        U6.e eVar = this.f6076i;
        U6.e eVarF = eVar != null ? eVar.f(interfaceC0893c) : eVar;
        M6.r rVarC0 = B.c0(gVar, interfaceC0893c, jVarO2);
        return (Objects.equals(boolE0, this.f6083g) && rVarC0 == this.e && jVar == this.f6078k && jVarO2 == jVar2 && eVarF == eVar) ? this : q0(jVar, jVarO2, eVarF, rVarC0, boolE0);
    }

    @Override // J6.j
    public final Object e(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
        L6.b bVarN;
        J6.j<Object> jVar = this.f6078k;
        if (jVar != null) {
            return (Collection) this.f6077j.w(gVar, jVar.e(abstractC3748i, gVar));
        }
        if (abstractC3748i.T()) {
            return n0(abstractC3748i, gVar, o0(gVar));
        }
        if (!abstractC3748i.P(EnumC3751l.VALUE_STRING)) {
            return p0(abstractC3748i, gVar, o0(gVar));
        }
        String strC = abstractC3748i.C();
        boolean zIsEmpty = strC.isEmpty();
        L6.b bVar = L6.b.f4764a;
        a7.f fVar = a7.f.b;
        Class<?> cls = this.f6034a;
        if (zIsEmpty) {
            L6.b bVarM = gVar.m(fVar, cls, L6.d.f4769f);
            if (bVarM != null && bVarM != bVar) {
                return (Collection) D(gVar, bVarM);
            }
        } else if (B.G(strC) && (bVarN = gVar.n(fVar, cls)) != bVar) {
            return (Collection) D(gVar, bVarN);
        }
        return p0(abstractC3748i, gVar, o0(gVar));
    }

    @Override // J6.j
    public final Object f(AbstractC3748i abstractC3748i, J6.g gVar, Object obj) throws IOException {
        Collection<Object> collection = (Collection) obj;
        return abstractC3748i.T() ? n0(abstractC3748i, gVar, collection) : p0(abstractC3748i, gVar, collection);
    }

    @Override // O6.B, J6.j
    public Object g(AbstractC3748i abstractC3748i, J6.g gVar, U6.e eVar) throws IOException {
        return eVar.c(abstractC3748i, gVar);
    }

    @Override // O6.B
    public final M6.x g0() {
        return this.f6077j;
    }

    @Override // O6.AbstractC0978i
    public final J6.j<Object> l0() {
        return this.f6075h;
    }

    @Override // J6.j
    public final boolean m() {
        return this.f6075h == null && this.f6076i == null && this.f6078k == null;
    }

    @Override // J6.j
    public final a7.f n() {
        return a7.f.b;
    }

    public Collection<Object> n0(AbstractC3748i abstractC3748i, J6.g gVar, Collection<Object> collection) throws IOException {
        Object objE;
        Object objE2;
        abstractC3748i.b0(collection);
        J6.j<Object> jVar = this.f6075h;
        N6.s sVarK = jVar.k();
        U6.e eVar = this.f6076i;
        M6.r rVar = this.e;
        boolean z4 = this.f6082f;
        if (sVarK == null) {
            while (true) {
                EnumC3751l enumC3751lY = abstractC3748i.Y();
                if (enumC3751lY == EnumC3751l.END_ARRAY) {
                    return collection;
                }
                try {
                    if (enumC3751lY != EnumC3751l.VALUE_NULL) {
                        objE = eVar == null ? jVar.e(abstractC3748i, gVar) : jVar.g(abstractC3748i, gVar, eVar);
                    } else if (!z4) {
                        objE = rVar.d(gVar);
                    }
                    collection.add(objE);
                } catch (Exception e) {
                    if (gVar != null && !gVar.K(J6.h.WRAP_EXCEPTIONS)) {
                        b7.i.E(e);
                    }
                    throw J6.k.h(collection.size(), collection, e);
                }
            }
        } else {
            if (!abstractC3748i.T()) {
                return p0(abstractC3748i, gVar, collection);
            }
            abstractC3748i.b0(collection);
            b bVar = new b(collection, this.d.k().f3983a);
            while (true) {
                EnumC3751l enumC3751lY2 = abstractC3748i.Y();
                if (enumC3751lY2 == EnumC3751l.END_ARRAY) {
                    return collection;
                }
                try {
                } catch (M6.v e2) {
                    a aVar = new a(bVar, e2, bVar.f6080a);
                    bVar.f6081c.add(aVar);
                    e2.e.a(aVar);
                } catch (Exception e4) {
                    if (gVar != null && !gVar.K(J6.h.WRAP_EXCEPTIONS)) {
                        b7.i.E(e4);
                    }
                    throw J6.k.h(collection.size(), collection, e4);
                }
                if (enumC3751lY2 != EnumC3751l.VALUE_NULL) {
                    objE2 = eVar == null ? jVar.e(abstractC3748i, gVar) : jVar.g(abstractC3748i, gVar, eVar);
                } else if (!z4) {
                    objE2 = rVar.d(gVar);
                }
                bVar.a(objE2);
            }
        }
    }

    public Collection<Object> o0(J6.g gVar) throws IOException {
        return (Collection) this.f6077j.v(gVar);
    }

    public final Collection<Object> p0(AbstractC3748i abstractC3748i, J6.g gVar, Collection<Object> collection) throws IOException {
        Object objE;
        Boolean bool = Boolean.TRUE;
        Boolean bool2 = this.f6083g;
        if (bool2 != bool && (bool2 != null || !gVar.K(J6.h.ACCEPT_SINGLE_VALUE_AS_ARRAY))) {
            gVar.A(this.d, abstractC3748i);
            throw null;
        }
        try {
            if (!abstractC3748i.P(EnumC3751l.VALUE_NULL)) {
                J6.j<Object> jVar = this.f6075h;
                U6.e eVar = this.f6076i;
                objE = eVar == null ? jVar.e(abstractC3748i, gVar) : jVar.g(abstractC3748i, gVar, eVar);
            } else {
                if (this.f6082f) {
                    return collection;
                }
                objE = this.e.d(gVar);
            }
            collection.add(objE);
            return collection;
        } catch (Exception e) {
            if (!gVar.K(J6.h.WRAP_EXCEPTIONS)) {
                b7.i.E(e);
            }
            throw J6.k.h(collection.size(), Object.class, e);
        }
    }

    public C0977h q0(J6.j<?> jVar, J6.j<?> jVar2, U6.e eVar, M6.r rVar, Boolean bool) {
        return new C0977h(this.d, jVar2, eVar, this.f6077j, jVar, rVar, bool);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public C0977h(J6.i iVar, J6.j<Object> jVar, U6.e eVar, M6.x xVar, J6.j<Object> jVar2, M6.r rVar, Boolean bool) {
        super(iVar, rVar, bool);
        this.f6075h = jVar;
        this.f6076i = eVar;
        this.f6077j = xVar;
        this.f6078k = jVar2;
    }
}
