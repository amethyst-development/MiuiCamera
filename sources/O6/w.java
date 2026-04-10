package O6;

import J6.InterfaceC0893c;
import a7.C1165a;
import b7.EnumC1355a;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.Objects;
import y6.InterfaceC3687k;
import z6.AbstractC3748i;
import z6.EnumC3751l;

/* JADX INFO: loaded from: classes2.dex */
@K6.a
public final class w extends AbstractC0978i<Object[]> implements M6.i {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f6148h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Class<?> f6149i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final J6.j<Object> f6150j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final U6.e f6151k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Object[] f6152l;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public w(C1165a c1165a, J6.j jVar, U6.e eVar) {
        super(c1165a, (M6.r) null, (Boolean) null);
        Class<?> cls = c1165a.f10709j.f3983a;
        this.f6149i = cls;
        this.f6148h = cls == Object.class;
        this.f6150j = jVar;
        this.f6151k = eVar;
        this.f6152l = (Object[]) c1165a.f10710k;
    }

    @Override // M6.i
    public final J6.j<?> a(J6.g gVar, InterfaceC0893c interfaceC0893c) throws J6.k {
        J6.i iVar = this.d;
        Boolean boolE0 = B.e0(gVar, interfaceC0893c, iVar.f3983a, InterfaceC3687k.a.f30270a);
        J6.j<?> jVar = this.f6150j;
        J6.j<?> jVarD0 = B.d0(gVar, interfaceC0893c, jVar);
        J6.i iVarK = iVar.k();
        J6.j<?> jVarO = jVarD0 == null ? gVar.o(iVarK, interfaceC0893c) : gVar.z(jVarD0, interfaceC0893c, iVarK);
        U6.e eVar = this.f6151k;
        U6.e eVarF = eVar != null ? eVar.f(interfaceC0893c) : eVar;
        M6.r rVarC0 = B.c0(gVar, interfaceC0893c, jVarO);
        return (Objects.equals(boolE0, this.f6083g) && rVarC0 == this.e && jVarO == jVar && eVarF == eVar) ? this : new w(this, jVarO, eVarF, rVarC0, boolE0);
    }

    @Override // J6.j
    public final Object e(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
        Object[] objArrD;
        Object objE;
        int i10;
        if (!abstractC3748i.T()) {
            return n0(abstractC3748i, gVar);
        }
        b7.w wVarN = gVar.N();
        Object[] objArrE = wVarN.e();
        int i11 = 0;
        while (true) {
            try {
                EnumC3751l enumC3751lY = abstractC3748i.Y();
                if (enumC3751lY == EnumC3751l.END_ARRAY) {
                    break;
                }
                try {
                    if (enumC3751lY != EnumC3751l.VALUE_NULL) {
                        J6.j<Object> jVar = this.f6150j;
                        U6.e eVar = this.f6151k;
                        objE = eVar == null ? jVar.e(abstractC3748i, gVar) : jVar.g(abstractC3748i, gVar, eVar);
                    } else if (!this.f6082f) {
                        objE = this.e.d(gVar);
                    }
                    objArrE[i11] = objE;
                    i11 = i10;
                } catch (Exception e) {
                    e = e;
                    i11 = i10;
                    throw J6.k.h(wVarN.f11452c + i11, objArrE, e);
                }
                if (i11 >= objArrE.length) {
                    objArrE = wVarN.c(objArrE);
                    i11 = 0;
                }
                i10 = i11 + 1;
            } catch (Exception e2) {
                e = e2;
            }
        }
        if (this.f6148h) {
            int i12 = wVarN.f11452c + i11;
            Object[] objArr = new Object[i12];
            wVarN.a(objArr, objArrE, i12, i11);
            wVarN.b();
            objArrD = objArr;
        } else {
            objArrD = wVarN.d(objArrE, i11, this.f6149i);
        }
        gVar.W(wVarN);
        return objArrD;
    }

