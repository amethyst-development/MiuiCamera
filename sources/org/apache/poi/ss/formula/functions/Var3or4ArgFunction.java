package org.apache.poi.ss.formula.functions;

import org.apache.poi.ss.formula.eval.ErrorEval;
import org.apache.poi.ss.formula.eval.ValueEval;

/* JADX INFO: loaded from: classes7.dex */
abstract class Var3or4ArgFunction implements Function3Arg, Function4Arg {
    @Override // org.apache.poi.ss.formula.functions.Function
    public final ValueEval evaluate(ValueEval[] valueEvalArr, int i10, int i11) {
        int length = valueEvalArr.length;
        return length != 3 ? length != 4 ? ErrorEval.VALUE_INVALID : evaluate(i10, i11, valueEvalArr[0], valueEvalArr[1], valueEvalArr[2], valueEvalArr[3]) : evaluate(i10, i11, valueEvalArr[0], valueEvalArr[1], valueEvalArr[2]);
    }
}
