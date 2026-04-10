package org.apache.poi.ss.formula.functions;

import org.apache.poi.ss.formula.eval.BoolEval;
import org.apache.poi.ss.formula.eval.ErrorEval;
import org.apache.poi.ss.formula.eval.EvaluationException;
import org.apache.poi.ss.formula.eval.NumberEval;
import org.apache.poi.ss.formula.eval.OperandResolver;
import org.apache.poi.ss.formula.eval.StringEval;
import org.apache.poi.ss.formula.eval.ValueEval;
import org.apache.poi.ss.usermodel.DataFormatter;

/* JADX INFO: loaded from: classes7.dex */
public abstract class TextFunction implements Function {
    protected static final String EMPTY_STRING = "";
    protected static final DataFormatter formatter = new DataFormatter();
    public static final Function CHAR = new Fixed1ArgFunction() { // from class: org.apache.poi.ss.formula.functions.TextFunction.1
        @Override // org.apache.poi.ss.formula.functions.Function1Arg
        public ValueEval evaluate(int i10, int i11, ValueEval valueEval) {
            try {
                int iEvaluateIntArg = TextFunction.evaluateIntArg(valueEval, i10, i11);
                if (iEvaluateIntArg < 0 || iEvaluateIntArg >= 256) {
                    throw new EvaluationException(ErrorEval.VALUE_INVALID);
                }
                return new StringEval(String.valueOf((char) iEvaluateIntArg));
            } catch (EvaluationException e) {
                return e.getErrorEval();
            }
        }
    };
    public static final Function LEN = new SingleArgTextFunc() { // from class: org.apache.poi.ss.formula.functions.TextFunction.2
        @Override // org.apache.poi.ss.formula.functions.TextFunction.SingleArgTextFunc
        public ValueEval evaluate(String str) {
            return new NumberEval(str.length());
        }
    };
    public static final Function LOWER = new SingleArgTextFunc() { // from class: org.apache.poi.ss.formula.functions.TextFunction.3
        @Override // org.apache.poi.ss.formula.functions.TextFunction.SingleArgTextFunc
        public ValueEval evaluate(String str) {
            return new StringEval(str.toLowerCase());
        }
    };
    public static final Function UPPER = new SingleArgTextFunc() { // from class: org.apache.poi.ss.formula.functions.TextFunction.4
        @Override // org.apache.poi.ss.formula.functions.TextFunction.SingleArgTextFunc
        public ValueEval evaluate(String str) {
            return new StringEval(str.toUpperCase());
        }
    };
    public static final Function TRIM = new SingleArgTextFunc() { // from class: org.apache.poi.ss.formula.functions.TextFunction.5
        @Override // org.apache.poi.ss.formula.functions.TextFunction.SingleArgTextFunc
        public ValueEval evaluate(String str) {
            return new StringEval(str.trim());
        }
    };
    public static final Function CLEAN = new SingleArgTextFunc() { // from class: org.apache.poi.ss.formula.functions.TextFunction.6
        private boolean isPrintable(char c6) {
            return c6 >= ' ';
        }

        @Override // org.apache.poi.ss.formula.functions.TextFunction.SingleArgTextFunc
        public ValueEval evaluate(String str) {
            StringBuilder sb2 = new StringBuilder();
            for (int i10 = 0; i10 < str.length(); i10++) {
                char cCharAt = str.charAt(i10);
                if (isPrintable(cCharAt)) {
                    sb2.append(cCharAt);
                }
            }
            return new StringEval(sb2.toString());
        }
    };
    public static final Function MID = new Fixed3ArgFunction() { // from class: org.apache.poi.ss.formula.functions.TextFunction.7
        @Override // org.apache.poi.ss.formula.functions.Function3Arg
        public ValueEval evaluate(int i10, int i11, ValueEval valueEval, ValueEval valueEval2, ValueEval valueEval3) {
            try {
                String strEvaluateStringArg = TextFunction.evaluateStringArg(valueEval, i10, i11);
                int iEvaluateIntArg = TextFunction.evaluateIntArg(valueEval2, i10, i11);
                int iEvaluateIntArg2 = TextFunction.evaluateIntArg(valueEval3, i10, i11);
                int i12 = iEvaluateIntArg - 1;
                if (i12 >= 0 && iEvaluateIntArg2 >= 0) {
                    int length = strEvaluateStringArg.length();
                    return (iEvaluateIntArg2 < 0 || i12 > length) ? new StringEval("") : new StringEval(strEvaluateStringArg.substring(i12, Math.min(iEvaluateIntArg2 + i12, length)));
                }
                return ErrorEval.VALUE_INVALID;
            } catch (EvaluationException e) {
                return e.getErrorEval();
            }
        }
    };
    public static final Function LEFT = new LeftRight(true);
    public static final Function RIGHT = new LeftRight(false);
    public static final Function CONCATENATE = new Function() { // from class: org.apache.poi.ss.formula.functions.TextFunction.8
        @Override // org.apache.poi.ss.formula.functions.Function
        public ValueEval evaluate(ValueEval[] valueEvalArr, int i10, int i11) {
            StringBuilder sb2 = new StringBuilder();
            for (ValueEval valueEval : valueEvalArr) {
                try {
                    sb2.append(TextFunction.evaluateStringArg(valueEval, i10, i11));
                } catch (EvaluationException e) {
                    return e.getErrorEval();
                }
            }
            return new StringEval(sb2.toString());
        }
    };
    public static final Function EXACT = new Fixed2ArgFunction() { // from class: org.apache.poi.ss.formula.functions.TextFunction.9
        @Override // org.apache.poi.ss.formula.functions.Function2Arg
        public ValueEval evaluate(int i10, int i11, ValueEval valueEval, ValueEval valueEval2) {
            try {
                return BoolEval.valueOf(TextFunction.evaluateStringArg(valueEval, i10, i11).equals(TextFunction.evaluateStringArg(valueEval2, i10, i11)));
            } catch (EvaluationException e) {
                return e.getErrorEval();
            }
        }
    };
    public static final Function TEXT = new Fixed2ArgFunction() { // from class: org.apache.poi.ss.formula.functions.TextFunction.10
        @Override // org.apache.poi.ss.formula.functions.Function2Arg
        public ValueEval evaluate(int i10, int i11, ValueEval valueEval, ValueEval valueEval2) {
            try {
                try {
                    return new StringEval(TextFunction.formatter.formatRawCellContents(TextFunction.evaluateDoubleArg(valueEval, i10, i11), -1, TextFunction.evaluateStringArg(valueEval2, i10, i11)));
                } catch (Exception unused) {
                    return ErrorEval.VALUE_INVALID;
                }
            } catch (EvaluationException e) {
                return e.getErrorEval();
            }
        }
    };
    public static final Function FIND = new SearchFind(true);
    public static final Function SEARCH = new SearchFind(false);

