package b7;

import A.N;
import A.N2;
import A.P;
import A.Q;
import java.text.DateFormat;
import java.text.FieldPosition;
import java.text.ParseException;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.xmlbeans.impl.common.NameUtil;

/* JADX INFO: loaded from: classes2.dex */
public final class B extends DateFormat {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Pattern f11383g = Pattern.compile("\\d\\d\\d\\d[-]\\d\\d[-]\\d\\d");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Pattern f11384h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String[] f11385i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final TimeZone f11386j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Locale f11387k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final SimpleDateFormat f11388l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final B f11389m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final GregorianCalendar f11390n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient TimeZone f11391a;
    public final Locale b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Boolean f11392c;
    public transient Calendar d;
    public transient DateFormat e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f11393f;

    static {
        try {
            f11384h = Pattern.compile("\\d\\d\\d\\d[-]\\d\\d[-]\\d\\d[T]\\d\\d[:]\\d\\d(?:[:]\\d\\d)?(\\.\\d+)?(Z|[+-]\\d\\d(?:[:]?\\d\\d)?)?");
            f11385i = new String[]{"yyyy-MM-dd'T'HH:mm:ss.SSSX", "yyyy-MM-dd'T'HH:mm:ss.SSS", "EEE, dd MMM yyyy HH:mm:ss zzz", "yyyy-MM-dd"};
            TimeZone timeZone = TimeZone.getTimeZone("UTC");
            f11386j = timeZone;
            Locale locale = Locale.US;
            f11387k = locale;
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss zzz", locale);
            f11388l = simpleDateFormat;
            simpleDateFormat.setTimeZone(timeZone);
            f11389m = new B();
            f11390n = new GregorianCalendar(timeZone, locale);
        } catch (Throwable th2) {
            throw new RuntimeException(th2);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public B() {
        this.f11393f = true;
        this.b = f11387k;
    }

    public static int b(int i10, String str) {
        return (str.charAt(i10 + 1) - '0') + ((str.charAt(i10) - '0') * 10);
    }

    public static int d(String str) {
        return (str.charAt(3) - '0') + ((str.charAt(2) - '0') * 10) + ((str.charAt(1) - '0') * 100) + ((str.charAt(0) - '0') * 1000);
    }

    public static void k(StringBuffer stringBuffer, int i10) {
        int i11 = i10 / 10;
        if (i11 == 0) {
            stringBuffer.append('0');
        } else {
            stringBuffer.append((char) (i11 + 48));
            i10 -= i11 * 10;
        }
        stringBuffer.append((char) (i10 + 48));
    }

    public static void l(StringBuffer stringBuffer, int i10) {
        int i11 = i10 / 100;
        if (i11 == 0) {
            stringBuffer.append('0');
            stringBuffer.append('0');
        } else {
            if (i11 > 99) {
                stringBuffer.append(i11);
            } else {
                k(stringBuffer, i11);
            }
            i10 -= i11 * 100;
        }
        k(stringBuffer, i10);
    }

    public final Calendar a(TimeZone timeZone) {
        Calendar calendar = this.d;
        if (calendar == null) {
            calendar = (Calendar) f11390n.clone();
            this.d = calendar;
        }
        if (!calendar.getTimeZone().equals(timeZone)) {
            calendar.setTimeZone(timeZone);
        }
        calendar.setLenient(isLenient());
        return calendar;
    }

    @Override // java.text.DateFormat, java.text.Format
    public final Object clone() {
        return new B(this.f11391a, this.b, this.f11392c, this.f11393f);
    }

    public final Date e(String str) throws ParseException, IllegalArgumentException {
        String str2;
        int length = str.length();
        Calendar calendarA = a((this.f11391a == null || 'Z' == str.charAt(length + (-1))) ? f11386j : this.f11391a);
        calendarA.clear();
        int iCharAt = 0;
        if (length > 10) {
            Matcher matcher = f11384h.matcher(str);
            if (matcher.matches()) {
                int iStart = matcher.start(2);
                int iEnd = matcher.end(2);
                int i10 = iEnd - iStart;
                if (i10 > 1) {
                    int iB = b(iStart + 1, str) * 3600;
                    if (i10 >= 5) {
                        iB += b(iEnd - 2, str) * 60;
                    }
                    calendarA.set(15, str.charAt(iStart) == '-' ? iB * (-1000) : iB * 1000);
                    calendarA.set(16, 0);
                }
                calendarA.set(d(str), b(5, str) - 1, b(8, str), b(11, str), b(14, str), (length <= 16 || str.charAt(16) != ':') ? 0 : b(17, str));
                int iStart2 = matcher.start(1);
                int i11 = iStart2 + 1;
                int iEnd2 = matcher.end(1);
                if (i11 >= iEnd2) {
                    calendarA.set(14, 0);
                } else {
                    int i12 = iEnd2 - i11;
                    if (i12 != 0) {
                        if (i12 != 1) {
                            if (i12 != 2) {
                                if (i12 != 3 && i12 > 9) {
                                    throw new ParseException(N2.h("Cannot parse date \"", str, "\": invalid fractional seconds '", matcher.group(1).substring(1), "'; can use at most 9 digits"), i11);
                                }
                                iCharAt = str.charAt(iStart2 + 3) - '0';
                            }
                            iCharAt += (str.charAt(iStart2 + 2) - '0') * 10;
                        }
                        iCharAt += (str.charAt(i11) - '0') * 100;
                    }
                    calendarA.set(14, iCharAt);
                }
                return calendarA.getTime();
            }
            str2 = "yyyy-MM-dd'T'HH:mm:ss.SSSX";
        } else {
            if (f11383g.matcher(str).matches()) {
                calendarA.set(d(str), b(5, str) - 1, b(8, str), 0, 0, 0);
                calendarA.set(14, 0);
                return calendarA.getTime();
            }
            str2 = "yyyy-MM-dd";
        }
        Boolean bool = this.f11392c;
        StringBuilder sbG = P.g("Cannot parse date \"", str, "\": while it seems to fit format '", str2, "', parsing fails (leniency? ");
        sbG.append(bool);
        sbG.append(")");
        throw new ParseException(sbG.toString(), 0);
    }

    @Override // java.text.DateFormat
    public final boolean equals(Object obj) {
        return obj == this;
    }

    @Override // java.text.DateFormat
    public final StringBuffer format(Date date, StringBuffer stringBuffer, FieldPosition fieldPosition) {
        TimeZone timeZone = this.f11391a;
        if (timeZone == null) {
            timeZone = f11386j;
        }
        Calendar calendarA = a(timeZone);
        calendarA.setTime(date);
        int i10 = calendarA.get(1);
        if (calendarA.get(0) != 0) {
            if (i10 > 9999) {
                stringBuffer.append('+');
            }
            l(stringBuffer, i10);
        } else if (i10 == 1) {
            stringBuffer.append("+0000");
        } else {
            stringBuffer.append(NameUtil.HYPHEN);
            l(stringBuffer, i10 - 1);
        }
        stringBuffer.append(NameUtil.HYPHEN);
        k(stringBuffer, calendarA.get(2) + 1);
        stringBuffer.append(NameUtil.HYPHEN);
        k(stringBuffer, calendarA.get(5));
        stringBuffer.append('T');
        k(stringBuffer, calendarA.get(11));
        stringBuffer.append(NameUtil.COLON);
        k(stringBuffer, calendarA.get(12));
        stringBuffer.append(NameUtil.COLON);
        k(stringBuffer, calendarA.get(13));
        stringBuffer.append(NameUtil.PERIOD);
        int i11 = calendarA.get(14);
        int i12 = i11 / 100;
        if (i12 == 0) {
            stringBuffer.append('0');
        } else {
            stringBuffer.append((char) (i12 + 48));
            i11 -= i12 * 100;
        }
        k(stringBuffer, i11);
        int offset = timeZone.getOffset(calendarA.getTimeInMillis());
        boolean z4 = this.f11393f;
        if (offset != 0) {
            int i13 = offset / 60000;
            int iAbs = Math.abs(i13 / 60);
            int iAbs2 = Math.abs(i13 % 60);
            stringBuffer.append(offset < 0 ? '-' : '+');
            k(stringBuffer, iAbs);
            if (z4) {
                stringBuffer.append(NameUtil.COLON);
            }
            k(stringBuffer, iAbs2);
        } else if (z4) {
            stringBuffer.append("+00:00");
        } else {
            stringBuffer.append("+0000");
        }
        return stringBuffer;
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x008a, code lost:
    
        if (r2 < 0) goto L63;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Date g(String str, ParsePosition parsePosition) throws ParseException {
        DateFormat simpleDateFormat;
        String str2;
        int length;
        int length2;
        int i10 = 0;
        if (str.length() >= 7 && Character.isDigit(str.charAt(0)) && Character.isDigit(str.charAt(3)) && str.charAt(4) == '-' && Character.isDigit(str.charAt(5))) {
            try {
                return e(str);
            } catch (IllegalArgumentException e) {
                throw new ParseException(N.g("Cannot parse date \"", str, "\", problem: ", e.getMessage()), parsePosition.getErrorIndex());
            }
        }
        int length3 = str.length();
        while (true) {
            length3--;
            if (length3 < 0) {
                break;
            }
            char cCharAt = str.charAt(length3);
            if (cCharAt < '0' || cCharAt > '9') {
                if (length3 > 0 || cCharAt != '-') {
                    break;
                }
            }
        }
        if (length3 < 0) {
            if (str.charAt(0) != '-' && (length2 = str.length()) >= (length = (str2 = C6.g.b).length())) {
                if (length2 <= length) {
                    while (true) {
                        if (i10 < length) {
                            int iCharAt = str.charAt(i10) - str2.charAt(i10);
                            if (iCharAt == 0) {
                                i10++;
                            }
                        }
                    }
                }
            }
            try {
                return new Date(C6.g.h(str));
            } catch (NumberFormatException unused) {
                throw new ParseException(Q.e("Timestamp value ", str, " out of 64-bit value range"), parsePosition.getErrorIndex());
            }
        }
        if (this.e == null) {
            SimpleDateFormat simpleDateFormat2 = f11388l;
            TimeZone timeZone = this.f11391a;
            Boolean bool = this.f11392c;
            Locale locale = f11387k;
            Locale locale2 = this.b;
            if (locale2.equals(locale)) {
                simpleDateFormat = (DateFormat) simpleDateFormat2.clone();
                if (timeZone != null) {
                    simpleDateFormat.setTimeZone(timeZone);
                }
            } else {
                simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss zzz", locale2);
                if (timeZone == null) {
                    timeZone = f11386j;
                }
                simpleDateFormat.setTimeZone(timeZone);
            }
            if (bool != null) {
                simpleDateFormat.setLenient(bool.booleanValue());
            }
            this.e = simpleDateFormat;
        }
        return this.e.parse(str, parsePosition);
    }

    @Override // java.text.DateFormat
    public final TimeZone getTimeZone() {
        return this.f11391a;
    }

    @Override // java.text.DateFormat
    public final int hashCode() {
        return System.identityHashCode(this);
    }

    @Override // java.text.DateFormat
    public final boolean isLenient() {
        Boolean bool = this.f11392c;
        return bool == null || bool.booleanValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.text.DateFormat
    public final Date parse(String str) throws ParseException {
        String strTrim = str.trim();
        ParsePosition parsePosition = new ParsePosition(0);
        Date dateG = g(strTrim, parsePosition);
        if (dateG != null) {
            return dateG;
        }
        StringBuilder sb2 = new StringBuilder();
        for (String str2 : f11385i) {
            if (sb2.length() > 0) {
                sb2.append("\", \"");
            } else {
                sb2.append('\"');
            }
            sb2.append(str2);
        }
        sb2.append('\"');
        throw new ParseException(N2.h("Cannot parse date \"", strTrim, "\": not compatible with any of standard forms (", sb2.toString(), ")"), parsePosition.getErrorIndex());
    }

    @Override // java.text.DateFormat
    public final void setLenient(boolean z4) {
        Boolean boolValueOf = Boolean.valueOf(z4);
        Boolean bool = this.f11392c;
        if (boolValueOf == bool || boolValueOf.equals(bool)) {
            return;
        }
        this.f11392c = boolValueOf;
        this.e = null;
    }

    @Override // java.text.DateFormat
    public final void setTimeZone(TimeZone timeZone) {
        if (timeZone.equals(this.f11391a)) {
            return;
        }
        this.e = null;
        this.f11391a = timeZone;
    }

    public final String toString() {
        return String.format("DateFormat %s: (timezone: %s, locale: %s, lenient: %s)", B.class.getName(), this.f11391a, this.b, this.f11392c);
    }

    public B(TimeZone timeZone, Locale locale, Boolean bool, boolean z4) {
        this.f11391a = timeZone;
        this.b = locale;
        this.f11392c = bool;
        this.f11393f = z4;
    }

    @Override // java.text.DateFormat
    public final Date parse(String str, ParsePosition parsePosition) {
        try {
            return g(str, parsePosition);
        } catch (ParseException unused) {
            return null;
        }
    }
}
