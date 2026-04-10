package E6;

import org.apache.poi.ss.util.IEEEDouble;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ThreadLocal<b> f2201c = ThreadLocal.withInitial(new a(0));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f2202a = new byte[24];
    public int b;

    public static long e(long j10, long j11, long j12) {
        long jA = e.a(j11, j12);
        long j13 = j10 * j12;
        long jA2 = e.a(j10, j12);
        long j14 = (j13 >>> 1) + jA;
        return (jA2 + (j14 >>> 63)) | (((j14 & Long.MAX_VALUE) + Long.MAX_VALUE) >>> 63);
    }

    public final void a(int i10) {
        int i11 = this.b + 1;
        this.b = i11;
        this.f2202a[i11] = (byte) i10;
    }

    public final void b(int i10) {
        int iA = ((int) (e.a(((long) (i10 + 1)) << 28, 193428131138340668L) >>> 20)) - 1;
        for (int i11 = 0; i11 < 8; i11++) {
            int i12 = iA * 10;
            c(i12 >>> 28);
            iA = i12 & 268435455;
        }
    }

    public final void c(int i10) {
        int i11 = this.b + 1;
        this.b = i11;
        this.f2202a[i11] = (byte) (i10 + 48);
    }

    public final void d(int i10) {
        int i11;
        byte b;
        if (i10 != 0) {
            b(i10);
        }
        while (true) {
            i11 = this.b;
            b = this.f2202a[i11];
            if (b != 48) {
                break;
            } else {
                this.b = i11 - 1;
            }
        }
        if (b == 46) {
            this.b = i11 + 1;
        }
    }

    public final void f(int i10, long j10) {
        int iNumberOfLeadingZeros = (int) ((((long) (64 - Long.numberOfLeadingZeros(j10))) * 661971961083L) >> 41);
        long[] jArr = e.f2206a;
        if (j10 >= jArr[iNumberOfLeadingZeros]) {
            iNumberOfLeadingZeros++;
        }
        long j11 = j10 * jArr[17 - iNumberOfLeadingZeros];
        int i11 = i10 + iNumberOfLeadingZeros;
        long jA = e.a(j11, 193428131138340668L) >>> 20;
        int i12 = (int) (j11 - (100000000 * jA));
        int i13 = (int) ((1441151881 * jA) >>> 57);
        int i14 = (int) (jA - ((long) (100000000 * i13)));
        int i15 = 1;
        if (i11 > 0 && i11 <= 7) {
            c(i13);
            int iA = ((int) (e.a(((long) (i14 + 1)) << 28, 193428131138340668L) >>> 20)) - 1;
            while (i15 < i11) {
                int i16 = iA * 10;
                c(i16 >>> 28);
                iA = i16 & 268435455;
                i15++;
            }
            a(46);
            while (i15 <= 8) {
                int i17 = iA * 10;
                c(i17 >>> 28);
                iA = i17 & 268435455;
                i15++;
            }
            d(i12);
            return;
        }
        if (-3 < i11 && i11 <= 0) {
            c(0);
            a(46);
            while (i11 < 0) {
                c(0);
                i11++;
            }
            c(i13);
            b(i14);
            d(i12);
            return;
        }
        c(i13);
        a(46);
        b(i14);
        d(i12);
        int i18 = i11 - 1;
        a(69);
        if (i18 < 0) {
            a(45);
            i18 = -i18;
        }
        if (i18 < 10) {
            c(i18);
            return;
        }
        if (i18 >= 100) {
            int i19 = (i18 * 1311) >>> 17;
            c(i19);
            i18 -= i19 * 100;
        }
        int i20 = (i18 * 103) >>> 10;
        c(i20);
        c(i18 - (i20 * 10));
    }

    public final void g(int i10, int i11, long j10) {
        int i12;
        long j11;
        long j12;
        long j13;
        int i13 = ((int) j10) & 1;
        long j14 = j10 << 2;
        long j15 = j14 + 2;
        if ((j10 != IEEEDouble.FRAC_ASSUMED_HIGH_BIT) || (i10 == -1074)) {
            j11 = j14 - 2;
            i12 = i13;
            j12 = ((long) i10) * 661971961083L;
        } else {
            i12 = i13;
            j11 = j14 - 1;
            j12 = (((long) i10) * 661971961083L) - 274743187321L;
        }
        int i14 = (int) (j12 >> 41);
        int i15 = ((int) ((((long) (-i14)) * 913124641741L) >> 38)) + i10 + 2;
        long[] jArr = e.b;
        int i16 = (i14 + 324) << 1;
        long j16 = jArr[i16];
        long j17 = jArr[i16 | 1];
        long jE = e(j16, j17, j14 << i15);
        long jE2 = e(j16, j17, j11 << i15);
        long jE3 = e(j16, j17, j15 << i15);
        long j18 = jE >> 2;
        if (j18 >= 100) {
            long jA = e.a(j18, 1844674407370955168L) * 10;
            long j19 = jA + 10;
            j13 = jE;
            long j20 = i12;
            boolean z4 = jE2 + j20 <= (jA << 2);
            if (z4 != ((j19 << 2) + j20 <= jE3)) {
                if (!z4) {
                    jA = j19;
                }
                f(i14, jA);
                return;
            }
        } else {
            j13 = jE;
        }
        long j21 = j18 + 1;
        long j22 = i12;
        boolean z7 = jE2 + j22 <= (j18 << 2);
        if (z7 != ((j21 << 2) + j22 <= jE3)) {
            if (!z7) {
                j18 = j21;
            }
            f(i14 + i11, j18);
        } else {
            long j23 = j13 - ((j18 + j21) << 1);
            if (j23 >= 0 && (j23 != 0 || (j18 & 1) != 0)) {
                j18 = j21;
            }
            f(i14 + i11, j18);
        }
    }
}