    @Override // J6.j
    public final Object f(AbstractC3748i abstractC3748i, J6.g gVar, Object obj) throws IOException {
        Object[] objArrD;
        Object objE;
        int i10;
        Object[] objArr = (Object[]) obj;
        if (!abstractC3748i.T()) {
            Object[] objArrN0 = n0(abstractC3748i, gVar);
            if (objArrN0 == null) {
                return objArr;
            }
            int length = objArr.length;
            Object[] objArr2 = new Object[objArrN0.length + length];
            System.arraycopy(objArr, 0, objArr2, 0, length);
            System.arraycopy(objArrN0, 0, objArr2, length, objArrN0.length);
            return objArr2;
        }
        b7.w wVarN = gVar.N();
        int length2 = objArr.length;
        Object[] objArrF = wVarN.f(length2, objArr);
        while (true) {
            try {
                EnumC3751l enumC3751lY = abstractC3748i.Y();
                if (enumC3751lY == EnumC3751l.END_ARRAY) {
                    break;
                }
                try {
                    if (enumC3751lY != EnumC3751l.VALUE_NULL) {
                        J6.j<Object> jVar = this.f6150j;
                        U6.e eVar = this.f6151k;
                        objE = eVar == null ? jVar.e(abstractC3748i, gVar) : jVar.g(abstractC3748i, gVar, eVar);
                    } else if (!this.f6082f) {
                        objE = this.e.d(gVar);
                    }
                    objArrF[length2] = objE;
                    length2 = i10;
                } catch (Exception e) {
                    e = e;
                    length2 = i10;
                    throw J6.k.h(wVarN.f11452c + length2, objArrF, e);
                }
                if (length2 >= objArrF.length) {
                    objArrF = wVarN.c(objArrF);
                    length2 = 0;
                }
                i10 = length2 + 1;
            } catch (Exception e2) {
                e = e2;
            }
        }
        if (this.f6148h) {
            int i11 = wVarN.f11452c + length2;
            Object[] objArr3 = new Object[i11];
            wVarN.a(objArr3, objArrF, i11, length2);
            wVarN.b();
            objArrD = objArr3;
        } else {
            objArrD = wVarN.d(objArrF, length2, this.f6149i);
        }
        gVar.W(wVarN);
        return objArrD;
    }

    @Override // O6.B, J6.j
    public final Object g(AbstractC3748i abstractC3748i, J6.g gVar, U6.e eVar) throws IOException {
        return (Object[]) eVar.c(abstractC3748i, gVar);
    }

    @Override // O6.AbstractC0978i, J6.j
    public final EnumC1355a i() {
        return EnumC1355a.b;
    }

    @Override // O6.AbstractC0978i, J6.j
    public final Object j(J6.g gVar) throws J6.k {
        return this.f6152l;
    }

    @Override // O6.AbstractC0978i
    public final J6.j<Object> l0() {
        return this.f6150j;
    }

    @Override // J6.j
    public final boolean m() {
        return this.f6150j == null && this.f6151k == null;
    }

    @Override // J6.j
    public final a7.f n() {
        return a7.f.f10716a;
    }

    public final Object[] n0(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
        Object objE;
        L6.b bVarN;
        Boolean bool = Boolean.TRUE;
        Class<?> cls = this.f6149i;
        Boolean bool2 = this.f6083g;
        if (bool2 != bool && (bool2 != null || !gVar.K(J6.h.ACCEPT_SINGLE_VALUE_AS_ARRAY))) {
            if (!abstractC3748i.P(EnumC3751l.VALUE_STRING)) {
                gVar.A(this.d, abstractC3748i);
                throw null;
            }
            if (cls != Byte.class) {
                return E(abstractC3748i, gVar);
            }
            byte[] bArrH = abstractC3748i.h(gVar.f3950c.b.f4763g);
            Byte[] bArr = new Byte[bArrH.length];
            int length = bArrH.length;
            for (int i10 = 0; i10 < length; i10++) {
                bArr[i10] = Byte.valueOf(bArrH[i10]);
            }
            return bArr;
        }
        if (!abstractC3748i.P(EnumC3751l.VALUE_NULL)) {
            if (abstractC3748i.P(EnumC3751l.VALUE_STRING)) {
                String strC = abstractC3748i.C();
                boolean zIsEmpty = strC.isEmpty();
                L6.b bVar = L6.b.f4764a;
                a7.f fVar = a7.f.f10716a;
                Class<?> cls2 = this.f6034a;
                if (zIsEmpty) {
                    L6.b bVarM = gVar.m(fVar, cls2, L6.d.f4769f);
                    if (bVarM != bVar) {
                        return (Object[]) D(gVar, bVarM);
                    }
                } else if (B.G(strC) && (bVarN = gVar.n(fVar, cls2)) != bVar) {
                    return (Object[]) D(gVar, bVarN);
                }
            }
            J6.j<Object> jVar = this.f6150j;
            U6.e eVar = this.f6151k;
            objE = eVar == null ? jVar.e(abstractC3748i, gVar) : jVar.g(abstractC3748i, gVar, eVar);
        } else {
            if (this.f6082f) {
                return this.f6152l;
            }
            objE = this.e.d(gVar);
        }
        Object[] objArr = this.f6148h ? new Object[1] : (Object[]) Array.newInstance(cls, 1);
        objArr[0] = objE;
        return objArr;
    }

    public w(w wVar, J6.j<Object> jVar, U6.e eVar, M6.r rVar, Boolean bool) {
        super(wVar, rVar, bool);
        this.f6149i = wVar.f6149i;
        this.f6148h = wVar.f6148h;
        this.f6152l = wVar.f6152l;
        this.f6150j = jVar;
        this.f6151k = eVar;
    }
}
