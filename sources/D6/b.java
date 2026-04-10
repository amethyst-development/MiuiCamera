package D6;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends a {
    @Override // D6.a
    public final long b() {
        return Double.doubleToRawLongBits(Double.NaN);
    }

    @Override // D6.a
    public final long c() {
        return Double.doubleToRawLongBits(Double.NEGATIVE_INFINITY);
    }

    @Override // D6.a
    public final long e() {
        return Double.doubleToRawLongBits(Double.POSITIVE_INFINITY);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0031  */
    @Override // D6.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long g(String str, int i10, boolean z4, long j10, int i11, boolean z7, int i12) {
        double dB;
        if (j10 == 0) {
            dB = z4 ? -0.0d : 0.0d;
        } else if (z7) {
            if (-325 > i12 || i12 > 308) {
                dB = Double.NaN;
            } else {
                double dB2 = c.b(i12, z4, j10);
                double dB3 = c.b(i12, z4, j10 + 1);
                if (!Double.isNaN(dB2) && dB3 == dB2) {
                    dB = dB2;
                }
            }
        } else if (-325 <= i11 && i11 <= 308) {
            dB = c.b(i11, z4, j10);
        }
        if (Double.isNaN(dB)) {
            dB = Double.parseDouble(str.subSequence(0, i10).toString());
        }
        return Double.doubleToRawLongBits(dB);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0040  */
    @Override // D6.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long h(String str, int i10, boolean z4, long j10, int i11, boolean z7, int i12) {
        double dC;
        long j11 = i11;
        long j12 = i12;
        if (j10 == 0) {
            dC = z4 ? -0.0d : 0.0d;
        } else if (z7) {
            if (-1022 > j12 || j12 > 1023) {
                dC = Double.NaN;
            } else {
                int i13 = (int) j12;
                double dC2 = c.c(i13, z4, j10);
                double dC3 = c.c(i13, z4, j10 + 1);
                if (!Double.isNaN(dC2) && dC3 == dC2) {
                    dC = dC2;
                }
            }
        } else if (-1022 <= j11 && j11 <= 1023) {
            dC = c.c((int) j11, z4, j10);
        }
        if (Double.isNaN(dC)) {
            dC = Double.parseDouble(str.subSequence(0, i10).toString());
        }
        return Double.doubleToRawLongBits(dC);
    }
}
