package org.apache.xmlbeans;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import org.apache.xmlbeans.impl.common.NameUtil;

/* JADX INFO: loaded from: classes7.dex */
public class GDurationBuilder implements GDurationSpecification, Serializable {
    private static final GDate[] _compDate = {new GDate(1696, 9, 1, 0, 0, 0, null, 0, 0, 0), new GDate(1697, 2, 1, 0, 0, 0, null, 0, 0, 0), new GDate(1903, 3, 1, 0, 0, 0, null, 0, 0, 0), new GDate(1903, 7, 1, 0, 0, 0, null, 0, 0, 0)};
    private static final long serialVersionUID = 1;
    private int _CY;
    private int _D;
    private int _M;
    private BigDecimal _fs;
    private int _h;
    private int _m;
    private int _s;
    private int _sign;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public GDurationBuilder() {
        this._sign = 1;
        this._fs = GDate._zero;
    }

    private void _add(GDurationSpecification gDurationSpecification, int i10) {
        this._CY = (gDurationSpecification.getYear() * i10) + this._CY;
        this._M = (gDurationSpecification.getMonth() * i10) + this._M;
        this._D = (gDurationSpecification.getDay() * i10) + this._D;
        this._h = (gDurationSpecification.getHour() * i10) + this._h;
        this._m = (gDurationSpecification.getMinute() * i10) + this._m;
        this._s = (gDurationSpecification.getSecond() * i10) + this._s;
        if (gDurationSpecification.getFraction().signum() == 0) {
            return;
        }
        if (this._fs.signum() == 0 && i10 == 1) {
            this._fs = gDurationSpecification.getFraction();
        } else {
            this._fs = i10 > 0 ? this._fs.add(gDurationSpecification.getFraction()) : this._fs.subtract(gDurationSpecification.getFraction());
        }
    }

    private static final long _fQuotient(long j10, int i10) {
        if ((j10 < 0) == (i10 < 0)) {
            return j10 / ((long) i10);
        }
        long j11 = i10;
        return -(((j11 - j10) - 1) / j11);
    }

    private int _getTotalSignSlowly() {
        GDate[] gDateArr;
        GDateBuilder gDateBuilder = new GDateBuilder();
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (true) {
            gDateArr = _compDate;
            if (i10 >= gDateArr.length) {
                break;
            }
            gDateBuilder.setGDate(gDateArr[i10]);
            gDateBuilder.addGDuration(this);
            int iCompareToGDate = gDateBuilder.compareToGDate(gDateArr[i10]);
            if (iCompareToGDate == -1) {
                i12++;
            } else if (iCompareToGDate == 0) {
                i13++;
            } else if (iCompareToGDate == 1) {
                i11++;
            }
            i10++;
        }
        if (i11 == gDateArr.length) {
            return 1;
        }
        if (i12 == gDateArr.length) {
            return -1;
        }
        return i13 == gDateArr.length ? 0 : 2;
    }

    private static final int _mod(long j10, int i10, long j11) {
        return (int) (j10 - (j11 * ((long) i10)));
    }

