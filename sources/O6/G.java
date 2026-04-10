package O6;

import J6.InterfaceC0893c;
import b7.EnumC1355a;
import java.io.IOException;
import java.util.Objects;
import y6.InterfaceC3687k;
import z6.AbstractC3748i;
import z6.EnumC3751l;

/* JADX INFO: loaded from: classes2.dex */
@K6.a
public final class G extends B<String[]> implements M6.i {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String[] f6055h = new String[0];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final G f6056i = new G(null, null, null);
    public final J6.j<String> d;
    public final M6.r e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Boolean f6057f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f6058g;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: J6.j<?> */
    /* JADX WARN: Multi-variable type inference failed */
    public G(J6.j<?> jVar, M6.r rVar, Boolean bool) {
        super((Class<?>) String[].class);
        this.d = jVar;
        this.e = rVar;
        this.f6057f = bool;
        this.f6058g = N6.q.a(rVar);
    }

    @Override // M6.i
    public final J6.j<?> a(J6.g gVar, InterfaceC0893c interfaceC0893c) throws J6.k {
        J6.j<String> jVar = this.d;
        J6.j<?> jVarD0 = B.d0(gVar, interfaceC0893c, jVar);
        J6.i iVarK = gVar.k(String.class);
        J6.j<?> jVarO = jVarD0 == null ? gVar.o(iVarK, interfaceC0893c) : gVar.z(jVarD0, interfaceC0893c, iVarK);
        InterfaceC3687k.a aVar = InterfaceC3687k.a.f30270a;
        InterfaceC3687k.d dVarF0 = B.f0(gVar, interfaceC0893c, String[].class);
        Boolean boolB = dVarF0 != null ? dVarF0.b(aVar) : null;
        M6.r rVarC0 = B.c0(gVar, interfaceC0893c, jVarO);
        if (jVarO != null && b7.i.v(jVarO)) {
            jVarO = null;
        }
        return (jVar == jVarO && Objects.equals(this.f6057f, boolB) && this.e == rVarC0) ? this : new G(jVarO, rVarC0, boolB);
    }

