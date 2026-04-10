package b7;

import A.N2;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import y6.InterfaceC3694r;

/* JADX INFO: renamed from: b7.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1360f {
    public static String a(J6.i iVar) {
        String str;
        String str2;
        String name = iVar.f3983a.getName();
        if (name.startsWith("java.time.")) {
            if (name.indexOf(46, 10) >= 0) {
                return null;
            }
            str = "Java 8 date/time";
            str2 = "com.fasterxml.jackson.datatype:jackson-datatype-jsr310";
        } else {
            if (!name.startsWith("org.joda.time.")) {
                return null;
            }
            str = "Joda date/time";
            str2 = "com.fasterxml.jackson.datatype:jackson-datatype-joda";
        }
        return str + " type " + i.r(iVar) + " not supported by default: add Module \"" + str2 + "\" to enable handling";
    }

    public static Object b(J6.i iVar) {
        Class<?> cls = iVar.f3983a;
        Class<?> clsA = i.A(cls);
        if (clsA == null) {
            if (iVar.y() || iVar.c()) {
                return InterfaceC3694r.a.d;
            }
            if (cls == String.class) {
                return "";
            }
            if (iVar.C(Date.class)) {
                return new Date(0L);
            }
            if (!iVar.C(Calendar.class)) {
                return null;
            }
            GregorianCalendar gregorianCalendar = new GregorianCalendar();
            gregorianCalendar.setTimeInMillis(0L);
            return gregorianCalendar;
        }
        if (clsA == Integer.TYPE) {
            return 0;
        }
        if (clsA == Long.TYPE) {
            return 0L;
        }
        if (clsA == Boolean.TYPE) {
            return Boolean.FALSE;
        }
        if (clsA == Double.TYPE) {
            return Double.valueOf(0.0d);
        }
        if (clsA == Float.TYPE) {
            return Float.valueOf(0.0f);
        }
        if (clsA == Byte.TYPE) {
            return (byte) 0;
        }
        if (clsA == Short.TYPE) {
            return (short) 0;
        }
        if (clsA == Character.TYPE) {
            return (char) 0;
        }
        throw new IllegalArgumentException(N2.f(clsA, new StringBuilder("Class "), " is not a primitive type"));
    }
}