    private void _normalizeImpl(boolean z4) {
        long jIntValue;
        int i10;
        BigDecimal bigDecimal;
        int i11;
        int i12;
        int i13;
        int i14 = this._M;
        if (i14 < 0 || i14 > 11) {
            long j10 = i14;
            long j_fQuotient = _fQuotient(j10, 12);
            this._M = _mod(j10, 12, j_fQuotient);
            this._CY = (int) (((long) this._CY) + j_fQuotient);
        }
        BigDecimal bigDecimal2 = this._fs;
        if (bigDecimal2 == null || (bigDecimal2.signum() >= 0 && this._fs.compareTo(GDate._one) < 0)) {
            jIntValue = 0;
        } else {
            BigDecimal scale = this._fs.setScale(0, 3);
            this._fs = this._fs.subtract(scale);
            jIntValue = scale.intValue();
        }
        if (jIntValue != 0 || (i11 = this._s) < 0 || i11 > 59 || (i12 = this._m) < 0 || i12 > 50 || (i13 = this._h) < 0 || i13 > 23) {
            long j11 = ((long) this._s) + jIntValue;
            long j_fQuotient2 = _fQuotient(j11, 60);
            this._s = _mod(j11, 60, j_fQuotient2);
            long j12 = ((long) this._m) + j_fQuotient2;
            long j_fQuotient3 = _fQuotient(j12, 60);
            this._m = _mod(j12, 60, j_fQuotient3);
            long j13 = ((long) this._h) + j_fQuotient3;
            long j_fQuotient4 = _fQuotient(j13, 24);
            this._h = _mod(j13, 24, j_fQuotient4);
            this._D = (int) (((long) this._D) + j_fQuotient4);
        }
        if (this._CY == 0 && this._M == 0 && this._D == 0 && this._h == 0 && this._m == 0 && this._s == 0 && ((bigDecimal = this._fs) == null || bigDecimal.signum() == 0)) {
            this._sign = 1;
        }
        if (z4) {
            int i15 = this._D;
            if (i15 < 0 || this._CY < 0) {
                int i_getTotalSignSlowly = (i15 > 0 || ((i10 = this._CY) >= 0 && !(i10 == 0 && this._M == 0))) ? _getTotalSignSlowly() : -this._sign;
                if (i_getTotalSignSlowly == 2) {
                    i_getTotalSignSlowly = this._CY < 0 ? -this._sign : this._sign;
                }
                int i16 = i_getTotalSignSlowly != 0 ? i_getTotalSignSlowly : 1;
                if (i16 != this._sign) {
                    this._sign = i16;
                    this._CY = -this._CY;
                    this._M = -this._M;
                    this._D = -this._D;
                    this._h = -this._h;
                    this._m = -this._m;
                    this._s = -this._s;
                    BigDecimal bigDecimal3 = this._fs;
                    if (bigDecimal3 != null) {
                        this._fs = bigDecimal3.negate();
                    }
                }
                _normalizeImpl(false);
            }
        }
    }

    public static int compareDurations(GDurationSpecification gDurationSpecification, GDurationSpecification gDurationSpecification2) {
        if (gDurationSpecification.getFraction().signum() == 0 && gDurationSpecification2.getFraction().signum() == 0) {
            int sign = gDurationSpecification.getSign();
            int sign2 = gDurationSpecification2.getSign();
            long j10 = sign;
            long year = ((((long) gDurationSpecification.getYear()) * 12) + ((long) gDurationSpecification.getMonth())) * j10;
            long j11 = sign2;
            long year2 = ((((long) gDurationSpecification2.getYear()) * 12) + ((long) gDurationSpecification2.getMonth())) * j11;
            long day = ((((((((long) gDurationSpecification.getDay()) * 24) + ((long) gDurationSpecification.getHour())) * 60) + ((long) gDurationSpecification.getMinute())) * 60) + ((long) gDurationSpecification.getSecond())) * j10;
            long day2 = ((((((((long) gDurationSpecification2.getDay()) * 24) + ((long) gDurationSpecification2.getHour())) * 60) + ((long) gDurationSpecification2.getMinute())) * 60) + ((long) gDurationSpecification2.getSecond())) * j11;
            if (year == year2) {
                if (day == day2) {
                    return 0;
                }
                if (day < day2) {
                    return -1;
                }
                if (day > day2) {
                    return 1;
                }
            }
            if (year < year2 && day - day2 < 2419200) {
                return -1;
            }
            if (year > year2 && day2 - day < 2419200) {
                return 1;
            }
        }
        GDurationBuilder gDurationBuilder = new GDurationBuilder(gDurationSpecification);
        gDurationBuilder.subtractGDuration(gDurationSpecification2);
        return gDurationBuilder._getTotalSignSlowly();
    }

