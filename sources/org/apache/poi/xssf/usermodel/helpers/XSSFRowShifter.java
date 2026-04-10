package org.apache.poi.xssf.usermodel.helpers;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.apache.poi.ss.formula.FormulaParser;
import org.apache.poi.ss.formula.FormulaRenderer;
import org.apache.poi.ss.formula.FormulaShifter;
import org.apache.poi.ss.formula.ptg.AreaErrPtg;
import org.apache.poi.ss.formula.ptg.AreaPtg;
import org.apache.poi.ss.formula.ptg.Ptg;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFEvaluationWorkbook;
import org.apache.poi.xssf.usermodel.XSSFName;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTCell;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTCellFormula;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTCfRule;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTConditionalFormatting;

/* JADX INFO: loaded from: classes7.dex */
public final class XSSFRowShifter {
    private final XSSFSheet sheet;

    public XSSFRowShifter(XSSFSheet xSSFSheet) {
        this.sheet = xSSFSheet;
    }

    private static boolean containsCell(CellRangeAddress cellRangeAddress, int i10, int i11) {
        return cellRangeAddress.getFirstRow() <= i10 && cellRangeAddress.getLastRow() >= i10 && cellRangeAddress.getFirstColumn() <= i11 && cellRangeAddress.getLastColumn() >= i11;
    }

    private static String shiftFormula(XSSFRow xSSFRow, String str, FormulaShifter formulaShifter) {
        XSSFSheet sheet = xSSFRow.getSheet();
        XSSFWorkbook workbook = sheet.getWorkbook();
        int sheetIndex = workbook.getSheetIndex(sheet);
        XSSFEvaluationWorkbook xSSFEvaluationWorkbookCreate = XSSFEvaluationWorkbook.create(workbook);
        Ptg[] ptgArr = FormulaParser.parse(str, xSSFEvaluationWorkbookCreate, 0, sheetIndex);
        if (formulaShifter.adjustFormula(ptgArr, sheetIndex)) {
            return FormulaRenderer.toFormulaString(xSSFEvaluationWorkbookCreate, ptgArr);
        }
        return null;
    }

    private static CellRangeAddress shiftRange(FormulaShifter formulaShifter, CellRangeAddress cellRangeAddress, int i10) {
        Ptg[] ptgArr = {new AreaPtg(cellRangeAddress.getFirstRow(), cellRangeAddress.getLastRow(), cellRangeAddress.getFirstColumn(), cellRangeAddress.getLastColumn(), false, false, false, false)};
        if (!formulaShifter.adjustFormula(ptgArr, i10)) {
            return cellRangeAddress;
        }
        Ptg ptg = ptgArr[0];
        if (ptg instanceof AreaPtg) {
            AreaPtg areaPtg = (AreaPtg) ptg;
            return new CellRangeAddress(areaPtg.getFirstRow(), areaPtg.getLastRow(), areaPtg.getFirstColumn(), areaPtg.getLastColumn());
        }
        if (ptg instanceof AreaErrPtg) {
            return null;
        }
        throw new IllegalStateException("Unexpected shifted ptg class (" + ptg.getClass().getName() + ")");
    }

    private void updateRowFormulas(XSSFRow xSSFRow, FormulaShifter formulaShifter) {
        String strShiftFormula;
        String strShiftFormula2;
        Iterator<Cell> it = xSSFRow.iterator();
        while (it.hasNext()) {
            CTCell cTCell = ((XSSFCell) it.next()).getCTCell();
            if (cTCell.isSetF()) {
                CTCellFormula f10 = cTCell.getF();
                String stringValue = f10.getStringValue();
                if (stringValue.length() > 0 && (strShiftFormula2 = shiftFormula(xSSFRow, stringValue, formulaShifter)) != null) {
                    f10.setStringValue(strShiftFormula2);
                }
                if (f10.isSetRef() && (strShiftFormula = shiftFormula(xSSFRow, f10.getRef(), formulaShifter)) != null) {
                    f10.setRef(strShiftFormula);
                }
            }
        }
    }

    private void updateSheetFormulas(XSSFSheet xSSFSheet, FormulaShifter formulaShifter) {
        Iterator<Row> it = xSSFSheet.iterator();
        while (it.hasNext()) {
            updateRowFormulas((XSSFRow) it.next(), formulaShifter);
        }
    }

