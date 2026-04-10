package O6;

import A.W;
import b7.C;
import java.io.IOException;
import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import z6.C3740a;

/* JADX INFO: loaded from: classes2.dex */
@K6.a
public class C extends J6.o implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6035a;
    public final Class<?> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o<?> f6036c;

    public static final class a extends J6.o implements Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Class<?> f6037a;
        public final J6.j<?> b;

        public a(Class<?> cls, J6.j<?> jVar) {
            this.f6037a = cls;
            this.b = jVar;
        }

        @Override // J6.o
        public final Object a(J6.g gVar, String str) throws IOException {
            Class<?> cls = this.f6037a;
            if (str == null) {
                return null;
            }
            b7.C cJ = gVar.j(gVar.f3951f);
            cJ.O(str);
            try {
                C.a aVarC0 = cJ.c0(cJ.b);
                aVarC0.Y();
                Object objE = this.b.e(aVarC0, gVar);
                if (objE != null) {
                    return objE;
                }
                gVar.E(cls, str, "not a valid representation", new Object[0]);
                throw null;
            } catch (Exception e) {
                gVar.E(cls, str, "not a valid representation: %s", e.getMessage());
                throw null;
            }
        }
    }

    @K6.a
    public static final class b extends C {
        public final b7.l d;
        public final R6.k e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public b7.l f6038f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final Enum<?> f6039g;

        public b(b7.l lVar, R6.k kVar) {
            super(-1, lVar.f11441a, null);
            this.d = lVar;
            this.e = kVar;
            this.f6039g = lVar.d;
        }

        @Override // O6.C
        public final Object b(J6.g gVar, String str) throws IOException {
            b7.l lVarC;
            R6.k kVar = this.e;
            if (kVar != null) {
                try {
                    return kVar.q(str);
                } catch (Exception e) {
                    Throwable thQ = b7.i.q(e);
                    String message = thQ.getMessage();
                    b7.i.E(thQ);
                    b7.i.C(thQ);
                    throw new IllegalArgumentException(message, thQ);
                }
            }
            if (gVar.K(J6.h.READ_ENUMS_USING_TO_STRING)) {
                lVarC = this.f6038f;
                if (lVarC == null) {
                    synchronized (this) {
                        lVarC = b7.l.c(gVar.f3950c, this.d.f11441a);
                        this.f6038f = lVarC;
                    }
                }
            } else {
                lVarC = this.d;
            }
            HashMap<String, Enum<?>> map = lVarC.f11442c;
            Enum<?> value = map.get(str);
            if (value == null && lVarC.e) {
                Iterator<Map.Entry<String, Enum<?>>> it = map.entrySet().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        value = null;
                        break;
                    }
                    Map.Entry<String, Enum<?>> next = it.next();
                    if (str.equalsIgnoreCase(next.getKey())) {
                        value = next.getValue();
                        break;
                    }
                }
            }
            if (value != null) {
                return value;
            }
            if (this.f6039g != null && gVar.K(J6.h.READ_UNKNOWN_ENUM_VALUES_USING_DEFAULT_VALUE)) {
                return this.f6039g;
            }
            if (gVar.K(J6.h.READ_UNKNOWN_ENUM_VALUES_AS_NULL)) {
                return value;
            }
            gVar.E(this.b, str, "not one of the values accepted for Enum class: %s", lVarC.f11442c.keySet());
            throw null;
        }
    }

    public static final class c extends C {
        public final Constructor<?> d;

        public c(Constructor<?> constructor) {
            super(-1, constructor.getDeclaringClass(), null);
            this.d = constructor;
        }

        @Override // O6.C
        public final Object b(J6.g gVar, String str) throws Exception {
            return this.d.newInstance(str);
        }
    }

    public static final class d extends C {
        public final Method d;

        public d(Method method) {
            super(-1, method.getDeclaringClass(), null);
            this.d = method;
        }

        @Override // O6.C
        public final Object b(J6.g gVar, String str) throws Exception {
            return this.d.invoke(null, str);
        }
    }

    @K6.a
    public static final class e extends C {
        public static final e d = new e(String.class);
        public static final e e = new e(Object.class);

        public e(Class<?> cls) {
            super(-1, cls, null);
        }

        @Override // O6.C, J6.o
        public final Object a(J6.g gVar, String str) throws IOException {
            return str;
        }
    }

    public C(int i10, Class<?> cls, o<?> oVar) {
        this.f6035a = i10;
        this.b = cls;
        this.f6036c = oVar;
    }

    @Override // J6.o
    public Object a(J6.g gVar, String str) throws IOException {
        Class<?> cls = this.b;
        if (str == null) {
            return null;
        }
        try {
            Object objB = b(gVar, str);
            if (objB != null) {
                return objB;
            }
            Annotation[] annotationArr = b7.i.f11433a;
            if (Enum.class.isAssignableFrom(cls) && gVar.f3950c.r(J6.h.READ_UNKNOWN_ENUM_VALUES_AS_NULL)) {
                return null;
            }
            gVar.E(cls, str, "not a valid representation", new Object[0]);
            throw null;
        } catch (Exception e2) {
            gVar.E(cls, str, "not a valid representation, problem: (%s) %s", e2.getClass().getName(), b7.i.i(e2));
            throw null;
        }
    }

    public Object b(J6.g gVar, String str) throws Exception {
        int i10 = this.f6035a;
        o<?> oVar = this.f6036c;
        Class<?> cls = this.b;
        switch (i10) {
            case 1:
                if (com.xiaomi.onetrack.util.a.f20365i.equals(str)) {
                    return Boolean.TRUE;
                }
                if ("false".equals(str)) {
                    return Boolean.FALSE;
                }
                gVar.E(cls, str, "value not 'true' or 'false'", new Object[0]);
                throw null;
            case 2:
                int iF = C6.g.f(str);
                if (iF >= -128 && iF <= 255) {
                    return Byte.valueOf((byte) iF);
                }
                gVar.E(cls, str, "overflow, value cannot be represented as 8-bit value", new Object[0]);
                throw null;
            case 3:
                int iF2 = C6.g.f(str);
                if (iF2 >= -32768 && iF2 <= 32767) {
                    return Short.valueOf((short) iF2);
                }
                gVar.E(cls, str, "overflow, value cannot be represented as 16-bit value", new Object[0]);
                throw null;
            case 4:
                if (str.length() == 1) {
                    return Character.valueOf(str.charAt(0));
                }
                gVar.E(cls, str, "can only convert 1-character Strings", new Object[0]);
                throw null;
            case 5:
                return Integer.valueOf(C6.g.f(str));
            case 6:
                return Long.valueOf(C6.g.h(str));
            case 7:
                String str2 = C6.g.f1686a;
                return Float.valueOf((float) Double.parseDouble(str));
            case 8:
                String str3 = C6.g.f1686a;
                return Double.valueOf(Double.parseDouble(str));
            case 9:
                try {
                    return oVar.l0(gVar, str);
                } catch (IllegalArgumentException e2) {
                    this.c(gVar, str, e2);
                    throw null;
                }
            case 10:
                return gVar.O(str);
            case 11:
                Date dateO = gVar.O(str);
                gVar.f3950c.b.getClass();
                Calendar calendar = Calendar.getInstance(L6.a.f4759h);
                calendar.setTime(dateO);
                return calendar;
            case 12:
                try {
                    return UUID.fromString(str);
                } catch (Exception e4) {
                    this.c(gVar, str, e4);
                    throw null;
                }
            case 13:
                try {
                    return URI.create(str);
                } catch (Exception e7) {
                    this.c(gVar, str, e7);
                    throw null;
                }
            case 14:
                try {
                    return new URL(str);
                } catch (MalformedURLException e10) {
                    c(gVar, str, e10);
                    throw null;
                }
            case 15:
                try {
                    return gVar.e().l(str);
                } catch (Exception unused) {
                    gVar.E(cls, str, "unable to parse key as Class", new Object[0]);
                    throw null;
                }
            case 16:
                try {
                    return oVar.l0(gVar, str);
                } catch (IllegalArgumentException e11) {
                    this.c(gVar, str, e11);
                    throw null;
                }
            case 17:
                try {
                    C3740a c3740a = gVar.f3950c.b.f4763g;
                    c3740a.getClass();
                    I6.c cVar = new I6.c();
                    c3740a.b(str, cVar);
                    return cVar.f();
                } catch (IllegalArgumentException e12) {
                    this.c(gVar, str, e12);
                    throw null;
                }
            default:
                throw new IllegalStateException(W.c(cls, "Internal error: unknown key type "));
        }
    }

    public final void c(J6.g gVar, String str, Exception exc) throws IOException {
        gVar.E(this.b, str, "problem: %s", b7.i.i(exc));
        throw null;
    }
}