    public static String formatDuration(GDurationSpecification gDurationSpecification) {
        StringBuffer stringBuffer = new StringBuffer(30);
        if (gDurationSpecification.getSign() < 0) {
            stringBuffer.append(NameUtil.HYPHEN);
        }
        stringBuffer.append('P');
        if (gDurationSpecification.getYear() != 0) {
            stringBuffer.append(gDurationSpecification.getYear());
            stringBuffer.append('Y');
        }
        if (gDurationSpecification.getMonth() != 0) {
            stringBuffer.append(gDurationSpecification.getMonth());
            stringBuffer.append('M');
        }
        if (gDurationSpecification.getDay() != 0) {
            stringBuffer.append(gDurationSpecification.getDay());
            stringBuffer.append('D');
        }
        if (gDurationSpecification.getHour() != 0 || gDurationSpecification.getMinute() != 0 || gDurationSpecification.getSecond() != 0 || gDurationSpecification.getFraction().signum() != 0) {
            stringBuffer.append('T');
        }
        if (gDurationSpecification.getHour() != 0) {
            stringBuffer.append(gDurationSpecification.getHour());
            stringBuffer.append('H');
        }
        if (gDurationSpecification.getMinute() != 0) {
            stringBuffer.append(gDurationSpecification.getMinute());
            stringBuffer.append('M');
        }
        if (gDurationSpecification.getFraction().signum() != 0) {
            BigDecimal fraction = gDurationSpecification.getFraction();
            if (gDurationSpecification.getSecond() != 0) {
                fraction = fraction.add(BigDecimal.valueOf(gDurationSpecification.getSecond()));
            }
            stringBuffer.append(stripTrailingZeros(toPlainString(fraction)));
            stringBuffer.append('S');
        } else if (gDurationSpecification.getSecond() != 0) {
            stringBuffer.append(gDurationSpecification.getSecond());
            stringBuffer.append('S');
        } else if (stringBuffer.length() <= 2) {
            stringBuffer.append("T0S");
        }
        return stringBuffer.toString();
    }

    public static boolean isValidDuration(GDurationSpecification gDurationSpecification) {
        return (gDurationSpecification.getSign() == 1 || gDurationSpecification.getSign() == -1) && gDurationSpecification.getYear() >= 0 && gDurationSpecification.getMonth() >= 0 && gDurationSpecification.getDay() >= 0 && gDurationSpecification.getHour() >= 0 && gDurationSpecification.getMinute() >= 0 && gDurationSpecification.getSecond() >= 0 && gDurationSpecification.getFraction().signum() >= 0;
    }

    public static String stripTrailingZeros(String str) {
        int length = str.length() - 1;
        int i10 = length;
        while (length >= 0 && str.charAt(length) == '0') {
            length--;
            i10--;
        }
        while (length >= 0 && str.charAt(length) != 'E') {
            if (str.charAt(length) == '.') {
                return str.substring(0, i10 + 1);
            }
            length--;
        }
        return str;
    }

    public static String toPlainString(BigDecimal bigDecimal) {
        BigInteger bigIntegerUnscaledValue = bigDecimal.unscaledValue();
        int iScale = bigDecimal.scale();
        String string = bigIntegerUnscaledValue.toString();
        if (iScale == 0) {
            return string;
        }
        int i10 = string.charAt(0) == '-' ? 1 : 0;
        int length = (string.length() - iScale) - i10;
        StringBuffer stringBuffer = new StringBuffer(string.length() + 2 + (length <= 0 ? (-length) + 1 : 0));
        if (length <= 0) {
            if (i10 != 0) {
                stringBuffer.append(NameUtil.HYPHEN);
            }
            stringBuffer.append("0.");
            while (length < 0) {
                stringBuffer.append('0');
                length++;
            }
            stringBuffer.append(string.substring(i10));
        } else if (length < string.length()) {
            stringBuffer.append(string);
            stringBuffer.insert(length + i10, NameUtil.PERIOD);
        } else {
            stringBuffer.append(string);
            if (!bigIntegerUnscaledValue.equals(BigInteger.ZERO)) {
                for (int length2 = string.length(); length2 < length; length2++) {
                    stringBuffer.append('0');
                }
            }
        }
        return stringBuffer.toString();
    }

