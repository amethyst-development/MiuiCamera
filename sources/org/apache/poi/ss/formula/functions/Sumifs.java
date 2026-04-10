package org.apache.poi.ss.formula.functions;

import org.apache.poi.ss.formula.OperationEvaluationContext;
import org.apache.poi.ss.formula.eval.AreaEval;
import org.apache.poi.ss.formula.eval.ErrorEval;
import org.apache.poi.ss.formula.eval.EvaluationException;
import org.apache.poi.ss.formula.eval.NumberEval;
import org.apache.poi.ss.formula.eval.RefEval;
import org.apache.poi.ss.formula.eval.ValueEval;
import org.apache.poi.ss.formula.functions.CountUtils;

/* JADX INFO: loaded from: classes7.dex */
public final class Sumifs implements FreeRefFunction {
    public static final FreeRefFunction instance = new Sumifs();

    private static double accumulate(AreaEval areaEval, int i10, int i11) {
        ValueEval relativeValue = areaEval.getRelativeValue(i10, i11);
        if (relativeValue instanceof NumberEval) {
            return ((NumberEval) relativeValue).getNumberValue();
        }
        return 0.0d;
    }

    private static AreaEval convertRangeArg(ValueEval valueEval) throws EvaluationException {
        if (valueEval instanceof AreaEval) {
            return (AreaEval) valueEval;
        }
        if (valueEval instanceof RefEval) {
            return ((RefEval) valueEval).offset(0, 0, 0, 0);
        }
        throw new EvaluationException(ErrorEval.VALUE_INVALID);
    }

    private static double sumMatchingCells(AreaEval[] areaEvalArr, CountUtils.I_MatchPredicate[] i_MatchPredicateArr, AreaEval areaEval) {
        int height = areaEval.getHeight();
        int width = areaEval.getWidth();
        double dAccumulate = 0.0d;
        for (int i10 = 0; i10 < height; i10++) {
            for (int i11 = 0; i11 < width; i11++) {
                int i12 = 0;
                while (true) {
                    if (i12 >= areaEvalArr.length) {
                        dAccumulate += accumulate(areaEval, i10, i11);
                        break;
                    }
                    if (!i_MatchPredicateArr[i12].matches(areaEvalArr[i12].getRelativeValue(i10, i11))) {
                        break;
                    }
                    i12++;
                }
            }
        }
        return dAccumulate;
    }

    private void validateCriteriaRanges(AreaEval[] areaEvalArr, AreaEval areaEval) throws EvaluationException {
        for (AreaEval areaEval2 : areaEvalArr) {
            if (areaEval2.getHeight() != areaEval.getHeight() || areaEval2.getWidth() != areaEval.getWidth()) {
                throw EvaluationException.invalidValue();
            }
        }
    }

    @Override // org.apache.poi.ss.formula.functions.FreeRefFunction
    public ValueEval evaluate(ValueEval[] valueEvalArr, OperationEvaluationContext operationEvaluationContext) {
        if (valueEvalArr.length < 3 || valueEvalArr.length % 2 == 0) {
            return ErrorEval.VALUE_INVALID;
        }
        int i10 = 0;
        try {
            AreaEval areaEvalConvertRangeArg = convertRangeArg(valueEvalArr[0]);
            int i11 = 1;
            int length = (valueEvalArr.length - 1) / 2;
            AreaEval[] areaEvalArr = new AreaEval[length];
            CountUtils.I_MatchPredicate[] i_MatchPredicateArr = new CountUtils.I_MatchPredicate[length];
            while (i11 < valueEvalArr.length) {
                areaEvalArr[i10] = convertRangeArg(valueEvalArr[i11]);
                i_MatchPredicateArr[i10] = Countif.createCriteriaPredicate(valueEvalArr[i11 + 1], operationEvaluationContext.getRowIndex(), operationEvaluationContext.getColumnIndex());
                i11 += 2;
                i10++;
            }
            validateCriteriaRanges(areaEvalArr, areaEvalConvertRangeArg);
            return new NumberEval(sumMatchingCells(areaEvalArr, i_MatchPredicateArr, areaEvalConvertRangeArg));
        } catch (EvaluationException e) {
            return e.getErrorEval();
        }
    }
}
