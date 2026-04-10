package org.apache.poi.hssf.usermodel;

import org.apache.poi.ss.formula.EvaluationCell;
import org.apache.poi.ss.formula.EvaluationSheet;

/* JADX INFO: loaded from: classes7.dex */
final class HSSFEvaluationSheet implements EvaluationSheet {
    private final HSSFSheet _hs;

    public HSSFEvaluationSheet(HSSFSheet hSSFSheet) {
        this._hs = hSSFSheet;
    }

    @Override // org.apache.poi.ss.formula.EvaluationSheet
    public EvaluationCell getCell(int i10, int i11) {
        HSSFCell cell;
        HSSFRow row = this._hs.getRow(i10);
        if (row == null || (cell = row.getCell(i11)) == null) {
            return null;
        }
        return new HSSFEvaluationCell(cell, this);
    }

    public HSSFSheet getHSSFSheet() {
        return this._hs;
    }
}
