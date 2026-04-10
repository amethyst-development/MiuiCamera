package org.apache.xmlbeans;

import A.C0542c0;
import A3.H2;
import com.xiaomi.onetrack.util.ae;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;
import miuix.animation.internal.AnimTask;
import org.apache.poi.ss.usermodel.DateUtil;

/* JADX INFO: loaded from: classes7.dex */
public final class GDateBuilder implements GDateSpecification, Serializable {
    static final /* synthetic */ boolean $assertionsDisabled;
    static final BigInteger TEN;
    static /* synthetic */ Class class$org$apache$xmlbeans$GDateBuilder = null;
    private static final long serialVersionUID = 1;
    private int _CY;
    private int _D;
    private int _M;
    private int _bits;
    private BigDecimal _fs;
    private int _h;
    private int _m;
    private int _s;
    private int _tzh;
    private int _tzm;
    private int _tzsign;

    static {
        if (class$org$apache$xmlbeans$GDateBuilder == null) {
            class$org$apache$xmlbeans$GDateBuilder = class$("org.apache.xmlbeans.GDateBuilder");
        }
        $assertionsDisabled = true;
        TEN = BigInteger.valueOf(10L);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public GDateBuilder() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final long _fQuotient(long j10, int i10) {
        if ((j10 < 0) == (i10 < 0)) {
            return j10 / ((long) i10);
        }
        long j11 = i10;
        return -(((j11 - j10) - 1) / j11);
    }

    private static boolean _isLeapYear(int i10) {
        return i10 % 4 == 0 && (i10 % 100 != 0 || i10 % 400 == 0);
    }

    private static int _maxDayInMonth(int i10) {
        if (i10 == 4 || i10 == 6 || i10 == 9 || i10 == 11) {
            return 30;
        }
        return i10 == 2 ? 29 : 31;
    }

    private static int _maxDayInMonthFor(int i10, int i11) {
        if (i11 == 4 || i11 == 6 || i11 == 9 || i11 == 11) {
            return 30;
        }
        if (i11 == 2) {
            return _isLeapYear(i10) ? 29 : 28;
        }
        return 31;
    }

    private static int _mod(long j10, int i10, long j11) {
        return (int) (j10 - (j11 * ((long) i10)));
    }

    private static final int _modulo(long j10, int i10, int i11) {
        long j11 = j10 - ((long) i10);
        int i12 = i11 - i10;
        return _mod(j11, i12, _fQuotient(j11, i12)) + i10;
    }

    private void _normalizeDate() {
        int i10;
        int i11 = this._M;
        if (i11 < 1 || i11 > 12 || (i10 = this._D) < 1 || i10 > _maxDayInMonthFor(this._CY, i11)) {
            long j10 = this._M;
            this._M = _modulo(j10, 1, 13);
            this._CY += (int) _fQuotient(j10, 1, 13);
            int i12 = this._D - 1;
            this._D = 1;
            setJulianDate(getJulianDate() + i12);
        }
    }

    private long _normalizeTime() {
        long jLongValue;
        int i10;
        int i11;
        int i12;
        BigDecimal bigDecimal = this._fs;
        if (bigDecimal == null || (bigDecimal.signum() >= 0 && this._fs.compareTo(GDate._one) < 0)) {
            jLongValue = 0;
        } else {
            BigDecimal scale = this._fs.setScale(0, 3);
            this._fs = this._fs.subtract(scale);
            jLongValue = scale.longValue();
        }
        if (jLongValue == 0 && (i10 = this._s) >= 0 && i10 <= 59 && (i11 = this._m) >= 0 && i11 <= 50 && (i12 = this._h) >= 0 && i12 <= 23) {
            return jLongValue;
        }
        long j10 = ((long) this._s) + jLongValue;
        long j_fQuotient = _fQuotient(j10, 60);
        this._s = _mod(j10, 60, j_fQuotient);
        long j11 = ((long) this._m) + j_fQuotient;
        long j_fQuotient2 = _fQuotient(j11, 60);
        this._m = _mod(j11, 60, j_fQuotient2);
        long j12 = ((long) this._h) + j_fQuotient2;
        long j_fQuotient3 = _fQuotient(j12, 24);
        this._h = _mod(j12, 24, j_fQuotient3);
        return j_fQuotient3;
    }

    private void _setToFirstMoment() {
        if (!hasYear()) {
            setYear(1584);
        }
        if (!hasMonth()) {
            setMonth(1);
        }
        if (!hasDay()) {
            setDay(1);
        }
        if (hasTime()) {
            return;
        }
        setTime(0, 0, 0, GDate._zero);
    }

    public static int btcForFlags(int i10) {
        int i11 = i10 & 30;
        if (i11 == 2) {
            return 18;
        }
        if (i11 == 4) {
            return 21;
        }
        if (i11 == 6) {
            return 17;
        }
        if (i11 == 8) {
            return 20;
        }
        if (i11 == 12) {
            return 19;
        }
        if (i11 == 14) {
            return 16;
        }
        if (i11 != 16) {
            return i11 != 30 ? 0 : 14;
        }
        return 15;
    }

    public static /* synthetic */ Class class$(String str) throws Throwable {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            throw C0542c0.l(e);
        }
    }