    @Override // J6.j
    public final Object e(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
        int i10;
        if (!abstractC3748i.T()) {
            return m0(abstractC3748i, gVar);
        }
        if (this.d != null) {
            return l0(abstractC3748i, gVar, null);
        }
        b7.w wVarN = gVar.N();
        Object[] objArrE = wVarN.e();
        int i11 = 0;
        while (true) {
            try {
                String strX = abstractC3748i.X();
                try {
                    if (strX == null) {
                        EnumC3751l enumC3751lE = abstractC3748i.e();
                        if (enumC3751lE == EnumC3751l.END_ARRAY) {
                            String[] strArr = (String[]) wVarN.d(objArrE, i11, String.class);
                            gVar.W(wVarN);
                            return strArr;
                        }
                        EnumC3751l enumC3751l = EnumC3751l.VALUE_NULL;
                        M6.r rVar = this.e;
                        if (enumC3751lE != enumC3751l) {
                            strX = X(abstractC3748i, gVar, rVar);
                        } else if (!this.f6058g) {
                            strX = (String) rVar.d(gVar);
                        }
                    }
                    objArrE[i11] = strX;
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
    }

    @Override // J6.j
    public final Object f(AbstractC3748i abstractC3748i, J6.g gVar, Object obj) throws IOException {
        String strX;
        String[] strArr = (String[]) obj;
        if (!abstractC3748i.T()) {
            String[] strArrM0 = m0(abstractC3748i, gVar);
            if (strArrM0 == null) {
                return strArr;
            }
            int length = strArr.length;
            String[] strArr2 = new String[strArrM0.length + length];
            System.arraycopy(strArr, 0, strArr2, 0, length);
            System.arraycopy(strArrM0, 0, strArr2, length, strArrM0.length);
            return strArr2;
        }
        if (this.d != null) {
            return l0(abstractC3748i, gVar, strArr);
        }
        b7.w wVarN = gVar.N();
        int length2 = strArr.length;
        Object[] objArrF = wVarN.f(length2, strArr);
        while (true) {
            try {
                strX = abstractC3748i.X();
            } catch (Exception e) {
                e = e;
            }
            if (strX == null) {
                EnumC3751l enumC3751lE = abstractC3748i.e();
                if (enumC3751lE == EnumC3751l.END_ARRAY) {
                    String[] strArr3 = (String[]) wVarN.d(objArrF, length2, String.class);
                    gVar.W(wVarN);
                    return strArr3;
                }
                EnumC3751l enumC3751l = EnumC3751l.VALUE_NULL;
                M6.r rVar = this.e;
                if (enumC3751lE != enumC3751l) {
                    strX = X(abstractC3748i, gVar, rVar);
                } else {
                    if (this.f6058g) {
                        objArrF = f6055h;
                        return objArrF;
                    }
                    strX = (String) rVar.d(gVar);
                }
                throw J6.k.h(wVarN.f11452c + length2, objArrF, e);
            }
            if (length2 >= objArrF.length) {
                objArrF = wVarN.c(objArrF);
                length2 = 0;
            }
            int i10 = length2 + 1;
            try {
                objArrF[length2] = strX;
                length2 = i10;
            } catch (Exception e2) {
                e = e2;
                length2 = i10;
            }
        }
    }

    @Override // O6.B, J6.j
    public final Object g(AbstractC3748i abstractC3748i, J6.g gVar, U6.e eVar) throws IOException {
        return eVar.c(abstractC3748i, gVar);
    }

    @Override // J6.j
    public final EnumC1355a i() {
        return EnumC1355a.b;
    }

    @Override // J6.j
    public final Object j(J6.g gVar) throws J6.k {
        return f6055h;
    }

    public final String[] l0(AbstractC3748i abstractC3748i, J6.g gVar, String[] strArr) throws IOException {
        int length;
        Object[] objArrF;
        String strX;
        J6.j<String> jVar;
        String strE;
        int i10;
        b7.w wVarN = gVar.N();
        if (strArr == null) {
            objArrF = wVarN.e();
            length = 0;
        } else {
            length = strArr.length;
            objArrF = wVarN.f(length, strArr);
        }
        while (true) {
            try {
                strX = abstractC3748i.X();
                jVar = this.d;
            } catch (Exception e) {
                e = e;
            }
            try {
                if (strX == null) {
                    EnumC3751l enumC3751lE = abstractC3748i.e();
                    if (enumC3751lE == EnumC3751l.END_ARRAY) {
                        String[] strArr2 = (String[]) wVarN.d(objArrF, length, String.class);
                        gVar.W(wVarN);
                        return strArr2;
                    }
                    if (enumC3751lE != EnumC3751l.VALUE_NULL) {
                        strE = jVar.e(abstractC3748i, gVar);
                    } else if (!this.f6058g) {
                        strE = (String) this.e.d(gVar);
                    }
                } else {
                    strE = jVar.e(abstractC3748i, gVar);
                }
                objArrF[length] = strE;
                length = i10;
            } catch (Exception e2) {
                e = e2;
                length = i10;
                throw J6.k.h(length, String.class, e);
            }
            if (length >= objArrF.length) {
                objArrF = wVarN.c(objArrF);
                length = 0;
            }
            i10 = length + 1;
        }
    }

    public final String[] m0(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
        String strX;
        L6.b bVarN;
        Boolean bool = Boolean.TRUE;
        Class<?> cls = this.f6034a;
        Boolean bool2 = this.f6057f;
        if (bool2 != bool && (bool2 != null || !gVar.K(J6.h.ACCEPT_SINGLE_VALUE_AS_ARRAY))) {
            if (abstractC3748i.P(EnumC3751l.VALUE_STRING)) {
                return E(abstractC3748i, gVar);
            }
            gVar.C(cls, abstractC3748i);
            throw null;
        }
        boolean zP = abstractC3748i.P(EnumC3751l.VALUE_NULL);
        M6.r rVar = this.e;
        if (zP) {
            strX = (String) rVar.d(gVar);
        } else {
            if (abstractC3748i.P(EnumC3751l.VALUE_STRING)) {
                String strC = abstractC3748i.C();
                boolean zIsEmpty = strC.isEmpty();
                L6.b bVar = L6.b.f4764a;
                a7.f fVar = a7.f.f10716a;
                if (zIsEmpty) {
                    L6.b bVarM = gVar.m(fVar, cls, L6.d.f4769f);
                    if (bVarM != bVar) {
                        return (String[]) D(gVar, bVarM);
                    }
                } else if (B.G(strC) && (bVarN = gVar.n(fVar, cls)) != bVar) {
                    return (String[]) D(gVar, bVarN);
                }
            }
            strX = X(abstractC3748i, gVar, rVar);
        }
        return new String[]{strX};
    }

    @Override // J6.j
    public final a7.f n() {
        return a7.f.f10716a;
    }

    @Override // J6.j
    public final Boolean o(J6.f fVar) {
        return Boolean.TRUE;
    }
}