    public List<CellRangeAddress> shiftMerged(int i10, int i11, int i12) {
        ArrayList arrayList = new ArrayList();
        int i13 = 0;
        while (i13 < this.sheet.getNumMergedRegions()) {
            CellRangeAddress mergedRegion = this.sheet.getMergedRegion(i13);
            boolean z4 = mergedRegion.getFirstRow() >= i10 || mergedRegion.getLastRow() >= i10;
            boolean z7 = mergedRegion.getFirstRow() <= i11 || mergedRegion.getLastRow() <= i11;
            if (z4 && z7 && !containsCell(mergedRegion, i10 - 1, 0) && !containsCell(mergedRegion, i11 + 1, 0)) {
                mergedRegion.setFirstRow(mergedRegion.getFirstRow() + i12);
                mergedRegion.setLastRow(mergedRegion.getLastRow() + i12);
                arrayList.add(mergedRegion);
                this.sheet.removeMergedRegion(i13);
                i13--;
            }
            i13++;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            this.sheet.addMergedRegion((CellRangeAddress) it.next());
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void updateConditionalFormatting(FormulaShifter formulaShifter) {
        Iterator<CTCfRule> it;
        XSSFWorkbook workbook = this.sheet.getWorkbook();
        int sheetIndex = workbook.getSheetIndex(this.sheet);
        XSSFEvaluationWorkbook xSSFEvaluationWorkbookCreate = XSSFEvaluationWorkbook.create(workbook);
        List<CTConditionalFormatting> conditionalFormattingList = this.sheet.getCTWorksheet().getConditionalFormattingList();
        for (int i10 = 0; i10 < conditionalFormattingList.size(); i10++) {
            CTConditionalFormatting cTConditionalFormatting = conditionalFormattingList.get(i10);
            ArrayList arrayList = new ArrayList();
            Iterator it2 = cTConditionalFormatting.getSqref().iterator();
            while (it2.hasNext()) {
                for (String str : it2.next().toString().split(" ")) {
                    arrayList.add(CellRangeAddress.valueOf(str));
                }
            }
            ArrayList arrayList2 = new ArrayList();
            boolean z4 = false;
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                CellRangeAddress cellRangeAddress = (CellRangeAddress) arrayList.get(i11);
                CellRangeAddress cellRangeAddressShiftRange = shiftRange(formulaShifter, cellRangeAddress, sheetIndex);
                if (cellRangeAddressShiftRange == null) {
                    z4 = true;
                } else {
                    arrayList2.add(cellRangeAddressShiftRange);
                    if (cellRangeAddressShiftRange != cellRangeAddress) {
                    }
                }
            }
            if (!z4) {
                it = cTConditionalFormatting.getCfRuleList().iterator();
                while (it.hasNext()) {
                    List<String> formulaList = it.next().getFormulaList();
                    for (int i12 = 0; i12 < formulaList.size(); i12++) {
                        Ptg[] ptgArr = FormulaParser.parse(formulaList.get(i12), xSSFEvaluationWorkbookCreate, 0, sheetIndex);
                        if (formulaShifter.adjustFormula(ptgArr, sheetIndex)) {
                            formulaList.set(i12, FormulaRenderer.toFormulaString(xSSFEvaluationWorkbookCreate, ptgArr));
                        }
                    }
                }
            } else if (arrayList2.size() == 0) {
                conditionalFormattingList.remove(i10);
            } else {
                ArrayList arrayList3 = new ArrayList();
                Iterator it3 = arrayList2.iterator();
                while (it3.hasNext()) {
                    arrayList3.add(((CellRangeAddress) it3.next()).formatAsString());
                }
                cTConditionalFormatting.setSqref(arrayList3);
                it = cTConditionalFormatting.getCfRuleList().iterator();
                while (it.hasNext()) {
                }
            }
        }
    }

    public void updateFormulas(FormulaShifter formulaShifter) {
        updateSheetFormulas(this.sheet, formulaShifter);
        for (XSSFSheet xSSFSheet : this.sheet.getWorkbook()) {
            if (this.sheet != xSSFSheet) {
                updateSheetFormulas(xSSFSheet, formulaShifter);
            }
        }
    }

    public void updateNamedRanges(FormulaShifter formulaShifter) {
        XSSFWorkbook workbook = this.sheet.getWorkbook();
        XSSFEvaluationWorkbook xSSFEvaluationWorkbookCreate = XSSFEvaluationWorkbook.create(workbook);
        for (int i10 = 0; i10 < workbook.getNumberOfNames(); i10++) {
            XSSFName nameAt = workbook.getNameAt(i10);
            String refersToFormula = nameAt.getRefersToFormula();
            int sheetIndex = nameAt.getSheetIndex();
            Ptg[] ptgArr = FormulaParser.parse(refersToFormula, xSSFEvaluationWorkbookCreate, 4, sheetIndex);
            if (formulaShifter.adjustFormula(ptgArr, sheetIndex)) {
                nameAt.setRefersToFormula(FormulaRenderer.toFormulaString(xSSFEvaluationWorkbookCreate, ptgArr));
            }
        }
    }
}
