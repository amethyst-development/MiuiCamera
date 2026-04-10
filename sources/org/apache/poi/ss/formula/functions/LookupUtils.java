package org.apache.poi.ss.formula.functions;

import A.X;
import K2.j;
import Mf.f;
import org.apache.poi.ss.formula.TwoDEval;
import org.apache.poi.ss.formula.eval.BlankEval;
import org.apache.poi.ss.formula.eval.BoolEval;
import org.apache.poi.ss.formula.eval.ErrorEval;
import org.apache.poi.ss.formula.eval.EvaluationException;
import org.apache.poi.ss.formula.eval.NumberEval;
import org.apache.poi.ss.formula.eval.NumericValueEval;
import org.apache.poi.ss.formula.eval.OperandResolver;
import org.apache.poi.ss.formula.eval.RefEval;
import org.apache.poi.ss.formula.eval.StringEval;
import org.apache.poi.ss.formula.eval.ValueEval;

/* JADX INFO: loaded from: classes7.dex */
final class LookupUtils {

    public static final class BinarySearchIndexes {
        private int _highIx;
        private int _lowIx = -1;

        public BinarySearchIndexes(int i10) {
            this._highIx = i10;
        }

        public int getHighIx() {
            return this._highIx;
        }

        public int getLowIx() {
            return this._lowIx;
        }

        public int getMidIx() {
            int i10 = this._highIx;
            int i11 = this._lowIx;
            int i12 = i10 - i11;
            if (i12 < 2) {
                return -1;
            }
            return (i12 / 2) + i11;
        }

        public void narrowSearch(int i10, boolean z4) {
            if (z4) {
                this._highIx = i10;
            } else {
                this._lowIx = i10;
            }
        }
    }

    public static final class BooleanLookupComparer extends LookupValueComparerBase {
        private boolean _value;

        public BooleanLookupComparer(BoolEval boolEval) {
            super(boolEval);
            this._value = boolEval.getBooleanValue();
        }

        @Override // org.apache.poi.ss.formula.functions.LookupUtils.LookupValueComparerBase
        public CompareResult compareSameType(ValueEval valueEval) {
            boolean booleanValue = ((BoolEval) valueEval).getBooleanValue();
            boolean z4 = this._value;
            return z4 == booleanValue ? CompareResult.EQUAL : z4 ? CompareResult.GREATER_THAN : CompareResult.LESS_THAN;
        }

        @Override // org.apache.poi.ss.formula.functions.LookupUtils.LookupValueComparerBase
        public String getValueAsString() {
            return String.valueOf(this._value);
        }
    }

    public static final class ColumnVector implements ValueVector {
        private final int _columnIndex;
        private final int _size;
        private final TwoDEval _tableArray;

        public ColumnVector(TwoDEval twoDEval, int i10) {
            this._columnIndex = i10;
            int width = twoDEval.getWidth() - 1;
            if (i10 < 0 || i10 > width) {
                throw new IllegalArgumentException(X.g(i10, width, "Specified column index (", ") is outside the allowed range (0..", ")"));
            }
            this._tableArray = twoDEval;
            this._size = twoDEval.getHeight();
        }

        @Override // org.apache.poi.ss.formula.functions.LookupUtils.ValueVector
        public ValueEval getItem(int i10) {
            if (i10 <= this._size) {
                return this._tableArray.getValue(i10, this._columnIndex);
            }
            StringBuilder sbG = f.g(i10, "Specified index (", ") is outside the allowed range (0..");
            sbG.append(this._size - 1);
            sbG.append(")");
            throw new ArrayIndexOutOfBoundsException(sbG.toString());
        }

        @Override // org.apache.poi.ss.formula.functions.LookupUtils.ValueVector
        public int getSize() {
            return this._size;
        }
    }

    public static final class CompareResult {
        private final boolean _isEqual;
        private final boolean _isGreaterThan;
        private final boolean _isLessThan;
        private final boolean _isTypeMismatch;
        public static final CompareResult TYPE_MISMATCH = new CompareResult(true, 0);
        public static final CompareResult LESS_THAN = new CompareResult(false, -1);
        public static final CompareResult EQUAL = new CompareResult(false, 0);
        public static final CompareResult GREATER_THAN = new CompareResult(false, 1);

