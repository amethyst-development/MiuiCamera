package org.apache.poi.xssf.streaming;

import A.X;
import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import org.apache.poi.hssf.util.PaneInformation;
import org.apache.poi.ss.SpreadsheetVersion;
import org.apache.poi.ss.usermodel.AutoFilter;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellRange;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Comment;
import org.apache.poi.ss.usermodel.DataValidation;
import org.apache.poi.ss.usermodel.DataValidationHelper;
import org.apache.poi.ss.usermodel.Drawing;
import org.apache.poi.ss.usermodel.Footer;
import org.apache.poi.ss.usermodel.Header;
import org.apache.poi.ss.usermodel.PrintSetup;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.SheetConditionalFormatting;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.ss.util.SheetUtil;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTSheetFormatPr;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTWorksheet;

/* JADX INFO: loaded from: classes7.dex */
public class SXSSFSheet implements Sheet, Cloneable {
    XSSFSheet _sh;
    SXSSFWorkbook _workbook;
    SheetDataWriter _writer;
    TreeMap<Integer, SXSSFRow> _rows = new TreeMap<>();
    int _randomAccessWindowSize = 100;
    int outlineLevelRow = 0;

    public SXSSFSheet(SXSSFWorkbook sXSSFWorkbook, XSSFSheet xSSFSheet) throws IOException {
        this._workbook = sXSSFWorkbook;
        this._sh = xSSFSheet;
        this._writer = sXSSFWorkbook.createSheetDataWriter();
        setRandomAccessWindowSize(this._workbook.getRandomAccessWindowSize());
    }

