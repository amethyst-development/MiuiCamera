package org.apache.poi.ss.formula.functions;

import org.apache.poi.ss.formula.eval.AreaEval;
import org.apache.poi.ss.formula.eval.ErrorEval;
import org.apache.poi.ss.formula.eval.EvaluationException;
import org.apache.poi.ss.formula.eval.NumberEval;
import org.apache.poi.ss.formula.eval.OperandResolver;
import org.apache.poi.ss.formula.eval.RefEval;
import org.apache.poi.ss.formula.eval.ValueEval;

/* JADX INFO: loaded from: classes7.dex */
public class Rank extends Var2or3ArgFunction {
    private static AreaEval convertRangeArg(ValueEval valueEval) throws EvaluationException {
        if (valueEval instanceof AreaEval) {
            return (AreaEval) valueEval;
        }
        if (valueEval instanceof RefEval) {
            return ((RefEval) valueEval).offset(0, 0, 0, 0);
        }
        throw new EvaluationException(ErrorEval.VALUE_INVALID);
    }

    private static ValueEval eval(int i10, int i11, double d, AreaEval areaEval, boolean z4) {
        int height = areaEval.getHeight();
        int width = areaEval.getWidth();
        int i12 = 1;
        for (int i13 = 0; i13 < height; i13++) {
            for (int i14 = 0; i14 < width; i14++) {
                Double value = getValue(areaEval, i13, i14);
                if (value != null && ((z4 && value.doubleValue() > d) || (!z4 && value.doubleValue() < d))) {
                    i12++;
                }
            }
        }
        return new NumberEval(i12);
    }

    private static Double getValue(AreaEval areaEval, int i10, int i11) {
        ValueEval relativeValue = areaEval.getRelativeValue(i10, i11);
        if (relativeValue instanceof NumberEval) {
            return Double.valueOf(((NumberEval) relativeValue).getNumberValue());
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.apache.poi.ss.formula.functions.Function2Arg
    public ValueEval evaluate(int i10, int i11, ValueEval valueEval, ValueEval valueEval2) {
        try {
            double dCoerceValueToDouble = OperandResolver.coerceValueToDouble(OperandResolver.getSingleValue(valueEval, i10, i11));
            if (Double.isNaN(dCoerceValueToDouble) || Double.isInfinite(dCoerceValueToDouble)) {
                throw new EvaluationException(ErrorEval.NUM_ERROR);
            }
            return eval(i10, i11, dCoerceValueToDouble, convertRangeArg(valueEval2), true);
        } catch (EvaluationException e) {
            return e.getErrorEval();
        }
    }

    @Override // org.apache.poi.ss.formula.functions.Function3Arg
    public ValueEval evaluate(int i10, int i11, ValueEval valueEval, ValueEval valueEval2, ValueEval valueEval3) {
        boolean z4;
        try {
            double dCoerceValueToDouble = OperandResolver.coerceValueToDouble(OperandResolver.getSingleValue(valueEval, i10, i11));
            if (!Double.isNaN(dCoerceValueToDouble) && !Double.isInfinite(dCoerceValueToDouble)) {
                AreaEval areaEvalConvertRangeArg = convertRangeArg(valueEval2);
                int iCoerceValueToInt = OperandResolver.coerceValueToInt(OperandResolver.getSingleValue(valueEval3, i10, i11));
                if (iCoerceValueToInt == 0) {
                    z4 = true;
                } else {
                    if (iCoerceValueToInt != 1) {
                        throw new EvaluationException(ErrorEval.NUM_ERROR);
                    }
                    z4 = false;
                }
                return eval(i10, i11, dCoerceValueToDouble, areaEvalConvertRangeArg, z4);
            }
            throw new EvaluationException(ErrorEval.NUM_ERROR);
        } catch (EvaluationException e) {
            return e.getErrorEval();
        }
    }
}
