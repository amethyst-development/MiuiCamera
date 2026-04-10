package org.apache.poi.ss.formula.eval;

import K2.j;
import com.xiaomi.onetrack.util.a;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes7.dex */
public final class OperandResolver {
    private static final String Digits = "(\\p{Digit}+)";
    private static final String Exp = "[eE][+-]?(\\p{Digit}+)";
    private static final String fpRegex = "[\\x00-\\x20]*[+-]?(((((\\p{Digit}+)(\\.)?((\\p{Digit}+)?)([eE][+-]?(\\p{Digit}+))?)|(\\.((\\p{Digit}+))([eE][+-]?(\\p{Digit}+))?))))[\\x00-\\x20]*";

    private OperandResolver() {
    }

    public static ValueEval chooseSingleElementFromArea(AreaEval areaEval, int i10, int i11) throws EvaluationException {
        ValueEval valueEvalChooseSingleElementFromAreaInternal = chooseSingleElementFromAreaInternal(areaEval, i10, i11);
        if (valueEvalChooseSingleElementFromAreaInternal instanceof ErrorEval) {
            throw new EvaluationException((ErrorEval) valueEvalChooseSingleElementFromAreaInternal);
        }
        return valueEvalChooseSingleElementFromAreaInternal;
    }

    private static ValueEval chooseSingleElementFromAreaInternal(AreaEval areaEval, int i10, int i11) throws EvaluationException {
        if (areaEval.isColumn()) {
            if (areaEval.isRow()) {
                return areaEval.getRelativeValue(0, 0);
            }
            if (areaEval.containsRow(i10)) {
                return areaEval.getAbsoluteValue(i10, areaEval.getFirstColumn());
            }
            throw EvaluationException.invalidValue();
        }
        if (areaEval.isRow()) {
            if (areaEval.containsColumn(i11)) {
                return areaEval.getAbsoluteValue(areaEval.getFirstRow(), i11);
            }
            throw EvaluationException.invalidValue();
        }
        if (areaEval.containsRow(i10) && areaEval.containsColumn(i11)) {
            return areaEval.getAbsoluteValue(areaEval.getFirstRow(), areaEval.getFirstColumn());
        }
        throw EvaluationException.invalidValue();
    }

    public static Boolean coerceValueToBoolean(ValueEval valueEval, boolean z4) throws EvaluationException {
        BlankEval blankEval;
        if (valueEval == null || valueEval == (blankEval = BlankEval.instance)) {
            return null;
        }
        if (valueEval instanceof BoolEval) {
            return Boolean.valueOf(((BoolEval) valueEval).getBooleanValue());
        }
        if (valueEval == blankEval) {
            return null;
        }
        if (valueEval instanceof StringEval) {
            if (z4) {
                return null;
            }
            String stringValue = ((StringEval) valueEval).getStringValue();
            if (stringValue.equalsIgnoreCase(a.f20365i)) {
                return Boolean.TRUE;
            }
            if (stringValue.equalsIgnoreCase("false")) {
                return Boolean.FALSE;
            }
            throw new EvaluationException(ErrorEval.VALUE_INVALID);
        }
        if (!(valueEval instanceof NumericValueEval)) {
            if (valueEval instanceof ErrorEval) {
                throw new EvaluationException((ErrorEval) valueEval);
            }
            throw new RuntimeException(j.i(valueEval, new StringBuilder("Unexpected eval ("), ")"));
        }
        double numberValue = ((NumericValueEval) valueEval).getNumberValue();
        if (Double.isNaN(numberValue)) {
            throw new EvaluationException(ErrorEval.VALUE_INVALID);
        }
        return Boolean.valueOf(numberValue != 0.0d);
    }

    public static double coerceValueToDouble(ValueEval valueEval) throws EvaluationException {
        if (valueEval == BlankEval.instance) {
            return 0.0d;
        }
        if (valueEval instanceof NumericValueEval) {
            return ((NumericValueEval) valueEval).getNumberValue();
        }
        if (!(valueEval instanceof StringEval)) {
            throw new RuntimeException(j.i(valueEval, new StringBuilder("Unexpected arg eval type ("), ")"));
        }
        Double d = parseDouble(((StringEval) valueEval).getStringValue());
        if (d != null) {
            return d.doubleValue();
        }
        throw EvaluationException.invalidValue();
    }

    public static int coerceValueToInt(ValueEval valueEval) throws EvaluationException {
        if (valueEval == BlankEval.instance) {
            return 0;
        }
        return (int) Math.floor(coerceValueToDouble(valueEval));
    }

    public static String coerceValueToString(ValueEval valueEval) {
        if (valueEval instanceof StringValueEval) {
            return ((StringValueEval) valueEval).getStringValue();
        }
        if (valueEval == BlankEval.instance) {
            return "";
        }
        throw new IllegalArgumentException(j.i(valueEval, new StringBuilder("Unexpected eval class ("), ")"));
    }

    public static ValueEval getSingleValue(ValueEval valueEval, int i10, int i11) throws EvaluationException {
        if (valueEval instanceof RefEval) {
            valueEval = ((RefEval) valueEval).getInnerValueEval();
        } else if (valueEval instanceof AreaEval) {
            valueEval = chooseSingleElementFromArea((AreaEval) valueEval, i10, i11);
        }
        if (valueEval instanceof ErrorEval) {
            throw new EvaluationException((ErrorEval) valueEval);
        }
        return valueEval;
    }

    public static Double parseDouble(String str) {
        if (Pattern.matches(fpRegex, str)) {
            try {
                return Double.valueOf(Double.parseDouble(str));
            } catch (NumberFormatException unused) {
            }
        }
        return null;
    }
}
