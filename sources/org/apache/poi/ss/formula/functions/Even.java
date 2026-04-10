package org.apache.poi.ss.formula.functions;

import org.apache.poi.ss.formula.functions.NumericFunction;

/* JADX INFO: loaded from: classes7.dex */
public final class Even extends NumericFunction.OneArg {
    private static final long PARITY_MASK = -2;

    private static long calcEven(double d) {
        long j10 = ((long) d) & PARITY_MASK;
        return ((double) j10) == d ? j10 : j10 + 2;
    }

    @Override // org.apache.poi.ss.formula.functions.NumericFunction.OneArg
    public double evaluate(double d) {
        if (d == 0.0d) {
            return 0.0d;
        }
        return d > 0.0d ? calcEven(d) : -calcEven(-d);
    }
}
