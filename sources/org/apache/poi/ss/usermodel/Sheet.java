package org.apache.poi.ss.usermodel;

import java.util.Iterator;
import org.apache.poi.hssf.util.PaneInformation;
import org.apache.poi.ss.util.CellRangeAddress;

/* JADX INFO: loaded from: classes7.dex */
public interface Sheet extends Iterable<Row> {
    public static final short BottomMargin = 3;
    public static final short FooterMargin = 5;
    public static final short HeaderMargin = 4;
    public static final short LeftMargin = 0;
    public static final byte PANE_LOWER_LEFT = 2;
    public static final byte PANE_LOWER_RIGHT = 0;
    public static final byte PANE_UPPER_LEFT = 3;
    public static final byte PANE_UPPER_RIGHT = 1;
    public static final short RightMargin = 1;
    public static final short TopMargin = 2;

    int addMergedRegion(CellRangeAddress cellRangeAddress);

    void addValidationData(DataValidation dataValidation);

    void autoSizeColumn(int i10);

    void autoSizeColumn(int i10, boolean z4);

    Drawing createDrawingPatriarch();

    void createFreezePane(int i10, int i11);

    void createFreezePane(int i10, int i11, int i12, int i13);

    Row createRow(int i10);

    void createSplitPane(int i10, int i11, int i12, int i13, int i14);

    boolean getAutobreaks();

    Comment getCellComment(int i10, int i11);

    int[] getColumnBreaks();

    CellStyle getColumnStyle(int i10);

    int getColumnWidth(int i10);

    DataValidationHelper getDataValidationHelper();

    int getDefaultColumnWidth();

    short getDefaultRowHeight();

    float getDefaultRowHeightInPoints();

    boolean getDisplayGuts();

    int getFirstRowNum();

    boolean getFitToPage();

    Footer getFooter();

    boolean getForceFormulaRecalculation();

    Header getHeader();

    boolean getHorizontallyCenter();

    int getLastRowNum();

    short getLeftCol();

    double getMargin(short s9);

    CellRangeAddress getMergedRegion(int i10);

    int getNumMergedRegions();

    PaneInformation getPaneInformation();

    int getPhysicalNumberOfRows();

    PrintSetup getPrintSetup();

    boolean getProtect();

    CellRangeAddress getRepeatingColumns();

    CellRangeAddress getRepeatingRows();

    Row getRow(int i10);

    int[] getRowBreaks();

    boolean getRowSumsBelow();

    boolean getRowSumsRight();

    boolean getScenarioProtect();

    SheetConditionalFormatting getSheetConditionalFormatting();

    String getSheetName();

    short getTopRow();

    boolean getVerticallyCenter();

    Workbook getWorkbook();

    void groupColumn(int i10, int i11);

    void groupRow(int i10, int i11);

    boolean isColumnBroken(int i10);

    boolean isColumnHidden(int i10);

    boolean isDisplayFormulas();

    boolean isDisplayGridlines();

    boolean isDisplayRowColHeadings();

    boolean isDisplayZeros();

    boolean isPrintGridlines();

    boolean isRightToLeft();

    boolean isRowBroken(int i10);

    boolean isSelected();

    void protectSheet(String str);

    CellRange<? extends Cell> removeArrayFormula(Cell cell);

    void removeColumnBreak(int i10);

    void removeMergedRegion(int i10);

    void removeRow(Row row);

    void removeRowBreak(int i10);

    Iterator<Row> rowIterator();

    CellRange<? extends Cell> setArrayFormula(String str, CellRangeAddress cellRangeAddress);

    AutoFilter setAutoFilter(CellRangeAddress cellRangeAddress);

    void setAutobreaks(boolean z4);

    void setColumnBreak(int i10);

    void setColumnGroupCollapsed(int i10, boolean z4);

    void setColumnHidden(int i10, boolean z4);

    void setColumnWidth(int i10, int i11);

    void setDefaultColumnStyle(int i10, CellStyle cellStyle);

    void setDefaultColumnWidth(int i10);

    void setDefaultRowHeight(short s9);

    void setDefaultRowHeightInPoints(float f10);

    void setDisplayFormulas(boolean z4);

    void setDisplayGridlines(boolean z4);

    void setDisplayGuts(boolean z4);

    void setDisplayRowColHeadings(boolean z4);

    void setDisplayZeros(boolean z4);

    void setFitToPage(boolean z4);

    void setForceFormulaRecalculation(boolean z4);

    void setHorizontallyCenter(boolean z4);

    void setMargin(short s9, double d);

    void setPrintGridlines(boolean z4);

    void setRepeatingColumns(CellRangeAddress cellRangeAddress);

    void setRepeatingRows(CellRangeAddress cellRangeAddress);

    void setRightToLeft(boolean z4);

    void setRowBreak(int i10);

    void setRowGroupCollapsed(int i10, boolean z4);

    void setRowSumsBelow(boolean z4);

    void setRowSumsRight(boolean z4);

    void setSelected(boolean z4);

    void setVerticallyCenter(boolean z4);

    void setZoom(int i10, int i11);

    void shiftRows(int i10, int i11, int i12);

    void shiftRows(int i10, int i11, int i12, boolean z4, boolean z7);

    void showInPane(short s9, short s10);

    void ungroupColumn(int i10, int i11);

    void ungroupRow(int i10, int i11);
}