    public static final class LeftRight extends Var1or2ArgFunction {
        private static final ValueEval DEFAULT_ARG1 = new NumberEval(1.0d);
        private final boolean _isLeft;

        public LeftRight(boolean z4) {
            this._isLeft = z4;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // org.apache.poi.ss.formula.functions.Function1Arg
        public ValueEval evaluate(int i10, int i11, ValueEval valueEval) {
            return evaluate(i10, i11, valueEval, DEFAULT_ARG1);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        @Override // org.apache.poi.ss.formula.functions.Function2Arg
        public ValueEval evaluate(int i10, int i11, ValueEval valueEval, ValueEval valueEval2) {
            try {
                String strEvaluateStringArg = TextFunction.evaluateStringArg(valueEval, i10, i11);
                int iEvaluateIntArg = TextFunction.evaluateIntArg(valueEval2, i10, i11);
                if (iEvaluateIntArg < 0) {
                    return ErrorEval.VALUE_INVALID;
                }
                return new StringEval(this._isLeft ? strEvaluateStringArg.substring(0, Math.min(strEvaluateStringArg.length(), iEvaluateIntArg)) : strEvaluateStringArg.substring(Math.max(0, strEvaluateStringArg.length() - iEvaluateIntArg)));
            } catch (EvaluationException e) {
                return e.getErrorEval();
            }
        }
    }

    public static abstract class SingleArgTextFunc extends Fixed1ArgFunction {
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // org.apache.poi.ss.formula.functions.Function1Arg
        public ValueEval evaluate(int i10, int i11, ValueEval valueEval) {
            try {
                return evaluate(TextFunction.evaluateStringArg(valueEval, i10, i11));
            } catch (EvaluationException e) {
                return e.getErrorEval();
            }
        }

        public abstract ValueEval evaluate(String str);
    }

    public static final double evaluateDoubleArg(ValueEval valueEval, int i10, int i11) throws EvaluationException {
        return OperandResolver.coerceValueToDouble(OperandResolver.getSingleValue(valueEval, i10, i11));
    }

    public static final int evaluateIntArg(ValueEval valueEval, int i10, int i11) throws EvaluationException {
        return OperandResolver.coerceValueToInt(OperandResolver.getSingleValue(valueEval, i10, i11));
    }

    public static final String evaluateStringArg(ValueEval valueEval, int i10, int i11) throws EvaluationException {
        return OperandResolver.coerceValueToString(OperandResolver.getSingleValue(valueEval, i10, i11));
    }

    @Override // org.apache.poi.ss.formula.functions.Function
    public final ValueEval evaluate(ValueEval[] valueEvalArr, int i10, int i11) {
        try {
            return evaluateFunc(valueEvalArr, i10, i11);
        } catch (EvaluationException e) {
            return e.getErrorEval();
        }
    }

    public abstract ValueEval evaluateFunc(ValueEval[] valueEvalArr, int i10, int i11) throws EvaluationException;

    public static final class SearchFind extends Var2or3ArgFunction {
        private final boolean _isCaseSensitive;

        public SearchFind(boolean z4) {
            this._isCaseSensitive = z4;
        }

        private ValueEval eval(String str, String str2, int i10) {
            return (this._isCaseSensitive ? str.indexOf(str2, i10) : str.toUpperCase().indexOf(str2.toUpperCase(), i10)) == -1 ? ErrorEval.VALUE_INVALID : new NumberEval(r0 + 1);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // org.apache.poi.ss.formula.functions.Function2Arg
        public ValueEval evaluate(int i10, int i11, ValueEval valueEval, ValueEval valueEval2) {
            try {
                return eval(TextFunction.evaluateStringArg(valueEval2, i10, i11), TextFunction.evaluateStringArg(valueEval, i10, i11), 0);
            } catch (EvaluationException e) {
                return e.getErrorEval();
            }
        }

        @Override // org.apache.poi.ss.formula.functions.Function3Arg
        public ValueEval evaluate(int i10, int i11, ValueEval valueEval, ValueEval valueEval2, ValueEval valueEval3) {
            try {
                String strEvaluateStringArg = TextFunction.evaluateStringArg(valueEval, i10, i11);
                String strEvaluateStringArg2 = TextFunction.evaluateStringArg(valueEval2, i10, i11);
                int iEvaluateIntArg = TextFunction.evaluateIntArg(valueEval3, i10, i11) - 1;
                if (iEvaluateIntArg < 0) {
                    return ErrorEval.VALUE_INVALID;
                }
                return eval(strEvaluateStringArg2, strEvaluateStringArg, iEvaluateIntArg);
            } catch (EvaluationException e) {
                return e.getErrorEval();
            }
        }
    }
}
