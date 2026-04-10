package org.apache.poi.ss.util;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
final class ExpandedDouble {
    private static final BigInteger BI_FRAC_MASK = BigInteger.valueOf(IEEEDouble.FRAC_MASK);
    private static final BigInteger BI_IMPLIED_FRAC_MSB = BigInteger.valueOf(IEEEDouble.FRAC_ASSUMED_HIGH_BIT);
    private final int _binaryExponent;
    private final BigInteger _significand;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ExpandedDouble(long j10) {
        if (((int) (j10 >> 52)) != 0) {
            this._significand = getFrac(j10);
            this._binaryExponent = (r0 & IEEEDouble.BIASED_EXPONENT_SPECIAL_VALUE) - 1023;
        } else {
            BigInteger bigIntegerAnd = BigInteger.valueOf(j10).and(BI_FRAC_MASK);
            int iBitLength = 64 - bigIntegerAnd.bitLength();
            this._significand = bigIntegerAnd.shiftLeft(iBitLength);
            this._binaryExponent = ((r0 & IEEEDouble.BIASED_EXPONENT_SPECIAL_VALUE) - 1023) - iBitLength;
        }
    }

    public static ExpandedDouble fromRawBitsAndExponent(long j10, int i10) {
        return new ExpandedDouble(getFrac(j10), i10);
    }

    private static BigInteger getFrac(long j10) {
        return BigInteger.valueOf(j10).and(BI_FRAC_MASK).or(BI_IMPLIED_FRAC_MSB).shiftLeft(11);
    }

    public int getBinaryExponent() {
        return this._binaryExponent;
    }

    public BigInteger getSignificand() {
        return this._significand;
    }

    public NormalisedDecimal normaliseBaseTen() {
        return NormalisedDecimal.create(this._significand, this._binaryExponent);
    }

    public ExpandedDouble(BigInteger bigInteger, int i10) {
        if (bigInteger.bitLength() == 64) {
            this._significand = bigInteger;
            this._binaryExponent = i10;
            return;
        }
        throw new IllegalArgumentException("bad bit length");
    }
}
