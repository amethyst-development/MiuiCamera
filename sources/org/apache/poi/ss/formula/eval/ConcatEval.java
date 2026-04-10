package org.apache.poi.ss.formula.eval;

import K2.j;
import org.apache.poi.ss.formula.functions.Fixed2ArgFunction;
import org.apache.poi.ss.formula.functions.Function;

/* JADX INFO: loaded from: classes7.dex */
public final class ConcatEval extends Fixed2ArgFunction {
    public static final Function instance = new ConcatEval();

    private ConcatEval() {
    }

    private Object getText(ValueEval valueEval) {
        if (valueEval instanceof StringValueEval) {
            return ((StringValueEval) valueEval).getStringValue();
        }
        if (valueEval == BlankEval.instance) {
            return "";
        }
        throw new IllegalAccessError(j.i(valueEval, new StringBuilder("Unexpected value type ("), ")"));
    }

    /* JADX DEBUG: TODO: convert one arg to string using `String.valueOf()`, args: (wrap:java.lang.Object:INVOKE), (wrap:java.lang.Object:INVOKE) */
    @Override // org.apache.poi.ss.formula.functions.Function2Arg
    public ValueEval evaluate(int i10, int i11, ValueEval valueEval, ValueEval valueEval2) {
        try {
            ValueEval singleValue = OperandResolver.getSingleValue(valueEval, i10, i11);
            ValueEval singleValue2 = OperandResolver.getSingleValue(valueEval2, i10, i11);
            StringBuilder sb2 = new StringBuilder();
            sb2.append(getText(singleValue));
            sb2.append(getText(singleValue2));
            return new StringEval(sb2.toString());
        } catch (EvaluationException e) {
            return e.getErrorEval();
        }
    }
}
