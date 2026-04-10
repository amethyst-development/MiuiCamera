package Z6;

import b7.C;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.TreeMap;
import z6.AbstractC3745f;
import z6.EnumC3751l;
import z6.InterfaceC3754o;

/* JADX INFO: loaded from: classes2.dex */
@K6.a
public final class X extends Q<b7.C> {
    public X() {
        super(b7.C.class);
    }

    public static void o(b7.C c6, AbstractC3745f abstractC3745f) throws IOException {
        boolean z4 = c6.f11397g;
        C.b bVar = c6.f11399i;
        boolean z7 = z4 && bVar.d != null;
        int i10 = -1;
        while (true) {
            i10++;
            if (i10 >= 16) {
                bVar = bVar.f11415a;
                if (bVar == null) {
                    return;
                }
                z7 = z4 && bVar.d != null;
                i10 = 0;
            }
            EnumC3751l enumC3751lD = bVar.d(i10);
            if (enumC3751lD == null) {
                return;
            }
            if (z7) {
                Object objC = bVar.c(i10);
                if (objC != null) {
                    abstractC3745f.D(objC);
                }
                TreeMap<Integer, Object> treeMap = bVar.d;
                Object obj = treeMap == null ? null : treeMap.get(Integer.valueOf(i10 + i10));
                if (obj != null) {
                    abstractC3745f.R(obj);
                }
            }
            int iOrdinal = enumC3751lD.ordinal();
            Object[] objArr = bVar.f11416c;
            switch (iOrdinal) {
                case 1:
                    abstractC3745f.L();
                    break;
                case 2:
                    abstractC3745f.q();
                    break;
                case 3:
                    abstractC3745f.I();
                    break;
                case 4:
                    abstractC3745f.p();
                    break;
                case 5:
                    Object obj2 = objArr[i10];
                    if (!(obj2 instanceof InterfaceC3754o)) {
                        abstractC3745f.r((String) obj2);
                    } else {
                        abstractC3745f.s((InterfaceC3754o) obj2);
                    }
                    break;
                case 6:
                    Object obj3 = objArr[i10];
                    if (obj3 instanceof b7.y) {
                        Object obj4 = ((b7.y) obj3).f11457a;
                        if (obj4 instanceof J6.m) {
                            abstractC3745f.C(obj4);
                        } else if (!(obj4 instanceof InterfaceC3754o)) {
                            abstractC3745f.G(String.valueOf(obj4));
                        } else {
                            abstractC3745f.H((InterfaceC3754o) obj4);
                        }
                    } else if (!(obj3 instanceof J6.m)) {
                        abstractC3745f.o(obj3);
                    } else {
                        abstractC3745f.C(obj3);
                    }
                    break;
                case 7:
                    Object obj5 = objArr[i10];
                    if (!(obj5 instanceof InterfaceC3754o)) {
                        abstractC3745f.O((String) obj5);
                    } else {
                        abstractC3745f.P((InterfaceC3754o) obj5);
                    }
                    break;
                case 8:
                    Object obj6 = objArr[i10];
                    if (obj6 instanceof Integer) {
                        abstractC3745f.w(((Integer) obj6).intValue());
                    } else if (obj6 instanceof BigInteger) {
                        abstractC3745f.A((BigInteger) obj6);
                    } else if (obj6 instanceof Long) {
                        abstractC3745f.x(((Long) obj6).longValue());
                    } else if (!(obj6 instanceof Short)) {
                        abstractC3745f.w(((Number) obj6).intValue());
                    } else {
                        abstractC3745f.B(((Short) obj6).shortValue());
                    }
                    break;
                case 9:
                    Object obj7 = objArr[i10];
                    if (obj7 instanceof Double) {
                        abstractC3745f.u(((Double) obj7).doubleValue());
                    } else if (obj7 instanceof BigDecimal) {
                        abstractC3745f.z((BigDecimal) obj7);
                    } else if (obj7 instanceof Float) {
                        abstractC3745f.v(((Float) obj7).floatValue());
                    } else if (obj7 == null) {
                        abstractC3745f.t();
                    } else {
                        if (!(obj7 instanceof String)) {
                            c6.a("Unrecognized value type for VALUE_NUMBER_FLOAT: " + obj7.getClass().getName() + ", cannot serialize");
                            throw null;
                        }
                        abstractC3745f.y((String) obj7);
                    }
                    break;
                case 10:
                    abstractC3745f.n(true);
                    break;
                case 11:
                    abstractC3745f.n(false);
                    break;
                case 12:
                    abstractC3745f.t();
                    break;
                default:
                    throw new RuntimeException("Internal error: should never end up through this code path");
            }
        }
    }

    @Override // J6.n
    public final /* bridge */ /* synthetic */ void f(Object obj, AbstractC3745f abstractC3745f, J6.C c6) throws IOException {
        o((b7.C) obj, abstractC3745f);
    }

    @Override // J6.n
    public final void g(Object obj, AbstractC3745f abstractC3745f, J6.C c6, U6.h hVar) throws IOException {
        b7.C c10 = (b7.C) obj;
        H6.c cVarE = hVar.e(abstractC3745f, hVar.d(c10, EnumC3751l.VALUE_EMBEDDED_OBJECT));
        o(c10, abstractC3745f);
        hVar.f(abstractC3745f, cVarE);
    }
}
