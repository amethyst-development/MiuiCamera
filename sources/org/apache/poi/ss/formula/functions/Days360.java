package org.apache.poi.ss.formula.functions;

import com.android.camera.features.mode.cosmeticmirror.CosmeticMirrorModule;
import java.util.Calendar;
import java.util.GregorianCalendar;
import org.apache.poi.ss.formula.eval.EvaluationException;
import org.apache.poi.ss.formula.eval.NumberEval;
import org.apache.poi.ss.formula.eval.OperandResolver;
import org.apache.poi.ss.formula.eval.ValueEval;
import org.apache.poi.ss.usermodel.DateUtil;

/* JADX INFO: loaded from: classes7.dex */
public class Days360 extends Var2or3ArgFunction {
    private static Calendar getDate(double d) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.setTime(DateUtil.getJavaDate(d, false));
        return gregorianCalendar;
    }

    private static Calendar getEndingDateAccordingToStartingDate(double d, Calendar calendar) {
        Calendar date = getDate(d);
        date.setTime(DateUtil.getJavaDate(d, false));
        return (!isLastDayOfMonth(date) || calendar.get(5) >= 30) ? date : getFirstDayOfNextMonth(date);
    }

    private static Calendar getFirstDayOfNextMonth(Calendar calendar) {
        Calendar calendar2 = (Calendar) calendar.clone();
        if (calendar.get(2) < 11) {
            calendar2.set(2, calendar.get(2) + 1);
        } else {
            calendar2.set(2, 1);
            calendar2.set(1, calendar.get(1) + 1);
        }
        calendar2.set(5, 1);
        return calendar2;
    }

    private static Calendar getStartingDate(double d) {
        Calendar date = getDate(d);
        if (isLastDayOfMonth(date)) {
            date.set(5, 30);
        }
        return date;
    }

    private static boolean isLastDayOfMonth(Calendar calendar) {
        Calendar calendar2 = (Calendar) calendar.clone();
        calendar2.add(2, 1);
        calendar2.add(5, -1);
        return calendar.get(5) == calendar2.get(5);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.apache.poi.ss.formula.functions.Function2Arg
    public ValueEval evaluate(int i10, int i11, ValueEval valueEval, ValueEval valueEval2) {
        try {
            return new NumberEval(evaluate(NumericFunction.singleOperandEvaluate(valueEval, i10, i11), NumericFunction.singleOperandEvaluate(valueEval2, i10, i11), false));
        } catch (EvaluationException e) {
            return e.getErrorEval();
        }
    }

    @Override // org.apache.poi.ss.formula.functions.Function3Arg
    public ValueEval evaluate(int i10, int i11, ValueEval valueEval, ValueEval valueEval2, ValueEval valueEval3) {
        try {
            double dSingleOperandEvaluate = NumericFunction.singleOperandEvaluate(valueEval, i10, i11);
            double dSingleOperandEvaluate2 = NumericFunction.singleOperandEvaluate(valueEval2, i10, i11);
            ValueEval singleValue = OperandResolver.getSingleValue(valueEval3, i10, i11);
            boolean zBooleanValue = false;
            Boolean boolCoerceValueToBoolean = OperandResolver.coerceValueToBoolean(singleValue, false);
            if (boolCoerceValueToBoolean != null) {
                zBooleanValue = boolCoerceValueToBoolean.booleanValue();
            }
            return new NumberEval(evaluate(dSingleOperandEvaluate, dSingleOperandEvaluate2, zBooleanValue));
        } catch (EvaluationException e) {
            return e.getErrorEval();
        }
    }

    private static double evaluate(double d, double d10, boolean z4) {
        Calendar endingDateAccordingToStartingDate = getEndingDateAccordingToStartingDate(d10, getStartingDate(d));
        return ((long) (endingDateAccordingToStartingDate.get(5) + ((endingDateAccordingToStartingDate.get(2) * 30) + ((endingDateAccordingToStartingDate.get(1) - r3.get(1)) * CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY)))) - ((long) (r3.get(5) + (r3.get(2) * 30)));
    }
}
