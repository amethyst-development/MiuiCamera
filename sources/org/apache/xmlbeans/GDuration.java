package org.apache.xmlbeans;

import java.io.Serializable;
import java.math.BigDecimal;
import org.apache.xmlbeans.impl.common.NameUtil;

/* JADX INFO: loaded from: classes7.dex */
public final class GDuration implements GDurationSpecification, Serializable {
    private static final int SEEN_DAY = 3;
    private static final int SEEN_HOUR = 4;
    private static final int SEEN_MINUTE = 5;
    private static final int SEEN_MONTH = 2;
    private static final int SEEN_NOTHING = 0;
    private static final int SEEN_SECOND = 6;
    private static final int SEEN_YEAR = 1;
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
    public GDuration() {
        this._sign = 1;
        this._fs = GDate._zero;
    }

    private GDuration _add(GDurationSpecification gDurationSpecification, int i10) {
        GDuration gDuration = new GDuration(this);
        gDuration._CY = (gDurationSpecification.getYear() * i10) + gDuration._CY;
        gDuration._M = (gDurationSpecification.getMonth() * i10) + gDuration._M;
        gDuration._D = (gDurationSpecification.getDay() * i10) + gDuration._D;
        gDuration._h = (gDurationSpecification.getHour() * i10) + gDuration._h;
        gDuration._m = (gDurationSpecification.getMinute() * i10) + gDuration._m;
        gDuration._s = (gDurationSpecification.getSecond() * i10) + gDuration._s;
        if (gDurationSpecification.getFraction().signum() == 0) {
            return gDuration;
        }
        if (gDuration._fs.signum() == 0 && i10 == 1) {
            gDuration._fs = gDurationSpecification.getFraction();
        } else {
            BigDecimal bigDecimal = gDuration._fs;
            BigDecimal fraction = gDurationSpecification.getFraction();
            gDuration._fs = i10 > 0 ? bigDecimal.add(fraction) : bigDecimal.subtract(fraction);
        }
        return gDuration;
    }

    public GDuration add(GDurationSpecification gDurationSpecification) {
        return _add(gDurationSpecification, gDurationSpecification.getSign() * this._sign);
    }

    public Object clone() {
        return new GDuration(this);
    }