    private void flushOneRow() throws IOException {
        Integer numFirstKey = this._rows.firstKey();
        if (numFirstKey != null) {
            this._writer.writeRow(numFirstKey.intValue(), this._rows.get(numFirstKey));
            this._rows.remove(numFirstKey);
        }
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public int addMergedRegion(CellRangeAddress cellRangeAddress) {
        return this._sh.addMergedRegion(cellRangeAddress);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void addValidationData(DataValidation dataValidation) {
        this._sh.addValidationData(dataValidation);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.apache.poi.ss.usermodel.Sheet
    public void autoSizeColumn(int i10) {
        autoSizeColumn(i10, false);
    }

    public void changeRowNum(SXSSFRow sXSSFRow, int i10) {
        removeRow(sXSSFRow);
        this._rows.put(new Integer(i10), sXSSFRow);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public Drawing createDrawingPatriarch() {
        return this._sh.createDrawingPatriarch();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.apache.poi.ss.usermodel.Sheet
    public void createFreezePane(int i10, int i11, int i12, int i13) {
        this._sh.createFreezePane(i10, i11, i12, i13);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public Row createRow(int i10) {
        int lastRowIndex = SpreadsheetVersion.EXCEL2007.getLastRowIndex();
        if (i10 < 0 || i10 > lastRowIndex) {
            throw new IllegalArgumentException(X.g(i10, lastRowIndex, "Invalid row number (", ") outside allowable range (0..", ")"));
        }
        Row row = i10 > 0 ? getRow(i10 - 1) : null;
        int lastCellNum = row != null ? row.getLastCellNum() : 0;
        if (lastCellNum <= 0 && this._writer.getNumberOfFlushedRows() > 0) {
            lastCellNum = this._writer.getNumberOfCellsOfLastFlushedRow();
        }
        if (lastCellNum <= 0) {
            lastCellNum = 10;
        }
        SXSSFRow sXSSFRow = new SXSSFRow(this, lastCellNum);
        this._rows.put(new Integer(i10), sXSSFRow);
        if (this._randomAccessWindowSize >= 0) {
            int size = this._rows.size();
            int i11 = this._randomAccessWindowSize;
            if (size > i11) {
                try {
                    flushRows(i11);
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        }
        return sXSSFRow;
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void createSplitPane(int i10, int i11, int i12, int i13, int i14) {
        this._sh.createSplitPane(i10, i11, i12, i13, i14);
    }

    public boolean dispose() {
        return this._writer.dispose();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void flushRows(int i10) throws IOException {
        while (this._rows.size() > i10) {
            flushOneRow();
        }
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public boolean getAutobreaks() {
        return this._sh.getAutobreaks();
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public Comment getCellComment(int i10, int i11) {
        return this._sh.getCellComment(i10, i11);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public int[] getColumnBreaks() {
        return this._sh.getColumnBreaks();
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public CellStyle getColumnStyle(int i10) {
        return this._sh.getColumnStyle(i10);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public int getColumnWidth(int i10) {
        return this._sh.getColumnWidth(i10);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public DataValidationHelper getDataValidationHelper() {
        return this._sh.getDataValidationHelper();
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public int getDefaultColumnWidth() {
        return this._sh.getDefaultColumnWidth();
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public short getDefaultRowHeight() {
        return this._sh.getDefaultRowHeight();
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public float getDefaultRowHeightInPoints() {
        return this._sh.getDefaultRowHeightInPoints();
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public boolean getDisplayGuts() {
        return this._sh.getDisplayGuts();
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public int getFirstRowNum() {
        if (this._writer.getNumberOfFlushedRows() > 0) {
            return this._writer.getLowestIndexOfFlushedRows();
        }
        if (this._rows.size() == 0) {
            return 0;
        }
        return this._rows.firstKey().intValue();
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public boolean getFitToPage() {
        return this._sh.getFitToPage();
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public Footer getFooter() {
        return this._sh.getFooter();
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public boolean getForceFormulaRecalculation() {
        return this._sh.getForceFormulaRecalculation();
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public Header getHeader() {
        return this._sh.getHeader();
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public boolean getHorizontallyCenter() {
        return this._sh.getHorizontallyCenter();
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public int getLastRowNum() {
        if (this._rows.size() == 0) {
            return 0;
        }
        return this._rows.lastKey().intValue();
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public short getLeftCol() {
        return this._sh.getLeftCol();
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public double getMargin(short s9) {
        return this._sh.getMargin(s9);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public CellRangeAddress getMergedRegion(int i10) {
        return this._sh.getMergedRegion(i10);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public int getNumMergedRegions() {
        return this._sh.getNumMergedRegions();
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public PaneInformation getPaneInformation() {
        return this._sh.getPaneInformation();
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public int getPhysicalNumberOfRows() {
        return this._writer.getNumberOfFlushedRows() + this._rows.size();
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public PrintSetup getPrintSetup() {
        return this._sh.getPrintSetup();
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public boolean getProtect() {
        return this._sh.getProtect();
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public CellRangeAddress getRepeatingColumns() {
        return this._sh.getRepeatingColumns();
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public CellRangeAddress getRepeatingRows() {
        return this._sh.getRepeatingRows();
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public Row getRow(int i10) {
        return this._rows.get(new Integer(i10));
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public int[] getRowBreaks() {
        return this._sh.getRowBreaks();
    }

    public int getRowNum(SXSSFRow sXSSFRow) {
        for (Map.Entry<Integer, SXSSFRow> entry : this._rows.entrySet()) {
            if (entry.getValue() == sXSSFRow) {
                return entry.getKey().intValue();
            }
        }
        return -1;
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public boolean getRowSumsBelow() {
        return this._sh.getRowSumsBelow();
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public boolean getRowSumsRight() {
        return this._sh.getRowSumsRight();
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public boolean getScenarioProtect() {
        return this._sh.getScenarioProtect();
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public SheetConditionalFormatting getSheetConditionalFormatting() {
        return this._sh.getSheetConditionalFormatting();
    }

    public SheetDataWriter getSheetDataWriter() {
        return this._writer;
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public String getSheetName() {
        return this._sh.getSheetName();
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public short getTopRow() {
        return this._sh.getTopRow();
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public boolean getVerticallyCenter() {
        return this._sh.getVerticallyCenter();
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public Workbook getWorkbook() {
        return this._workbook;
    }

    public InputStream getWorksheetXMLInputStream() throws IOException {
        flushRows(0);
        this._writer.close();
        return this._writer.getWorksheetXMLInputStream();
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void groupColumn(int i10, int i11) {
        this._sh.groupColumn(i10, i11);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void groupRow(int i10, int i11) {
        for (SXSSFRow sXSSFRow : this._rows.subMap(Integer.valueOf(i10), Integer.valueOf(i11 + 1)).values()) {
            int outlineLevel = sXSSFRow.getOutlineLevel() + 1;
            sXSSFRow.setOutlineLevel(outlineLevel);
            if (outlineLevel > this.outlineLevelRow) {
                this.outlineLevelRow = outlineLevel;
            }
        }
        CTWorksheet cTWorksheet = this._sh.getCTWorksheet();
        CTSheetFormatPr sheetFormatPr = cTWorksheet.isSetSheetFormatPr() ? cTWorksheet.getSheetFormatPr() : cTWorksheet.addNewSheetFormatPr();
        int i12 = this.outlineLevelRow;
        if (i12 > 0) {
            sheetFormatPr.setOutlineLevelRow((short) i12);
        }
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public boolean isColumnBroken(int i10) {
        return this._sh.isColumnBroken(i10);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public boolean isColumnHidden(int i10) {
        return this._sh.isColumnHidden(i10);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public boolean isDisplayFormulas() {
        return this._sh.isDisplayFormulas();
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public boolean isDisplayGridlines() {
        return this._sh.isDisplayGridlines();
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public boolean isDisplayRowColHeadings() {
        return this._sh.isDisplayRowColHeadings();
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public boolean isDisplayZeros() {
        return this._sh.isDisplayZeros();
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public boolean isPrintGridlines() {
        return this._sh.isPrintGridlines();
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public boolean isRightToLeft() {
        return this._sh.isRightToLeft();
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public boolean isRowBroken(int i10) {
        return this._sh.isRowBroken(i10);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public boolean isSelected() {
        return this._sh.isSelected();
    }

    @Override // java.lang.Iterable
    public Iterator<Row> iterator() {
        return rowIterator();
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void protectSheet(String str) {
        this._sh.protectSheet(str);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public CellRange<? extends Cell> removeArrayFormula(Cell cell) {
        return this._sh.removeArrayFormula(cell);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void removeColumnBreak(int i10) {
        this._sh.removeColumnBreak(i10);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void removeMergedRegion(int i10) {
        this._sh.removeMergedRegion(i10);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void removeRow(Row row) {
        if (row.getSheet() != this) {
            throw new IllegalArgumentException("Specified row does not belong to this sheet");
        }
        Iterator<Map.Entry<Integer, SXSSFRow>> it = this._rows.entrySet().iterator();
        while (it.hasNext()) {
            if (it.next().getValue() == row) {
                it.remove();
                return;
            }
        }
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void removeRowBreak(int i10) {
        this._sh.removeRowBreak(i10);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public Iterator<Row> rowIterator() {
        return this._rows.values().iterator();
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public CellRange<? extends Cell> setArrayFormula(String str, CellRangeAddress cellRangeAddress) {
        return this._sh.setArrayFormula(str, cellRangeAddress);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public AutoFilter setAutoFilter(CellRangeAddress cellRangeAddress) {
        return this._sh.setAutoFilter(cellRangeAddress);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void setAutobreaks(boolean z4) {
        this._sh.setAutobreaks(z4);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void setColumnBreak(int i10) {
        this._sh.setColumnBreak(i10);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void setColumnGroupCollapsed(int i10, boolean z4) {
        this._sh.setColumnGroupCollapsed(i10, z4);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void setColumnHidden(int i10, boolean z4) {
        this._sh.setColumnHidden(i10, z4);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void setColumnWidth(int i10, int i11) {
        this._sh.setColumnWidth(i10, i11);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void setDefaultColumnStyle(int i10, CellStyle cellStyle) {
        this._sh.setDefaultColumnStyle(i10, cellStyle);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void setDefaultColumnWidth(int i10) {
        this._sh.setDefaultColumnWidth(i10);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void setDefaultRowHeight(short s9) {
        this._sh.setDefaultRowHeight(s9);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void setDefaultRowHeightInPoints(float f10) {
        this._sh.setDefaultRowHeightInPoints(f10);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void setDisplayFormulas(boolean z4) {
        this._sh.setDisplayFormulas(z4);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void setDisplayGridlines(boolean z4) {
        this._sh.setDisplayGridlines(z4);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void setDisplayGuts(boolean z4) {
        this._sh.setDisplayGuts(z4);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void setDisplayRowColHeadings(boolean z4) {
        this._sh.setDisplayRowColHeadings(z4);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void setDisplayZeros(boolean z4) {
        this._sh.setDisplayZeros(z4);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void setFitToPage(boolean z4) {
        this._sh.setFitToPage(z4);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void setForceFormulaRecalculation(boolean z4) {
        this._sh.setForceFormulaRecalculation(z4);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void setHorizontallyCenter(boolean z4) {
        this._sh.setHorizontallyCenter(z4);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void setMargin(short s9, double d) {
        this._sh.setMargin(s9, d);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void setPrintGridlines(boolean z4) {
        this._sh.setPrintGridlines(z4);
    }

    public void setRandomAccessWindowSize(int i10) {
        if (i10 == 0 || i10 < -1) {
            throw new IllegalArgumentException("RandomAccessWindowSize must be either -1 or a positive integer");
        }
        this._randomAccessWindowSize = i10;
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void setRepeatingColumns(CellRangeAddress cellRangeAddress) {
        this._sh.setRepeatingColumns(cellRangeAddress);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void setRepeatingRows(CellRangeAddress cellRangeAddress) {
        this._sh.setRepeatingRows(cellRangeAddress);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void setRightToLeft(boolean z4) {
        this._sh.setRightToLeft(z4);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void setRowBreak(int i10) {
        this._sh.setRowBreak(i10);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void setRowGroupCollapsed(int i10, boolean z4) {
        throw new RuntimeException("Not Implemented");
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void setRowSumsBelow(boolean z4) {
        this._sh.setRowSumsBelow(z4);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void setRowSumsRight(boolean z4) {
        this._sh.setRowSumsRight(z4);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void setSelected(boolean z4) {
        this._sh.setSelected(z4);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void setVerticallyCenter(boolean z4) {
        this._sh.setVerticallyCenter(z4);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void setZoom(int i10, int i11) {
        this._sh.setZoom(i10, i11);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.apache.poi.ss.usermodel.Sheet
    public void shiftRows(int i10, int i11, int i12) {
        throw new RuntimeException("NotImplemented");
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void showInPane(short s9, short s10) {
        this._sh.showInPane(s9, s10);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void ungroupColumn(int i10, int i11) {
        this._sh.ungroupColumn(i10, i11);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void ungroupRow(int i10, int i11) {
        this._sh.ungroupRow(i10, i11);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // org.apache.poi.ss.usermodel.Sheet
    public void autoSizeColumn(int i10, boolean z4) {
        double columnWidth = SheetUtil.getColumnWidth(this, i10, z4);
        if (columnWidth != -1.0d) {
            double d = columnWidth * 256.0d;
            double d10 = 65280;
            if (d > d10) {
                d = d10;
            }
            setColumnWidth(i10, (int) d);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // org.apache.poi.ss.usermodel.Sheet
    public void createFreezePane(int i10, int i11) {
        this._sh.createFreezePane(i10, i11);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void flushRows() throws IOException {
        flushRows(0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // org.apache.poi.ss.usermodel.Sheet
    public void shiftRows(int i10, int i11, int i12, boolean z4, boolean z7) {
        throw new RuntimeException("NotImplemented");
    }
}
