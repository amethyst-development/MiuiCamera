package org.apache.poi.ss.formula.functions;

/* JADX INFO: loaded from: classes7.dex */
public final class FinanceLib {
    private FinanceLib() {
    }

    public static double fv(double d, double d10, double d11, double d12, boolean z4) {
        if (d == 0.0d) {
            return ((d10 * d11) + d12) * (-1.0d);
        }
        double d13 = d + 1.0d;
        return ((((1.0d - Math.pow(d13, d10)) * (z4 ? d13 : 1.0d)) * d11) / d) - (Math.pow(d13, d10) * d12);
    }

    public static double nper(double d, double d10, double d11, double d12, boolean z4) {
        if (d == 0.0d) {
            return ((d12 + d11) * (-1.0d)) / d10;
        }
        double d13 = d + 1.0d;
        double d14 = ((z4 ? d13 : 1.0d) * d10) / d;
        double d15 = d14 - d12;
        return ((d15 < 0.0d ? Math.log(d12 - d14) : Math.log(d15)) - (d15 < 0.0d ? Math.log((-d11) - d14) : Math.log(d11 + d14))) / Math.log(d13);
    }

    public static double npv(double d, double[] dArr) {
        double d10 = d + 1.0d;
        double d11 = 0.0d;
        double d12 = d10;
        for (double d13 : dArr) {
            d11 += d13 / d12;
            d12 *= d10;
        }
        return d11;
    }

    public static double pmt(double d, double d10, double d11, double d12, boolean z4) {
        if (d == 0.0d) {
            return ((d12 + d11) * (-1.0d)) / d10;
        }
        double d13 = d + 1.0d;
        return (((Math.pow(d13, d10) * d11) + d12) * d) / ((1.0d - Math.pow(d13, d10)) * (z4 ? d13 : 1.0d));
    }

    public static double pv(double d, double d10, double d11, double d12, boolean z4) {
        if (d == 0.0d) {
            return ((d10 * d11) + d12) * (-1.0d);
        }
        double d13 = d + 1.0d;
        return (((((1.0d - Math.pow(d13, d10)) / d) * (z4 ? d13 : 1.0d)) * d11) - d12) / Math.pow(d13, d10);
    }
}
