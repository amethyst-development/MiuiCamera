package org.apache.poi.ss.formula;

import A.X;
import Mf.f;
import org.apache.poi.ss.formula.eval.AreaEval;
import org.apache.poi.ss.formula.eval.AreaEvalBase;
import org.apache.poi.ss.formula.eval.ValueEval;
import org.apache.poi.ss.formula.ptg.AreaI;
import org.apache.poi.ss.util.CellReference;
import org.apache.xmlbeans.impl.common.NameUtil;

/* JADX INFO: loaded from: classes7.dex */
final class LazyAreaEval extends AreaEvalBase {
    private final SheetRefEvaluator _evaluator;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public LazyAreaEval(AreaI areaI, SheetRefEvaluator sheetRefEvaluator) {
        super(areaI);
        this._evaluator = sheetRefEvaluator;
    }

    @Override // org.apache.poi.ss.formula.eval.AreaEvalBase, org.apache.poi.ss.formula.eval.AreaEval
    public ValueEval getRelativeValue(int i10, int i11) {
        return this._evaluator.getEvalForCell(getFirstRow() + i10, getFirstColumn() + i11);
    }

    @Override // org.apache.poi.ss.formula.eval.AreaEvalBase, org.apache.poi.ss.formula.TwoDEval
    public boolean isSubTotal(int i10, int i11) {
        return this._evaluator.isSubTotal(getFirstRow() + i10, getFirstColumn() + i11);
    }

    @Override // org.apache.poi.ss.formula.eval.AreaEval
    public AreaEval offset(int i10, int i11, int i12, int i13) {
        return new LazyAreaEval(new AreaI.OffsetArea(getFirstRow(), getFirstColumn(), i10, i11, i12, i13), this._evaluator);
    }

    public String toString() {
        CellReference cellReference = new CellReference(getFirstRow(), getFirstColumn());
        CellReference cellReference2 = new CellReference(getLastRow(), getLastColumn());
        StringBuffer stringBuffer = new StringBuffer();
        X.l(LazyAreaEval.class, stringBuffer, "[");
        stringBuffer.append(this._evaluator.getSheetName());
        stringBuffer.append('!');
        stringBuffer.append(cellReference.formatAsString());
        stringBuffer.append(NameUtil.COLON);
        stringBuffer.append(cellReference2.formatAsString());
        stringBuffer.append("]");
        return stringBuffer.toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: getColumn(I)Lorg/apache/poi/ss/formula/TwoDEval; */
    @Override // org.apache.poi.ss.formula.TwoDEval
    public LazyAreaEval getColumn(int i10) {
        if (i10 < getWidth()) {
            int firstColumn = getFirstColumn() + i10;
            return new LazyAreaEval(getFirstRow(), firstColumn, getLastRow(), firstColumn, this._evaluator);
        }
        StringBuilder sbG = f.g(i10, "Invalid columnIndex ", ".  Allowable range is (0..");
        sbG.append(getWidth());
        sbG.append(").");
        throw new IllegalArgumentException(sbG.toString());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: getRow(I)Lorg/apache/poi/ss/formula/TwoDEval; */
    @Override // org.apache.poi.ss.formula.TwoDEval
    public LazyAreaEval getRow(int i10) {
        if (i10 < getHeight()) {
            int firstRow = getFirstRow() + i10;
            return new LazyAreaEval(firstRow, getFirstColumn(), firstRow, getLastColumn(), this._evaluator);
        }
        StringBuilder sbG = f.g(i10, "Invalid rowIndex ", ".  Allowable range is (0..");
        sbG.append(getHeight());
        sbG.append(").");
        throw new IllegalArgumentException(sbG.toString());
    }

    public LazyAreaEval(int i10, int i11, int i12, int i13, SheetRefEvaluator sheetRefEvaluator) {
        super(i10, i11, i12, i13);
        this._evaluator = sheetRefEvaluator;
    }
}
