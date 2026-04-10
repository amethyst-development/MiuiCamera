package E6;

/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ThreadLocal<d> f2204c = ThreadLocal.withInitial(new c(0));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f2205a = new byte[15];
    public int b;

    public static int e(long j10, long j11) {
        long jA = e.a(j10, j11);
        return (int) ((((jA & 4294967295L) + 4294967295L) >>> 32) | (jA >>> 31));
    }

    public final void a(int i10) {
        int i11 = this.b + 1;
        this.b = i11;
        this.f2205a[i11] = (byte) i10;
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
        this.f2205a[i11] = (byte) (i10 + 48);
    }

    public final void d() {
        int i10;
        byte b;
        while (true) {
            i10 = this.b;
            b = this.f2205a[i10];
            if (b != 48) {
                break;
            } else {
                this.b = i10 - 1;
            }
        }
        if (b == 46) {
            this.b = i10 + 1;
        }
    }

    public final void f(int i10, int i11) {
        int iNumberOfLeadingZeros = (int) ((((long) (32 - Integer.numberOfLeadingZeros(i10))) * 661971961083L) >> 41);
        long j10 = i10;
        long[] jArr = e.f2206a;
        if (j10 >= jArr[iNumberOfLeadingZeros]) {
            iNumberOfLeadingZeros++;
        }
        int i12 = (int) (j10 * jArr[9 - iNumberOfLeadingZeros]);
        int i13 = i11 + iNumberOfLeadingZeros;
        int i14 = (int) ((((long) i12) * 1441151881) >>> 57);
        int i15 = i12 - (100000000 * i14);
        int i16 = 1;
        if (i13 > 0 && i13 <= 7) {
            c(i14);
            int iA = ((int) (e.a(((long) (i15 + 1)) << 28, 193428131138340668L) >>> 20)) - 1;
            while (i16 < i13) {
                int i17 = iA * 10;
                c(i17 >>> 28);
                iA = i17 & 268435455;
                i16++;
            }
            a(46);
            while (i16 <= 8) {
                int i18 = iA * 10;
                c(i18 >>> 28);
                iA = i18 & 268435455;
                i16++;
            }
            d();
            return;
        }
        if (-3 < i13 && i13 <= 0) {
            c(0);
            a(46);
            while (i13 < 0) {
                c(0);
                i13++;
            }
            c(i14);
            b(i15);
            d();
            return;
        }
        c(i14);
        a(46);
        b(i15);
        d();
        int i19 = i13 - 1;
        a(69);
        if (i19 < 0) {
            a(45);
            i19 = -i19;
        }
        if (i19 < 10) {
            c(i19);
            return;
        }
        int i20 = (i19 * 103) >>> 10;
        c(i20);
        c(i19 - (i20 * 10));
    }

    public final void g(int i10, int i11, int i12) {
        long j10;
        int i13;
        int i14 = i11 & 1;
        long j11 = i11 << 2;
        long j12 = j11 + 2;
        if ((i11 != 8388608) || (i10 == -149)) {
            i13 = (int) ((((long) i10) * 661971961083L) >> 41);
            j10 = j11 - 2;
        } else {
            j10 = j11 - 1;
            i13 = (int) (((((long) i10) * 661971961083L) - 274743187321L) >> 41);
        }
        int i15 = ((int) ((((long) (-i13)) * 913124641741L) >> 38)) + i10 + 33;
        long j13 = e.b[(i13 + 324) << 1] + 1;
        int iE = e(j13, j11 << i15);
        int iE2 = e(j13, j10 << i15);
        int iE3 = e(j13, j12 << i15);
        int i16 = iE >> 2;
        if (i16 >= 100) {
            int i17 = ((int) ((((long) i16) * 1717986919) >>> 34)) * 10;
            int i18 = i17 + 10;
            boolean z4 = iE2 + i14 <= (i17 << 2);
            if (z4 != ((i18 << 2) + i14 <= iE3)) {
                if (!z4) {
                    i17 = i18;
                }
                f(i17, i13);
                return;
            }
        }
        int i19 = i16 + 1;
        boolean z7 = iE2 + i14 <= (i16 << 2);
        if (z7 != ((i19 << 2) + i14 <= iE3)) {
            if (!z7) {
                i16 = i19;
            }
            f(i16, i13 + i12);
        } else {
            int i20 = iE - ((i16 + i19) << 1);
            if (i20 >= 0 && (i20 != 0 || (i16 & 1) != 0)) {
                i16 = i19;
            }
            f(i16, i13 + i12);
        }
    }
}
