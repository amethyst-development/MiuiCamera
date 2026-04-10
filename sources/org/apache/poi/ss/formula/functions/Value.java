package org.apache.poi.ss.formula.functions;

import org.apache.poi.ss.formula.eval.ErrorEval;
import org.apache.poi.ss.formula.eval.EvaluationException;
import org.apache.poi.ss.formula.eval.NumberEval;
import org.apache.poi.ss.formula.eval.OperandResolver;
import org.apache.poi.ss.formula.eval.ValueEval;
import org.apache.xmlbeans.impl.common.NameUtil;

/* JADX INFO: loaded from: classes7.dex */
public final class Value extends Fixed1ArgFunction {
    private static final int MIN_DISTANCE_BETWEEN_THOUSANDS_SEPARATOR = 4;
    private static final Double ZERO = new Double(0.0d);

    private static Double convertTextToNumber(String str) {
        int length = str.length();
        boolean z4 = false;
        int i10 = 0;
        boolean z7 = false;
        boolean z10 = false;
        boolean z11 = false;
        while (i10 < length) {
            char cCharAt = str.charAt(i10);
            if (Character.isDigit(cCharAt) || cCharAt == '.') {
                break;
            }
            if (cCharAt != ' ') {
                if (cCharAt != '$') {
                    if (cCharAt != '+') {
                        if (cCharAt != '-' || z10 || z11) {
                            return null;
                        }
                        z10 = true;
                    } else {
                        if (z10 || z11) {
                            return null;
                        }
                        z11 = true;
                    }
                } else {
                    if (z7) {
                        return null;
                    }
                    z7 = true;
                }
            }
            i10++;
        }
        if (i10 >= length) {
            if (z7 || z10 || z11) {
                return null;
            }
            return ZERO;
        }
        StringBuffer stringBuffer = new StringBuffer(length);
        int i11 = -32768;
        while (i10 < length) {
            char cCharAt2 = str.charAt(i10);
            if (Character.isDigit(cCharAt2)) {
                stringBuffer.append(cCharAt2);
            } else if (cCharAt2 != ' ') {
                if (cCharAt2 != ',') {
                    if (cCharAt2 != '.') {
                        if ((cCharAt2 != 'E' && cCharAt2 != 'e') || i10 - i11 < 4) {
                            return null;
                        }
                        stringBuffer.append(str.substring(i10));
                        i10 = length;
                    } else {
                        if (z4 || i10 - i11 < 4) {
                            return null;
                        }
                        stringBuffer.append(NameUtil.PERIOD);
                        z4 = true;
                    }
                } else {
                    if (z4 || i10 - i11 < 4) {
                        return null;
                    }
                    i11 = i10;
                }
            } else if (str.substring(i10).trim().length() > 0) {
                return null;
            }
            i10++;
        }
        if (!z4 && i10 - i11 < 4) {
            return null;
        }
        try {
            double d = Double.parseDouble(stringBuffer.toString());
            if (z10) {
                d = -d;
            }
            return new Double(d);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    @Override // org.apache.poi.ss.formula.functions.Function1Arg
    public ValueEval evaluate(int i10, int i11, ValueEval valueEval) {
        try {
            Double dConvertTextToNumber = convertTextToNumber(OperandResolver.coerceValueToString(OperandResolver.getSingleValue(valueEval, i10, i11)));
            return dConvertTextToNumber == null ? ErrorEval.VALUE_INVALID : new NumberEval(dConvertTextToNumber.doubleValue());
        } catch (EvaluationException e) {
            return e.getErrorEval();
        }
    }
}
