package D6;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f1871a = new byte[128];

    static {
        char c6 = 0;
        while (true) {
            byte[] bArr = f1871a;
            if (c6 >= bArr.length) {
                break;
            }
            bArr[c6] = -1;
            c6 = (char) (c6 + 1);
        }
        for (char c10 = '0'; c10 <= '9'; c10 = (char) (c10 + 1)) {
            f1871a[c10] = (byte) (c10 - '0');
        }
        for (char c11 = 'A'; c11 <= 'F'; c11 = (char) (c11 + 1)) {
            f1871a[c11] = (byte) (c11 - '7');
        }
        for (char c12 = 'a'; c12 <= 'f'; c12 = (char) (c12 + 1)) {
            f1871a[c12] = (byte) (c12 - 'W');
        }
        for (char c13 = '.'; c13 <= '.'; c13 = (char) (c13 + 1)) {
            f1871a[c13] = -4;
        }
    }

    public static boolean a(char c6) {
        return '0' <= c6 && c6 <= '9';
    }

    public static int f(int i10, int i11, String str) {
        while (i10 < i11 && str.charAt(i10) <= ' ') {
            i10++;
        }
        return i10;
    }

    public abstract long b();

    public abstract long c();

    public final long d(int i10, String str) {
        int iF;
        boolean z4;
        int i11;
        int i12;
        int i13;
        boolean z7;
        int i14;
        char cCharAt;
        long j10;
        boolean z10;
        int i15;
        char c6;
        int i16;
        byte[] bArr;
        char cCharAt2;
        int i17;
        int iMin;
        int i18;
        char cCharAt3;
        int i19;
        int i20;
        int i21;
        boolean z11;
        if (i10 > str.length() || (iF = f(0, i10, str)) == i10) {
            return -1L;
        }
        char cCharAt4 = str.charAt(iF);
        boolean z12 = cCharAt4 == '-';
        if (z12 || cCharAt4 == '+') {
            iF++;
            cCharAt4 = iF < i10 ? str.charAt(iF) : (char) 0;
            if (cCharAt4 == 0) {
                return -1L;
            }
        }
        if (cCharAt4 >= 'I') {
            if (cCharAt4 == 'N') {
                int i22 = iF + 2;
                if (i22 < i10 && str.charAt(iF + 1) == 'a' && str.charAt(i22) == 'N' && f(iF + 3, i10, str) == i10) {
                    return b();
                }
                return -1L;
            }
            int i23 = iF + 7;
            if (i23 < i10 && str.charAt(iF) == 'I' && str.charAt(iF + 1) == 'n' && str.charAt(iF + 2) == 'f' && str.charAt(iF + 3) == 'i' && str.charAt(iF + 4) == 'n' && str.charAt(iF + 5) == 'i' && str.charAt(iF + 6) == 't' && str.charAt(i23) == 'y' && f(iF + 8, i10, str) == i10) {
                return z12 ? c() : e();
            }
            return -1L;
        }
        boolean z13 = cCharAt4 == '0';
        if (z13) {
            int i24 = iF + 1;
            char cCharAt5 = i24 < i10 ? str.charAt(i24) : (char) 0;
            if (cCharAt5 == 'x' || cCharAt5 == 'X') {
                int i25 = iF + 2;
                int i26 = i25;
                long j11 = 0;
                int i27 = -1;
                char c10 = 0;
                boolean z14 = false;
                while (true) {
                    bArr = f1871a;
                    if (i26 >= i10) {
                        cCharAt2 = c10;
                        break;
                    }
                    cCharAt2 = str.charAt(i26);
                    byte b = cCharAt2 > 127 ? (byte) -1 : bArr[cCharAt2];
                    if (b < 0) {
                        if (b != -4) {
                            break;
                        }
                        z14 |= i27 >= 0;
                        i27 = i26;
                    } else {
                        j11 = (j11 << 4) | ((long) b);
                    }
                    i26++;
                    c10 = cCharAt2;
                }
                if (i27 < 0) {
                    i17 = i26 - i25;
                    iMin = 0;
                    i27 = i26;
                } else {
                    i17 = (i26 - i25) - 1;
                    iMin = Math.min((i27 - i26) + 1, 1024) * 4;
                }
                boolean z15 = cCharAt2 == 'p' || cCharAt2 == 'P';
                if (z15) {
                    i20 = i26 + 1;
                    cCharAt3 = i20 < i10 ? str.charAt(i20) : (char) 0;
                    boolean z16 = cCharAt3 == '-';
                    if (z16 || cCharAt3 == '+') {
                        i20 = i26 + 2;
                        cCharAt3 = i20 < i10 ? str.charAt(i20) : (char) 0;
                    }
                    boolean z17 = z14 | (!a(cCharAt3));
                    i18 = i25;
                    i19 = 0;
                    do {
                        if (i19 < 1024) {
                            i19 = ((i19 * 10) + cCharAt3) - 48;
                        }
                        i20++;
                        cCharAt3 = i20 < i10 ? str.charAt(i20) : (char) 0;
                    } while (a(cCharAt3));
                    if (z16) {
                        i19 = -i19;
                    }
                    iMin += i19;
                    z14 = z17;
                } else {
                    i18 = i25;
                    cCharAt3 = cCharAt2;
                    i19 = 0;
                    i20 = i26;
                }
                if (i20 < i10 && (cCharAt3 == 'd' || cCharAt3 == 'D' || cCharAt3 == 'f' || cCharAt3 == 'F')) {
                    i20++;
                }
                int iF2 = f(i20, i10, str);
                if (z14 || iF2 < i10 || i17 == 0 || !z15) {
                    return -1L;
                }
                if (i17 > 16) {
                    long j12 = 0;
                    iF2 = i18;
                    int i28 = 0;
                    while (iF2 < i26) {
                        char cCharAt6 = str.charAt(iF2);
                        byte b4 = cCharAt6 > 127 ? (byte) -1 : bArr[cCharAt6];
                        if (b4 < 0) {
                            i28++;
                        } else {
                            if (Long.compareUnsigned(j12, 1000000000000000000L) >= 0) {
                                break;
                            }
                            j12 = (j12 << 4) | ((long) b4);
                        }
                        iF2++;
                    }
                    j11 = j12;
                    z11 = iF2 < i26;
                    i21 = i28;
                } else {
                    i21 = 0;
                    z11 = false;
                }
                return h(str, i10, z12, j11, iMin, z11, (i27 - iF2) + i21 + i19);
            }
            iF = i24;
        }
        int i29 = iF;
        long j13 = 0;
        int i30 = -1;
        char cCharAt7 = 0;
        boolean z18 = false;
        while (true) {
            if (i29 >= i10) {
                z4 = z12;
                break;
            }
            cCharAt7 = str.charAt(i29);
            if (!a(cCharAt7)) {
                z4 = z12;
                if (cCharAt7 != '.') {
                    break;
                }
                z18 |= i30 >= 0;
                int i31 = i29;
                while (true) {
                    if (i31 >= i10 - 8) {
                        c6 = cCharAt7;
                        break;
                    }
                    long jCharAt = ((long) str.charAt(i31 + 1)) | (((long) str.charAt(i31 + 2)) << 16) | (((long) str.charAt(i31 + 3)) << 32) | (((long) str.charAt(i31 + 4)) << 48);
                    c6 = cCharAt7;
                    int i32 = i31 + 8;
                    long jCharAt2 = (((long) str.charAt(i31 + 6)) << 16) | ((long) str.charAt(i31 + 5)) | (((long) str.charAt(i31 + 7)) << 32) | (((long) str.charAt(i32)) << 48);
                    long j14 = jCharAt - 13511005043687472L;
                    long j15 = jCharAt2 - 13511005043687472L;
                    int i33 = ((((jCharAt + 19703549022044230L) | j14) | ((jCharAt2 + 19703549022044230L) | j15)) & (-35747867511423104L)) != 0 ? -1 : (((int) ((j14 * 281475406208040961L) >>> 48)) * 10000) + ((int) ((j15 * 281475406208040961L) >>> 48));
                    if (i33 < 0) {
                        break;
                    }
                    j13 = (j13 * 100000000) + ((long) i33);
                    i31 = i32;
                    cCharAt7 = c6;
                }
                i16 = 1;
                int i34 = i31;
                i30 = i29;
                i29 = i34;
            } else {
                z4 = z12;
                j13 = ((j13 * 10) + ((long) cCharAt7)) - 48;
                c6 = cCharAt7;
                i16 = 1;
            }
            i29 += i16;
            z12 = z4;
            cCharAt7 = c6;
        }
        if (i30 < 0) {
            i11 = i29 - iF;
            i12 = 0;
            i30 = i29;
        } else {
            i11 = (i29 - iF) - 1;
            i12 = (i30 - i29) + 1;
        }
        if (cCharAt7 == 'e' || cCharAt7 == 'E') {
            i13 = i29 + 1;
            char cCharAt8 = i13 < i10 ? str.charAt(i13) : (char) 0;
            boolean z19 = cCharAt8 == '-';
            if (z19 || cCharAt8 == '+') {
                i13 = i29 + 2;
                cCharAt8 = i13 < i10 ? str.charAt(i13) : (char) 0;
            }
            z7 = true;
            z18 |= !a(cCharAt8);
            i14 = 0;
            while (true) {
                if (i14 < 1024) {
                    i14 = ((i14 * 10) + cCharAt8) - 48;
                }
                i13++;
                cCharAt = i13 < i10 ? str.charAt(i13) : (char) 0;
                if (!a(cCharAt)) {
                    break;
                }
                cCharAt8 = cCharAt;
            }
            if (z19) {
                i14 = -i14;
            }
            i12 += i14;
            cCharAt7 = cCharAt;
        } else {
            i13 = i29;
            i14 = 0;
            z7 = true;
        }
        if (i13 < i10 && (cCharAt7 == 'd' || cCharAt7 == 'D' || cCharAt7 == 'f' || cCharAt7 == 'F')) {
            i13++;
        }
        int iF3 = f(i13, i10, str);
        if (z18 || iF3 < i10 || (!z13 && i11 == 0)) {
            return -1L;
        }
        if (i11 > 19) {
            long j16 = 0;
            int i35 = 0;
            while (iF < i29) {
                char cCharAt9 = str.charAt(iF);
                if (cCharAt9 != '.') {
                    if (Long.compareUnsigned(j16, 1000000000000000000L) >= 0) {
                        break;
                    }
                    j16 = ((j16 * 10) + ((long) cCharAt9)) - 48;
                } else {
                    i35++;
                }
                iF++;
            }
            j10 = j16;
            i15 = (i30 - iF) + i35 + i14;
            z10 = iF < i29 ? z7 : false;
        } else {
            j10 = j13;
            z10 = false;
            i15 = 0;
        }
        return g(str, i10, z4, j10, i12, z10, i15);
    }

    public abstract long e();

    public abstract long g(String str, int i10, boolean z4, long j10, int i11, boolean z7, int i12);

    public abstract long h(String str, int i10, boolean z4, long j10, int i11, boolean z7, int i12);
}
