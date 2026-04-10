package org.apache.poi.ss.util;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
final class MutableFPNumber {
    private static final int C_64 = 64;
    private static final int MIN_PRECISION = 72;
    private int _binaryExponent;
    private BigInteger _significand;
    private static final BigInteger BI_MIN_BASE = new BigInteger("0B5E620F47FFFE666", 16);
    private static final BigInteger BI_MAX_BASE = new BigInteger("0E35FA9319FFFE000", 16);

    public static final class Rounder {
        private static final BigInteger[] HALF_BITS;

        static {
            BigInteger[] bigIntegerArr = new BigInteger[33];
            long j10 = 1;
            for (int i10 = 1; i10 < 33; i10++) {
                bigIntegerArr[i10] = BigInteger.valueOf(j10);
                j10 <<= 1;
            }
            HALF_BITS = bigIntegerArr;
        }

        private Rounder() {
        }

        public static BigInteger round(BigInteger bigInteger, int i10) {
            return i10 < 1 ? bigInteger : bigInteger.add(HALF_BITS[i10]);
        }
    }

    public static final class TenPower {
        private static final BigInteger FIVE = new BigInteger("5");
        private static final TenPower[] _cache = new TenPower[350];
        public final BigInteger _divisor;
        public final int _divisorShift;
        public final BigInteger _multiplicand;
        public final int _multiplierShift;

        private TenPower(int i10) {
            BigInteger bigIntegerPow = FIVE.pow(i10);
            int iBitLength = bigIntegerPow.bitLength();
            BigInteger bigIntegerDivide = BigInteger.ONE.shiftLeft(iBitLength + 80).divide(bigIntegerPow);
            int iBitLength2 = bigIntegerDivide.bitLength() - 80;
            this._divisor = bigIntegerDivide.shiftRight(iBitLength2);
            this._divisorShift = -((iBitLength - iBitLength2) + i10 + 80);
            int iBitLength3 = bigIntegerPow.bitLength() - 68;
            if (iBitLength3 > 0) {
                this._multiplierShift = i10 + iBitLength3;
                this._multiplicand = bigIntegerPow.shiftRight(iBitLength3);
            } else {
                this._multiplierShift = i10;
                this._multiplicand = bigIntegerPow;
            }
        }

        public static TenPower getInstance(int i10) {
            TenPower[] tenPowerArr = _cache;
            TenPower tenPower = tenPowerArr[i10];
            if (tenPower != null) {
                return tenPower;
            }
            TenPower tenPower2 = new TenPower(i10);
            tenPowerArr[i10] = tenPower2;
            return tenPower2;
        }
    }

    public MutableFPNumber(BigInteger bigInteger, int i10) {
        this._significand = bigInteger;
        this._binaryExponent = i10;
    }

    private void mulShift(BigInteger bigInteger, int i10) {
        this._significand = this._significand.multiply(bigInteger);
        this._binaryExponent += i10;
        int iBitLength = (r2.bitLength() - 72) & (-32);
        if (iBitLength > 0) {
            this._significand = this._significand.shiftRight(iBitLength);
            this._binaryExponent += iBitLength;
        }
    }

    public MutableFPNumber copy() {
        return new MutableFPNumber(this._significand, this._binaryExponent);
    }

    public ExpandedDouble createExpandedDouble() {
        return new ExpandedDouble(this._significand, this._binaryExponent);
    }

    public NormalisedDecimal createNormalisedDecimal(int i10) {
        return new NormalisedDecimal(this._significand.shiftRight(63 - this._binaryExponent).longValue(), (this._significand.intValue() << (this._binaryExponent - 39)) & 16777088, i10);
    }

    public int get64BitNormalisedExponent() {
        return (this._significand.bitLength() + this._binaryExponent) - 64;
    }

    public boolean isAboveMinRep() {
        return this._significand.compareTo(BI_MIN_BASE.shiftLeft(this._significand.bitLength() + (-64))) > 0;
    }

    public boolean isBelowMaxRep() {
        return this._significand.compareTo(BI_MAX_BASE.shiftLeft(this._significand.bitLength() + (-64))) < 0;
    }

    public void multiplyByPowerOfTen(int i10) {
        TenPower tenPower = TenPower.getInstance(Math.abs(i10));
        if (i10 < 0) {
            mulShift(tenPower._divisor, tenPower._divisorShift);
        } else {
            mulShift(tenPower._multiplicand, tenPower._multiplierShift);
        }
    }

    public void normalise64bit() {
        int iBitLength = this._significand.bitLength();
        int i10 = iBitLength - 64;
        if (i10 == 0) {
            return;
        }
        if (i10 < 0) {
            throw new IllegalStateException("Not enough precision");
        }
        this._binaryExponent += i10;
        if (i10 > 32) {
            int i11 = (iBitLength - 65) & 16777184;
            this._significand = this._significand.shiftRight(i11);
            i10 -= i11;
            iBitLength -= i11;
        }
        if (i10 < 1) {
            throw new IllegalStateException();
        }
        BigInteger bigIntegerRound = Rounder.round(this._significand, i10);
        this._significand = bigIntegerRound;
        if (bigIntegerRound.bitLength() > iBitLength) {
            i10++;
            this._binaryExponent++;
        }
        this._significand = this._significand.shiftRight(i10);
    }
}
