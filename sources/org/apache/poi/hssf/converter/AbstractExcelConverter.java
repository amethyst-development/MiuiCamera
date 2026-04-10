package org.apache.poi.hssf.converter;

import org.apache.poi.hssf.usermodel.HSSFCell;
import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFDataFormatter;
import org.apache.poi.hssf.usermodel.HSSFRichTextString;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hwpf.converter.DefaultFontReplacer;
import org.apache.poi.hwpf.converter.FontReplacer;
import org.apache.poi.hwpf.converter.NumberFormatter;
import org.apache.poi.ss.formula.eval.ErrorEval;
import org.w3c.dom.Document;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractExcelConverter {
    protected final HSSFDataFormatter _formatter = new HSSFDataFormatter();
    private FontReplacer fontReplacer = new DefaultFontReplacer();
    private boolean outputColumnHeaders = true;
    private boolean outputHiddenColumns = false;
    private boolean outputHiddenRows = false;
    private boolean outputLeadingSpacesAsNonBreaking = true;
    private boolean outputRowNumbers = true;

    public static int getColumnWidth(HSSFSheet hSSFSheet, int i10) {
        return AbstractExcelUtils.getColumnWidthInPx(hSSFSheet.getColumnWidth(i10));
    }

    public static int getDefaultColumnWidth(HSSFSheet hSSFSheet) {
        return AbstractExcelUtils.getColumnWidthInPx(hSSFSheet.getDefaultColumnWidth());
    }

    public String getColumnName(int i10) {
        return NumberFormatter.getNumber(i10 + 1, 3);
    }

    public abstract Document getDocument();

    public FontReplacer getFontReplacer() {
        return this.fontReplacer;
    }

    public String getRowName(HSSFRow hSSFRow) {
        return String.valueOf(hSSFRow.getRowNum() + 1);
    }

    public boolean isOutputColumnHeaders() {
        return this.outputColumnHeaders;
    }

    public boolean isOutputHiddenColumns() {
        return this.outputHiddenColumns;
    }

    public boolean isOutputHiddenRows() {
        return this.outputHiddenRows;
    }

    public boolean isOutputLeadingSpacesAsNonBreaking() {
        return this.outputLeadingSpacesAsNonBreaking;
    }

    public boolean isOutputRowNumbers() {
        return this.outputRowNumbers;
    }

    public boolean isTextEmpty(HSSFCell hSSFCell) {
        String cellValue;
        int cellType = hSSFCell.getCellType();
        if (cellType == 0) {
            cellValue = this._formatter.formatCellValue(hSSFCell);
        } else if (cellType != 1) {
            cellValue = "";
            if (cellType == 2) {
                int cachedFormulaResultType = hSSFCell.getCachedFormulaResultType();
                if (cachedFormulaResultType == 0) {
                    HSSFCellStyle cellStyle = hSSFCell.getCellStyle();
                    if (cellStyle == null) {
                        return false;
                    }
                    cellValue = this._formatter.formatRawCellContents(hSSFCell.getNumericCellValue(), cellStyle.getDataFormat(), cellStyle.getDataFormatString());
                } else if (cachedFormulaResultType == 1) {
                    HSSFRichTextString richStringCellValue = hSSFCell.getRichStringCellValue();
                    if (richStringCellValue == null || richStringCellValue.length() <= 0) {
                        return false;
                    }
                    cellValue = richStringCellValue.toString();
                } else if (cachedFormulaResultType == 4) {
                    cellValue = String.valueOf(hSSFCell.getBooleanCellValue());
                } else if (cachedFormulaResultType == 5) {
                    cellValue = ErrorEval.getText(hSSFCell.getErrorCellValue());
                }
            } else if (cellType != 3) {
                if (cellType == 4) {
                    cellValue = String.valueOf(hSSFCell.getBooleanCellValue());
                } else {
                    if (cellType != 5) {
                        return true;
                    }
                    cellValue = ErrorEval.getText(hSSFCell.getErrorCellValue());
                }
            }
        } else {
            cellValue = hSSFCell.getRichStringCellValue().getString();
        }
        return AbstractExcelUtils.isEmpty(cellValue);
    }

    public void setFontReplacer(FontReplacer fontReplacer) {
        this.fontReplacer = fontReplacer;
    }

    public void setOutputColumnHeaders(boolean z4) {
        this.outputColumnHeaders = z4;
    }

    public void setOutputHiddenColumns(boolean z4) {
        this.outputHiddenColumns = z4;
    }

    public void setOutputHiddenRows(boolean z4) {
        this.outputHiddenRows = z4;
    }

    public void setOutputLeadingSpacesAsNonBreaking(boolean z4) {
        this.outputLeadingSpacesAsNonBreaking = z4;
    }

    public void setOutputRowNumbers(boolean z4) {
        this.outputRowNumbers = z4;
    }
}
