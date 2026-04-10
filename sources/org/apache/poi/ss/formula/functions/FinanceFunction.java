package org.apache.poi.ss.formula.functions;

import org.apache.poi.ss.formula.eval.BoolEval;
import org.apache.poi.ss.formula.eval.ErrorEval;
import org.apache.poi.ss.formula.eval.EvaluationException;
import org.apache.poi.ss.formula.eval.NumberEval;
import org.apache.poi.ss.formula.eval.ValueEval;

/* JADX INFO: loaded from: classes7.dex */
public abstract class FinanceFunction implements Function3Arg, Function4Arg {
    private static final ValueEval DEFAULT_ARG3 = NumberEval.ZERO;
    private static final ValueEval DEFAULT_ARG4 = BoolEval.FALSE;
    public static final Function FV = new FinanceFunction() { // from class: org.apache.poi.ss.formula.functions.FinanceFunction.1
        @Override // org.apache.poi.ss.formula.functions.FinanceFunction
        public double evaluate(double d, double d10, double d11, double d12, boolean z4) {
            return FinanceLib.fv(d, d10, d11, d12, z4);
        }
    };
    public static final Function NPER = new FinanceFunction() { // from class: org.apache.poi.ss.formula.functions.FinanceFunction.2
        @Override // org.apache.poi.ss.formula.functions.FinanceFunction
        public double evaluate(double d, double d10, double d11, double d12, boolean z4) {
            return FinanceLib.nper(d, d10, d11, d12, z4);
        }
    };
    public static final Function PMT = new FinanceFunction() { // from class: org.apache.poi.ss.formula.functions.FinanceFunction.3
        @Override // org.apache.poi.ss.formula.functions.FinanceFunction
        public double evaluate(double d, double d10, double d11, double d12, boolean z4) {
            return FinanceLib.pmt(d, d10, d11, d12, z4);
        }
    };
    public static final Function PV = new FinanceFunction() { // from class: org.apache.poi.ss.formula.functions.FinanceFunction.4
        @Override // org.apache.poi.ss.formula.functions.FinanceFunction
        public double evaluate(double d, double d10, double d11, double d12, boolean z4) {
            return FinanceLib.pv(d, d10, d11, d12, z4);
        }
    };

    public abstract double evaluate(double d, double d10, double d11, double d12, boolean z4) throws EvaluationException;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.apache.poi.ss.formula.functions.Function3Arg
    public ValueEval evaluate(int i10, int i11, ValueEval valueEval, ValueEval valueEval2, ValueEval valueEval3) {
        return evaluate(i10, i11, valueEval, valueEval2, valueEval3, DEFAULT_ARG3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // org.apache.poi.ss.formula.functions.Function4Arg
    public ValueEval evaluate(int i10, int i11, ValueEval valueEval, ValueEval valueEval2, ValueEval valueEval3, ValueEval valueEval4) {
        return evaluate(i10, i11, valueEval, valueEval2, valueEval3, valueEval4, DEFAULT_ARG4);
    }

    public ValueEval evaluate(int i10, int i11, ValueEval valueEval, ValueEval valueEval2, ValueEval valueEval3, ValueEval valueEval4, ValueEval valueEval5) {
        try {
            double dEvaluate = evaluate(NumericFunction.singleOperandEvaluate(valueEval, i10, i11), NumericFunction.singleOperandEvaluate(valueEval2, i10, i11), NumericFunction.singleOperandEvaluate(valueEval3, i10, i11), NumericFunction.singleOperandEvaluate(valueEval4, i10, i11), NumericFunction.singleOperandEvaluate(valueEval5, i10, i11) != 0.0d);
            NumericFunction.checkValue(dEvaluate);
            return new NumberEval(dEvaluate);
        } catch (EvaluationException e) {
            return e.getErrorEval();
        }
    }

    @Override // org.apache.poi.ss.formula.functions.Function
    public ValueEval evaluate(ValueEval[] valueEvalArr, int i10, int i11) {
        int length = valueEvalArr.length;
        if (length == 3) {
            return evaluate(i10, i11, valueEvalArr[0], valueEvalArr[1], valueEvalArr[2], DEFAULT_ARG3, DEFAULT_ARG4);
        }
        if (length == 4) {
            return evaluate(i10, i11, valueEvalArr[0], valueEvalArr[1], valueEvalArr[2], valueEvalArr[3], DEFAULT_ARG4);
        }
        if (length != 5) {
            return ErrorEval.VALUE_INVALID;
        }
        return evaluate(i10, i11, valueEvalArr[0], valueEvalArr[1], valueEvalArr[2], valueEvalArr[3], valueEvalArr[4]);
    }

    public double evaluate(double[] dArr) throws EvaluationException {
        double d;
        double d10;
        int length = dArr.length;
        if (length != 3) {
            if (length == 4) {
                d = 0.0d;
            } else if (length == 5) {
                d = dArr[4];
            } else {
                throw new IllegalStateException("Wrong number of arguments");
            }
            d10 = dArr[3];
        } else {
            d = 0.0d;
            d10 = 0.0d;
        }
        return evaluate(dArr[0], dArr[1], dArr[2], d10, d != 0.0d);
    }
}
