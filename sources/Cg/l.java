package Cg;

import A3.C0671c2;
import com.google.android.exoplayer2.C;

/* JADX INFO: loaded from: classes6.dex */
public class l extends k {
    /* JADX WARN: Removed duplicated region for block: B:102:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean D(String str) {
        boolean z4;
        int i10;
        boolean z7;
        int i11;
        boolean z10;
        int length = str.length() - 1;
        int i12 = 0;
        while (i12 <= length && str.charAt(i12) <= ' ') {
            i12++;
        }
        if (i12 > length) {
            return false;
        }
        while (length > i12 && str.charAt(length) <= ' ') {
            length--;
        }
        if (str.charAt(i12) == '+' || str.charAt(i12) == '-') {
            i12++;
        }
        if (i12 > length) {
            return false;
        }
        if (str.charAt(i12) != '0') {
            z4 = false;
        } else {
            int i13 = i12 + 1;
            if (i13 > length) {
                return true;
            }
            if ((str.charAt(i13) | ' ') == 120) {
                int i14 = i12 + 2;
                int i15 = i14;
                while (i15 <= length) {
                    if (((str.charAt(i15) - '0') & 65535) >= 10 && (((r15 | ' ') - 97) & 65535) >= 6) {
                        break;
                    }
                    i15++;
                }
                boolean z11 = i14 != i15;
                if (i15 <= length) {
                    if (str.charAt(i15) == '.') {
                        int i16 = i15 + 1;
                        i11 = i16;
                        while (i11 <= length) {
                            if (((str.charAt(i11) - '0') & 65535) >= 10 && (((r15 | ' ') - 97) & 65535) >= 6) {
                                break;
                            }
                            i11++;
                        }
                        if (i16 != i11) {
                            z10 = true;
                        }
                        i12 = (!z11 || z10) ? i11 : -1;
                        if (i12 != -1 || i12 > length) {
                            return false;
                        }
                        z4 = true;
                    } else {
                        i11 = i15;
                    }
                    z10 = false;
                    if (z11) {
                    }
                    if (i12 != -1) {
                    }
                    return false;
                }
            }
        }
        if (!z4) {
            int i17 = i12;
            while (i17 <= length && ((str.charAt(i17) - '0') & 65535) < 10) {
                i17++;
            }
            boolean z12 = i12 != i17;
            if (i17 > length) {
                i12 = i17;
            } else {
                if (str.charAt(i17) == '.') {
                    int i18 = i17 + 1;
                    i10 = i18;
                    while (i10 <= length && ((str.charAt(i10) - '0') & 65535) < 10) {
                        i10++;
                    }
                    if (i18 != i10) {
                        z7 = true;
                    }
                    if (!z12 || z7) {
                        i12 = i10;
                    } else {
                        String str2 = length == i10 + 2 ? "NaN" : length == i10 + 7 ? "Infinity" : null;
                        i12 = (str2 != null && p.U(i10, str, str2, false) == i10) ? length + 1 : -1;
                    }
                } else {
                    i10 = i17;
                }
                z7 = false;
                if (z12) {
                    i12 = i10;
                }
            }
            if (i12 == -1) {
                return false;
            }
            if (i12 > length) {
                return true;
            }
        }
        int i19 = i12 + 1;
        int iCharAt = str.charAt(i12) | ' ';
        if (iCharAt != (z4 ? 112 : 101)) {
            return !z4 && (iCharAt == 102 || iCharAt == 100) && i19 > length;
        }
        if (i19 > length) {
            return false;
        }
        if ((str.charAt(i19) == '+' || str.charAt(i19) == '-') && (i19 = i12 + 2) > length) {
            return false;
        }
        while (i19 <= length && ((str.charAt(i19) - '0') & 65535) < 10) {
            i19++;
        }
        if (i19 > length) {
            return true;
        }
        if (i19 != length) {
            return false;
        }
        int iCharAt2 = str.charAt(i19) | ' ';
        return iCharAt2 == 102 || iCharAt2 == 100;
    }

    public static Integer E(String str) {
        boolean z4;
        int i10;
        int i11;
        kotlin.jvm.internal.l.f(str, "<this>");
        C0671c2.d(10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i12 = 0;
        char cCharAt = str.charAt(0);
        int i13 = -2147483647;
        if (kotlin.jvm.internal.l.h(cCharAt, 48) < 0) {
            i10 = 1;
            if (length == 1) {
                return null;
            }
            if (cCharAt == '+') {
                z4 = false;
            } else {
                if (cCharAt != '-') {
                    return null;
                }
                i13 = Integer.MIN_VALUE;
                z4 = true;
            }
        } else {
            z4 = false;
            i10 = 0;
        }
        int i14 = -59652323;
        while (i10 < length) {
            int iDigit = Character.digit((int) str.charAt(i10), 10);
            if (iDigit < 0) {
                return null;
            }
            if ((i12 < i14 && (i14 != -59652323 || i12 < (i14 = i13 / 10))) || (i11 = i12 * 10) < i13 + iDigit) {
                return null;
            }
            i12 = i11 - iDigit;
            i10++;
        }
        return z4 ? Integer.valueOf(i12) : Integer.valueOf(-i12);
    }

    public static Long F(String str) {
        boolean z4;
        kotlin.jvm.internal.l.f(str, "<this>");
        C0671c2.d(10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i10 = 0;
        char cCharAt = str.charAt(0);
        int iH = kotlin.jvm.internal.l.h(cCharAt, 48);
        long j10 = C.TIME_UNSET;
        if (iH < 0) {
            z4 = true;
            if (length == 1) {
                return null;
            }
            if (cCharAt == '+') {
                z4 = false;
                i10 = 1;
            } else {
                if (cCharAt != '-') {
                    return null;
                }
                j10 = Long.MIN_VALUE;
                i10 = 1;
            }
        } else {
            z4 = false;
        }
        long j11 = -256204778801521550L;
        long j12 = 0;
        long j13 = -256204778801521550L;
        while (i10 < length) {
            int iDigit = Character.digit((int) str.charAt(i10), 10);
            if (iDigit < 0) {
                return null;
            }
            if (j12 < j13) {
                if (j13 != j11) {
                    return null;
                }
                j13 = j10 / ((long) 10);
                if (j12 < j13) {
                    return null;
                }
            }
            long j14 = j12 * ((long) 10);
            long j15 = iDigit;
            if (j14 < j10 + j15) {
                return null;
            }
            j12 = j14 - j15;
            i10++;
            j11 = -256204778801521550L;
        }
        return z4 ? Long.valueOf(j12) : Long.valueOf(-j12);
    }
}
