package V6;

import A.N;
import J6.A;
import U6.c;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import y6.InterfaceC3664E;

/* JADX INFO: loaded from: classes2.dex */
public final class o implements U6.g<o> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public InterfaceC3664E.b f8991a;
    public InterfaceC3664E.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f8992c;
    public boolean d = false;
    public Class<?> e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public U6.f f8993f;

    @Override // U6.g
    public final o a(Class cls) {
        this.e = cls;
        return this;
    }

    @Override // U6.g
    public final t b(A a10, J6.i iVar, ArrayList arrayList) {
        if (this.f8991a == InterfaceC3664E.b.NONE || iVar.f3983a.isPrimitive()) {
            return null;
        }
        a10.b.getClass();
        U6.c aVar = l.f8990a;
        if (a10.k(J6.p.BLOCK_UNSAFE_POLYMORPHIC_BASE_TYPES)) {
            aVar = new U6.a();
        }
        U6.f fVarG = g(a10, iVar, aVar, arrayList, true, false);
        if (this.f8991a == InterfaceC3664E.b.DEDUCTION) {
            return new d(fVarG, null, this.f8992c);
        }
        int iOrdinal = this.b.ordinal();
        if (iOrdinal == 0) {
            return new h(fVarG, null, this.f8992c);
        }
        if (iOrdinal == 1) {
            return new j(fVarG, null);
        }
        if (iOrdinal == 2) {
            return new b(fVarG, null);
        }
        if (iOrdinal == 3) {
            return new f(fVarG, null, this.f8992c);
        }
        if (iOrdinal == 4) {
            return new d(fVarG, null, this.f8992c);
        }
        throw new IllegalStateException("Do not know how to construct standard type serializer for inclusion type: " + this.b);
    }

    @Override // U6.g
    public final o c(InterfaceC3664E.b bVar, U6.f fVar) {
        if (bVar == null) {
            throw new IllegalArgumentException("idType cannot be null");
        }
        this.f8991a = bVar;
        this.f8993f = fVar;
        this.f8992c = bVar.f30253a;
        return this;
    }

    @Override // U6.g
    public final U6.g d(Class cls) {
        if (this.e == cls) {
            return this;
        }
        b7.i.F(this, o.class, "withDefaultImpl");
        o oVar = new o();
        oVar.d = false;
        oVar.f8991a = this.f8991a;
        oVar.b = this.b;
        oVar.f8992c = this.f8992c;
        oVar.d = this.d;
        oVar.f8993f = this.f8993f;
        oVar.e = cls;
        return oVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0084  */
    @Override // U6.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final q e(J6.f fVar, J6.i iVar, ArrayList arrayList) {
        U6.c cVar;
        J6.i iVar2;
        J6.i iVarK;
        if (this.f8991a == InterfaceC3664E.b.NONE || iVar.f3983a.isPrimitive()) {
            return null;
        }
        fVar.b.getClass();
        l lVar = l.f8990a;
        U6.c aVar = fVar.k(J6.p.BLOCK_UNSAFE_POLYMORPHIC_BASE_TYPES) ? new U6.a() : lVar;
        InterfaceC3664E.b bVar = this.f8991a;
        if (bVar == InterfaceC3664E.b.CLASS || bVar == InterfaceC3664E.b.MINIMAL_CLASS) {
            c.b bVarA = aVar.a(iVar);
            if (bVarA == c.b.b) {
                throw new IllegalArgumentException(N.g("Configured `PolymorphicTypeValidator` (of type ", b7.i.f(aVar), ") denied resolution of all subtypes of base type ", b7.i.f(iVar.f3983a)));
            }
            cVar = bVarA == c.b.f8776a ? lVar : aVar;
        }
        U6.f fVarG = g(fVar, iVar, cVar, arrayList, false, true);
        Class<?> cls = this.e;
        if (cls != null) {
            L6.a aVar2 = fVar.b;
            if (cls == Void.class || cls == K6.j.class) {
                iVarK = aVar2.f4760a.k(cls);
            } else {
                if (!iVar.u(cls)) {
                    if (iVar.D(this.e)) {
                        iVarK = aVar2.f4760a.j(iVar, this.e, false);
                    } else if (!iVar.u(this.e)) {
                        if (!fVar.k(J6.p.USE_BASE_TYPE_AS_DEFAULT_IMPL) || iVar.v()) {
                            iVar2 = null;
                        }
                    }
                }
                iVar2 = iVar;
            }
            iVar2 = iVarK;
        }
        if (this.f8991a == InterfaceC3664E.b.DEDUCTION) {
            return new c(iVar, fVarG, iVar2, fVar, arrayList);
        }
        int iOrdinal = this.b.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                return new i(iVar, fVarG, this.f8992c, this.d, iVar2);
            }
            if (iOrdinal == 2) {
                return new a(iVar, fVarG, this.f8992c, this.d, iVar2);
            }
            if (iOrdinal == 3) {
                return new e(iVar, fVarG, this.f8992c, this.d, iVar2);
            }
            if (iOrdinal != 4) {
                throw new IllegalStateException("Do not know how to construct standard type serializer for inclusion type: " + this.b);
            }
        }
        return new g(iVar, fVarG, this.f8992c, this.d, iVar2, this.b);
    }

    @Override // U6.g
    public final Class<?> f() {
        return this.e;
    }

    public final U6.f g(L6.o oVar, J6.i iVar, U6.c cVar, ArrayList arrayList, boolean z4, boolean z7) {
        ConcurrentHashMap concurrentHashMap;
        String name;
        U6.f fVar = this.f8993f;
        if (fVar != null) {
            return fVar;
        }
        InterfaceC3664E.b bVar = this.f8991a;
        if (bVar == null) {
            throw new IllegalStateException("Cannot build, 'init()' not yet called");
        }
        int iOrdinal = bVar.ordinal();
        HashMap map = null;
        if (iOrdinal == 0) {
            return null;
        }
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                return new m(iVar, oVar.b.f4760a, cVar);
            }
            if (iOrdinal == 3) {
                if (z4 == z7) {
                    throw new IllegalArgumentException();
                }
                if (z4) {
                    concurrentHashMap = new ConcurrentHashMap();
                } else {
                    map = new HashMap();
                    concurrentHashMap = new ConcurrentHashMap(4);
                }
                boolean zK = oVar.k(J6.p.ACCEPT_CASE_INSENSITIVE_VALUES);
                if (arrayList != null) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        U6.b bVar2 = (U6.b) it.next();
                        Class<?> cls = bVar2.f8774a;
                        if (bVar2.a()) {
                            name = bVar2.f8775c;
                        } else {
                            name = cls.getName();
                            int iLastIndexOf = name.lastIndexOf(46);
                            if (iLastIndexOf >= 0) {
                                name = name.substring(iLastIndexOf + 1);
                            }
                        }
                        if (z4) {
                            concurrentHashMap.put(cls.getName(), name);
                        }
                        if (z7) {
                            if (zK) {
                                name = name.toLowerCase();
                            }
                            J6.i iVar2 = (J6.i) map.get(name);
                            if (iVar2 == null || !cls.isAssignableFrom(iVar2.f3983a)) {
                                map.put(name, oVar.c(cls));
                            }
                        }
                    }
                }
                return new s(oVar, iVar, concurrentHashMap, map);
            }
            if (iOrdinal != 4) {
                throw new IllegalStateException("Do not know how to construct standard type id resolver for idType: " + this.f8991a);
            }
        }
        return new k(iVar, oVar.b.f4760a, cVar);
    }
}
