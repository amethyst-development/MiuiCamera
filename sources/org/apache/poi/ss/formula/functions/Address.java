package org.apache.poi.ss.formula.functions;

import org.apache.poi.ss.formula.SheetNameFormatter;
import org.apache.poi.ss.formula.eval.ErrorEval;
import org.apache.poi.ss.formula.eval.EvaluationException;
import org.apache.poi.ss.formula.eval.MissingArgEval;
import org.apache.poi.ss.formula.eval.OperandResolver;
import org.apache.poi.ss.formula.eval.StringEval;
import org.apache.poi.ss.formula.eval.ValueEval;
import org.apache.poi.ss.util.CellReference;

/* JADX INFO: loaded from: classes7.dex */
public class Address implements Function {
    public static final int REF_ABSOLUTE = 1;
    public static final int REF_RELATIVE = 4;
    public static final int REF_ROW_ABSOLUTE_COLUMN_RELATIVE = 2;
    public static final int REF_ROW_RELATIVE_RELATIVE_ABSOLUTE = 3;

    /* JADX WARN: Removed duplicated region for block: B:42:0x0082 A[Catch: EvaluationException -> 0x0029, TryCatch #0 {EvaluationException -> 0x0029, blocks: (B:8:0x000b, B:10:0x001d, B:12:0x0023, B:28:0x004a, B:30:0x004d, B:33:0x0058, B:34:0x005f, B:36:0x0063, B:39:0x006e, B:40:0x0072, B:42:0x0082, B:43:0x008a, B:23:0x003a, B:24:0x0041), top: B:49:0x000b }] */
    @Override // org.apache.poi.ss.formula.functions.Function
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ValueEval evaluate(ValueEval[] valueEvalArr, int i10, int i11) {
        boolean z4;
        boolean z7;
        String strCoerceValueToString;
        ValueEval singleValue;
        ValueEval singleValue2;
        ValueEval valueEval;
        if (valueEvalArr.length < 2 || valueEvalArr.length > 5) {
            return ErrorEval.VALUE_INVALID;
        }
        try {
            int iSingleOperandEvaluate = (int) NumericFunction.singleOperandEvaluate(valueEvalArr[0], i10, i11);
            int iSingleOperandEvaluate2 = (int) NumericFunction.singleOperandEvaluate(valueEvalArr[1], i10, i11);
            int iSingleOperandEvaluate3 = (valueEvalArr.length <= 2 || (valueEval = valueEvalArr[2]) == MissingArgEval.instance) ? 1 : (int) NumericFunction.singleOperandEvaluate(valueEval, i10, i11);
            if (iSingleOperandEvaluate3 != 1) {
                if (iSingleOperandEvaluate3 == 2) {
                    z7 = false;
                    z4 = true;
                } else if (iSingleOperandEvaluate3 == 3) {
                    z4 = false;
                    z7 = true;
                } else {
                    if (iSingleOperandEvaluate3 != 4) {
                        throw new EvaluationException(ErrorEval.VALUE_INVALID);
                    }
                    z4 = false;
                }
                if (valueEvalArr.length > 3 && (singleValue2 = OperandResolver.getSingleValue(valueEvalArr[3], i10, i11)) != MissingArgEval.instance) {
                    OperandResolver.coerceValueToBoolean(singleValue2, false).getClass();
                }
                strCoerceValueToString = null;
                if (valueEvalArr.length == 5 && (singleValue = OperandResolver.getSingleValue(valueEvalArr[4], i10, i11)) != MissingArgEval.instance) {
                    strCoerceValueToString = OperandResolver.coerceValueToString(singleValue);
                }
                CellReference cellReference = new CellReference(iSingleOperandEvaluate - 1, iSingleOperandEvaluate2 - 1, z4, z7);
                StringBuffer stringBuffer = new StringBuffer(32);
                if (strCoerceValueToString != null) {
                    SheetNameFormatter.appendFormat(stringBuffer, strCoerceValueToString);
                    stringBuffer.append('!');
                }
                stringBuffer.append(cellReference.formatAsString());
                return new StringEval(stringBuffer.toString());
            }
            z4 = true;
            z7 = z4;
            if (valueEvalArr.length > 3) {
                OperandResolver.coerceValueToBoolean(singleValue2, false).getClass();
            }
            strCoerceValueToString = null;
            if (valueEvalArr.length == 5) {
                strCoerceValueToString = OperandResolver.coerceValueToString(singleValue);
            }
            CellReference cellReference2 = new CellReference(iSingleOperandEvaluate - 1, iSingleOperandEvaluate2 - 1, z4, z7);
            StringBuffer stringBuffer2 = new StringBuffer(32);
            if (strCoerceValueToString != null) {
            }
            stringBuffer2.append(cellReference2.formatAsString());
            return new StringEval(stringBuffer2.toString());
        } catch (EvaluationException e) {
            return e.getErrorEval();
        }
    }
}
