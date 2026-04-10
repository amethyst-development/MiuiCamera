package O6;

import A.W;
import J6.InterfaceC0893c;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashSet;
import java.util.Locale;
import java.util.TimeZone;
import y6.InterfaceC3687k;
import z6.AbstractC3748i;
import z6.EnumC3751l;

/* JADX INFO: renamed from: O6.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0979j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashSet<String> f6084a;

    /* JADX INFO: renamed from: O6.j$c */
    @K6.a
    public static class c extends b<Date> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final c f6086f = new c(Date.class);

        @Override // J6.j
        public final Object j(J6.g gVar) {
            return new Date(0L);
        }

        /* JADX DEBUG: Return type fixed from 'O6.j$b' to match base method */
        @Override // O6.C0979j.b
        public final b<Date> l0(DateFormat dateFormat, String str) {
            return new c(this, dateFormat, str);
        }
    }

    static {
        HashSet<String> hashSet = new HashSet<>();
        f6084a = hashSet;
        hashSet.add("java.util.Calendar");
        hashSet.add("java.util.GregorianCalendar");
        hashSet.add("java.util.Date");
    }

    /* JADX INFO: renamed from: O6.j$a */
    @K6.a
    public static class a extends b<Calendar> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final Constructor<Calendar> f6085f;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public a() {
            super(Calendar.class);
            this.f6085f = null;
        }

        @Override // O6.C0979j.b, J6.j
        public final Object e(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
            Date dateO = O(abstractC3748i, gVar);
            if (dateO == null) {
                return null;
            }
            Constructor<Calendar> constructor = this.f6085f;
            if (constructor == null) {
                gVar.f3950c.b.getClass();
                Calendar calendar = Calendar.getInstance(L6.a.f4759h);
                calendar.setTime(dateO);
                return calendar;
            }
            try {
                Calendar calendarNewInstance = constructor.newInstance(null);
                calendarNewInstance.setTimeInMillis(dateO.getTime());
                gVar.f3950c.b.getClass();
                TimeZone timeZone = L6.a.f4759h;
                if (timeZone != null) {
                    calendarNewInstance.setTimeZone(timeZone);
                }
                return calendarNewInstance;
            } catch (Exception e) {
                gVar.w(this.f6034a, e);
                throw null;
            }
        }

        @Override // J6.j
        public final Object j(J6.g gVar) {
            GregorianCalendar gregorianCalendar = new GregorianCalendar();
            gregorianCalendar.setTimeInMillis(0L);
            return gregorianCalendar;
        }

        /* JADX DEBUG: Return type fixed from 'O6.j$b' to match base method */
        @Override // O6.C0979j.b
        public final b<Calendar> l0(DateFormat dateFormat, String str) {
            return new a(this, dateFormat, str);
        }

        public a(int i10) {
            super(GregorianCalendar.class);
            this.f6085f = b7.i.k(GregorianCalendar.class, false);
        }

        public a(a aVar, DateFormat dateFormat, String str) {
            super(aVar, dateFormat, str);
            this.f6085f = aVar.f6085f;
        }
    }

    /* JADX INFO: renamed from: O6.j$b */
    public static abstract class b<T> extends E<T> implements M6.i {
        public final DateFormat d;
        public final String e;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public b(Class<?> cls) {
            super(cls);
            this.d = null;
            this.e = null;
        }

        @Override // O6.B
        public final Date O(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
            Date date;
            if (this.d == null || !abstractC3748i.P(EnumC3751l.VALUE_STRING)) {
                return super.O(abstractC3748i, gVar);
            }
            String strTrim = abstractC3748i.C().trim();
            if (strTrim.isEmpty()) {
                if (u(gVar, strTrim).ordinal() != 3) {
                    return null;
                }
                return new Date(0L);
            }
            synchronized (this.d) {
                try {
                    try {
                        date = this.d.parse(strTrim);
                    } catch (ParseException unused) {
                        gVar.G(this.f6034a, strTrim, "expected format \"%s\"", this.e);
                        throw null;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return date;
        }

        /* JADX DEBUG: Failed to insert an additional move for type inference into block B:40:0x008c */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v10 */
        /* JADX WARN: Type inference failed for: r4v15 */
        /* JADX WARN: Type inference failed for: r4v3, types: [java.text.DateFormat] */
        /* JADX WARN: Type inference failed for: r4v4, types: [java.text.DateFormat] */
        /* JADX WARN: Type inference failed for: r4v7, types: [b7.B] */
        /* JADX WARN: Type inference failed for: r4v8 */
        @Override // M6.i
        public final J6.j<?> a(J6.g gVar, InterfaceC0893c interfaceC0893c) throws J6.k {
            DateFormat dateFormat;
            ?? b;
            Boolean bool;
            InterfaceC3687k.d dVarF0 = B.f0(gVar, interfaceC0893c, this.f6034a);
            if (dVarF0 == null) {
                return this;
            }
            TimeZone timeZoneC = dVarF0.c();
            String str = dVarF0.f30283a;
            boolean z4 = str != null && str.length() > 0;
            J6.f fVar = gVar.f3950c;
            Locale locale = dVarF0.f30284c;
            Boolean bool2 = dVarF0.e;
            if (z4) {
                if (locale == null) {
                    locale = fVar.b.f4762f;
                }
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str, locale);
                if (timeZoneC == null) {
                    fVar.b.getClass();
                    timeZoneC = L6.a.f4759h;
                }
                simpleDateFormat.setTimeZone(timeZoneC);
                if (bool2 != null) {
                    simpleDateFormat.setLenient(bool2.booleanValue());
                }
                return l0(simpleDateFormat, str);
            }
            String strH = this.e;
            if (timeZoneC != null) {
                DateFormat dateFormat2 = fVar.b.e;
                if (dateFormat2.getClass() == b7.B.class) {
                    if (locale == null) {
                        locale = fVar.b.f4762f;
                    }
                    b7.B b4 = (b7.B) dateFormat2;
                    TimeZone timeZone = b4.f11391a;
                    b7.B b10 = b4;
                    if (timeZoneC != timeZone) {
                        b10 = b4;
                        if (!timeZoneC.equals(timeZone)) {
                            b10 = new b7.B(timeZoneC, b4.b, b4.f11392c, b4.f11393f);
                        }
                    }
                    boolean zEquals = locale.equals(b10.b);
                    b = b10;
                    if (!zEquals) {
                        b = new b7.B(b10.f11391a, locale, b10.f11392c, b10.f11393f);
                    }
                    if (bool2 != null && bool2 != (bool = b.f11392c) && !bool2.equals(bool)) {
                        b = new b7.B(b.f11391a, b.b, bool2, b.f11393f);
                    }
                } else {
                    b = (DateFormat) dateFormat2.clone();
                    b.setTimeZone(timeZoneC);
                    if (bool2 != null) {
                        b.setLenient(bool2.booleanValue());
                    }
                }
                return l0(b, strH);
            }
            if (bool2 == null) {
                return this;
            }
            DateFormat dateFormat3 = fVar.b.e;
            if (dateFormat3.getClass() == b7.B.class) {
                b7.B b11 = (b7.B) dateFormat3;
                Boolean bool3 = b11.f11392c;
                b7.B b12 = b11;
                if (bool2 != bool3) {
                    b12 = b11;
                    if (!bool2.equals(bool3)) {
                        b12 = new b7.B(b11.f11391a, b11.b, bool2, b11.f11393f);
                    }
                }
                StringBuilder sb2 = new StringBuilder(100);
                sb2.append("[one of: 'yyyy-MM-dd'T'HH:mm:ss.SSSX', 'EEE, dd MMM yyyy HH:mm:ss zzz' (");
                strH = W.h(sb2, Boolean.FALSE.equals(b12.f11392c) ? "strict" : "lenient", ")]");
                dateFormat = b12;
            } else {
                DateFormat dateFormat4 = (DateFormat) dateFormat3.clone();
                dateFormat4.setLenient(bool2.booleanValue());
                boolean z7 = dateFormat4 instanceof SimpleDateFormat;
                dateFormat = dateFormat4;
                if (z7) {
                    ((SimpleDateFormat) dateFormat4).toPattern();
                    dateFormat = dateFormat4;
                }
            }
            if (strH == null) {
                strH = "[unknown]";
            }
            return l0(dateFormat, strH);
        }

        @Override // J6.j
        public Object e(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
            return O(abstractC3748i, gVar);
        }

        public abstract b<T> l0(DateFormat dateFormat, String str);

        @Override // O6.E, J6.j
        public final a7.f n() {
            return a7.f.f10724l;
        }

        public b(b<T> bVar, DateFormat dateFormat, String str) {
            super(bVar.f6034a);
            this.d = dateFormat;
            this.e = str;
        }
    }
}
