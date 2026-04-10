package org.apache.poi.xssf.usermodel;

import org.apache.poi.ss.formula.EvaluationCell;
import org.apache.poi.ss.formula.EvaluationSheet;

/* JADX INFO: loaded from: classes7.dex */
final class XSSFEvaluationSheet implements EvaluationSheet {
    private final XSSFSheet _xs;

    public XSSFEvaluationSheet(XSSFSheet xSSFSheet) {
        this._xs = xSSFSheet;
    }

    @Override // org.apache.poi.ss.formula.EvaluationSheet
    public EvaluationCell getCell(int i10, int i11) {
        XSSFCell cell;
        XSSFRow row = this._xs.getRow(i10);
        if (row == null || (cell = row.getCell(i11)) == null) {
            return null;
        }
        return new XSSFEvaluationCell(cell, this);
    }

    public XSSFSheet getXSSFSheet() {
        return this._xs;
    }
}