    public static final int compareGDate(GDateSpecification gDateSpecification, GDateSpecification gDateSpecification2) {
        int flags = gDateSpecification.getFlags() ^ gDateSpecification2.getFlags();
        if ((flags & 31) == 0) {
            if (gDateSpecification.hasTimeZone() && (gDateSpecification2.getTimeZoneHour() != gDateSpecification.getTimeZoneHour() || gDateSpecification2.getTimeZoneMinute() != gDateSpecification.getTimeZoneMinute() || gDateSpecification2.getTimeZoneSign() != gDateSpecification.getTimeZoneSign())) {
                GDateBuilder gDateBuilder = new GDateBuilder(gDateSpecification2);
                int flags2 = gDateSpecification.getFlags() & 14;
                if ((flags2 != 0 && flags2 != 14) || !gDateSpecification.hasTime()) {
                    gDateBuilder._setToFirstMoment();
                    GDateBuilder gDateBuilder2 = new GDateBuilder(gDateSpecification);
                    gDateBuilder2._setToFirstMoment();
                    gDateSpecification = gDateBuilder2;
                }
                gDateBuilder.normalizeToTimeZone(gDateSpecification.getTimeZoneSign(), gDateSpecification.getTimeZoneHour(), gDateSpecification.getTimeZoneMinute());
                gDateSpecification2 = gDateBuilder;
            }
            return fieldwiseCompare(gDateSpecification, gDateSpecification2);
        }
        if ((flags & 30) != 0) {
            return 2;
        }
        if (!gDateSpecification.hasTimeZone()) {
            int iCompareGDate = compareGDate(gDateSpecification2, gDateSpecification);
            if (iCompareGDate == 2) {
                return 2;
            }
            return -iCompareGDate;
        }
        GDateBuilder gDateBuilder3 = new GDateBuilder(gDateSpecification);
        if ((gDateSpecification.getFlags() & 14) == 12) {
            if (gDateSpecification.getDay() == 28 && gDateSpecification.getMonth() == 2) {
                if (gDateSpecification2.getDay() == 1 && gDateSpecification2.getMonth() == 3) {
                    gDateBuilder3.setDay(29);
                }
            } else if (gDateSpecification2.getDay() == 28 && gDateSpecification2.getMonth() == 2 && gDateSpecification.getDay() == 1 && gDateSpecification.getMonth() == 3) {
                gDateBuilder3.setMonth(2);
                gDateBuilder3.setDay(29);
            }
        }
        gDateBuilder3._setToFirstMoment();
        GDateBuilder gDateBuilder4 = new GDateBuilder(gDateSpecification2);
        gDateBuilder4._setToFirstMoment();
        gDateBuilder4.setTimeZone(1, 14, 0);
        gDateBuilder4.normalizeToTimeZone(gDateSpecification.getTimeZoneSign(), gDateSpecification.getTimeZoneHour(), gDateSpecification.getTimeZoneMinute());
        if (fieldwiseCompare(gDateBuilder3, gDateBuilder4) == -1) {
            return -1;
        }
        gDateBuilder4.setGDate(gDateSpecification2);
        gDateBuilder4._setToFirstMoment();
        gDateBuilder4.setTimeZone(-1, 14, 0);
        gDateBuilder4.normalizeToTimeZone(gDateSpecification.getTimeZoneSign(), gDateSpecification.getTimeZoneHour(), gDateSpecification.getTimeZoneMinute());
        return fieldwiseCompare(gDateBuilder3, gDateBuilder4) == 1 ? 1 : 2;
    }

