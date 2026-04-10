package y6;

import java.io.Serializable;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: renamed from: y6.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@Target({ElementType.ANNOTATION_TYPE, ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface InterfaceC3687k {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: y6.k$a */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f30270a;
        public static final a b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f30271c;
        public static final a d;
        public static final /* synthetic */ a[] e;

        static {
            a aVar = new a("ACCEPT_SINGLE_VALUE_AS_ARRAY", 0);
            f30270a = aVar;
            a aVar2 = new a("ACCEPT_CASE_INSENSITIVE_PROPERTIES", 1);
            b = aVar2;
            a aVar3 = new a("ACCEPT_CASE_INSENSITIVE_VALUES", 2);
            a aVar4 = new a("WRITE_DATE_TIMESTAMPS_AS_NANOSECONDS", 3);
            a aVar5 = new a("WRITE_DATES_WITH_ZONE_ID", 4);
            a aVar6 = new a("WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED", 5);
            f30271c = aVar6;
            a aVar7 = new a("WRITE_SORTED_MAP_ENTRIES", 6);
            d = aVar7;
            e = new a[]{aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7, new a("ADJUST_DATES_TO_CONTEXT_TIME_ZONE", 7)};
        }

        public a() {
            throw null;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) e.clone();
        }
    }

    /* JADX INFO: renamed from: y6.k$b */
    public static class b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final b f30272c = new b(0, 0);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f30273a;
        public final int b;

        public b(int i10, int i11) {
            this.f30273a = i10;
            this.b = i11;
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj == null || obj.getClass() != b.class) {
                return false;
            }
            b bVar = (b) obj;
            return bVar.f30273a == this.f30273a && bVar.b == this.b;
        }

        public final int hashCode() {
            return this.b + this.f30273a;
        }

        public final String toString() {
            return this == f30272c ? "EMPTY" : String.format("(enabled=0x%x,disabled=0x%x)", Integer.valueOf(this.f30273a), Integer.valueOf(this.b));
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: y6.k$c */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f30274a;
        public static final c b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final c f30275c;
        public static final c d;
        public static final c e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final c f30276f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final c f30277g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final c f30278h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final c f30279i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final c f30280j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final /* synthetic */ c[] f30281k;

        static {
            c cVar = new c("ANY", 0);
            f30274a = cVar;
            c cVar2 = new c("NATURAL", 1);
            b = cVar2;
            c cVar3 = new c("SCALAR", 2);
            f30275c = cVar3;
            c cVar4 = new c("ARRAY", 3);
            d = cVar4;
            c cVar5 = new c("OBJECT", 4);
            e = cVar5;
            c cVar6 = new c("NUMBER", 5);
            f30276f = cVar6;
            c cVar7 = new c("NUMBER_FLOAT", 6);
            f30277g = cVar7;
            c cVar8 = new c("NUMBER_INT", 7);
            f30278h = cVar8;
            c cVar9 = new c("STRING", 8);
            f30279i = cVar9;
            c cVar10 = new c("BOOLEAN", 9);
            c cVar11 = new c("BINARY", 10);
            f30280j = cVar11;
            f30281k = new c[]{cVar, cVar2, cVar3, cVar4, cVar5, cVar6, cVar7, cVar8, cVar9, cVar10, cVar11};
        }

        public c() {
            throw null;
        }

        public static c valueOf(String str) {
            return (c) Enum.valueOf(c.class, str);
        }

        public static c[] values() {
            return (c[]) f30281k.clone();
        }

        public final boolean a() {
            return this == f30276f || this == f30278h || this == f30277g;
        }
    }

    /* JADX INFO: renamed from: y6.k$d */
    public static class d implements Serializable {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final d f30282h = new d();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f30283a;
        public final c b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Locale f30284c;
        public final String d;
        public final Boolean e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final b f30285f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public transient TimeZone f30286g;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public d() {
            this("", c.f30274a, "", "", b.f30272c, null);
        }

        public static boolean a(Object obj, Serializable serializable) {
            if (obj == null) {
                return serializable == null;
            }
            if (serializable == null) {
                return false;
            }
            return obj.equals(serializable);
        }

        public final Boolean b(a aVar) {
            b bVar = this.f30285f;
            bVar.getClass();
            int iOrdinal = 1 << aVar.ordinal();
            if ((bVar.b & iOrdinal) != 0) {
                return Boolean.FALSE;
            }
            if ((bVar.f30273a & iOrdinal) != 0) {
                return Boolean.TRUE;
            }
            return null;
        }

        public final TimeZone c() {
            TimeZone timeZone = this.f30286g;
            if (timeZone != null) {
                return timeZone;
            }
            String str = this.d;
            if (str == null) {
                return null;
            }
            TimeZone timeZone2 = TimeZone.getTimeZone(str);
            this.f30286g = timeZone2;
            return timeZone2;
        }

        public final boolean d() {
            String str;
            return (this.f30286g == null && ((str = this.d) == null || str.isEmpty())) ? false : true;
        }

        /* JADX WARN: Removed duplicated region for block: B:27:0x0039 A[PHI: r1
          0x0039: PHI (r1v3 y6.k$b) = (r1v1 y6.k$b), (r1v2 y6.k$b), (r1v1 y6.k$b), (r1v1 y6.k$b) binds: [B:26:0x0037, B:40:0x0058, B:38:0x0055, B:30:0x0041] A[DONT_GENERATE, DONT_INLINE]] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final d e(d dVar) {
            d dVar2;
            String str;
            TimeZone timeZone;
            if (dVar == null || dVar == (dVar2 = f30282h) || dVar == this) {
                return this;
            }
            if (this == dVar2) {
                return dVar;
            }
            String str2 = dVar.f30283a;
            if (str2 == null || str2.isEmpty()) {
                str2 = this.f30283a;
            }
            String str3 = str2;
            c cVar = c.f30274a;
            c cVar2 = dVar.b;
            c cVar3 = cVar2 == cVar ? this.b : cVar2;
            Locale locale = dVar.f30284c;
            if (locale == null) {
                locale = this.f30284c;
            }
            Locale locale2 = locale;
            b bVar = dVar.f30285f;
            b bVar2 = this.f30285f;
            if (bVar2 != null) {
                if (bVar == null) {
                    bVar = bVar2;
                } else {
                    int i10 = bVar.b;
                    int i11 = bVar.f30273a;
                    if (i10 != 0 || i11 != 0) {
                        int i12 = bVar2.b;
                        int i13 = bVar2.f30273a;
                        if (i13 != 0 || i12 != 0) {
                            int i14 = ((~i10) & i13) | i11;
                            int i15 = i10 | ((~i11) & i12);
                            if (i14 != i13 || i15 != i12) {
                                bVar2 = new b(i14, i15);
                            }
                            bVar = bVar2;
                        }
                    }
                }
            }
            b bVar3 = bVar;
            Boolean bool = dVar.e;
            if (bool == null) {
                bool = this.e;
            }
            Boolean bool2 = bool;
            String str4 = dVar.d;
            if (str4 == null || str4.isEmpty()) {
                TimeZone timeZone2 = this.f30286g;
                str = this.d;
                timeZone = timeZone2;
            } else {
                timeZone = dVar.f30286g;
                str = str4;
            }
            return new d(str3, cVar3, locale2, str, timeZone, bVar3, bool2);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj == null || obj.getClass() != d.class) {
                return false;
            }
            d dVar = (d) obj;
            if (this.b == dVar.b && this.f30285f.equals(dVar.f30285f)) {
                return a(this.e, dVar.e) && a(this.d, dVar.d) && a(this.f30283a, dVar.f30283a) && a(this.f30286g, dVar.f30286g) && a(this.f30284c, dVar.f30284c);
            }
            return false;
        }

        public final int hashCode() {
            String str = this.d;
            int iHashCode = str == null ? 1 : str.hashCode();
            String str2 = this.f30283a;
            if (str2 != null) {
                iHashCode ^= str2.hashCode();
            }
            int iHashCode2 = this.b.hashCode() + iHashCode;
            Boolean bool = this.e;
            if (bool != null) {
                iHashCode2 ^= bool.hashCode();
            }
            Locale locale = this.f30284c;
            if (locale != null) {
                iHashCode2 += locale.hashCode();
            }
            return this.f30285f.hashCode() ^ iHashCode2;
        }

        public final String toString() {
            return "JsonFormat.Value(pattern=" + this.f30283a + ",shape=" + this.b + ",lenient=" + this.e + ",locale=" + this.f30284c + ",timezone=" + this.d + ",features=" + this.f30285f + ")";
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public d(String str, c cVar, String str2, String str3, b bVar, Boolean bool) {
            this(str, cVar, (str2 == null || str2.length() == 0 || "##default".equals(str2)) ? null : new Locale(str2), (str3 == null || str3.length() == 0 || "##default".equals(str3)) ? null : str3, null, bVar, bool);
        }

        public d(String str, c cVar, Locale locale, String str2, TimeZone timeZone, b bVar, Boolean bool) {
            this.f30283a = str == null ? "" : str;
            this.b = cVar == null ? c.f30274a : cVar;
            this.f30284c = locale;
            this.f30286g = timeZone;
            this.d = str2;
            this.f30285f = bVar == null ? b.f30272c : bVar;
            this.e = bool;
        }
    }

    EnumC3674O lenient() default EnumC3674O.b;

    String locale() default "##default";

    String pattern() default "";

    c shape() default c.f30274a;

    String timezone() default "##default";

    a[] with() default {};

    a[] without() default {};
}