        private CompareResult(boolean z4, int i10) {
            if (z4) {
                this._isTypeMismatch = true;
                this._isLessThan = false;
                this._isEqual = false;
                this._isGreaterThan = false;
                return;
            }
            this._isTypeMismatch = false;
            this._isLessThan = i10 < 0;
            this._isEqual = i10 == 0;
            this._isGreaterThan = i10 > 0;
        }

        private String formatAsString() {
            return this._isTypeMismatch ? "TYPE_MISMATCH" : this._isLessThan ? "LESS_THAN" : this._isEqual ? "EQUAL" : this._isGreaterThan ? "GREATER_THAN" : "??error??";
        }

        public static final CompareResult valueOf(int i10) {
            return i10 < 0 ? LESS_THAN : i10 > 0 ? GREATER_THAN : EQUAL;
        }

        public boolean isEqual() {
            return this._isEqual;
        }

        public boolean isGreaterThan() {
            return this._isGreaterThan;
        }

        public boolean isLessThan() {
            return this._isLessThan;
        }

        public boolean isTypeMismatch() {
            return this._isTypeMismatch;
        }

        public String toString() {
            StringBuffer stringBuffer = new StringBuffer(64);
            X.l(CompareResult.class, stringBuffer, " [");
            return f.f(stringBuffer, formatAsString(), "]");
        }
    }

    public interface LookupValueComparer {
        CompareResult compareTo(ValueEval valueEval);
    }

    public static abstract class LookupValueComparerBase implements LookupValueComparer {
        private final Class<? extends ValueEval> _targetClass;

        /* JADX DEBUG: Type inference failed for r1v2. Raw type applied. Possible types: java.lang.Class<?>, java.lang.Class<? extends org.apache.poi.ss.formula.eval.ValueEval> */
        public LookupValueComparerBase(ValueEval valueEval) {
            if (valueEval == null) {
                throw new RuntimeException("targetValue cannot be null");
            }
            this._targetClass = valueEval.getClass();
        }

        public abstract CompareResult compareSameType(ValueEval valueEval);

        @Override // org.apache.poi.ss.formula.functions.LookupUtils.LookupValueComparer
        public final CompareResult compareTo(ValueEval valueEval) {
            if (valueEval != null) {
                return this._targetClass != valueEval.getClass() ? CompareResult.TYPE_MISMATCH : compareSameType(valueEval);
            }
            throw new RuntimeException("compare to value cannot be null");
        }

        public abstract String getValueAsString();

        public String toString() {
            StringBuffer stringBuffer = new StringBuffer(64);
            stringBuffer.append(getClass().getName());
            stringBuffer.append(" [");
            return f.f(stringBuffer, getValueAsString(), "]");
        }
    }

    public static final class NumberLookupComparer extends LookupValueComparerBase {
        private double _value;

        public NumberLookupComparer(NumberEval numberEval) {
            super(numberEval);
            this._value = numberEval.getNumberValue();
        }

        @Override // org.apache.poi.ss.formula.functions.LookupUtils.LookupValueComparerBase
        public CompareResult compareSameType(ValueEval valueEval) {
            return CompareResult.valueOf(Double.compare(this._value, ((NumberEval) valueEval).getNumberValue()));
        }

        @Override // org.apache.poi.ss.formula.functions.LookupUtils.LookupValueComparerBase
        public String getValueAsString() {
            return String.valueOf(this._value);
        }
    }

    public static final class RowVector implements ValueVector {
        private final int _rowIndex;
        private final int _size;
        private final TwoDEval _tableArray;

        public RowVector(TwoDEval twoDEval, int i10) {
            this._rowIndex = i10;
            int height = twoDEval.getHeight() - 1;
            if (i10 < 0 || i10 > height) {
                throw new IllegalArgumentException(X.g(i10, height, "Specified row index (", ") is outside the allowed range (0..", ")"));
            }
            this._tableArray = twoDEval;
            this._size = twoDEval.getWidth();
        }

