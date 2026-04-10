package org.apache.poi.ss.formula.functions;

import org.apache.poi.ss.formula.eval.ErrorEval;
import org.apache.poi.ss.formula.eval.EvaluationException;
import org.apache.poi.ss.formula.eval.NumberEval;
import org.apache.poi.ss.formula.eval.OperandResolver;
import org.apache.poi.ss.formula.eval.ValueEval;

/* JADX INFO: loaded from: classes7.dex */
public class Rate implements Function {
    private double calculateRate(double d, double d10, double d11, double d12, double d13, double d14) {
        double d15;
        double d16 = 0.0d;
        double dExp = Math.abs(d14) < 1.0E-7d ? 0.0d : Math.exp(Math.log(d14 + 1.0d) * d);
        double d17 = ((dExp - 1.0d) * ((1.0d / d14) + d13) * d10) + (d11 * dExp) + d12;
        double d18 = (d10 * d) + d11 + d12;
        double d19 = d14;
        double d20 = 0.0d;
        while (Math.abs(d18 - d17) > 1.0E-7d && d16 < 20) {
            double d21 = ((d20 * d17) - (d18 * d19)) / (d17 - d18);
            if (Math.abs(d21) < 1.0E-7d) {
                d15 = (((d21 * d13) + 1.0d) * d10 * d) + (((d * d21) + 1.0d) * d11) + d12;
            } else {
                double dExp2 = Math.exp(Math.log(d21 + 1.0d) * d);
                d15 = ((dExp2 - 1.0d) * ((1.0d / d21) + d13) * d10) + (d11 * dExp2) + d12;
            }
            d16 += 1.0d;
            d18 = d17;
            d17 = d15;
            double d22 = d19;
            d19 = d21;
            d20 = d22;
        }
        return d19;
    }

    public static final void checkValue(double d) throws EvaluationException {
        if (Double.isNaN(d) || Double.isInfinite(d)) {
            throw new EvaluationException(ErrorEval.NUM_ERROR);
        }
    }

    @Override // org.apache.poi.ss.formula.functions.Function
    public ValueEval evaluate(ValueEval[] valueEvalArr, int i10, int i11) {
        if (valueEvalArr.length < 3) {
            return ErrorEval.VALUE_INVALID;
        }
        try {
            double dCalculateRate = calculateRate(OperandResolver.coerceValueToDouble(OperandResolver.getSingleValue(valueEvalArr[0], i10, i11)), OperandResolver.coerceValueToDouble(OperandResolver.getSingleValue(valueEvalArr[1], i10, i11)), OperandResolver.coerceValueToDouble(OperandResolver.getSingleValue(valueEvalArr[2], i10, i11)), valueEvalArr.length >= 4 ? OperandResolver.coerceValueToDouble(valueEvalArr.length >= 4 ? OperandResolver.getSingleValue(valueEvalArr[3], i10, i11) : null) : 0.0d, valueEvalArr.length >= 5 ? OperandResolver.coerceValueToDouble(valueEvalArr.length >= 5 ? OperandResolver.getSingleValue(valueEvalArr[4], i10, i11) : null) : 0.0d, valueEvalArr.length >= 6 ? OperandResolver.coerceValueToDouble(valueEvalArr.length >= 6 ? OperandResolver.getSingleValue(valueEvalArr[5], i10, i11) : null) : 0.1d);
            checkValue(dCalculateRate);
            return new NumberEval(dCalculateRate);
        } catch (EvaluationException e) {
            e.printStackTrace();
            return e.getErrorEval();
        }
    }
}
