package C6;

import A.C0542c0;
import A3.C0671c2;
import com.google.android.exoplayer2.audio.AacUtil;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes2.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f1686a = String.valueOf(Long.MIN_VALUE).substring(1);
    public static final String b = String.valueOf(Long.MAX_VALUE);

    /* JADX WARN: Removed duplicated region for block: B:16:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int a(String str) {
        String strTrim;
        int length;
        int i10;
        if (str == null || (length = (strTrim = str.trim()).length()) == 0) {
            return 0;
        }
        char cCharAt = strTrim.charAt(0);
        try {
            if (cCharAt != '+') {
                if (cCharAt == '-') {
                    i10 = 1;
                }
                while (i10 < length) {
                    char cCharAt2 = strTrim.charAt(i10);
                    if (cCharAt2 > '9' || cCharAt2 < '0') {
                        try {
                            return (int) d(strTrim, true);
                        } catch (NumberFormatException unused) {
                            return 0;
                        }
                    }
                    i10++;
                }
                return Integer.parseInt(strTrim);
            }
            strTrim = strTrim.substring(1);
            length = strTrim.length();
            return Integer.parseInt(strTrim);
        } catch (NumberFormatException unused2) {
            return 0;
        }
        i10 = 0;
        while (i10 < length) {
        }
    }

    public static long b(String str) {
        String strTrim;
        int length;
        if (str == null || (length = (strTrim = str.trim()).length()) == 0) {
            return 0L;
        }
        int i10 = 0;
        char cCharAt = strTrim.charAt(0);
        if (cCharAt == '+') {
            strTrim = strTrim.substring(1);
            length = strTrim.length();
        } else if (cCharAt == '-') {
            i10 = 1;
        }
        while (i10 < length) {
            char cCharAt2 = strTrim.charAt(i10);
            if (cCharAt2 > '9' || cCharAt2 < '0') {
                try {
                    return (long) d(strTrim, true);
                } catch (NumberFormatException unused) {
                    return 0L;
                }
            }
            i10++;
        }
        try {
            return Long.parseLong(strTrim);
        } catch (NumberFormatException unused2) {
            return 0L;
        }
    }

    public static BigInteger c(String str) throws NumberFormatException {
        return str.length() > 1250 ? C0671c2.u(str).toBigInteger() : new BigInteger(str);
    }

    public static double d(String str, boolean z4) throws NumberFormatException {
        if (!z4) {
            return Double.parseDouble(str);
        }
        long jD = new D6.b().d(str.length(), str);
        if (jD != -1) {
            return Double.longBitsToDouble(jD);
        }
        throw new NumberFormatException("Illegal input");
    }

    public static float e(String str, boolean z4) throws NumberFormatException {
        if (!z4) {
            return Float.parseFloat(str);
        }
        long jD = new D6.e().d(str.length(), str);
        if (jD != -1) {
            return Float.intBitsToFloat((int) jD);
        }
        throw new NumberFormatException("Illegal input");
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x0072, code lost:
    
        return java.lang.Integer.parseInt(r10);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int f(String str) {
        char cCharAt = str.charAt(0);
        int length = str.length();
        int i10 = 1;
        boolean z4 = cCharAt == '-';
        if (z4) {
            if (length == 1 || length > 10) {
                return Integer.parseInt(str);
            }
            cCharAt = str.charAt(1);
            i10 = 2;
        } else if (length > 9) {
            return Integer.parseInt(str);
        }
        if (cCharAt > '9' || cCharAt < '0') {
            return Integer.parseInt(str);
        }
        int i11 = cCharAt - '0';
        if (i10 < length) {
            int i12 = i10 + 1;
            char cCharAt2 = str.charAt(i10);
            if (cCharAt2 > '9' || cCharAt2 < '0') {
                return Integer.parseInt(str);
            }
            i11 = (i11 * 10) + (cCharAt2 - '0');
            if (i12 < length) {
                int i13 = i10 + 2;
                char cCharAt3 = str.charAt(i12);
                if (cCharAt3 > '9' || cCharAt3 < '0') {
                    return Integer.parseInt(str);
                }
                i11 = (i11 * 10) + (cCharAt3 - '0');
                if (i13 < length) {
                    while (true) {
                        int i14 = i13 + 1;
                        char cCharAt4 = str.charAt(i13);
                        if (cCharAt4 > '9' || cCharAt4 < '0') {
                            break;
                        }
                        i11 = (i11 * 10) + (cCharAt4 - '0');
                        if (i14 >= length) {
                            break;
                        }
                        i13 = i14;
                    }
                }
            }
        }
        return z4 ? -i11 : i11;
    }

    public static int g(char[] cArr, int i10, int i11) {
        if (i11 > 0 && cArr[i10] == '+') {
            i10++;
            i11--;
        }
        int iE = cArr[(i10 + i11) - 1] - '0';
        switch (i11) {
            case 9:
                iE = C0542c0.e(cArr[i10], 48, 100000000, iE);
                i10++;
            case 8:
                iE = C0542c0.e(cArr[i10], 48, 10000000, iE);
                i10++;
            case 7:
                iE = C0542c0.e(cArr[i10], 48, 1000000, iE);
                i10++;
            case 6:
                iE = C0542c0.e(cArr[i10], 48, AacUtil.AAC_LC_MAX_RATE_BYTES_PER_SECOND, iE);
                i10++;
            case 5:
                iE = C0542c0.e(cArr[i10], 48, 10000, iE);
                i10++;
            case 4:
                iE = C0542c0.e(cArr[i10], 48, 1000, iE);
                i10++;
            case 3:
                iE = C0542c0.e(cArr[i10], 48, 100, iE);
                i10++;
            case 2:
                return C0542c0.e(cArr[i10], 48, 10, iE);
            default:
                return iE;
        }
    }

    public static long h(String str) {
        return str.length() <= 9 ? f(str) : Long.parseLong(str);
    }

    public static long i(char[] cArr, int i10, int i11) {
        int i12 = i11 - 9;
        return (((long) g(cArr, i10, i12)) * 1000000000) + ((long) g(cArr, i10 + i12, 9));
    }
}
