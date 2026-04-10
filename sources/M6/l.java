package M6;

import A.N2;
import J6.j;
import J6.o;
import N6.z;
import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;
import y6.AbstractC3670K;
import y6.InterfaceC3673N;
import z6.AbstractC3748i;
import z6.EnumC3751l;

/* JADX INFO: loaded from: classes2.dex */
public abstract class l extends J6.g {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public transient LinkedHashMap<AbstractC3670K.a, z> f5159l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ArrayList f5160m;

    public static final class a extends l {
    }

    @Override // J6.g
    public final J6.o M(Object obj) throws J6.k {
        J6.o oVar;
        if (obj == null) {
            return null;
        }
        if (obj instanceof J6.o) {
            oVar = (J6.o) obj;
        } else {
            if (!(obj instanceof Class)) {
                throw new IllegalStateException("AnnotationIntrospector returned key deserializer definition of type " + obj.getClass().getName() + "; expected type KeyDeserializer or Class<KeyDeserializer> instead");
            }
            Class cls = (Class) obj;
            if (cls == o.a.class || b7.i.t(cls)) {
                return null;
            }
            if (!J6.o.class.isAssignableFrom(cls)) {
                throw new IllegalStateException(N2.f(cls, new StringBuilder("AnnotationIntrospector returned Class "), "; expected Class<KeyDeserializer>"));
            }
            J6.f fVar = this.f3950c;
            fVar.h();
            oVar = (J6.o) b7.i.h(cls, fVar.k(J6.p.CAN_OVERRIDE_ACCESS_MODIFIERS));
        }
        if (oVar instanceof s) {
            ((s) oVar).c(this);
        }
        return oVar;
    }

    public final void Z() throws v {
        if (this.f5159l != null && K(J6.h.FAIL_ON_UNRESOLVED_OBJECT_IDS)) {
            Iterator<Map.Entry<AbstractC3670K.a, z>> it = this.f5159l.entrySet().iterator();
            v vVar = null;
            while (it.hasNext()) {
                z value = it.next().getValue();
                LinkedList<z.a> linkedList = value.f5684c;
                if (linkedList != null && !linkedList.isEmpty()) {
                    if (vVar == null) {
                        vVar = new v(this.f3951f, "Unresolved forward references for: ");
                        vVar.f5179f = new ArrayList();
                        vVar.j();
                    }
                    Object obj = value.b.f30257c;
                    LinkedList<z.a> linkedList2 = value.f5684c;
                    Iterator<z.a> it2 = linkedList2 == null ? Collections.emptyList().iterator() : linkedList2.iterator();
                    while (it2.hasNext()) {
                        z.a next = it2.next();
                        vVar.f5179f.add(new w(obj, next.b, next.f5685a.f30616a));
                    }
                }
            }
            if (vVar != null) {
                throw vVar;
            }
        }
    }

    public final Object a0(AbstractC3748i abstractC3748i, J6.i iVar, J6.j jVar) throws IOException {
        J6.f fVar = this.f3950c;
        fVar.getClass();
        if (!fVar.r(J6.h.UNWRAP_ROOT_VALUE)) {
            return jVar.e(abstractC3748i, this);
        }
        b7.z zVar = fVar.f4794f;
        zVar.getClass();
        J6.x xVarA = zVar.a(iVar.f3983a, fVar);
        EnumC3751l enumC3751lE = abstractC3748i.e();
        EnumC3751l enumC3751l = EnumC3751l.START_OBJECT;
        String str = xVarA.f4041a;
        if (enumC3751lE != enumC3751l) {
            V(enumC3751l, "Current token not START_OBJECT (needed to unwrap root name %s), but %s", b7.i.y(str), abstractC3748i.e());
            throw null;
        }
        EnumC3751l enumC3751lY = abstractC3748i.Y();
        EnumC3751l enumC3751l2 = EnumC3751l.FIELD_NAME;
        if (enumC3751lY != enumC3751l2) {
            V(enumC3751l2, "Current token not FIELD_NAME (to contain expected root name %s), but %s", b7.i.y(str), abstractC3748i.e());
            throw null;
        }
        String strD = abstractC3748i.d();
        if (!str.equals(strD)) {
            P6.f fVar2 = new P6.f((Closeable) this.f3951f, String.format("Root name (%s) does not match expected (%s) for type %s", b7.i.y(strD), b7.i.c(str), b7.i.r(iVar)));
            if (strD == null) {
                throw fVar2;
            }
            fVar2.e(iVar.f3983a, strD);
            throw fVar2;
        }
        abstractC3748i.Y();
        Object objE = jVar.e(abstractC3748i, this);
        EnumC3751l enumC3751lY2 = abstractC3748i.Y();
        EnumC3751l enumC3751l3 = EnumC3751l.END_OBJECT;
        if (enumC3751lY2 == enumC3751l3) {
            return objE;
        }
        V(enumC3751l3, "Current token not END_OBJECT (to match wrapper object with root name %s), but %s", b7.i.c(str), abstractC3748i.e());
        throw null;
    }

    @Override // J6.g
    public final J6.j l(Object obj) throws J6.k {
        J6.j jVar;
        if (obj == null) {
            return null;
        }
        if (obj instanceof J6.j) {
            jVar = (J6.j) obj;
        } else {
            if (!(obj instanceof Class)) {
                throw new IllegalStateException("AnnotationIntrospector returned deserializer definition of type " + obj.getClass().getName() + "; expected type JsonDeserializer or Class<JsonDeserializer> instead");
            }
            Class cls = (Class) obj;
            if (cls == j.a.class || b7.i.t(cls)) {
                return null;
            }
            if (!J6.j.class.isAssignableFrom(cls)) {
                throw new IllegalStateException(N2.f(cls, new StringBuilder("AnnotationIntrospector returned Class "), "; expected Class<JsonDeserializer>"));
            }
            J6.f fVar = this.f3950c;
            fVar.h();
            jVar = (J6.j) b7.i.h(cls, fVar.k(J6.p.CAN_OVERRIDE_ACCESS_MODIFIERS));
        }
        if (jVar instanceof s) {
            ((s) jVar).c(this);
        }
        return jVar;
    }

    @Override // J6.g
    public final z s(Object obj, AbstractC3670K<?> abstractC3670K, InterfaceC3673N interfaceC3673N) {
        InterfaceC3673N interfaceC3673NA = null;
        if (obj == null) {
            return null;
        }
        AbstractC3670K.a aVarE = abstractC3670K.e(obj);
        LinkedHashMap<AbstractC3670K.a, z> linkedHashMap = this.f5159l;
        if (linkedHashMap == null) {
            this.f5159l = new LinkedHashMap<>();
        } else {
            z zVar = linkedHashMap.get(aVarE);
            if (zVar != null) {
                return zVar;
            }
        }
        ArrayList arrayList = this.f5160m;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                InterfaceC3673N interfaceC3673N2 = (InterfaceC3673N) it.next();
                if (interfaceC3673N2.b(interfaceC3673N)) {
                    interfaceC3673NA = interfaceC3673N2;
                    break;
                }
            }
        } else {
            this.f5160m = new ArrayList(8);
        }
        if (interfaceC3673NA == null) {
            interfaceC3673NA = interfaceC3673N.a();
            this.f5160m.add(interfaceC3673NA);
        }
        z zVar2 = new z(aVarE);
        zVar2.d = interfaceC3673NA;
        this.f5159l.put(aVarE, zVar2);
        return zVar2;
    }
}
