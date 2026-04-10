package org.apache.poi.ss.util;

/* JADX INFO: loaded from: classes7.dex */
public final class NumberComparer {
    public static int compare(double d, double d10) {
        long jDoubleToLongBits = Double.doubleToLongBits(d);
        long jDoubleToLongBits2 = Double.doubleToLongBits(d10);
        int biasedExponent = IEEEDouble.getBiasedExponent(jDoubleToLongBits);
        int biasedExponent2 = IEEEDouble.getBiasedExponent(jDoubleToLongBits2);
        if (biasedExponent == 2047) {
            throw new IllegalArgumentException("Special double values are not allowed: " + toHex(d));
        }
        if (biasedExponent2 == 2047) {
            throw new IllegalArgumentException("Special double values are not allowed: " + toHex(d));
        }
        boolean z4 = jDoubleToLongBits < 0;
        if (z4 != (jDoubleToLongBits2 < 0)) {
            return z4 ? -1 : 1;
        }
        int i10 = biasedExponent - biasedExponent2;
        int iAbs = Math.abs(i10);
        if (iAbs > 1) {
            return z4 ? -i10 : i10;
        }
        if (iAbs != 1 && jDoubleToLongBits == jDoubleToLongBits2) {
            return 0;
        }
        if (biasedExponent == 0) {
            return biasedExponent2 == 0 ? compareSubnormalNumbers(jDoubleToLongBits & IEEEDouble.FRAC_MASK, IEEEDouble.FRAC_MASK & jDoubleToLongBits2, z4) : -compareAcrossSubnormalThreshold(jDoubleToLongBits2, jDoubleToLongBits, z4);
        }
        if (biasedExponent2 == 0) {
            return compareAcrossSubnormalThreshold(jDoubleToLongBits, jDoubleToLongBits2, z4);
        }
        int iCompareNormalised = ExpandedDouble.fromRawBitsAndExponent(jDoubleToLongBits, biasedExponent - 1023).normaliseBaseTen().roundUnits().compareNormalised(ExpandedDouble.fromRawBitsAndExponent(jDoubleToLongBits2, biasedExponent2 - 1023).normaliseBaseTen().roundUnits());
        return z4 ? -iCompareNormalised : iCompareNormalised;
    }

    private static int compareAcrossSubnormalThreshold(long j10, long j11, boolean z4) {
        long j12 = j11 & IEEEDouble.FRAC_MASK;
        if (j12 == 0) {
            return z4 ? -1 : 1;
        }
        long j13 = j10 & IEEEDouble.FRAC_MASK;
        if (j13 > 7 || j12 < 4503599627370490L) {
            return z4 ? -1 : 1;
        }
        if (j13 == 7 && j12 == 4503599627370490L) {
            return 0;
        }
        return z4 ? 1 : -1;
    }

    private static int compareSubnormalNumbers(long j10, long j11, boolean z4) {
        int i10 = j10 > j11 ? 1 : j10 < j11 ? -1 : 0;
        return z4 ? -i10 : i10;
    }

    private static String toHex(double d) {
        return "0x" + Long.toHexString(Double.doubleToLongBits(d)).toUpperCase();
    }
}