        @Override // org.apache.poi.ss.formula.functions.LookupUtils.ValueVector
        public ValueEval getItem(int i10) {
            if (i10 <= this._size) {
                return this._tableArray.getValue(this._rowIndex, i10);
            }
            StringBuilder sbG = f.g(i10, "Specified index (", ") is outside the allowed range (0..");
            sbG.append(this._size - 1);
            sbG.append(")");
            throw new ArrayIndexOutOfBoundsException(sbG.toString());
        }

        @Override // org.apache.poi.ss.formula.functions.LookupUtils.ValueVector
        public int getSize() {
            return this._size;
        }
    }

    public static final class StringLookupComparer extends LookupValueComparerBase {
        private String _value;

        public StringLookupComparer(StringEval stringEval) {
            super(stringEval);
            this._value = stringEval.getStringValue();
        }

        @Override // org.apache.poi.ss.formula.functions.LookupUtils.LookupValueComparerBase
        public CompareResult compareSameType(ValueEval valueEval) {
            return CompareResult.valueOf(this._value.compareToIgnoreCase(((StringEval) valueEval).getStringValue()));
        }

        @Override // org.apache.poi.ss.formula.functions.LookupUtils.LookupValueComparerBase
        public String getValueAsString() {
            return this._value;
        }
    }

    public interface ValueVector {
        ValueEval getItem(int i10);

        int getSize();
    }

    public static ValueVector createColumnVector(TwoDEval twoDEval, int i10) {
        return new ColumnVector(twoDEval, i10);
    }

    public static LookupValueComparer createLookupComparer(ValueEval valueEval) {
        if (valueEval == BlankEval.instance) {
            return new NumberLookupComparer(NumberEval.ZERO);
        }
        if (valueEval instanceof StringEval) {
            return new StringLookupComparer((StringEval) valueEval);
        }
        if (valueEval instanceof NumberEval) {
            return new NumberLookupComparer((NumberEval) valueEval);
        }
        if (valueEval instanceof BoolEval) {
            return new BooleanLookupComparer((BoolEval) valueEval);
        }
        throw new IllegalArgumentException(j.i(valueEval, new StringBuilder("Bad lookup value type ("), ")"));
    }

    public static ValueVector createRowVector(TwoDEval twoDEval, int i10) {
        return new RowVector(twoDEval, i10);
    }

    public static ValueVector createVector(TwoDEval twoDEval) {
        if (twoDEval.isColumn()) {
            return createColumnVector(twoDEval, 0);
        }
        if (twoDEval.isRow()) {
            return createRowVector(twoDEval, 0);
        }
        return null;
    }

    private static int findLastIndexInRunOfEqualValues(LookupValueComparer lookupValueComparer, ValueVector valueVector, int i10, int i11) {
        do {
            i10++;
            if (i10 >= i11) {
                return i11 - 1;
            }
        } while (lookupValueComparer.compareTo(valueVector.getItem(i10)).isEqual());
        return i10 - 1;
    }

    private static int handleMidValueTypeMismatch(LookupValueComparer lookupValueComparer, ValueVector valueVector, BinarySearchIndexes binarySearchIndexes, int i10) {
        CompareResult compareResultCompareTo;
        int highIx = binarySearchIndexes.getHighIx();
        int i11 = i10;
        do {
            i11++;
            if (i11 == highIx) {
                binarySearchIndexes.narrowSearch(i10, true);
                return -1;
            }
            compareResultCompareTo = lookupValueComparer.compareTo(valueVector.getItem(i11));
            if (compareResultCompareTo.isLessThan() && i11 == highIx - 1) {
                binarySearchIndexes.narrowSearch(i10, true);
                return -1;
            }
        } while (compareResultCompareTo.isTypeMismatch());
        if (compareResultCompareTo.isEqual()) {
            return i11;
        }
        binarySearchIndexes.narrowSearch(i11, compareResultCompareTo.isLessThan());
        return -1;
    }

    private static int lookupIndexOfExactValue(LookupValueComparer lookupValueComparer, ValueVector valueVector) {
        int size = valueVector.getSize();
        for (int i10 = 0; i10 < size; i10++) {
            if (lookupValueComparer.compareTo(valueVector.getItem(i10)).isEqual()) {
                return i10;
            }
        }
        return -1;
    }

