package org.apache.poi.ss.formula;

import K2.j;
import org.apache.poi.ss.formula.eval.NameEval;
import org.apache.poi.ss.formula.eval.NameXEval;
import org.apache.poi.ss.formula.eval.NotImplementedException;
import org.apache.poi.ss.formula.eval.ValueEval;
import org.apache.poi.ss.formula.functions.FreeRefFunction;

/* JADX INFO: loaded from: classes7.dex */
final class UserDefinedFunction implements FreeRefFunction {
    public static final FreeRefFunction instance = new UserDefinedFunction();

    private UserDefinedFunction() {
    }

    @Override // org.apache.poi.ss.formula.functions.FreeRefFunction
    public ValueEval evaluate(ValueEval[] valueEvalArr, OperationEvaluationContext operationEvaluationContext) {
        String strResolveNameXText;
        int length = valueEvalArr.length;
        if (length < 1) {
            throw new RuntimeException("function name argument missing");
        }
        ValueEval valueEval = valueEvalArr[0];
        if (valueEval instanceof NameEval) {
            strResolveNameXText = ((NameEval) valueEval).getFunctionName();
        } else {
            if (!(valueEval instanceof NameXEval)) {
                throw new RuntimeException(j.i(valueEval, new StringBuilder("First argument should be a NameEval, but got ("), ")"));
            }
            strResolveNameXText = operationEvaluationContext.getWorkbook().resolveNameXText(((NameXEval) valueEval).getPtg());
        }
        FreeRefFunction freeRefFunctionFindUserDefinedFunction = operationEvaluationContext.findUserDefinedFunction(strResolveNameXText);
        if (freeRefFunctionFindUserDefinedFunction == null) {
            throw new NotImplementedException(strResolveNameXText);
        }
        int i10 = length - 1;
        ValueEval[] valueEvalArr2 = new ValueEval[i10];
        System.arraycopy(valueEvalArr, 1, valueEvalArr2, 0, i10);
        return freeRefFunctionFindUserDefinedFunction.evaluate(valueEvalArr2, operationEvaluationContext);
    }
}
