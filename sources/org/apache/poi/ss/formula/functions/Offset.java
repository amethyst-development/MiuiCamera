package org.apache.poi.ss.formula.functions;

import A.W;
import A.X;
import org.apache.poi.ss.formula.eval.AreaEval;
import org.apache.poi.ss.formula.eval.ErrorEval;
import org.apache.poi.ss.formula.eval.EvaluationException;
import org.apache.poi.ss.formula.eval.OperandResolver;
import org.apache.poi.ss.formula.eval.RefEval;
import org.apache.poi.ss.formula.eval.ValueEval;

/* JADX INFO: loaded from: classes7.dex */
public final class Offset implements Function {
    private static final int LAST_VALID_COLUMN_INDEX = 255;
    private static final int LAST_VALID_ROW_INDEX = 65535;

    public static final class LinearOffsetRange {
        private final int _length;
        private final int _offset;

        public LinearOffsetRange(int i10, int i11) {
            if (i11 == 0) {
                throw new RuntimeException("length may not be zero");
            }
            this._offset = i10;
            this._length = i11;
        }

        public short getFirstIndex() {
            return (short) this._offset;
        }

        public short getLastIndex() {
            return (short) ((this._offset + this._length) - 1);
        }

        public boolean isOutOfBounds(int i10, int i11) {
            return this._offset < i10 || getLastIndex() > i11;
        }

        public LinearOffsetRange normaliseAndTranslate(int i10) {
            int i11 = this._length;
            return i11 > 0 ? i10 == 0 ? this : new LinearOffsetRange(i10 + this._offset, i11) : new LinearOffsetRange(i10 + this._offset + i11 + 1, -i11);
        }

        public String toString() {
            StringBuffer stringBuffer = new StringBuffer(64);
            X.l(LinearOffsetRange.class, stringBuffer, " [");
            stringBuffer.append(this._offset);
            stringBuffer.append("...");
            return W.g(stringBuffer, "]", getLastIndex());
        }
    }

    private static AreaEval createOffset(BaseRef baseRef, LinearOffsetRange linearOffsetRange, LinearOffsetRange linearOffsetRange2) throws EvaluationException {
        LinearOffsetRange linearOffsetRangeNormaliseAndTranslate = linearOffsetRange.normaliseAndTranslate(baseRef.getFirstRowIndex());
        LinearOffsetRange linearOffsetRangeNormaliseAndTranslate2 = linearOffsetRange2.normaliseAndTranslate(baseRef.getFirstColumnIndex());
        if (linearOffsetRangeNormaliseAndTranslate.isOutOfBounds(0, 65535)) {
            throw new EvaluationException(ErrorEval.REF_INVALID);
        }
        if (linearOffsetRangeNormaliseAndTranslate2.isOutOfBounds(0, 255)) {
            throw new EvaluationException(ErrorEval.REF_INVALID);
        }
        return baseRef.offset(linearOffsetRange.getFirstIndex(), linearOffsetRange.getLastIndex(), linearOffsetRange2.getFirstIndex(), linearOffsetRange2.getLastIndex());
    }

    private static BaseRef evaluateBaseRef(ValueEval valueEval) throws EvaluationException {
        if (valueEval instanceof RefEval) {
            return new BaseRef((RefEval) valueEval);
        }
        if (valueEval instanceof AreaEval) {
            return new BaseRef((AreaEval) valueEval);
        }
        if (valueEval instanceof ErrorEval) {
            throw new EvaluationException((ErrorEval) valueEval);
        }
        throw new EvaluationException(ErrorEval.VALUE_INVALID);
    }

    public static int evaluateIntArg(ValueEval valueEval, int i10, int i11) throws EvaluationException {
        return OperandResolver.coerceValueToInt(OperandResolver.getSingleValue(valueEval, i10, i11));
    }

    @Override // org.apache.poi.ss.formula.functions.Function
    public ValueEval evaluate(ValueEval[] valueEvalArr, int i10, int i11) {
        if (valueEvalArr.length < 3 || valueEvalArr.length > 5) {
            return ErrorEval.VALUE_INVALID;
        }
        try {
            BaseRef baseRefEvaluateBaseRef = evaluateBaseRef(valueEvalArr[0]);
            int iEvaluateIntArg = evaluateIntArg(valueEvalArr[1], i10, i11);
            int iEvaluateIntArg2 = evaluateIntArg(valueEvalArr[2], i10, i11);
            int height = baseRefEvaluateBaseRef.getHeight();
            int width = baseRefEvaluateBaseRef.getWidth();
            int length = valueEvalArr.length;
            if (length == 4) {
                height = evaluateIntArg(valueEvalArr[3], i10, i11);
            } else if (length == 5) {
                width = evaluateIntArg(valueEvalArr[4], i10, i11);
                height = evaluateIntArg(valueEvalArr[3], i10, i11);
            }
            if (height != 0 && width != 0) {
                return createOffset(baseRefEvaluateBaseRef, new LinearOffsetRange(iEvaluateIntArg, height), new LinearOffsetRange(iEvaluateIntArg2, width));
            }
            return ErrorEval.REF_INVALID;
        } catch (EvaluationException e) {
            return e.getErrorEval();
        }
    }

    public static final class BaseRef {
        private final AreaEval _areaEval;
        private final int _firstColumnIndex;
        private final int _firstRowIndex;
        private final int _height;
        private final RefEval _refEval;
        private final int _width;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public BaseRef(RefEval refEval) {
            this._refEval = refEval;
            this._areaEval = null;
            this._firstRowIndex = refEval.getRow();
            this._firstColumnIndex = refEval.getColumn();
            this._height = 1;
            this._width = 1;
        }

        public int getFirstColumnIndex() {
            return this._firstColumnIndex;
        }

        public int getFirstRowIndex() {
            return this._firstRowIndex;
        }

        public int getHeight() {
            return this._height;
        }

        public int getWidth() {
            return this._width;
        }

        public AreaEval offset(int i10, int i11, int i12, int i13) {
            RefEval refEval = this._refEval;
            return refEval == null ? this._areaEval.offset(i10, i11, i12, i13) : refEval.offset(i10, i11, i12, i13);
        }

        public BaseRef(AreaEval areaEval) {
            this._refEval = null;
            this._areaEval = areaEval;
            this._firstRowIndex = areaEval.getFirstRow();
            this._firstColumnIndex = areaEval.getFirstColumn();
            this._height = (areaEval.getLastRow() - areaEval.getFirstRow()) + 1;
            this._width = (areaEval.getLastColumn() - areaEval.getFirstColumn()) + 1;
        }
    }
}
