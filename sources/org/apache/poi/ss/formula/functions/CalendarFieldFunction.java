package org.apache.poi.ss.formula.functions;

import org.apache.poi.ss.formula.eval.ErrorEval;
import org.apache.poi.ss.formula.eval.EvaluationException;
import org.apache.poi.ss.formula.eval.NumberEval;
import org.apache.poi.ss.formula.eval.OperandResolver;
import org.apache.poi.ss.formula.eval.ValueEval;
import org.apache.poi.ss.usermodel.DateUtil;

/* JADX INFO: loaded from: classes7.dex */
public final class CalendarFieldFunction extends Fixed1ArgFunction {
    private final int _dateFieldId;
    public static final Function YEAR = new CalendarFieldFunction(1);
    public static final Function MONTH = new CalendarFieldFunction(2);
    public static final Function DAY = new CalendarFieldFunction(5);
    public static final Function HOUR = new CalendarFieldFunction(11);
    public static final Function MINUTE = new CalendarFieldFunction(12);
    public static final Function SECOND = new CalendarFieldFunction(13);

    private CalendarFieldFunction(int i10) {
        this._dateFieldId = i10;
    }

    private int getCalField(double d) {
        if (((int) d) == 0) {
            int i10 = this._dateFieldId;
            if (i10 == 1) {
                return 1900;
            }
            if (i10 == 2) {
                return 1;
            }
            if (i10 == 5) {
                return 0;
            }
        }
        int i11 = DateUtil.getJavaCalendarUTC(d + 5.78125E-6d, false).get(this._dateFieldId);
        return this._dateFieldId == 2 ? i11 + 1 : i11;
    }

    @Override // org.apache.poi.ss.formula.functions.Function1Arg
    public final ValueEval evaluate(int i10, int i11, ValueEval valueEval) {
        try {
            return OperandResolver.coerceValueToDouble(OperandResolver.getSingleValue(valueEval, i10, i11)) < 0.0d ? ErrorEval.NUM_ERROR : new NumberEval(getCalField(r3));
        } catch (EvaluationException e) {
            return e.getErrorEval();
        }
    }
}
