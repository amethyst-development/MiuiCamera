package M6;

import J6.AbstractC0891a;
import J6.InterfaceC0893c;
import M6.x;
import N6.z;
import R6.B;
import java.io.IOException;
import java.io.Serializable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import y6.AbstractC3670K;
import y6.AbstractC3672M;
import y6.InterfaceC3673N;
import z6.AbstractC3748i;
import z6.EnumC3751l;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends J6.j<Object> implements i, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final J6.i f5113a;
    public final N6.s b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f5114c;
    public final transient LinkedHashMap d;
    public final boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f5115f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f5116g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f5117h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public a(e eVar, R6.q qVar, HashMap map, LinkedHashMap linkedHashMap) {
        J6.i iVar = qVar.f3941a;
        this.f5113a = iVar;
        this.b = eVar.f5147j;
        this.f5114c = map;
        this.d = linkedHashMap;
        Class<?> cls = iVar.f3983a;
        this.e = cls.isAssignableFrom(String.class);
        boolean z4 = true;
        this.f5115f = cls == Boolean.TYPE || cls.isAssignableFrom(Boolean.class);
        this.f5116g = cls == Integer.TYPE || cls.isAssignableFrom(Integer.class);
        if (cls != Double.TYPE && !cls.isAssignableFrom(Double.class)) {
            z4 = false;
        }
        this.f5117h = z4;
    }

    @Override // M6.i
    public final J6.j<?> a(J6.g gVar, InterfaceC0893c interfaceC0893c) throws J6.k {
        R6.j jVarA;
        B bY;
        AbstractC3670K abstractC3670KF;
        J6.i iVar;
        InterfaceC3673N interfaceC3673N;
        u uVar;
        AbstractC0891a abstractC0891aD = gVar.f3950c.d();
        LinkedHashMap linkedHashMap = this.d;
        if (interfaceC0893c == null || abstractC0891aD == null || (jVarA = interfaceC0893c.a()) == null || (bY = abstractC0891aD.y(jVarA)) == null) {
            return linkedHashMap == null ? this : new a(this, this.b);
        }
        InterfaceC3673N interfaceC3673NG = gVar.g(bY);
        B bZ = abstractC0891aD.z(jVarA, bY);
        Class<? extends AbstractC3670K<?>> cls = bZ.b;
        if (cls == AbstractC3672M.class) {
            J6.x xVar = bZ.f8167a;
            u uVar2 = linkedHashMap == null ? null : (u) linkedHashMap.get(xVar.f4041a);
            if (uVar2 == null) {
                gVar.i("Invalid Object Id definition for " + b7.i.z(this.f5113a.f3983a) + ": cannot find property with name " + (xVar == null ? "[null]" : b7.i.c(xVar.f4041a)));
                throw null;
            }
            abstractC3670KF = new N6.w(bZ.d);
            uVar = uVar2;
            iVar = uVar2.d;
            interfaceC3673N = interfaceC3673NG;
        } else {
            InterfaceC3673N interfaceC3673NG2 = gVar.g(bZ);
            J6.i iVarK = gVar.k(cls);
            gVar.e().getClass();
            J6.i iVar2 = a7.o.m(iVarK, AbstractC3670K.class)[0];
            abstractC3670KF = gVar.f(bZ);
            iVar = iVar2;
            interfaceC3673N = interfaceC3673NG2;
            uVar = null;
        }
        return new a(this, new N6.s(iVar, bZ.f8167a, abstractC3670KF, gVar.t(iVar), uVar, interfaceC3673N));
    }

    @Override // J6.j
    public final Object e(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
        J6.i iVar = this.f5113a;
        gVar.x(iVar.f3983a, new x.a(iVar), "abstract types either need to be mapped to concrete types, have custom deserializer, or contain additional type information", new Object[0]);
        throw null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008e  */
    @Override // J6.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(AbstractC3748i abstractC3748i, J6.g gVar, U6.e eVar) throws IOException {
        Object objC;
        EnumC3751l enumC3751lE;
        N6.s sVar = this.b;
        if (sVar != null && (enumC3751lE = abstractC3748i.e()) != null) {
            if (enumC3751lE.f30636h) {
                Object objE = sVar.e.e(abstractC3748i, gVar);
                z zVarS = gVar.s(objE, sVar.f5665c, sVar.d);
                Object objC2 = zVarS.d.c(zVarS.b);
                zVarS.f5683a = objC2;
                if (objC2 != null) {
                    return objC2;
                }
                throw new v(abstractC3748i, "Could not resolve Object Id [" + objE + "] -- unresolved forward-reference?", abstractC3748i.l(), zVarS);
            }
            if (enumC3751lE == EnumC3751l.START_OBJECT) {
                enumC3751lE = abstractC3748i.Y();
            }
            if (enumC3751lE == EnumC3751l.FIELD_NAME) {
                sVar.f5665c.getClass();
            }
        }
        int iF = abstractC3748i.f();
        boolean z4 = this.f5115f;
        switch (iF) {
            case 6:
                objC = !this.e ? null : abstractC3748i.C();
                break;
            case 7:
                if (this.f5116g) {
                    objC = Integer.valueOf(abstractC3748i.t());
                    break;
                }
                break;
            case 8:
                if (this.f5117h) {
                    objC = Double.valueOf(abstractC3748i.q());
                    break;
                }
                break;
            case 9:
                if (z4) {
                    objC = Boolean.TRUE;
                    break;
                }
                break;
            case 10:
                if (z4) {
                    objC = Boolean.FALSE;
                    break;
                }
                break;
        }
        return objC != null ? objC : eVar.d(abstractC3748i, gVar);
    }

    @Override // J6.j
    public final u h(String str) {
        HashMap map = this.f5114c;
        if (map == null) {
            return null;
        }
        return (u) map.get(str);
    }

    @Override // J6.j
    public final N6.s k() {
        return this.b;
    }

    @Override // J6.j
    public final Class<?> l() {
        return this.f5113a.f3983a;
    }

    @Override // J6.j
    public final a7.f n() {
        return a7.f.d;
    }

    @Override // J6.j
    public final Boolean o(J6.f fVar) {
        return null;
    }

    public a(R6.q qVar) {
        J6.i iVar = qVar.f3941a;
        this.f5113a = iVar;
        this.b = null;
        this.f5114c = null;
        Class<?> cls = iVar.f3983a;
        this.e = cls.isAssignableFrom(String.class);
        boolean z4 = true;
        this.f5115f = cls == Boolean.TYPE || cls.isAssignableFrom(Boolean.class);
        this.f5116g = cls == Integer.TYPE || cls.isAssignableFrom(Integer.class);
        if (cls != Double.TYPE && !cls.isAssignableFrom(Double.class)) {
            z4 = false;
        }
        this.f5117h = z4;
    }

    public a(a aVar, N6.s sVar) {
        this.f5113a = aVar.f5113a;
        this.f5114c = aVar.f5114c;
        this.e = aVar.e;
        this.f5115f = aVar.f5115f;
        this.f5116g = aVar.f5116g;
        this.f5117h = aVar.f5117h;
        this.b = sVar;
        this.d = null;
    }
}
