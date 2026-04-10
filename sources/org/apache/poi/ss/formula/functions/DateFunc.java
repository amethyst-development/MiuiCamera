package org.apache.poi.ss.formula.functions;

import java.util.GregorianCalendar;
import org.apache.poi.ss.formula.eval.ErrorEval;
import org.apache.poi.ss.formula.eval.EvaluationException;
import org.apache.poi.ss.formula.eval.NumberEval;
import org.apache.poi.ss.formula.eval.ValueEval;
import org.apache.poi.ss.usermodel.DateUtil;

/* JADX INFO: loaded from: classes7.dex */
public final class DateFunc extends Fixed3ArgFunction {
    public static final Function instance = new DateFunc();

    private DateFunc() {
    }

    private static int getYear(double d) {
        int i10 = (int) d;
        if (i10 < 0) {
            return -1;
        }
        return i10 < 1900 ? i10 + 1900 : i10;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.apache.poi.ss.formula.functions.Function3Arg
    public ValueEval evaluate(int i10, int i11, ValueEval valueEval, ValueEval valueEval2, ValueEval valueEval3) {
        try {
            double dEvaluate = evaluate(getYear(NumericFunction.singleOperandEvaluate(valueEval, i10, i11)), (int) (NumericFunction.singleOperandEvaluate(valueEval2, i10, i11) - 1.0d), (int) NumericFunction.singleOperandEvaluate(valueEval3, i10, i11));
            NumericFunction.checkValue(dEvaluate);
            return new NumberEval(dEvaluate);
        } catch (EvaluationException e) {
            return e.getErrorEval();
        }
    }

    private static double evaluate(int i10, int i11, int i12) throws EvaluationException {
        if (i10 < 0) {
            throw new EvaluationException(ErrorEval.VALUE_INVALID);
        }
        int i13 = i10;
        while (i11 < 0) {
            i13--;
            i11 += 12;
        }
        if (i13 == 1900 && i11 == 1 && i12 == 29) {
            return 60.0d;
        }
        int i14 = (i13 != 1900 || ((i11 != 0 || i12 < 60) && (i11 != 1 || i12 < 30))) ? i12 : i12 - 1;
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.set(i13, i11, i14, 0, 0, 0);
        gregorianCalendar.set(14, 0);
        if (i12 < 0 && gregorianCalendar.get(1) == 1900 && i11 > 1 && gregorianCalendar.get(2) < 2) {
            gregorianCalendar.add(5, 1);
        }
        return DateUtil.getExcelDate(gregorianCalendar.getTime(), false);
    }
}