    public static int lookupIndexOfValue(ValueEval valueEval, ValueVector valueVector, boolean z4) throws EvaluationException {
        LookupValueComparer lookupValueComparerCreateLookupComparer = createLookupComparer(valueEval);
        int iPerformBinarySearch = z4 ? performBinarySearch(valueVector, lookupValueComparerCreateLookupComparer) : lookupIndexOfExactValue(lookupValueComparerCreateLookupComparer, valueVector);
        if (iPerformBinarySearch >= 0) {
            return iPerformBinarySearch;
        }
        throw new EvaluationException(ErrorEval.NA);
    }

    private static int performBinarySearch(ValueVector valueVector, LookupValueComparer lookupValueComparer) {
        BinarySearchIndexes binarySearchIndexes = new BinarySearchIndexes(valueVector.getSize());
        while (true) {
            int midIx = binarySearchIndexes.getMidIx();
            if (midIx < 0) {
                return binarySearchIndexes.getLowIx();
            }
            CompareResult compareResultCompareTo = lookupValueComparer.compareTo(valueVector.getItem(midIx));
            if (compareResultCompareTo.isTypeMismatch()) {
                midIx = handleMidValueTypeMismatch(lookupValueComparer, valueVector, binarySearchIndexes, midIx);
                if (midIx < 0) {
                    continue;
                } else {
                    compareResultCompareTo = lookupValueComparer.compareTo(valueVector.getItem(midIx));
                }
            }
            if (compareResultCompareTo.isEqual()) {
                return findLastIndexInRunOfEqualValues(lookupValueComparer, valueVector, midIx, binarySearchIndexes.getHighIx());
            }
            binarySearchIndexes.narrowSearch(midIx, compareResultCompareTo.isLessThan());
        }
    }

    public static boolean resolveRangeLookupArg(ValueEval valueEval, int i10, int i11) throws EvaluationException {
        ValueEval singleValue = OperandResolver.getSingleValue(valueEval, i10, i11);
        if (singleValue instanceof BlankEval) {
            return false;
        }
        if (singleValue instanceof BoolEval) {
            return ((BoolEval) singleValue).getBooleanValue();
        }
        if (!(singleValue instanceof StringEval)) {
            if (singleValue instanceof NumericValueEval) {
                return 0.0d != ((NumericValueEval) singleValue).getNumberValue();
            }
            throw new RuntimeException(j.i(singleValue, new StringBuilder("Unexpected eval type ("), ")"));
        }
        String stringValue = ((StringEval) singleValue).getStringValue();
        if (stringValue.length() < 1) {
            throw EvaluationException.invalidValue();
        }
        Boolean bool = Countif.parseBoolean(stringValue);
        if (bool != null) {
            return bool.booleanValue();
        }
        throw EvaluationException.invalidValue();
    }

    public static int resolveRowOrColIndexArg(ValueEval valueEval, int i10, int i11) throws EvaluationException {
        if (valueEval == null) {
            throw new IllegalArgumentException("argument must not be null");
        }
        try {
            ValueEval singleValue = OperandResolver.getSingleValue(valueEval, i10, (short) i11);
            if ((singleValue instanceof StringEval) && OperandResolver.parseDouble(((StringEval) singleValue).getStringValue()) == null) {
                throw EvaluationException.invalidRef();
            }
            int iCoerceValueToInt = OperandResolver.coerceValueToInt(singleValue);
            if (iCoerceValueToInt >= 1) {
                return iCoerceValueToInt - 1;
            }
            throw EvaluationException.invalidValue();
        } catch (EvaluationException unused) {
            throw EvaluationException.invalidRef();
        }
    }

    public static TwoDEval resolveTableArrayArg(ValueEval valueEval) throws EvaluationException {
        if (valueEval instanceof TwoDEval) {
            return (TwoDEval) valueEval;
        }
        if (valueEval instanceof RefEval) {
            return ((RefEval) valueEval).offset(0, 0, 0, 0);
        }
        throw EvaluationException.invalidValue();
    }
}
