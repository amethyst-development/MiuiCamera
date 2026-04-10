package org.apache.poi.ss.formula.functions;

import A.Q;
import K2.j;
import org.apache.poi.ss.formula.TwoDEval;
import org.apache.poi.ss.formula.eval.ErrorEval;
import org.apache.poi.ss.formula.eval.EvaluationException;
import org.apache.poi.ss.formula.eval.NumberEval;
import org.apache.poi.ss.formula.eval.NumericValueEval;
import org.apache.poi.ss.formula.eval.OperandResolver;
import org.apache.poi.ss.formula.eval.RefEval;
import org.apache.poi.ss.formula.eval.StringEval;
import org.apache.poi.ss.formula.eval.ValueEval;
import org.apache.poi.ss.formula.functions.LookupUtils;

/* JADX INFO: loaded from: classes7.dex */
public final class Match extends Var2or3ArgFunction {

    public static final class SingleValueVector implements LookupUtils.ValueVector {
        private final ValueEval _value;

        public SingleValueVector(ValueEval valueEval) {
            this._value = valueEval;
        }

        @Override // org.apache.poi.ss.formula.functions.LookupUtils.ValueVector
        public ValueEval getItem(int i10) {
            if (i10 == 0) {
                return this._value;
            }
            throw new RuntimeException(j.g(i10, "Invalid index (", ") only zero is allowed"));
        }

        @Override // org.apache.poi.ss.formula.functions.LookupUtils.ValueVector
        public int getSize() {
            return 1;
        }
    }

    private static LookupUtils.LookupValueComparer createLookupComparer(ValueEval valueEval, boolean z4) {
        if (z4 && (valueEval instanceof StringEval)) {
            String stringValue = ((StringEval) valueEval).getStringValue();
            if (isLookupValueWild(stringValue)) {
                throw new RuntimeException(Q.e("Wildcard lookup values '", stringValue, "' not supported yet"));
            }
        }
        return LookupUtils.createLookupComparer(valueEval);
    }

    private static ValueEval eval(int i10, int i11, ValueEval valueEval, ValueEval valueEval2, double d) {
        try {
            return new NumberEval(findIndexOfValue(OperandResolver.getSingleValue(valueEval, i10, i11), evaluateLookupRange(valueEval2), d == 0.0d, d > 0.0d) + 1);
        } catch (EvaluationException e) {
            return e.getErrorEval();
        }
    }

    private static LookupUtils.ValueVector evaluateLookupRange(ValueEval valueEval) throws EvaluationException {
        if (valueEval instanceof RefEval) {
            return new SingleValueVector(((RefEval) valueEval).getInnerValueEval());
        }
        if (valueEval instanceof TwoDEval) {
            LookupUtils.ValueVector valueVectorCreateVector = LookupUtils.createVector((TwoDEval) valueEval);
            if (valueVectorCreateVector != null) {
                return valueVectorCreateVector;
            }
            throw new EvaluationException(ErrorEval.NA);
        }
        if (valueEval instanceof NumericValueEval) {
            throw new EvaluationException(ErrorEval.NA);
        }
        if (!(valueEval instanceof StringEval)) {
            throw new RuntimeException(j.i(valueEval, new StringBuilder("Unexpected eval type ("), ")"));
        }
        if (OperandResolver.parseDouble(((StringEval) valueEval).getStringValue()) == null) {
            throw new EvaluationException(ErrorEval.VALUE_INVALID);
        }
        throw new EvaluationException(ErrorEval.NA);
    }

    private static double evaluateMatchTypeArg(ValueEval valueEval, int i10, int i11) throws EvaluationException {
        ValueEval singleValue = OperandResolver.getSingleValue(valueEval, i10, i11);
        if (singleValue instanceof ErrorEval) {
            throw new EvaluationException((ErrorEval) singleValue);
        }
        if (singleValue instanceof NumericValueEval) {
            return ((NumericValueEval) singleValue).getNumberValue();
        }
        if (!(singleValue instanceof StringEval)) {
            throw new RuntimeException(j.i(singleValue, new StringBuilder("Unexpected match_type type ("), ")"));
        }
        Double d = OperandResolver.parseDouble(((StringEval) singleValue).getStringValue());
        if (d != null) {
            return d.doubleValue();
        }
        throw new EvaluationException(ErrorEval.VALUE_INVALID);
    }

    private static int findIndexOfValue(ValueEval valueEval, LookupUtils.ValueVector valueVector, boolean z4, boolean z7) throws EvaluationException {
        LookupUtils.LookupValueComparer lookupValueComparerCreateLookupComparer = createLookupComparer(valueEval, z4);
        int size = valueVector.getSize();
        int i10 = 0;
        if (z4) {
            while (i10 < size) {
                if (lookupValueComparerCreateLookupComparer.compareTo(valueVector.getItem(i10)).isEqual()) {
                    return i10;
                }
                i10++;
            }
            throw new EvaluationException(ErrorEval.NA);
        }
        if (z7) {
            for (int i11 = size - 1; i11 >= 0; i11--) {
                LookupUtils.CompareResult compareResultCompareTo = lookupValueComparerCreateLookupComparer.compareTo(valueVector.getItem(i11));
                if (!compareResultCompareTo.isTypeMismatch() && !compareResultCompareTo.isLessThan()) {
                    return i11;
                }
            }
            throw new EvaluationException(ErrorEval.NA);
        }
        while (i10 < size) {
            LookupUtils.CompareResult compareResultCompareTo2 = lookupValueComparerCreateLookupComparer.compareTo(valueVector.getItem(i10));
            if (compareResultCompareTo2.isEqual()) {
                return i10;
            }
            if (compareResultCompareTo2.isGreaterThan()) {
                if (i10 >= 1) {
                    return i10 - 1;
                }
                throw new EvaluationException(ErrorEval.NA);
            }
            i10++;
        }
        throw new EvaluationException(ErrorEval.NA);
    }

    private static boolean isLookupValueWild(String str) {
        return str.indexOf(63) >= 0 || str.indexOf(42) >= 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.apache.poi.ss.formula.functions.Function2Arg
    public ValueEval evaluate(int i10, int i11, ValueEval valueEval, ValueEval valueEval2) {
        return eval(i10, i11, valueEval, valueEval2, 1.0d);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // org.apache.poi.ss.formula.functions.Function3Arg
    public ValueEval evaluate(int i10, int i11, ValueEval valueEval, ValueEval valueEval2, ValueEval valueEval3) {
        try {
            return eval(i10, i11, valueEval, valueEval2, evaluateMatchTypeArg(valueEval3, i10, i11));
        } catch (EvaluationException unused) {
            return ErrorEval.REF_INVALID;
        }
    }
}
