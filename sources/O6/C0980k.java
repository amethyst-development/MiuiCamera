package O6;

import J6.InterfaceC0893c;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Objects;
import y6.InterfaceC3687k;
import z6.AbstractC3748i;
import z6.EnumC3751l;

/* JADX INFO: renamed from: O6.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@K6.a
public final class C0980k extends E<Object> implements M6.i {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ int f6087j = 0;
    public final Object[] d;
    public final Enum<?> e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b7.j f6088f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public b7.j f6089g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Boolean f6090h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f6091i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C0980k(b7.l lVar, Boolean bool) {
        super(lVar.f11441a);
        this.f6088f = lVar.b();
        this.d = lVar.b;
        this.e = lVar.d;
        this.f6090h = bool;
        this.f6091i = lVar.f11443f;
    }

    @Override // M6.i
    public final J6.j<?> a(J6.g gVar, InterfaceC0893c interfaceC0893c) throws J6.k {
        Boolean boolE0 = B.e0(gVar, interfaceC0893c, this.f6034a, InterfaceC3687k.a.b);
        Boolean bool = this.f6090h;
        if (boolE0 == null) {
            boolE0 = bool;
        }
        return Objects.equals(bool, boolE0) ? this : new C0980k(this, boolE0);
    }

    @Override // J6.j
    public final Object e(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
        if (abstractC3748i.P(EnumC3751l.VALUE_STRING)) {
            return l0(gVar, abstractC3748i.C());
        }
        boolean zP = abstractC3748i.P(EnumC3751l.VALUE_NUMBER_INT);
        Class<?> cls = this.f6034a;
        if (!zP) {
            if (abstractC3748i.U()) {
                gVar.C(cls, abstractC3748i);
                throw null;
            }
            if (abstractC3748i.P(EnumC3751l.START_ARRAY)) {
                return C(abstractC3748i, gVar);
            }
            gVar.C(cls, abstractC3748i);
            throw null;
        }
        if (this.f6091i) {
            return l0(gVar, abstractC3748i.C());
        }
        int iT = abstractC3748i.t();
        L6.b bVarM = gVar.m(a7.f.f10721i, cls, L6.d.f4767a);
        if (bVarM == L6.b.f4764a) {
            if (gVar.K(J6.h.FAIL_ON_NUMBERS_FOR_ENUMS)) {
                gVar.F(cls, Integer.valueOf(iT), "not allowed to deserialize Enum value out of number: disable DeserializationConfig.DeserializationFeature.FAIL_ON_NUMBERS_FOR_ENUMS to allow", new Object[0]);
                throw null;
            }
            q(gVar, bVarM, Integer.valueOf(iT), K2.j.g(iT, "Integer value (", ")"));
        }
        int iOrdinal = bVarM.ordinal();
        if (iOrdinal == 2) {
            return null;
        }
        Enum<?> r42 = this.e;
        if (iOrdinal != 3) {
            Object[] objArr = this.d;
            if (iT >= 0 && iT < objArr.length) {
                return objArr[iT];
            }
            if (r42 == null || !gVar.K(J6.h.READ_UNKNOWN_ENUM_VALUES_USING_DEFAULT_VALUE)) {
                if (gVar.K(J6.h.READ_UNKNOWN_ENUM_VALUES_AS_NULL)) {
                    return null;
                }
                gVar.F(cls, Integer.valueOf(iT), "index value outside legal index range [0..%s]", Integer.valueOf(objArr.length - 1));
                throw null;
            }
        }
        return r42;
    }

    @Override // J6.j
    public final Object j(J6.g gVar) throws J6.k {
        return this.e;
    }

    public final Object l0(J6.g gVar, String str) throws IOException {
        b7.j jVarB;
        char cCharAt;
        Object obj;
        L6.b bVarN;
        Object objA;
        if (gVar.K(J6.h.READ_ENUMS_USING_TO_STRING)) {
            jVarB = this.f6089g;
            if (jVarB == null) {
                synchronized (this) {
                    jVarB = b7.l.c(gVar.f3950c, this.f6034a).b();
                }
                this.f6089g = jVarB;
            }
        } else {
            jVarB = this.f6088f;
        }
        Object objA2 = jVarB.a(str);
        if (objA2 != null) {
            return objA2;
        }
        String strTrim = str.trim();
        if (strTrim != str && (objA = jVarB.a(strTrim)) != null) {
            return objA;
        }
        String strTrim2 = strTrim.trim();
        boolean zIsEmpty = strTrim2.isEmpty();
        Enum<?> r32 = this.e;
        if (!zIsEmpty) {
            boolean zEquals = Boolean.TRUE.equals(this.f6090h);
            Class<?> cls = this.f6034a;
            if (zEquals) {
                Object[] objArr = jVarB.f11440c;
                int length = objArr.length;
                int i10 = 0;
                while (true) {
                    if (i10 >= length) {
                        obj = null;
                        break;
                    }
                    Object obj2 = objArr[i10];
                    if (obj2 != null && ((String) obj2).equalsIgnoreCase(strTrim2)) {
                        obj = objArr[i10 + 1];
                        break;
                    }
                    i10 += 2;
                }
                if (obj != null) {
                    return obj;
                }
            } else if (!gVar.K(J6.h.FAIL_ON_NUMBERS_FOR_ENUMS) && !this.f6091i && (cCharAt = strTrim2.charAt(0)) >= '0' && cCharAt <= '9') {
                try {
                    int i11 = Integer.parseInt(strTrim2);
                    if (!gVar.f3950c.k(J6.p.ALLOW_COERCION_OF_SCALARS)) {
                        gVar.G(cls, strTrim2, "value looks like quoted Enum index, but `MapperFeature.ALLOW_COERCION_OF_SCALARS` prevents use", new Object[0]);
                        throw null;
                    }
                    if (i11 >= 0) {
                        Object[] objArr2 = this.d;
                        if (i11 < objArr2.length) {
                            return objArr2[i11];
                        }
                    }
                } catch (NumberFormatException unused) {
                }
            }
            if (r32 != null && gVar.K(J6.h.READ_UNKNOWN_ENUM_VALUES_USING_DEFAULT_VALUE)) {
                return r32;
            }
            if (!gVar.K(J6.h.READ_UNKNOWN_ENUM_VALUES_AS_NULL)) {
                Object[] objArr3 = jVarB.f11440c;
                int length2 = objArr3.length;
                ArrayList arrayList = new ArrayList(length2 >> 2);
                for (int i12 = 0; i12 < length2; i12 += 2) {
                    Object obj3 = objArr3[i12];
                    if (obj3 != null) {
                        arrayList.add((String) obj3);
                    }
                }
                gVar.G(cls, strTrim2, "not one of the values accepted for Enum class: %s", arrayList);
                throw null;
            }
        } else {
            if (r32 != null && gVar.K(J6.h.READ_UNKNOWN_ENUM_VALUES_USING_DEFAULT_VALUE)) {
                return r32;
            }
            if (!gVar.K(J6.h.READ_UNKNOWN_ENUM_VALUES_AS_NULL)) {
                boolean zIsEmpty2 = strTrim.isEmpty();
                a7.f fVar = a7.f.f10721i;
                if (zIsEmpty2) {
                    bVarN = gVar.m(fVar, this.f6034a, L6.d.f4769f);
                    q(gVar, bVarN, strTrim, "empty String (\"\")");
                } else {
                    bVarN = gVar.n(fVar, this.f6034a);
                    q(gVar, bVarN, strTrim, "blank String (all whitespace)");
                }
                int iOrdinal = bVarN.ordinal();
                if (iOrdinal == 1 || iOrdinal == 3) {
                    return r32;
                }
            }
        }
        return null;
    }

    @Override // J6.j
    public final boolean m() {
        return true;
    }

    @Override // O6.E, J6.j
    public final a7.f n() {
        return a7.f.f10721i;
    }

    public C0980k(C0980k c0980k, Boolean bool) {
        super(c0980k);
        this.f6088f = c0980k.f6088f;
        this.d = c0980k.d;
        this.e = c0980k.e;
        this.f6090h = bool;
        this.f6091i = c0980k.f6091i;
    }
}
