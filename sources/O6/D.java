package O6;

import O6.C;
import R6.C1044f;
import java.io.Serializable;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.net.URI;
import java.net.URL;
import java.util.Calendar;
import java.util.Currency;
import java.util.Date;
import java.util.Locale;
import java.util.UUID;

/* JADX INFO: loaded from: classes2.dex */
public class D implements M6.q, Serializable {
    public static C b(J6.f fVar, R6.j jVar) {
        if (jVar instanceof C1044f) {
            Constructor<?> constructor = ((C1044f) jVar).d;
            fVar.getClass();
            if (fVar.k(J6.p.CAN_OVERRIDE_ACCESS_MODIFIERS)) {
                b7.i.e(constructor, fVar.k(J6.p.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
            }
            return new C.c(constructor);
        }
        Method method = ((R6.k) jVar).d;
        fVar.getClass();
        if (fVar.k(J6.p.CAN_OVERRIDE_ACCESS_MODIFIERS)) {
            b7.i.e(method, fVar.k(J6.p.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
        }
        return new C.d(method);
    }

    @Override // M6.q
    public C a(J6.i iVar) throws J6.k {
        C.e eVar;
        int i10;
        Class<?> clsG = iVar.f3983a;
        if (clsG.isPrimitive()) {
            clsG = b7.i.G(clsG);
        }
        if (clsG == String.class || clsG == Object.class || clsG == CharSequence.class || clsG == Serializable.class) {
            if (clsG == String.class) {
                eVar = C.e.d;
            } else {
                if (clsG != Object.class) {
                    return new C.e(clsG);
                }
                eVar = C.e.e;
            }
            return eVar;
        }
        if (clsG == UUID.class) {
            i10 = 12;
        } else if (clsG == Integer.class) {
            i10 = 5;
        } else if (clsG == Long.class) {
            i10 = 6;
        } else if (clsG == Date.class) {
            i10 = 10;
        } else if (clsG == Calendar.class) {
            i10 = 11;
        } else if (clsG == Boolean.class) {
            i10 = 1;
        } else if (clsG == Byte.class) {
            i10 = 2;
        } else if (clsG == Character.class) {
            i10 = 4;
        } else if (clsG == Short.class) {
            i10 = 3;
        } else if (clsG == Float.class) {
            i10 = 7;
        } else if (clsG == Double.class) {
            i10 = 8;
        } else if (clsG == URI.class) {
            i10 = 13;
        } else if (clsG == URL.class) {
            i10 = 14;
        } else if (clsG == Class.class) {
            i10 = 15;
        } else {
            if (clsG == Locale.class) {
                return new C(9, clsG, o.q0(Locale.class));
            }
            if (clsG == Currency.class) {
                return new C(16, clsG, o.q0(Currency.class));
            }
            if (clsG != byte[].class) {
                return null;
            }
            i10 = 17;
        }
        return new C(i10, clsG, null);
    }
}
