package org.apache.poi.ss.formula.functions;

import A.M;
import java.util.Arrays;

/* JADX INFO: loaded from: classes7.dex */
final class StatsLib {
    private StatsLib() {
    }

    public static double avedev(double[] dArr) {
        double dAbs = 0.0d;
        double d = 0.0d;
        for (double d10 : dArr) {
            d += d10;
        }
        double length = d / ((double) dArr.length);
        for (double d11 : dArr) {
            dAbs += Math.abs(d11 - length);
        }
        return dAbs / ((double) dArr.length);
    }

    public static double devsq(double[] dArr) {
        if (dArr == null || dArr.length < 1) {
            return Double.NaN;
        }
        int length = dArr.length;
        double d = 0.0d;
        for (double d10 : dArr) {
            d += d10;
        }
        double d11 = d / ((double) length);
        double dB = 0.0d;
        for (double d12 : dArr) {
            dB = M.b(d12, d11, d12 - d11, dB);
        }
        if (length == 1) {
            return 0.0d;
        }
        return dB;
    }

    public static double kthLargest(double[] dArr, int i10) {
        int i11 = i10 - 1;
        if (dArr == null || dArr.length <= i11 || i11 < 0) {
            return Double.NaN;
        }
        Arrays.sort(dArr);
        return dArr[(dArr.length - i11) - 1];
    }

    public static double kthSmallest(double[] dArr, int i10) {
        int i11 = i10 - 1;
        if (dArr == null || dArr.length <= i11 || i11 < 0) {
            return Double.NaN;
        }
        Arrays.sort(dArr);
        return dArr[i11];
    }

    public static double median(double[] dArr) {
        if (dArr == null || dArr.length < 1) {
            return Double.NaN;
        }
        int length = dArr.length;
        Arrays.sort(dArr);
        int i10 = length % 2;
        int i11 = length / 2;
        return i10 == 0 ? (dArr[i11] + dArr[i11 - 1]) / 2.0d : dArr[i11];
    }

    public static double stdev(double[] dArr) {
        if (dArr == null || dArr.length <= 1) {
            return Double.NaN;
        }
        return Math.sqrt(devsq(dArr) / ((double) (dArr.length - 1)));
    }

    public static double var(double[] dArr) {
        if (dArr == null || dArr.length <= 1) {
            return Double.NaN;
        }
        return devsq(dArr) / ((double) (dArr.length - 1));
    }

    public static double varp(double[] dArr) {
        if (dArr == null || dArr.length <= 1) {
            return Double.NaN;
        }
        return devsq(dArr) / ((double) dArr.length);
    }
}