    public static Date dateForGDate(GDateSpecification gDateSpecification) {
        int offset;
        long jJulianDateForGDate = ((((long) julianDateForGDate(gDateSpecification)) - 2440588) * DateUtil.DAY_MILLISECONDS) + ((long) gDateSpecification.getMillisecond()) + ((long) (gDateSpecification.getSecond() * 1000)) + ((long) (gDateSpecification.getMinute() * 60000)) + ((long) (gDateSpecification.getHour() * ae.d));
        if (gDateSpecification.hasTimeZone()) {
            jJulianDateForGDate -= (long) ((gDateSpecification.getTimeZoneSign() * gDateSpecification.getTimeZoneMinute()) * 60000);
            offset = gDateSpecification.getTimeZoneSign() * gDateSpecification.getTimeZoneHour() * ae.d;
        } else {
            offset = TimeZone.getDefault().getOffset(jJulianDateForGDate);
        }
        return new Date(jJulianDateForGDate - ((long) offset));
    }

    private static int fieldwiseCompare(GDateSpecification gDateSpecification, GDateSpecification gDateSpecification2) {
        if (gDateSpecification.hasYear()) {
            int year = gDateSpecification2.getYear();
            int year2 = gDateSpecification.getYear();
            if (year2 < year) {
                return -1;
            }
            if (year2 > year) {
                return 1;
            }
        }
        if (gDateSpecification.hasMonth()) {
            int month = gDateSpecification2.getMonth();
            int month2 = gDateSpecification.getMonth();
            if (month2 < month) {
                return -1;
            }
            if (month2 > month) {
                return 1;
            }
        }
        if (gDateSpecification.hasDay()) {
            int day = gDateSpecification2.getDay();
            int day2 = gDateSpecification.getDay();
            if (day2 < day) {
                return -1;
            }
            if (day2 > day) {
                return 1;
            }
        }
        if (!gDateSpecification.hasTime()) {
            return 0;
        }
        int hour = gDateSpecification2.getHour();
        int hour2 = gDateSpecification.getHour();
        if (hour2 < hour) {
            return -1;
        }
        if (hour2 > hour) {
            return 1;
        }
        int minute = gDateSpecification2.getMinute();
        int minute2 = gDateSpecification.getMinute();
        if (minute2 < minute) {
            return -1;
        }
        if (minute2 > minute) {
            return 1;
        }
        int second = gDateSpecification2.getSecond();
        int second2 = gDateSpecification.getSecond();
        if (second2 < second) {
            return -1;
        }
        if (second2 > second) {
            return 1;
        }
        BigDecimal fraction = gDateSpecification2.getFraction();
        BigDecimal fraction2 = gDateSpecification.getFraction();
        if (fraction2 == null && fraction == null) {
            return 0;
        }
        if (fraction2 == null) {
            fraction2 = GDate._zero;
        }
        if (fraction == null) {
            fraction = GDate._zero;
        }
        return fraction2.compareTo(fraction);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0068, code lost:
    
        if (r5.getDay() > _maxDayInMonthFor(r5.getYear() > 0 ? r5.getYear() : r5.getYear() + 1, r5.getMonth())) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0077, code lost:
    
        if (r5.getDay() > _maxDayInMonth(r5.getMonth())) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean isValidGDate(GDateSpecification gDateSpecification) {
        if (gDateSpecification.hasYear() && gDateSpecification.getYear() == 0) {
            return false;
        }
        if (gDateSpecification.hasMonth() && (gDateSpecification.getMonth() < 1 || gDateSpecification.getMonth() > 12)) {
            return false;
        }
        if (gDateSpecification.hasDay()) {
            if (gDateSpecification.getDay() >= 1 && gDateSpecification.getDay() <= 31) {
                if (gDateSpecification.getDay() > 28 && gDateSpecification.hasMonth()) {
                    if (gDateSpecification.hasYear()) {
                    }
                }
            }
            return false;
        }
        if (!gDateSpecification.hasTime() || (gDateSpecification.getHour() >= 0 && gDateSpecification.getHour() <= 23 && gDateSpecification.getMinute() >= 0 && gDateSpecification.getMinute() <= 59 && gDateSpecification.getSecond() >= 0 && gDateSpecification.getSecond() <= 59 && gDateSpecification.getFraction().signum() >= 0 && gDateSpecification.getFraction().compareTo(GDate._one) < 0)) {
            return !gDateSpecification.hasTimeZone() || (gDateSpecification.getTimeZoneSign() == 0 && gDateSpecification.getTimeZoneHour() == 0 && gDateSpecification.getTimeZoneMinute() == 0) || ((gDateSpecification.getTimeZoneSign() == -1 || gDateSpecification.getTimeZoneSign() == 1) && gDateSpecification.getTimeZoneHour() >= 0 && gDateSpecification.getTimeZoneMinute() >= 0 && ((gDateSpecification.getTimeZoneHour() == 14 && gDateSpecification.getTimeZoneMinute() == 0) || (gDateSpecification.getTimeZoneHour() < 14 && gDateSpecification.getTimeZoneMinute() < 60)));
        }
        return false;
    }

    public static int julianDateForGDate(GDateSpecification gDateSpecification) {
        if (!gDateSpecification.hasDate()) {
            throw new IllegalStateException("cannot do date math without a complete date");
        }
        int day = gDateSpecification.getDay();
        int month = gDateSpecification.getMonth();
        int year = gDateSpecification.getYear();
        if (year <= 0) {
            year++;
        }
        int i10 = (month - 14) / 12;
        int i11 = (((((month - 2) - (i10 * 12)) * 367) / 12) + (((((year + 4800) + i10) * 1461) / 4) + (day - 32075))) - (((((year + 4900) + i10) / 100) * 3) / 4);
        if (i11 >= 0) {
            return i11;
        }
        throw new IllegalStateException("date too far in the past (year allowed to -4713)");
    }

    public void addDuration(int i10, int i11, int i12, int i13, int i14, int i15, int i16, BigDecimal bigDecimal) {
        long j_normalizeTime;
        boolean z4 = false;
        boolean z7 = (i14 == 0 && i15 == 0 && i16 == 0 && (bigDecimal == null || bigDecimal.signum() == 0)) ? false : true;
        if (z7 && !hasTime()) {
            throw new IllegalStateException("cannot do time math without a complete time");
        }
        if (hasDay() && (i13 != 0 || z7)) {
            z4 = true;
        }
        if (z4 && !hasDate()) {
            throw new IllegalStateException("cannot do date math without a complete date");
        }
        if (i12 != 0 || i11 != 0) {
            if (hasDay()) {
                _normalizeDate();
            }
            long j10 = (i12 * i10) + this._M;
            this._M = _modulo(j10, 1, 13);
            this._CY = (i11 * i10) + this._CY + ((int) _fQuotient(j10, 1, 13));
            if (hasDay()) {
                if (!$assertionsDisabled && this._D < 1) {
                    throw new AssertionError();
                }
                int i_maxDayInMonthFor = _maxDayInMonthFor(this._CY, this._M);
                if (this._D > i_maxDayInMonthFor) {
                    this._D = i_maxDayInMonthFor;
                }
            }
        }
        if (z7) {
            if (bigDecimal != null && bigDecimal.signum() != 0) {
                if (this._fs.signum() == 0 && i10 == 1) {
                    this._fs = bigDecimal;
                } else {
                    BigDecimal bigDecimal2 = this._fs;
                    this._fs = i10 == 1 ? bigDecimal2.add(bigDecimal) : bigDecimal2.subtract(bigDecimal);
                }
            }
            this._s = (i16 * i10) + this._s;
            this._m = (i15 * i10) + this._m;
            this._h = (i14 * i10) + this._h;
            j_normalizeTime = _normalizeTime();
        } else {
            j_normalizeTime = 0;
        }
        if (z4) {
            this._D = (int) (((long) (i10 * i13)) + j_normalizeTime + ((long) this._D));
            _normalizeDate();
        }
    }

    public void addGDuration(GDurationSpecification gDurationSpecification) {
        addDuration(gDurationSpecification.getSign(), gDurationSpecification.getYear(), gDurationSpecification.getMonth(), gDurationSpecification.getDay(), gDurationSpecification.getHour(), gDurationSpecification.getMinute(), gDurationSpecification.getSecond(), gDurationSpecification.getFraction());
    }

    @Override // org.apache.xmlbeans.GDateSpecification
    public String canonicalString() {
        boolean z4 = hasTimeZone() && getTimeZoneSign() != 0 && hasTime() && hasDay() == hasMonth() && hasDay() == hasYear();
        if (!z4 && getFraction() != null && getFraction().scale() > 0) {
            z4 = getFraction().unscaledValue().mod(TEN).signum() == 0;
        }
        if (!z4) {
            return toString();
        }
        GDateBuilder gDateBuilder = new GDateBuilder(this);
        gDateBuilder.normalize();
        return gDateBuilder.toString();
    }

    public void clearDay() {
        this._bits &= -9;
        this._D = 0;
    }

    public void clearMonth() {
        this._bits &= -5;
        this._M = 0;
    }

    public void clearTime() {
        this._bits &= -17;
        this._h = 0;
        this._m = 0;
        this._s = 0;
        this._fs = null;
    }

    public void clearTimeZone() {
        this._bits &= -2;
        this._tzsign = 0;
        this._tzh = 0;
        this._tzm = 0;
    }

    public void clearYear() {
        this._bits &= -3;
        this._CY = 0;
    }

    public Object clone() {
        return new GDateBuilder(this);
    }

    @Override // org.apache.xmlbeans.GDateSpecification
    public final int compareToGDate(GDateSpecification gDateSpecification) {
        return compareGDate(this, gDateSpecification);
    }

    @Override // org.apache.xmlbeans.GDateSpecification
    public final int getBuiltinTypeCode() {
        return btcForFlags(this._bits);
    }

    @Override // org.apache.xmlbeans.GDateSpecification
    public XmlCalendar getCalendar() {
        return new XmlCalendar(this);
    }

    @Override // org.apache.xmlbeans.GDateSpecification
    public Date getDate() {
        return dateForGDate(this);
    }

    @Override // org.apache.xmlbeans.GDateSpecification
    public final int getDay() {
        return this._D;
    }

    @Override // org.apache.xmlbeans.GDateSpecification
    public int getFlags() {
        return this._bits;
    }

    @Override // org.apache.xmlbeans.GDateSpecification
    public final BigDecimal getFraction() {
        return this._fs;
    }

    @Override // org.apache.xmlbeans.GDateSpecification
    public final int getHour() {
        return this._h;
    }

    @Override // org.apache.xmlbeans.GDateSpecification
    public final int getJulianDate() {
        return julianDateForGDate(this);
    }

    @Override // org.apache.xmlbeans.GDateSpecification
    public final int getMillisecond() {
        BigDecimal bigDecimal = this._fs;
        if (bigDecimal == null || bigDecimal == GDate._zero) {
            return 0;
        }
        return bigDecimal.setScale(3, 4).unscaledValue().intValue();
    }

    @Override // org.apache.xmlbeans.GDateSpecification
    public final int getMinute() {
        return this._m;
    }

    @Override // org.apache.xmlbeans.GDateSpecification
    public final int getMonth() {
        return this._M;
    }

    @Override // org.apache.xmlbeans.GDateSpecification
    public final int getSecond() {
        return this._s;
    }

    @Override // org.apache.xmlbeans.GDateSpecification
    public final int getTimeZoneHour() {
        return this._tzh;
    }

    @Override // org.apache.xmlbeans.GDateSpecification
    public final int getTimeZoneMinute() {
        return this._tzm;
    }

    @Override // org.apache.xmlbeans.GDateSpecification
    public final int getTimeZoneSign() {
        return this._tzsign;
    }

    @Override // org.apache.xmlbeans.GDateSpecification
    public final int getYear() {
        int i10 = this._CY;
        return i10 > 0 ? i10 : i10 - 1;
    }

    @Override // org.apache.xmlbeans.GDateSpecification
    public final boolean hasDate() {
        return (this._bits & 14) == 14;
    }

    @Override // org.apache.xmlbeans.GDateSpecification
    public final boolean hasDay() {
        return (this._bits & 8) != 0;
    }

    @Override // org.apache.xmlbeans.GDateSpecification
    public final boolean hasMonth() {
        return (this._bits & 4) != 0;
    }

    @Override // org.apache.xmlbeans.GDateSpecification
    public final boolean hasTime() {
        return (this._bits & 16) != 0;
    }

    @Override // org.apache.xmlbeans.GDateSpecification
    public final boolean hasTimeZone() {
        return (this._bits & 1) != 0;
    }

    @Override // org.apache.xmlbeans.GDateSpecification
    public final boolean hasYear() {
        return (this._bits & 2) != 0;
    }

    @Override // org.apache.xmlbeans.GDateSpecification
    public boolean isImmutable() {
        return false;
    }

    @Override // org.apache.xmlbeans.GDateSpecification
    public boolean isValid() {
        return isValidGDate(this);
    }

    public void normalize() {
        int i10;
        BigDecimal bigDecimal;
        if (hasDay() == hasMonth() && hasDay() == hasYear() && hasTimeZone() && hasTime()) {
            normalizeToTimeZone(0, 0, 0);
        } else {
            long j_normalizeTime = hasTime() ? _normalizeTime() : 0L;
            if (hasDay()) {
                this._D = (int) (((long) this._D) + j_normalizeTime);
            }
            if (hasDate()) {
                _normalizeDate();
            } else if (hasMonth() && ((i10 = this._M) < 1 || i10 > 12)) {
                long j10 = i10;
                this._M = _modulo(j10, 1, 13);
                if (hasYear()) {
                    this._CY += (int) _fQuotient(j10, 1, 13);
                }
            }
        }
        if (!hasTime() || (bigDecimal = this._fs) == null || bigDecimal.scale() <= 0) {
            return;
        }
        if (this._fs.signum() == 0) {
            this._fs = GDate._zero;
            return;
        }
        String string = this._fs.unscaledValue().toString();
        int length = string.length();
        while (length > 0 && string.charAt(length - 1) == '0') {
            length--;
        }
        if (length < string.length()) {
            BigDecimal bigDecimal2 = this._fs;
            this._fs = bigDecimal2.setScale((bigDecimal2.scale() - string.length()) + length);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void normalizeToTimeZone(int i10, int i11, int i12) {
        if (!(i10 == 0 && i11 == 0 && i12 == 0) && (!(i10 == -1 || i10 == 1) || i11 < 0 || i12 < 0 || (!(i11 == 14 && i12 == 0) && (i11 >= 14 || i12 >= 60)))) {
            throw new IllegalArgumentException("time zone must be between -14:00 and +14:00");
        }
        if (!hasTimeZone() || !hasTime()) {
            throw new IllegalStateException("cannot normalize time zone without both time and timezone");
        }
        if (hasDay() != hasMonth() || hasDay() != hasYear()) {
            throw new IllegalStateException("cannot do date math without a complete date");
        }
        int i13 = this._tzsign;
        int i14 = (i10 * i11) - (this._tzh * i13);
        int i15 = (i10 * i12) - (i13 * this._tzm);
        this._tzsign = i10;
        this._tzh = i11;
        this._tzm = i12;
        addDuration(1, 0, 0, 0, i14, i15, 0, null);
    }

    public void setBuiltinTypeCode(int i10) {
        switch (i10) {
            case 14:
                return;
            case 15:
                clearYear();
                clearMonth();
                clearDay();
                return;
            case 16:
                clearTime();
                return;
            case 17:
                clearDay();
                clearTime();
                return;
            case 18:
                clearMonth();
                clearDay();
                clearTime();
                return;
            case 19:
                clearYear();
                clearTime();
                return;
            case 20:
                clearYear();
                clearMonth();
                clearTime();
                return;
            case 21:
                clearYear();
                clearDay();
                clearTime();
                return;
            default:
                throw new IllegalArgumentException("codeType must be one of SchemaType BTC_  DATE TIME related types.");
        }
    }

    public void setDate(Date date) {
        int i10;
        int offset = TimeZone.getDefault().getOffset(date.getTime());
        if (offset < 0) {
            offset = -offset;
            i10 = -1;
        } else {
            i10 = 1;
        }
        int i11 = offset / 60000;
        int i12 = i11 / 60;
        int i13 = i12 * 60;
        int i14 = i11 - i13;
        setTimeZone(i10, i12, i14);
        int i15 = (i14 + i13) * i10 * 60000;
        BigDecimal bigDecimal = GDate._zero;
        setTime(0, 0, 0, bigDecimal);
        this._bits |= 14;
        this._CY = 1970;
        this._M = 1;
        this._D = 1;
        addGDuration(new GDuration(1, 0, 0, 0, 0, 0, 0, BigDecimal.valueOf(date.getTime() + ((long) i15), 3)));
        if (this._fs.signum() == 0) {
            this._fs = bigDecimal;
        }
    }

    public void setDay(int i10) {
        if (i10 < 1 || i10 > 31) {
            throw new IllegalArgumentException("day out of range");
        }
        this._bits |= 8;
        this._D = i10;
    }

    public void setGDate(GDateSpecification gDateSpecification) {
        this._bits = gDateSpecification.getFlags() & 31;
        int year = gDateSpecification.getYear();
        if (year <= 0) {
            year++;
        }
        this._CY = year;
        this._M = gDateSpecification.getMonth();
        this._D = gDateSpecification.getDay();
        this._h = gDateSpecification.getHour();
        this._m = gDateSpecification.getMinute();
        this._s = gDateSpecification.getSecond();
        this._fs = gDateSpecification.getFraction();
        this._tzsign = gDateSpecification.getTimeZoneSign();
        this._tzh = gDateSpecification.getTimeZoneHour();
        this._tzm = gDateSpecification.getTimeZoneMinute();
    }

    public void setJulianDate(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("date before year -4713");
        }
        int i11 = i10 + 68569;
        int i12 = (i11 * 4) / 146097;
        int i13 = i11 - (((146097 * i12) + 3) / 4);
        int i14 = ((i13 + 1) * AnimTask.MAX_MAIN_THREAD_TASK_SIZE) / 1461001;
        int i15 = (i13 - ((i14 * 1461) / 4)) + 31;
        int i16 = (i15 * 80) / 2447;
        this._D = i15 - ((i16 * 2447) / 80);
        int i17 = i16 / 11;
        this._M = (i16 + 2) - (i17 * 12);
        this._CY = ((i12 - 49) * 100) + i14 + i17;
        this._bits |= 14;
    }

    public void setMonth(int i10) {
        if (i10 < 1 || i10 > 12) {
            throw new IllegalArgumentException("month out of range");
        }
        this._bits |= 4;
        this._M = i10;
    }

    public void setTime(int i10, int i11, int i12, BigDecimal bigDecimal) {
        if (i10 < 0 || i10 > 23) {
            throw new IllegalArgumentException("hour out of range");
        }
        if (i11 < 0 || i11 > 59) {
            throw new IllegalArgumentException("minute out of range");
        }
        if (i12 < 0 || i12 > 59) {
            throw new IllegalArgumentException("second out of range");
        }
        if (bigDecimal != null && (bigDecimal.signum() < 0 || bigDecimal.compareTo(GDate._one) > 1)) {
            throw new IllegalArgumentException("fraction out of range");
        }
        this._bits |= 16;
        this._h = i10;
        this._m = i11;
        this._s = i12;
        if (bigDecimal == null) {
            bigDecimal = GDate._zero;
        }
        this._fs = bigDecimal;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setTimeZone(int i10, int i11, int i12) {
        if ((i10 == 0 && i11 == 0 && i12 == 0) || ((i10 == -1 || i10 == 1) && i11 >= 0 && i12 >= 0 && ((i11 == 14 && i12 == 0) || (i11 < 14 && i12 < 60)))) {
            this._bits = 1 | this._bits;
            this._tzsign = i10;
            this._tzh = i11;
            this._tzm = i12;
            return;
        }
        StringBuffer stringBuffer = new StringBuffer("time zone out of range (-14:00 to +14:00). (");
        stringBuffer.append(i10 < 0 ? "-" : "+");
        stringBuffer.append(i11);
        stringBuffer.append(":");
        stringBuffer.append(i12);
        stringBuffer.append(")");
        throw new IllegalArgumentException(stringBuffer.toString());
    }

    public void setYear(int i10) {
        if (i10 < -4713 || i10 > 999999) {
            throw new IllegalArgumentException("year out of range");
        }
        if (i10 == 0) {
            throw new IllegalArgumentException("year cannot be 0");
        }
        this._bits |= 2;
        if (i10 <= 0) {
            i10++;
        }
        this._CY = i10;
    }

    public void subtractGDuration(GDurationSpecification gDurationSpecification) {
        addDuration(-gDurationSpecification.getSign(), gDurationSpecification.getYear(), gDurationSpecification.getMonth(), gDurationSpecification.getDay(), gDurationSpecification.getHour(), gDurationSpecification.getMinute(), gDurationSpecification.getSecond(), gDurationSpecification.getFraction());
    }

    public GDate toGDate() {
        return new GDate(this);
    }

    @Override // org.apache.xmlbeans.GDateSpecification
    public final String toString() {
        return GDate.formatGDate(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public GDateBuilder(GDateSpecification gDateSpecification) {
        if (gDateSpecification.hasTimeZone()) {
            setTimeZone(gDateSpecification.getTimeZoneSign(), gDateSpecification.getTimeZoneHour(), gDateSpecification.getTimeZoneMinute());
        }
        if (gDateSpecification.hasTime()) {
            setTime(gDateSpecification.getHour(), gDateSpecification.getMinute(), gDateSpecification.getSecond(), gDateSpecification.getFraction());
        }
        if (gDateSpecification.hasDay()) {
            setDay(gDateSpecification.getDay());
        }
        if (gDateSpecification.hasMonth()) {
            setMonth(gDateSpecification.getMonth());
        }
        if (gDateSpecification.hasYear()) {
            setYear(gDateSpecification.getYear());
        }
    }

    private static final long _fQuotient(long j10, int i10, int i11) {
        return _fQuotient(j10 - ((long) i10), i11 - i10);
    }

    public void setTimeZone(int i10) {
        if (i10 >= -840 && i10 <= 840) {
            int i11 = i10 < 0 ? -1 : i10 > 0 ? 1 : 0;
            int i12 = i10 * i11;
            int i13 = i12 / 60;
            setTimeZone(i11, i13, i12 - (i13 * 60));
            return;
        }
        throw new IllegalArgumentException(H2.h(i10, "time zone out of range (-840 to 840 minutes). (", ")"));
    }

    public void normalizeToTimeZone(int i10) {
        if (i10 >= -840 && i10 <= 840) {
            int i11 = i10 < 0 ? -1 : i10 > 0 ? 1 : 0;
            int i12 = i10 * i11;
            int i13 = i12 / 60;
            normalizeToTimeZone(i11, i13, i12 - (i13 * 60));
            return;
        }
        throw new IllegalArgumentException(H2.h(i10, "time zone out of range (-840 to 840 minutes). (", ")"));
    }

    public GDateBuilder(CharSequence charSequence) {
        this(new GDate(charSequence));
    }

    public GDateBuilder(Calendar calendar) {
        this(new GDate(calendar));
    }

    public GDateBuilder(int i10, int i11, int i12, int i13, int i14, int i15, BigDecimal bigDecimal) {
        this._bits = 30;
        if (i10 != 0) {
            this._CY = i10 <= 0 ? i10 + 1 : i10;
            this._M = i11;
            this._D = i12;
            this._h = i13;
            this._m = i14;
            this._s = i15;
            this._fs = bigDecimal == null ? GDate._zero : bigDecimal;
            if (!isValid()) {
                throw new IllegalArgumentException();
            }
            return;
        }
        throw new IllegalArgumentException();
    }

    public GDateBuilder(int i10, int i11, int i12, int i13, int i14, int i15, BigDecimal bigDecimal, int i16, int i17, int i18) {
        this._bits = 31;
        if (i10 != 0) {
            this._CY = i10 <= 0 ? i10 + 1 : i10;
            this._M = i11;
            this._D = i12;
            this._h = i13;
            this._m = i14;
            this._s = i15;
            this._fs = bigDecimal == null ? GDate._zero : bigDecimal;
            this._tzsign = i16;
            this._tzh = i17;
            this._tzm = i18;
            if (!isValid()) {
                throw new IllegalArgumentException();
            }
            return;
        }
        throw new IllegalArgumentException();
    }

    public GDateBuilder(Date date) {
        setDate(date);
    }
}
