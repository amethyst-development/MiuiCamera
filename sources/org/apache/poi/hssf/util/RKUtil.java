package org.apache.poi.hssf.util;

/* JADX INFO: loaded from: classes7.dex */
public final class RKUtil {
    private RKUtil() {
    }

    public static double decodeNumber(int i10) {
        long j10 = ((long) i10) >> 2;
        double dLongBitsToDouble = (i10 & 2) == 2 ? j10 : Double.longBitsToDouble(j10 << 34);
        return (i10 & 1) == 1 ? dLongBitsToDouble / 100.0d : dLongBitsToDouble;
    }
}