    @Override // org.apache.xmlbeans.GDurationSpecification
    public final int compareToGDuration(GDurationSpecification gDurationSpecification) {
        return GDurationBuilder.compareDurations(this, gDurationSpecification);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GDuration)) {
            return false;
        }
        GDuration gDuration = (GDuration) obj;
        return this._sign == gDuration.getSign() && this._CY == gDuration.getYear() && this._M == gDuration.getMonth() && this._D == gDuration.getDay() && this._h == gDuration.getHour() && this._m == gDuration.getMinute() && this._s == gDuration.getSecond() && this._fs.equals(gDuration.getFraction());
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

    public int hashCode() {
        return (this._sign * 11917049) + (this._CY * 32140807) + (this._M * 2678407) + (this._D * 86407) + (this._h * 3607) + (this._m * 67) + this._s;
    }

    @Override // org.apache.xmlbeans.GDurationSpecification
    public final boolean isImmutable() {
        return true;
    }

    @Override // org.apache.xmlbeans.GDurationSpecification
    public boolean isValid() {
        return GDurationBuilder.isValidDuration(this);
    }

    public GDuration subtract(GDurationSpecification gDurationSpecification) {
        return _add(gDurationSpecification, gDurationSpecification.getSign() * (-this._sign));
    }

    public String toString() {
        return GDurationBuilder.formatDuration(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x013a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0129  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public GDuration(CharSequence charSequence) {
        boolean z4;
        char cCharAt;
        int length = charSequence.length();
        while (length > 0 && GDate.isSpace(charSequence.charAt(length - 1))) {
            length--;
        }
        int i10 = 0;
        while (i10 < length && GDate.isSpace(charSequence.charAt(i10))) {
            i10++;
        }
        this._sign = 1;
        char c6 = NameUtil.HYPHEN;
        if (i10 < length && charSequence.charAt(i10) == '-') {
            this._sign = -1;
            i10++;
        }
        if (i10 < length && charSequence.charAt(i10) == 'P') {
            int i11 = i10 + 1;
            this._fs = GDate._zero;
            boolean z7 = false;
            char c10 = 0;
            while (i11 < length) {
                char cCharAt2 = charSequence.charAt(i11);
                if (cCharAt2 == 'T') {
                    if (z7) {
                        throw new IllegalArgumentException("duration must have no more than one T'");
                    }
                    if (c10 > 3) {
                        throw new IllegalArgumentException("T in duration must precede time fields");
                    }
                    i11++;
                    if (i11 < length) {
                        cCharAt2 = charSequence.charAt(i11);
                        z7 = true;
                        c10 = 3;
                    } else {
                        throw new IllegalArgumentException("illegal duration");
                    }
                }
                if (cCharAt2 != c6) {
                    z4 = false;
                } else if (i11 != length) {
                    i11++;
                    cCharAt2 = charSequence.charAt(i11);
                    z4 = true;
                } else {
                    throw new IllegalArgumentException("illegal duration");
                }
                if (GDate.isDigit(cCharAt2)) {
                    int iDigitVal = GDate.digitVal(cCharAt2);
                    while (true) {
                        i11++;
                        cCharAt = i11 < length ? charSequence.charAt(i11) : (char) 0;
                        if (!GDate.isDigit(cCharAt)) {
                            break;
                        } else {
                            iDigitVal = (iDigitVal * 10) + GDate.digitVal(cCharAt);
                        }
                    }
                    if (cCharAt == '.') {
                        int i12 = i11;
                        do {
                            i12++;
                            if (i12 >= length) {
                                break;
                            } else {
                                cCharAt = charSequence.charAt(i12);
                            }
                        } while (GDate.isDigit(cCharAt));
                        this._fs = new BigDecimal(charSequence.subSequence(i11, i12).toString());
                        if (i12 >= length || cCharAt != 'S') {
                            throw new IllegalArgumentException("illegal duration");
                        }
                        i11 = i12;
                    }
                    iDigitVal = z4 ? -iDigitVal : iDigitVal;
                    if (c10 != 0) {
                        if (c10 != 1) {
                            if (c10 != 2) {
                                if (c10 != 3) {
                                    if (c10 != 4) {
                                        if (c10 == 5) {
                                        }
                                        throw new IllegalArgumentException("duration must specify Y M D T H M S in order");
                                    }
                                    if (cCharAt == 'S') {
                                        throw new IllegalArgumentException("duration must specify Y M D T H M S in order");
                                    }
                                    if (z7) {
                                        this._s = iDigitVal;
                                        c10 = 6;
                                        i11++;
                                        c6 = NameUtil.HYPHEN;
                                    } else {
                                        throw new IllegalArgumentException("time in duration must follow T");
                                    }
                                }
                                if (cCharAt != 'M') {
                                    if (z7) {
                                        this._m = iDigitVal;
                                        c10 = 5;
                                    } else {
                                        throw new IllegalArgumentException("time in duration must follow T");
                                    }
                                } else if (cCharAt == 'S') {
                                }
                                i11++;
                                c6 = NameUtil.HYPHEN;
                            }
                            if (cCharAt != 'H') {
                                if (z7) {
                                    this._h = iDigitVal;
                                    c10 = 4;
                                } else {
                                    throw new IllegalArgumentException("time in duration must follow T");
                                }
                            } else if (cCharAt != 'M') {
                            }
                            i11++;
                            c6 = NameUtil.HYPHEN;
                        }
                        if (cCharAt != 'D') {
                            this._D = iDigitVal;
                            c10 = 3;
                        } else if (cCharAt != 'H') {
                        }
                        i11++;
                        c6 = NameUtil.HYPHEN;
                    } else {
                        if (cCharAt == 'Y') {
                            this._CY = iDigitVal;
                            c10 = 1;
                        }
                        i11++;
                        c6 = NameUtil.HYPHEN;
                    }
                    if (cCharAt == 'M') {
                        this._M = iDigitVal;
                        c10 = 2;
                    } else if (cCharAt != 'D') {
                    }
                    i11++;
                    c6 = NameUtil.HYPHEN;
                } else {
                    throw new IllegalArgumentException("illegal duration");
                }
            }
            return;
        }
        throw new IllegalArgumentException("duration must begin with P");
    }

    public GDuration(int i10, int i11, int i12, int i13, int i14, int i15, int i16, BigDecimal bigDecimal) {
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

    public GDuration(GDurationSpecification gDurationSpecification) {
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
