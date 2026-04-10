package org.apache.poi.ss.formula.functions;

import java.math.BigDecimal;
import java.math.RoundingMode;

/* JADX INFO: loaded from: classes7.dex */
final class MathX {
    private MathX() {
    }

    public static double acosh(double d) {
        return Math.log(Math.sqrt(Math.pow(d, 2.0d) - 1.0d) + d);
    }

    public static double asinh(double d) {
        return Math.log(Math.sqrt((d * d) + 1.0d) + d);
    }

    public static double atanh(double d) {
        return Math.log((d + 1.0d) / (1.0d - d)) / 2.0d;
    }

    public static double average(double[] dArr) {
        double d = 0.0d;
        for (double d10 : dArr) {
            d += d10;
        }
        return d / ((double) dArr.length);
    }

    public static double ceiling(double d, double d10) {
        double dCeil = 0.0d;
        if ((d < 0.0d && d10 > 0.0d) || (d > 0.0d && d10 < 0.0d)) {
            return Double.NaN;
        }
        if (d != 0.0d && d10 != 0.0d) {
            dCeil = Math.ceil(d / d10) * d10;
        }
        return dCeil;
    }

    public static double cosh(double d) {
        return (Math.pow(2.718281828459045d, -d) + Math.pow(2.718281828459045d, d)) / 2.0d;
    }

    public static double factorial(int i10) {
        if (i10 < 0) {
            return Double.NaN;
        }
        if (i10 > 170) {
            return Double.POSITIVE_INFINITY;
        }
        double d = 1.0d;
        for (int i11 = 1; i11 <= i10; i11++) {
            d *= (double) i11;
        }
        return d;
    }

    public static double floor(double d, double d10) {
        double dFloor = 0.0d;
        if ((d < 0.0d && d10 > 0.0d) || ((d > 0.0d && d10 < 0.0d) || (d10 == 0.0d && d != 0.0d))) {
            return Double.NaN;
        }
        if (d != 0.0d && d10 != 0.0d) {
            dFloor = Math.floor(d / d10) * d10;
        }
        return dFloor;
    }

    public static double max(double[] dArr) {
        double dMax = Double.NEGATIVE_INFINITY;
        for (double d : dArr) {
            dMax = Math.max(dMax, d);
        }
        return dMax;
    }

    public static double min(double[] dArr) {
        double dMin = Double.POSITIVE_INFINITY;
        for (double d : dArr) {
            dMin = Math.min(dMin, d);
        }
        return dMin;
    }

    public static double mod(double d, double d10) {
        if (d10 == 0.0d) {
            return Double.NaN;
        }
        if (sign(d) != sign(d10)) {
            d = (d % d10) + d10;
        }
        return d % d10;
    }

    public static double nChooseK(int i10, int i11) {
        if (i10 < 0 || i11 < 0 || i10 < i11) {
            return Double.NaN;
        }
        int i12 = i10 - i11;
        int iMin = Math.min(i12, i11);
        int iMax = Math.max(i12, i11);
        double d = 1.0d;
        while (iMax < i10) {
            iMax++;
            d *= (double) iMax;
        }
        return d / factorial(iMin);
    }

    public static double product(double[] dArr) {
        if (dArr == null || dArr.length <= 0) {
            return 0.0d;
        }
        double d = 1.0d;
        for (double d10 : dArr) {
            d *= d10;
        }
        return d;
    }

    public static double round(double d, int i10) {
        if (Double.isNaN(d) || Double.isInfinite(d)) {
            return Double.NaN;
        }
        return BigDecimal.valueOf(d).setScale(i10, RoundingMode.HALF_UP).doubleValue();
    }

    public static double roundDown(double d, int i10) {
        if (Double.isNaN(d) || Double.isInfinite(d)) {
            return Double.NaN;
        }
        return BigDecimal.valueOf(d).setScale(i10, RoundingMode.DOWN).doubleValue();
    }

    public static double roundUp(double d, int i10) {
        if (Double.isNaN(d) || Double.isInfinite(d)) {
            return Double.NaN;
        }
        return BigDecimal.valueOf(d).setScale(i10, RoundingMode.UP).doubleValue();
    }

    public static short sign(double d) {
        return (short) (d == 0.0d ? 0 : d < 0.0d ? -1 : 1);
    }

    public static double sinh(double d) {
        return (Math.pow(2.718281828459045d, d) - Math.pow(2.718281828459045d, -d)) / 2.0d;
    }

    public static double sum(double[] dArr) {
        double d = 0.0d;
        for (double d10 : dArr) {
            d += d10;
        }
        return d;
    }

    public static double sumsq(double[] dArr) {
        double d = 0.0d;
        for (double d10 : dArr) {
            d += d10 * d10;
        }
        return d;
    }

    public static double tanh(double d) {
        double dPow = Math.pow(2.718281828459045d, d);
        double dPow2 = Math.pow(2.718281828459045d, -d);
        return (dPow - dPow2) / (dPow + dPow2);
    }
}
