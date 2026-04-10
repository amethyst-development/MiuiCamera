package org.apache.poi.ss.util;

import java.util.Calendar;
import java.util.Date;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;

/* JADX INFO: loaded from: classes7.dex */
public class SheetBuilder {
    private final Object[][] cells;
    private final Workbook workbook;
    private boolean shouldCreateEmptyCells = false;
    private String sheetName = null;

    public SheetBuilder(Workbook workbook, Object[][] objArr) {
        this.workbook = workbook;
        this.cells = objArr;
    }

    private String getFormula(Object obj) {
        return ((String) obj).substring(1);
    }

    private boolean isFormulaDefinition(Object obj) {
        if (!(obj instanceof String)) {
            return false;
        }
        String str = (String) obj;
        return str.length() >= 2 && str.charAt(0) == '=';
    }

    private void setCellValue(Cell cell, Object obj) {
        if (obj == null || cell == null) {
            return;
        }
        if (obj instanceof Number) {
            cell.setCellValue(((Number) obj).doubleValue());
            return;
        }
        if (obj instanceof Date) {
            cell.setCellValue((Date) obj);
            return;
        }
        if (obj instanceof Calendar) {
            cell.setCellValue((Calendar) obj);
        } else if (isFormulaDefinition(obj)) {
            cell.setCellFormula(getFormula(obj));
        } else {
            cell.setCellValue(obj.toString());
        }
    }

    public Sheet build() {
        String str = this.sheetName;
        Sheet sheetCreateSheet = str == null ? this.workbook.createSheet() : this.workbook.createSheet(str);
        int i10 = 0;
        while (true) {
            Object[][] objArr = this.cells;
            if (i10 >= objArr.length) {
                return sheetCreateSheet;
            }
            Object[] objArr2 = objArr[i10];
            Row rowCreateRow = sheetCreateSheet.createRow(i10);
            for (int i11 = 0; i11 < objArr2.length; i11++) {
                Object obj = objArr2[i11];
                if (obj != null || this.shouldCreateEmptyCells) {
                    setCellValue(rowCreateRow.createCell(i11), obj);
                }
            }
            i10++;
        }
    }

    public boolean getCreateEmptyCells() {
        return this.shouldCreateEmptyCells;
    }

    public SheetBuilder setCreateEmptyCells(boolean z4) {
        this.shouldCreateEmptyCells = z4;
        return this;
    }

    public SheetBuilder setSheetName(String str) {
        this.sheetName = str;
        return this;
    }
}
