package org.apache.xmlbeans;

import A.C0542c0;
import com.xiaomi.onetrack.util.ae;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.TimeZone;
import org.apache.xmlbeans.impl.common.NameUtil;

/* JADX INFO: loaded from: classes7.dex */
public final class GDate implements GDateSpecification, Serializable {
    static final /* synthetic */ boolean $assertionsDisabled;
    private static final TimeZone GMTZONE;
    private static final TimeZone[] MINUSZONE;
    private static final TimeZone[] PLUSZONE;
    static final BigDecimal _one;
    private static final char[] _onesDigit;
    private static final char[] _tensDigit;
    static final BigDecimal _zero;
    static /* synthetic */ Class class$org$apache$xmlbeans$GDate = null;
    private static final long serialVersionUID = 1;
    private int _CY;
    private int _D;
    private int _M;
    private int _bits;
    private transient String _canonicalString;
    private BigDecimal _fs;
    private int _h;
    private int _m;
    private int _s;
    private transient String _string;
    private int _tzh;
    private int _tzm;
    private int _tzsign;

    static {
        if (class$org$apache$xmlbeans$GDate == null) {
            class$org$apache$xmlbeans$GDate = class$("org.apache.xmlbeans.GDate");
        }
        $assertionsDisabled = true;
        _zero = BigDecimal.valueOf(0L);
        _one = BigDecimal.valueOf(1L);
        _tensDigit = new char[]{'0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '1', '1', '1', '1', '1', '1', '1', '1', '1', '1', '2', '2', '2', '2', '2', '2', '2', '2', '2', '2', '3', '3', '3', '3', '3', '3', '3', '3', '3', '3', '4', '4', '4', '4', '4', '4', '4', '4', '4', '4', '5', '5', '5', '5', '5', '5', '5', '5', '5', '5', '6', '6', '6', '6', '6', '6', '6', '6', '6', '6', '7', '7', '7', '7', '7', '7', '7', '7', '7', '7', '8', '8', '8', '8', '8', '8', '8', '8', '8', '8', '9', '9', '9', '9', '9', '9', '9', '9', '9', '9'};
        _onesDigit = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9'};
        GMTZONE = TimeZone.getTimeZone("GMT");
        MINUSZONE = new TimeZone[]{TimeZone.getTimeZone("GMT-00:00"), TimeZone.getTimeZone("GMT-01:00"), TimeZone.getTimeZone("GMT-02:00"), TimeZone.getTimeZone("GMT-03:00"), TimeZone.getTimeZone("GMT-04:00"), TimeZone.getTimeZone("GMT-05:00"), TimeZone.getTimeZone("GMT-06:00"), TimeZone.getTimeZone("GMT-07:00"), TimeZone.getTimeZone("GMT-08:00"), TimeZone.getTimeZone("GMT-09:00"), TimeZone.getTimeZone("GMT-10:00"), TimeZone.getTimeZone("GMT-11:00"), TimeZone.getTimeZone("GMT-12:00"), TimeZone.getTimeZone("GMT-13:00"), TimeZone.getTimeZone("GMT-14:00")};
        PLUSZONE = new TimeZone[]{TimeZone.getTimeZone("GMT+00:00"), TimeZone.getTimeZone("GMT+01:00"), TimeZone.getTimeZone("GMT+02:00"), TimeZone.getTimeZone("GMT+03:00"), TimeZone.getTimeZone("GMT+04:00"), TimeZone.getTimeZone("GMT+05:00"), TimeZone.getTimeZone("GMT+06:00"), TimeZone.getTimeZone("GMT+07:00"), TimeZone.getTimeZone("GMT+08:00"), TimeZone.getTimeZone("GMT+09:00"), TimeZone.getTimeZone("GMT+10:00"), TimeZone.getTimeZone("GMT+11:00"), TimeZone.getTimeZone("GMT+12:00"), TimeZone.getTimeZone("GMT+13:00"), TimeZone.getTimeZone("GMT+14:00")};
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public GDate(CharSequence charSequence) {
        int i10;
        int i11;
        boolean z4;
        char cCharAt;
        int iTwoDigit;
        int iTwoDigit2;
        int length = charSequence.length();
        while (length > 0 && isSpace(charSequence.charAt(length - 1))) {
            length--;
        }
        int i12 = 0;
        while (i12 < length && isSpace(charSequence.charAt(i12))) {
            i12++;
        }
        int i13 = length - i12;
        if (i13 >= 1 && charSequence.charAt(length - 1) == 'Z') {
            this._bits |= 1;
            length--;
        } else if (i13 >= 6 && charSequence.charAt(length - 3) == ':') {
            char cCharAt2 = charSequence.charAt(length - 6);
            if (cCharAt2 != '+') {
                i10 = cCharAt2 == '-' ? -1 : i10;
            } else {
                i10 = 1;
            }
            int iTwoDigit3 = twoDigit(charSequence, length - 5);
            int iTwoDigit4 = twoDigit(charSequence, length - 2);
            if (iTwoDigit3 > 14) {
                throw new IllegalArgumentException("time zone hour must be two digits between -14 and +14");
            }
            if (iTwoDigit4 > 59) {
                throw new IllegalArgumentException("time zone minute must be two digits between 00 and 59");
            }
            this._bits |= 1;
            this._tzsign = i10;
            this._tzh = iTwoDigit3;
            this._tzm = iTwoDigit4;
            length -= 6;
        }
        if (i12 < length && ((i11 = i12 + 2) >= length || charSequence.charAt(i11) != ':')) {
            if (i12 >= length || charSequence.charAt(i12) != '-') {
                z4 = false;
            } else {
                i12++;
                z4 = true;
            }
            int i14 = -i12;
            int iDigitVal = 0;
            while (true) {
                cCharAt = i12 < length ? charSequence.charAt(i12) : (char) 0;
                if (!isDigit(cCharAt)) {
                    break;
                }
                iDigitVal = (iDigitVal * 10) + digitVal(cCharAt);
                i12++;
            }
            int i15 = i14 + i12;
            if (i15 > 6) {
                throw new IllegalArgumentException("year too long (up to 6 digits)");
            }
            if (i15 >= 4) {
                this._bits |= 2;
                iDigitVal = z4 ? -iDigitVal : iDigitVal;
                this._CY = iDigitVal;
                if (iDigitVal == 0) {
                    throw new IllegalArgumentException("year must not be zero");
                }
            } else if (i15 > 0) {
                throw new IllegalArgumentException("year must be four digits (may pad with zeroes, e.g., 0560)");
            }
            if (cCharAt == '-') {
                int i16 = i12 + 1;
                if (length - i16 < 2 || (iTwoDigit2 = twoDigit(charSequence, i16)) < 1 || iTwoDigit2 > 12) {
                    i12 = i16;
                } else {
                    this._bits |= 4;
                    this._M = iTwoDigit2;
                    i12 += 3;
                }
                if ((i12 < length ? charSequence.charAt(i12) : (char) 0) == '-') {
                    int i17 = i12 + 1;
                    if (length - i17 < 2 || (iTwoDigit = twoDigit(charSequence, i17)) < 1 || iTwoDigit > 31) {
                        i12 = i17;
                    } else {
                        this._bits |= 8;
                        this._D = iTwoDigit;
                        i12 += 3;
                    }
                    if (!hasDay()) {
                        if (hasMonth() && !hasYear()) {
                            if ((i12 < length ? charSequence.charAt(i12) : (char) 0) == '-') {
                                i12++;
                            }
                        }
                        throw new IllegalArgumentException();
                    }
                } else if (!hasMonth()) {
                    throw new IllegalArgumentException();
                }
            } else if (z4 && !hasYear()) {
                throw new IllegalArgumentException();
            }
        }
        if (i12 < length) {
            if (hasYear() || hasMonth() || hasDay()) {
                if (charSequence.charAt(i12) != 'T') {
                    throw new IllegalArgumentException("date and time must be separated by 'T'");
                }
                i12++;
            }
            int i18 = i12 + 8;
            if (length < i18 || charSequence.charAt(i12 + 2) != ':' || charSequence.charAt(i12 + 5) != ':') {
                throw new IllegalArgumentException();
            }
            int iTwoDigit5 = twoDigit(charSequence, i12);
            if (iTwoDigit5 >= 24) {
                throw new IllegalArgumentException("hour must be between 00 and 23");
            }
            int iTwoDigit6 = twoDigit(charSequence, i12 + 3);
            if (iTwoDigit6 >= 60) {
                throw new IllegalArgumentException("minute must be between 00 and 59");
            }
            int iTwoDigit7 = twoDigit(charSequence, i12 + 6);
            if (iTwoDigit7 >= 60) {
                throw new IllegalArgumentException("second must be between 00 and 59");
            }
            BigDecimal bigDecimal = _zero;
            if (i18 < length) {
                if (charSequence.charAt(i18) != '.') {
                    throw new IllegalArgumentException();
                }
                int i19 = i12 + 9;
                if (i19 < length) {
                    while (i19 < length) {
                        if (!isDigit(charSequence.charAt(i19))) {
                            throw new IllegalArgumentException();
                        }
                        i19++;
                    }
                    bigDecimal = new BigDecimal(charSequence.subSequence(i18, length).toString());
                }
            }
            this._bits |= 16;
            this._h = iTwoDigit5;
            this._m = iTwoDigit6;
            this._s = iTwoDigit7;
            this._fs = bigDecimal;
        }
        if (!isValid()) {
            throw new IllegalArgumentException("invalid date");
        }
    }

    private static final int _padFourAppend(char[] cArr, int i10, int i11) {
        if (i11 < 0) {
            cArr[i10] = NameUtil.HYPHEN;
            i11 = -i11;
            i10++;
        }
        if (i11 >= 10000) {
            String string = Integer.toString(i11);
            string.getChars(0, string.length(), cArr, i10);
            return string.length() + i10;
        }
        int i12 = i11 / 100;
        int i13 = i11 - (i12 * 100);
        char[] cArr2 = _tensDigit;
        cArr[i10] = cArr2[i12];
        char[] cArr3 = _onesDigit;
        cArr[i10 + 1] = cArr3[i12];
        cArr[i10 + 2] = cArr2[i13];
        cArr[i10 + 3] = cArr3[i13];
        return i10 + 4;
    }

    private static final int _padTwoAppend(char[] cArr, int i10, int i11) {
        if (!$assertionsDisabled && (i11 < 0 || i11 >= 100)) {
            throw new AssertionError();
        }
        cArr[i10] = _tensDigit[i11];
        cArr[i10 + 1] = _onesDigit[i11];
        return i10 + 2;
    }

    public static /* synthetic */ Class class$(String str) throws Throwable {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            throw C0542c0.l(e);
        }
    }

    public static final int digitVal(char c6) {
        return c6 - '0';
    }

    private void ensureCanonicalString() {
        if (this._canonicalString != null) {
            return;
        }
        boolean z4 = hasTimeZone() && getTimeZoneSign() != 0 && hasTime() && hasDay() == hasMonth() && hasDay() == hasYear();
        if (!z4 && getFraction() != null && getFraction().scale() > 0) {
            z4 = getFraction().unscaledValue().mod(GDateBuilder.TEN).signum() == 0;
        }
        if (!z4) {
            this._canonicalString = toString();
            return;
        }
        GDateBuilder gDateBuilder = new GDateBuilder(this);
        gDateBuilder.normalize();
        this._canonicalString = gDateBuilder.toString();
    }

    public static String formatGDate(GDateSpecification gDateSpecification) {
        int i_padTwoAppend;
        String string;
        int iIndexOf;
        BigDecimal fraction = gDateSpecification.getFraction();
        char[] cArr = new char[(fraction == null ? 0 : fraction.scale()) + 33];
        boolean zHasYear = gDateSpecification.hasYear();
        char c6 = NameUtil.HYPHEN;
        if (zHasYear || gDateSpecification.hasMonth() || gDateSpecification.hasDay()) {
            if (gDateSpecification.hasYear()) {
                i_padTwoAppend = _padFourAppend(cArr, 0, gDateSpecification.getYear());
            } else {
                cArr[0] = NameUtil.HYPHEN;
                i_padTwoAppend = 1;
            }
            if (gDateSpecification.hasMonth() || gDateSpecification.hasDay()) {
                int i10 = i_padTwoAppend + 1;
                cArr[i_padTwoAppend] = NameUtil.HYPHEN;
                i_padTwoAppend = gDateSpecification.hasMonth() ? _padTwoAppend(cArr, i10, gDateSpecification.getMonth()) : i10;
                if (gDateSpecification.hasDay()) {
                    cArr[i_padTwoAppend] = NameUtil.HYPHEN;
                    i_padTwoAppend = _padTwoAppend(cArr, i_padTwoAppend + 1, gDateSpecification.getDay());
                }
            }
            if (gDateSpecification.hasTime()) {
                cArr[i_padTwoAppend] = 'T';
                i_padTwoAppend++;
            }
        } else {
            i_padTwoAppend = 0;
        }
        if (gDateSpecification.hasTime()) {
            int i_padTwoAppend2 = _padTwoAppend(cArr, i_padTwoAppend, gDateSpecification.getHour());
            cArr[i_padTwoAppend2] = NameUtil.COLON;
            int i_padTwoAppend3 = _padTwoAppend(cArr, i_padTwoAppend2 + 1, gDateSpecification.getMinute());
            cArr[i_padTwoAppend3] = NameUtil.COLON;
            i_padTwoAppend = _padTwoAppend(cArr, i_padTwoAppend3 + 1, gDateSpecification.getSecond());
            if (fraction != _zero && (iIndexOf = (string = fraction.toString()).indexOf(46)) >= 0) {
                string.getChars(iIndexOf, string.length(), cArr, i_padTwoAppend);
                i_padTwoAppend += string.length() - iIndexOf;
            }
        }
        if (gDateSpecification.hasTimeZone()) {
            if (gDateSpecification.getTimeZoneSign() == 0) {
                cArr[i_padTwoAppend] = 'Z';
                i_padTwoAppend++;
            } else {
                int i11 = i_padTwoAppend + 1;
                if (gDateSpecification.getTimeZoneSign() > 0) {
                    c6 = '+';
                }
                cArr[i_padTwoAppend] = c6;
                int i_padTwoAppend4 = _padTwoAppend(cArr, i11, gDateSpecification.getTimeZoneHour());
                cArr[i_padTwoAppend4] = NameUtil.COLON;
                i_padTwoAppend = _padTwoAppend(cArr, i_padTwoAppend4 + 1, gDateSpecification.getTimeZoneMinute());
            }
        }
        return new String(cArr, 0, i_padTwoAppend);
    }

    public static final boolean isDigit(char c6) {
        return ((char) (c6 + 65488)) <= '\t';
    }

    public static final boolean isSpace(char c6) {
        return c6 == '\t' || c6 == '\n' || c6 == '\r' || c6 == ' ';
    }

    public static final TimeZone timeZoneForGDate(GDateSpecification gDateSpecification) {
        if (!gDateSpecification.hasTimeZone()) {
            return TimeZone.getDefault();
        }
        if (gDateSpecification.getTimeZoneSign() == 0) {
            return GMTZONE;
        }
        if (gDateSpecification.getTimeZoneMinute() == 0 && gDateSpecification.getTimeZoneHour() <= 14 && gDateSpecification.getTimeZoneHour() >= 0) {
            return gDateSpecification.getTimeZoneSign() < 0 ? MINUSZONE[gDateSpecification.getTimeZoneHour()] : PLUSZONE[gDateSpecification.getTimeZoneHour()];
        }
        char[] cArr = new char[9];
        cArr[0] = 'G';
        cArr[1] = 'M';
        cArr[2] = 'T';
        cArr[3] = gDateSpecification.getTimeZoneSign() < 0 ? NameUtil.HYPHEN : '+';
        _padTwoAppend(cArr, 4, gDateSpecification.getTimeZoneHour());
        cArr[6] = NameUtil.COLON;
        _padTwoAppend(cArr, 7, gDateSpecification.getTimeZoneMinute());
        return TimeZone.getTimeZone(new String(cArr));
    }

    private static final int twoDigit(CharSequence charSequence, int i10) {
        char cCharAt = charSequence.charAt(i10);
        char cCharAt2 = charSequence.charAt(i10 + 1);
        if (!isDigit(cCharAt) || !isDigit(cCharAt2)) {
            return 100;
        }
        return digitVal(cCharAt2) + (digitVal(cCharAt) * 10);
    }

    public GDate add(GDurationSpecification gDurationSpecification) {
        GDateBuilder gDateBuilder = new GDateBuilder(this);
        gDateBuilder.addGDuration(gDurationSpecification);
        return gDateBuilder.toGDate();
    }

    @Override // org.apache.xmlbeans.GDateSpecification
    public String canonicalString() {
        ensureCanonicalString();
        return this._canonicalString;
    }

    @Override // org.apache.xmlbeans.GDateSpecification
    public int compareToGDate(GDateSpecification gDateSpecification) {
        return GDateBuilder.compareGDate(this, gDateSpecification);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GDate)) {
            return false;
        }
        ensureCanonicalString();
        return this._canonicalString.equals(((GDate) obj).canonicalString());
    }

    @Override // org.apache.xmlbeans.GDateSpecification
    public int getBuiltinTypeCode() {
        return GDateBuilder.btcForFlags(this._bits);
    }

    @Override // org.apache.xmlbeans.GDateSpecification
    public XmlCalendar getCalendar() {
        return new XmlCalendar(this);
    }

    @Override // org.apache.xmlbeans.GDateSpecification
    public Date getDate() {
        return GDateBuilder.dateForGDate(this);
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
    public int getJulianDate() {
        return GDateBuilder.julianDateForGDate(this);
    }

    @Override // org.apache.xmlbeans.GDateSpecification
    public int getMillisecond() {
        BigDecimal bigDecimal = this._fs;
        if (bigDecimal == null) {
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
        return this._CY;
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

    public int hashCode() {
        ensureCanonicalString();
        return this._canonicalString.hashCode();
    }

    @Override // org.apache.xmlbeans.GDateSpecification
    public final boolean isImmutable() {
        return true;
    }

    @Override // org.apache.xmlbeans.GDateSpecification
    public boolean isValid() {
        return GDateBuilder.isValidGDate(this);
    }

    public GDate subtract(GDurationSpecification gDurationSpecification) {
        GDateBuilder gDateBuilder = new GDateBuilder(this);
        gDateBuilder.subtractGDuration(gDurationSpecification);
        return gDateBuilder.toGDate();
    }

    @Override // org.apache.xmlbeans.GDateSpecification
    public String toString() {
        if (this._string == null) {
            this._string = formatGDate(this);
        }
        return this._string;
    }

    public GDate(int i10, int i11, int i12, int i13, int i14, int i15, BigDecimal bigDecimal) {
        this._bits = 30;
        this._CY = i10;
        this._M = i11;
        this._D = i12;
        this._h = i13;
        this._m = i14;
        this._s = i15;
        this._fs = bigDecimal == null ? _zero : bigDecimal;
        if (!isValid()) {
            throw new IllegalArgumentException();
        }
    }

    public GDate(int i10, int i11, int i12, int i13, int i14, int i15, BigDecimal bigDecimal, int i16, int i17, int i18) {
        this._bits = 31;
        this._CY = i10;
        this._M = i11;
        this._D = i12;
        this._h = i13;
        this._m = i14;
        this._s = i15;
        this._fs = bigDecimal == null ? _zero : bigDecimal;
        this._tzsign = i16;
        this._tzh = i17;
        this._tzm = i18;
        if (!isValid()) {
            throw new IllegalArgumentException();
        }
    }

    public GDate(Date date) {
        this(new GDateBuilder(date));
    }

    public GDate(Calendar calendar) {
        int i10;
        int i11;
        boolean z4;
        int i12;
        int i13;
        boolean zIsSet = calendar.isSet(1);
        boolean zIsSet2 = calendar.isSet(0);
        boolean zIsSet3 = calendar.isSet(2);
        boolean zIsSet4 = calendar.isSet(5);
        boolean zIsSet5 = calendar.isSet(11);
        boolean zIsSet6 = calendar.isSet(10);
        boolean zIsSet7 = calendar.isSet(9);
        boolean zIsSet8 = calendar.isSet(12);
        boolean zIsSet9 = calendar.isSet(13);
        boolean zIsSet10 = calendar.isSet(14);
        boolean zIsSet11 = calendar.isSet(15);
        boolean zIsSet12 = calendar.isSet(16);
        if (zIsSet) {
            int i14 = calendar.get(1);
            if (zIsSet2 && (calendar instanceof GregorianCalendar) && calendar.get(0) == 0) {
                i14 = -i14;
            }
            this._bits |= 2;
            this._CY = i14;
        }
        if (zIsSet3) {
            this._bits |= 4;
            this._M = calendar.get(2) + 1;
        }
        if (zIsSet4) {
            this._bits |= 8;
            this._D = calendar.get(5);
        }
        BigDecimal bigDecimalValueOf = _zero;
        if (zIsSet5) {
            i11 = calendar.get(11);
            z4 = true;
            i10 = 12;
        } else if (zIsSet6 && zIsSet7) {
            i10 = 12;
            i11 = calendar.get(10) + (calendar.get(9) * 12);
            z4 = true;
        } else {
            i10 = 12;
            i11 = 0;
            z4 = false;
        }
        if (zIsSet8) {
            i12 = calendar.get(i10);
            z4 = true;
        } else {
            i12 = 0;
        }
        if (zIsSet9) {
            i13 = calendar.get(13);
            z4 = true;
        } else {
            i13 = 0;
        }
        if (zIsSet10) {
            bigDecimalValueOf = BigDecimal.valueOf(calendar.get(14), 3);
            z4 = true;
        }
        if (z4) {
            this._bits |= 16;
            this._h = i11;
            this._m = i12;
            this._s = i13;
            this._fs = bigDecimalValueOf;
        }
        if (zIsSet11) {
            int i15 = calendar.get(15);
            i15 = zIsSet12 ? i15 + calendar.get(16) : i15;
            this._bits |= 1;
            if (i15 == 0) {
                this._tzsign = 0;
                this._tzh = 0;
                this._tzm = 0;
                String id2 = calendar.getTimeZone().getID();
                if (id2 == null || id2.length() <= 3) {
                    return;
                }
                char cCharAt = id2.charAt(3);
                if (cCharAt == '+') {
                    this._tzsign = 1;
                    return;
                } else {
                    if (cCharAt != '-') {
                        return;
                    }
                    this._tzsign = -1;
                    return;
                }
            }
            int i16 = i15 < 0 ? -1 : 1;
            this._tzsign = i16;
            int i17 = i15 * i16;
            int i18 = i17 / ae.d;
            this._tzh = i18;
            this._tzm = (i17 - (i18 * ae.d)) / 60000;
        }
    }

    public GDate(GDateSpecification gDateSpecification) {
        if (gDateSpecification.hasTimeZone()) {
            this._bits |= 1;
            this._tzsign = gDateSpecification.getTimeZoneSign();
            this._tzh = gDateSpecification.getTimeZoneHour();
            this._tzm = gDateSpecification.getTimeZoneMinute();
        }
        if (gDateSpecification.hasTime()) {
            this._bits |= 16;
            this._h = gDateSpecification.getHour();
            this._m = gDateSpecification.getMinute();
            this._s = gDateSpecification.getSecond();
            this._fs = gDateSpecification.getFraction();
        }
        if (gDateSpecification.hasDay()) {
            this._bits |= 8;
            this._D = gDateSpecification.getDay();
        }
        if (gDateSpecification.hasMonth()) {
            this._bits |= 4;
            this._M = gDateSpecification.getMonth();
        }
        if (gDateSpecification.hasYear()) {
            this._bits |= 2;
            this._CY = gDateSpecification.getYear();
        }
    }
}