    public void addGDuration(GDurationSpecification gDurationSpecification) {
        _add(gDurationSpecification, gDurationSpecification.getSign() * this._sign);
    }

    public Object clone() {
        return new GDurationBuilder(this);
    }

    @Override // org.apache.xmlbeans.GDurationSpecification
    public final int compareToGDuration(GDurationSpecification gDurationSpecification) {
        return compareDurations(this, gDurationSpecification);
    }

    @Override // org.apache.xmlbeans.GDurationSpecification
    public final int getDay() {
        return this._D;
    }

    @Override // org.apache.xmlbeans.GDurationSpecification
    public BigDecimal getFraction() {
        return this._fs;
    }

    @Override // org.apache.xmlbeans.GDurationSpecification
    public final int getHour() {
        return this._h;
    }

    @Override // org.apache.xmlbeans.GDurationSpecification
    public final int getMinute() {
        return this._m;
    }

    @Override // org.apache.xmlbeans.GDurationSpecification
    public final int getMonth() {
        return this._M;
    }

    @Override // org.apache.xmlbeans.GDurationSpecification
    public final int getSecond() {
        return this._s;
    }

    @Override // org.apache.xmlbeans.GDurationSpecification
    public final int getSign() {
        return this._sign;
    }

    @Override // org.apache.xmlbeans.GDurationSpecification
    public final int getYear() {
        return this._CY;
    }

    @Override // org.apache.xmlbeans.GDurationSpecification
    public final boolean isImmutable() {
        return true;
    }

    @Override // org.apache.xmlbeans.GDurationSpecification
    public boolean isValid() {
        return isValidDuration(this);
    }

    public void normalize() {
        _normalizeImpl(true);
    }

    public void setDay(int i10) {
        this._D = i10;
    }

    public void setFraction(BigDecimal bigDecimal) {
        if (bigDecimal == null) {
            bigDecimal = GDate._zero;
        }
        this._fs = bigDecimal;
    }

    public void setHour(int i10) {
        this._h = i10;
    }

    public void setMinute(int i10) {
        this._m = i10;
    }

    public void setMonth(int i10) {
        this._M = i10;
    }

    public void setSecond(int i10) {
        this._s = i10;
    }

    public final void setSign(int i10) {
        if (i10 != 1 && i10 != -1) {
            throw new IllegalArgumentException();
        }
        this._sign = i10;
    }

    public void setYear(int i10) {
        this._CY = i10;
    }

    public void subtractGDuration(GDurationSpecification gDurationSpecification) {
        _add(gDurationSpecification, gDurationSpecification.getSign() * (-this._sign));
    }

    public GDuration toGDuration() {
        return new GDuration(this);
    }

    public String toString() {
        return formatDuration(this);
    }

    public GDurationBuilder(String str) {
        this(new GDuration(str));
    }

    public GDurationBuilder(int i10, int i11, int i12, int i13, int i14, int i15, int i16, BigDecimal bigDecimal) {
        if (i10 != 1 && i10 != -1) {
            throw new IllegalArgumentException();
        }
        this._sign = i10;
        this._CY = i11;
        this._M = i12;
        this._D = i13;
        this._h = i14;
        this._m = i15;
        this._s = i16;
        this._fs = bigDecimal == null ? GDate._zero : bigDecimal;
    }

    public GDurationBuilder(GDurationSpecification gDurationSpecification) {
        this._sign = gDurationSpecification.getSign();
        this._CY = gDurationSpecification.getYear();
        this._M = gDurationSpecification.getMonth();
        this._D = gDurationSpecification.getDay();
        this._h = gDurationSpecification.getHour();
        this._m = gDurationSpecification.getMinute();
        this._s = gDurationSpecification.getSecond();
        this._fs = gDurationSpecification.getFraction();
    }
}
