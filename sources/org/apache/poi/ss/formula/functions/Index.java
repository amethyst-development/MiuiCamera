package org.apache.poi.ss.formula.functions;

import K2.j;
import org.apache.poi.ss.formula.TwoDEval;
import org.apache.poi.ss.formula.eval.BlankEval;
import org.apache.poi.ss.formula.eval.ErrorEval;
import org.apache.poi.ss.formula.eval.EvaluationException;
import org.apache.poi.ss.formula.eval.MissingArgEval;
import org.apache.poi.ss.formula.eval.OperandResolver;
import org.apache.poi.ss.formula.eval.RefEval;
import org.apache.poi.ss.formula.eval.ValueEval;

/* JADX INFO: loaded from: classes7.dex */
public final class Index implements Function2Arg, Function3Arg, Function4Arg {
    static final /* synthetic */ boolean $assertionsDisabled = false;

    private static TwoDEval convertFirstArg(ValueEval valueEval) {
        if (valueEval instanceof RefEval) {
            return ((RefEval) valueEval).offset(0, 0, 0, 0);
        }
        if (valueEval instanceof TwoDEval) {
            return (TwoDEval) valueEval;
        }
        throw new RuntimeException(j.i(valueEval, new StringBuilder("Incomplete code - cannot handle first arg of type ("), ")"));
    }

    private static ValueEval getValueFromArea(TwoDEval twoDEval, int i10, int i11) throws EvaluationException {
        TwoDEval row;
        if (i10 == 0) {
            row = twoDEval;
        } else {
            if (i10 > twoDEval.getHeight()) {
                throw new EvaluationException(ErrorEval.REF_INVALID);
            }
            row = twoDEval.getRow(i10 - 1);
        }
        if (i11 == 0) {
            return row;
        }
        if (i11 <= twoDEval.getWidth()) {
            return row.getColumn(i11 - 1);
        }
        throw new EvaluationException(ErrorEval.REF_INVALID);
    }

    private static int resolveIndexArg(ValueEval valueEval, int i10, int i11) throws EvaluationException {
        ValueEval singleValue = OperandResolver.getSingleValue(valueEval, i10, i11);
        if (singleValue == MissingArgEval.instance || singleValue == BlankEval.instance) {
            return 0;
        }
        int iCoerceValueToInt = OperandResolver.coerceValueToInt(singleValue);
        if (iCoerceValueToInt >= 0) {
            return iCoerceValueToInt;
        }
        throw new EvaluationException(ErrorEval.VALUE_INVALID);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.apache.poi.ss.formula.functions.Function2Arg
    public ValueEval evaluate(int i10, int i11, ValueEval valueEval, ValueEval valueEval2) {
        TwoDEval twoDEvalConvertFirstArg = convertFirstArg(valueEval);
        try {
            int iResolveIndexArg = resolveIndexArg(valueEval2, i10, i11);
            int i12 = 0;
            if (!twoDEvalConvertFirstArg.isColumn()) {
                if (!twoDEvalConvertFirstArg.isRow()) {
                    return ErrorEval.REF_INVALID;
                }
                i12 = iResolveIndexArg;
                iResolveIndexArg = 0;
            }
            return getValueFromArea(twoDEvalConvertFirstArg, iResolveIndexArg, i12);
        } catch (EvaluationException e) {
            return e.getErrorEval();
        }
    }

    @Override // org.apache.poi.ss.formula.functions.Function3Arg
    public ValueEval evaluate(int i10, int i11, ValueEval valueEval, ValueEval valueEval2, ValueEval valueEval3) {
        try {
            return getValueFromArea(convertFirstArg(valueEval), resolveIndexArg(valueEval2, i10, i11), resolveIndexArg(valueEval3, i10, i11));
        } catch (EvaluationException e) {
            return e.getErrorEval();
        }
    }

    @Override // org.apache.poi.ss.formula.functions.Function4Arg
    public ValueEval evaluate(int i10, int i11, ValueEval valueEval, ValueEval valueEval2, ValueEval valueEval3, ValueEval valueEval4) {
        throw new RuntimeException("Incomplete code - don't know how to support the 'area_num' parameter yet)");
    }

    @Override // org.apache.poi.ss.formula.functions.Function
    public ValueEval evaluate(ValueEval[] valueEvalArr, int i10, int i11) {
        int length = valueEvalArr.length;
        if (length == 2) {
            return evaluate(i10, i11, valueEvalArr[0], valueEvalArr[1]);
        }
        if (length == 3) {
            return evaluate(i10, i11, valueEvalArr[0], valueEvalArr[1], valueEvalArr[2]);
        }
        if (length != 4) {
            return ErrorEval.VALUE_INVALID;
        }
        return evaluate(i10, i11, valueEvalArr[0], valueEvalArr[1], valueEvalArr[2], valueEvalArr[3]);
    }
}
