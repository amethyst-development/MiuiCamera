package org.apache.poi.hssf.usermodel;

import A.C0644w3;
import A.Q;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.TreeMap;
import org.apache.poi.ddf.EscherRecord;
import org.apache.poi.hssf.model.DrawingManager2;
import org.apache.poi.hssf.model.HSSFFormulaParser;
import org.apache.poi.hssf.model.InternalSheet;
import org.apache.poi.hssf.model.InternalWorkbook;
import org.apache.poi.hssf.record.AutoFilterInfoRecord;
import org.apache.poi.hssf.record.CellValueRecordInterface;
import org.apache.poi.hssf.record.DrawingRecord;
import org.apache.poi.hssf.record.EscherAggregate;
import org.apache.poi.hssf.record.NameRecord;
import org.apache.poi.hssf.record.Record;
import org.apache.poi.hssf.record.RowRecord;
import org.apache.poi.hssf.record.SCLRecord;
import org.apache.poi.hssf.record.WSBoolRecord;
import org.apache.poi.hssf.record.aggregates.FormulaRecordAggregate;
import org.apache.poi.hssf.record.aggregates.WorksheetProtectionBlock;
import org.apache.poi.hssf.util.PaneInformation;
import org.apache.poi.ss.SpreadsheetVersion;
import org.apache.poi.ss.formula.FormulaShifter;
import org.apache.poi.ss.formula.ptg.Area3DPtg;
import org.apache.poi.ss.formula.ptg.MemFuncPtg;
import org.apache.poi.ss.formula.ptg.Ptg;
import org.apache.poi.ss.formula.ptg.UnionPtg;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellRange;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.DataValidation;
import org.apache.poi.ss.usermodel.DataValidationHelper;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.ss.util.CellReference;
import org.apache.poi.ss.util.Region;
import org.apache.poi.ss.util.SSCellRange;
import org.apache.poi.ss.util.SheetUtil;
import org.apache.poi.util.POILogFactory;
import org.apache.poi.util.POILogger;

/* JADX INFO: loaded from: classes7.dex */
public final class HSSFSheet implements Sheet {
    private static final int DEBUG = 1;
    public static final int INITIAL_CAPACITY = 20;
    private static final POILogger log = POILogFactory.getLogger(HSSFSheet.class);
    protected final InternalWorkbook _book;
    private int _firstrow;
    private int _lastrow;
    private HSSFPatriarch _patriarch;
    private final TreeMap<Integer, HSSFRow> _rows;
    private final InternalSheet _sheet;
    protected final HSSFWorkbook _workbook;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public HSSFSheet(HSSFWorkbook hSSFWorkbook) {
        this._sheet = InternalSheet.createSheet();
        this._rows = new TreeMap<>();
        this._workbook = hSSFWorkbook;
        this._book = hSSFWorkbook.getWorkbook();
    }

    private void addRow(HSSFRow hSSFRow, boolean z4) {
        this._rows.put(Integer.valueOf(hSSFRow.getRowNum()), hSSFRow);
        if (z4) {
            this._sheet.addRow(hSSFRow.getRowRecord());
        }
        boolean z7 = this._rows.size() == 1;
        if (hSSFRow.getRowNum() > getLastRowNum() || z7) {
            this._lastrow = hSSFRow.getRowNum();
        }
        if (hSSFRow.getRowNum() < getFirstRowNum() || z7) {
            this._firstrow = hSSFRow.getRowNum();
        }
    }

    private HSSFRow createRowFromRecord(RowRecord rowRecord) {
        HSSFRow hSSFRow = new HSSFRow(this._workbook, this, rowRecord);
        addRow(hSSFRow, false);
        return hSSFRow;
    }

    private int findFirstRow(int i10) {
        int i11 = i10 + 1;
        HSSFRow row = getRow(i11);
        while (row == null && i11 <= getLastRowNum()) {
            i11++;
            row = getRow(i11);
        }
        if (i11 > getLastRowNum()) {
            return 0;
        }
        return i11;
    }

    private int findLastRow(int i10) {
        if (i10 < 1) {
            return 0;
        }
        int i11 = i10 - 1;
        HSSFRow row = getRow(i11);
        while (row == null && i11 > 0) {
            i11--;
            row = getRow(i11);
        }
        if (row == null) {
            return 0;
        }
        return i11;
    }

    private NameRecord getBuiltinNameRecord(byte b) {
        int iFindExistingBuiltinNameRecordIdx = this._workbook.findExistingBuiltinNameRecordIdx(this._workbook.getSheetIndex(this), b);
        if (iFindExistingBuiltinNameRecordIdx == -1) {
            return null;
        }
        return this._workbook.getNameRecord(iFindExistingBuiltinNameRecordIdx);
    }

    private CellRange<HSSFCell> getCellRange(CellRangeAddress cellRangeAddress) {
        int firstRow = cellRangeAddress.getFirstRow();
        int firstColumn = cellRangeAddress.getFirstColumn();
        int lastRow = cellRangeAddress.getLastRow();
        int lastColumn = cellRangeAddress.getLastColumn();
        int i10 = (lastRow - firstRow) + 1;
        int i11 = (lastColumn - firstColumn) + 1;
        ArrayList arrayList = new ArrayList(i10 * i11);
        for (int i12 = firstRow; i12 <= lastRow; i12++) {
            for (int i13 = firstColumn; i13 <= lastColumn; i13++) {
                HSSFRow row = getRow(i12);
                if (row == null) {
                    row = createRow(i12);
                }
                HSSFCell cell = row.getCell(i13);
                if (cell == null) {
                    cell = row.createCell(i13);
                }
                arrayList.add(cell);
            }
        }
        return SSCellRange.create(firstRow, firstColumn, i10, i11, arrayList, HSSFCell.class);
    }

    private HSSFPatriarch getPatriarch(boolean z4) {
        HSSFPatriarch hSSFPatriarch = this._patriarch;
        if (hSSFPatriarch != null) {
            return hSSFPatriarch;
        }
        DrawingManager2 drawingManager2FindDrawingGroup = this._book.findDrawingGroup();
        if (drawingManager2FindDrawingGroup == null) {
            if (!z4) {
                return null;
            }
            this._book.createDrawingGroup();
            drawingManager2FindDrawingGroup = this._book.getDrawingManager();
        }
        EscherAggregate escherAggregate = (EscherAggregate) this._sheet.findFirstRecordBySid(EscherAggregate.sid);
        if (escherAggregate == null) {
            int iAggregateDrawingRecords = this._sheet.aggregateDrawingRecords(drawingManager2FindDrawingGroup, false);
            if (-1 == iAggregateDrawingRecords) {
                if (!z4) {
                    return null;
                }
                HSSFPatriarch hSSFPatriarch2 = new HSSFPatriarch(this, (EscherAggregate) this._sheet.getRecords().get(this._sheet.aggregateDrawingRecords(drawingManager2FindDrawingGroup, true)));
                hSSFPatriarch2.afterCreate();
                return hSSFPatriarch2;
            }
            escherAggregate = (EscherAggregate) this._sheet.getRecords().get(iAggregateDrawingRecords);
        }
        return new HSSFPatriarch(this, escherAggregate);
    }

    private WorksheetProtectionBlock getProtectionBlock() {
        return this._sheet.getProtectionBlock();
    }

    private CellRangeAddress getRepeatingRowsOrColums(boolean z4) {
        Ptg[] nameDefinition;
        NameRecord builtinNameRecord = getBuiltinNameRecord((byte) 7);
        if (builtinNameRecord == null || (nameDefinition = builtinNameRecord.getNameDefinition()) == null) {
            return null;
        }
        SpreadsheetVersion spreadsheetVersion = SpreadsheetVersion.EXCEL97;
        int lastRowIndex = spreadsheetVersion.getLastRowIndex();
        int lastColumnIndex = spreadsheetVersion.getLastColumnIndex();
        for (Ptg ptg : nameDefinition) {
            if (ptg instanceof Area3DPtg) {
                Area3DPtg area3DPtg = (Area3DPtg) ptg;
                if (area3DPtg.getFirstColumn() == 0 && area3DPtg.getLastColumn() == lastColumnIndex) {
                    if (z4) {
                        return new CellRangeAddress(area3DPtg.getFirstRow(), area3DPtg.getLastRow(), -1, -1);
                    }
                } else if (area3DPtg.getFirstRow() == 0 && area3DPtg.getLastRow() == lastRowIndex && !z4) {
                    return new CellRangeAddress(-1, -1, area3DPtg.getFirstColumn(), area3DPtg.getLastColumn());
                }
            }
        }
        return null;
    }

    private HSSFComment lookForComment(HSSFShapeContainer hSSFShapeContainer, int i10, int i11) {
        for (Object obj : hSSFShapeContainer.getChildren()) {
            if (obj instanceof HSSFShapeGroup) {
                HSSFComment hSSFCommentLookForComment = lookForComment((HSSFShapeContainer) obj, i10, i11);
                if (hSSFCommentLookForComment != null) {
                    return hSSFCommentLookForComment;
                }
            } else if (obj instanceof HSSFComment) {
                HSSFComment hSSFComment = (HSSFComment) obj;
                if (hSSFComment.getColumn() == i11 && hSSFComment.getRow() == i10) {
                    return hSSFComment;
                }
            } else {
                continue;
            }
        }
        return null;
    }

    private void notifyRowShifting(HSSFRow hSSFRow) {
        String str = "Row[rownum=" + hSSFRow.getRowNum() + "] contains cell(s) included in a multi-cell array formula. You cannot change part of an array.";
        Iterator<Cell> it = hSSFRow.iterator();
        while (it.hasNext()) {
            HSSFCell hSSFCell = (HSSFCell) it.next();
            if (hSSFCell.isPartOfArrayFormulaGroup()) {
                hSSFCell.notifyArrayFormulaChanging(str);
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r6v3, resolved type: org.apache.poi.hssf.record.CellValueRecordInterface */
    /* JADX WARN: Multi-variable type inference failed */
    private void setPropertiesFromSheet(InternalSheet internalSheet) {
        HSSFRow hSSFRowCreateRowFromRecord;
        RowRecord nextRow = internalSheet.getNextRow();
        boolean z4 = nextRow != null;
        while (nextRow != null) {
            createRowFromRecord(nextRow);
            nextRow = internalSheet.getNextRow();
        }
        Iterator<CellValueRecordInterface> cellValueIterator = internalSheet.getCellValueIterator();
        long jCurrentTimeMillis = System.currentTimeMillis();
        POILogger pOILogger = log;
        if (pOILogger.check(1)) {
            pOILogger.log(1, "Time at start of cell creating in HSSF sheet = ", Long.valueOf(jCurrentTimeMillis));
        }
        HSSFRow row = null;
        while (cellValueIterator.hasNext()) {
            CellValueRecordInterface next = cellValueIterator.next();
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            if ((row != null && row.getRowNum() == next.getRow()) || (row = getRow(next.getRow())) != null) {
                hSSFRowCreateRowFromRecord = row;
            } else {
                if (z4) {
                    throw new RuntimeException("Unexpected missing row when some rows already present");
                }
                RowRecord rowRecord = new RowRecord(next.getRow());
                internalSheet.addRow(rowRecord);
                hSSFRowCreateRowFromRecord = createRowFromRecord(rowRecord);
            }
            POILogger pOILogger2 = log;
            if (pOILogger2.check(1)) {
                if (next instanceof Record) {
                    pOILogger2.log(1, "record id = " + Integer.toHexString(((Record) next).getSid()));
                } else {
                    pOILogger2.log(1, "record = " + next);
                }
            }
            hSSFRowCreateRowFromRecord.createCellFromRecord(next);
            if (pOILogger2.check(1)) {
                pOILogger2.log(1, "record took ", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis2));
            }
        }
        POILogger pOILogger3 = log;
        if (pOILogger3.check(1)) {
            pOILogger3.log(1, "total sheet cell creation took ", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        }
    }

    private void setRepeatingRowsAndColumns(CellRangeAddress cellRangeAddress, CellRangeAddress cellRangeAddress2) {
        int i10;
        int i11;
        int i12;
        int i13;
        ArrayList arrayList;
        boolean z4;
        int sheetIndex = this._workbook.getSheetIndex(this);
        SpreadsheetVersion spreadsheetVersion = SpreadsheetVersion.EXCEL97;
        int lastRowIndex = spreadsheetVersion.getLastRowIndex();
        int lastColumnIndex = spreadsheetVersion.getLastColumnIndex();
        if (cellRangeAddress != null) {
            int firstRow = cellRangeAddress.getFirstRow();
            int lastRow = cellRangeAddress.getLastRow();
            if ((firstRow == -1 && lastRow != -1) || firstRow > lastRow || firstRow < 0 || firstRow > lastRowIndex || lastRow < 0 || lastRow > lastRowIndex) {
                throw new IllegalArgumentException("Invalid row range specification");
            }
            i10 = firstRow;
            i11 = lastRow;
        } else {
            i10 = -1;
            i11 = -1;
        }
        if (cellRangeAddress2 != null) {
            int firstColumn = cellRangeAddress2.getFirstColumn();
            int lastColumn = cellRangeAddress2.getLastColumn();
            if ((firstColumn == -1 && lastColumn != -1) || firstColumn > lastColumn || firstColumn < 0 || firstColumn > lastColumnIndex || lastColumn < 0 || lastColumn > lastColumnIndex) {
                throw new IllegalArgumentException("Invalid column range specification");
            }
            i13 = lastColumn;
            i12 = firstColumn;
        } else {
            i12 = -1;
            i13 = -1;
        }
        short sCheckExternSheet = this._workbook.getWorkbook().checkExternSheet(sheetIndex);
        boolean z7 = (cellRangeAddress == null || cellRangeAddress2 == null) ? false : true;
        boolean z10 = cellRangeAddress == null && cellRangeAddress2 == null;
        HSSFName builtInName = this._workbook.getBuiltInName((byte) 7, sheetIndex);
        if (z10) {
            if (builtInName != null) {
                this._workbook.removeName(builtInName);
                return;
            }
            return;
        }
        if (builtInName == null) {
            builtInName = this._workbook.createBuiltInName((byte) 7, sheetIndex);
        }
        HSSFName hSSFName = builtInName;
        ArrayList arrayList2 = new ArrayList();
        if (z7) {
            arrayList2.add(new MemFuncPtg(23));
        }
        if (cellRangeAddress2 != null) {
            z4 = false;
            arrayList = arrayList2;
            arrayList.add(new Area3DPtg(0, lastRowIndex, i12, i13, false, false, false, false, sCheckExternSheet));
        } else {
            arrayList = arrayList2;
            z4 = false;
        }
        if (cellRangeAddress != null) {
            arrayList.add(new Area3DPtg(i10, i11, 0, lastColumnIndex, false, false, false, false, sCheckExternSheet));
        }
        if (z7) {
            arrayList.add(UnionPtg.instance);
        }
        Ptg[] ptgArr = new Ptg[arrayList.size()];
        arrayList.toArray(ptgArr);
        hSSFName.setNameDefinition(ptgArr);
        getPrintSetup().setValidSettings(z4);
        setActive(true);
    }

    private void validateArrayFormulas(CellRangeAddress cellRangeAddress) {
        HSSFCell cell;
        int firstColumn = cellRangeAddress.getFirstColumn();
        int lastRow = cellRangeAddress.getLastRow();
        int lastColumn = cellRangeAddress.getLastColumn();
        for (int firstRow = cellRangeAddress.getFirstRow(); firstRow <= lastRow; firstRow++) {
            for (int i10 = firstColumn; i10 <= lastColumn; i10++) {
                HSSFRow row = getRow(firstRow);
                if (row != null && (cell = row.getCell(i10)) != null && cell.isPartOfArrayFormulaGroup()) {
                    CellRangeAddress arrayFormulaRange = cell.getArrayFormulaRange();
                    if (arrayFormulaRange.getNumberOfCells() > 1 && (arrayFormulaRange.isInRange(cellRangeAddress.getFirstRow(), cellRangeAddress.getFirstColumn()) || arrayFormulaRange.isInRange(cellRangeAddress.getFirstRow(), cellRangeAddress.getFirstColumn()))) {
                        throw new IllegalStateException("The range " + cellRangeAddress.formatAsString() + " intersects with a multi-cell array formula. You cannot merge cells of an array.");
                    }
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public int addMergedRegion(Region region) {
        return this._sheet.addMergedRegion(region.getRowFrom(), region.getColumnFrom(), region.getRowTo(), region.getColumnTo());
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void addValidationData(DataValidation dataValidation) {
        if (dataValidation == null) {
            throw new IllegalArgumentException("objValidation must not be null");
        }
        this._sheet.getOrCreateDataValidityTable().addDataValidation(((HSSFDataValidation) dataValidation).createDVRecord(this));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.apache.poi.ss.usermodel.Sheet
    public void autoSizeColumn(int i10) {
        autoSizeColumn(i10, false);
    }

    public HSSFSheet cloneSheet(HSSFWorkbook hSSFWorkbook) {
        getDrawingPatriarch();
        HSSFSheet hSSFSheet = new HSSFSheet(hSSFWorkbook, this._sheet.cloneSheet());
        int iFindFirstRecordLocBySid = hSSFSheet._sheet.findFirstRecordLocBySid((short) 236);
        DrawingRecord drawingRecord = (DrawingRecord) hSSFSheet._sheet.findFirstRecordBySid((short) 236);
        if (drawingRecord != null) {
            hSSFSheet._sheet.getRecords().remove(drawingRecord);
        }
        if (getDrawingPatriarch() != null) {
            HSSFPatriarch hSSFPatriarchCreatePatriarch = HSSFPatriarch.createPatriarch(getDrawingPatriarch(), hSSFSheet);
            hSSFSheet._sheet.getRecords().add(iFindFirstRecordLocBySid, hSSFPatriarchCreatePatriarch._getBoundAggregate());
            hSSFSheet._patriarch = hSSFPatriarchCreatePatriarch;
        }
        return hSSFSheet;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.apache.poi.ss.usermodel.Sheet
    public void createFreezePane(int i10, int i11, int i12, int i13) {
        validateColumn(i10);
        validateRow(i11);
        if (i12 < i10) {
            throw new IllegalArgumentException("leftmostColumn parameter must not be less than colSplit parameter");
        }
        if (i13 < i11) {
            throw new IllegalArgumentException("topRow parameter must not be less than leftmostColumn parameter");
        }
        getSheet().createFreezePane(i10, i11, i13, i12);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void createSplitPane(int i10, int i11, int i12, int i13, int i14) {
        getSheet().createSplitPane(i10, i11, i13, i12, i14);
    }

    public void dumpDrawingRecords(boolean z4) {
        this._sheet.aggregateDrawingRecords(this._book.getDrawingManager(), false);
        List<EscherRecord> escherRecords = ((EscherAggregate) getSheet().findFirstRecordBySid(EscherAggregate.sid)).getEscherRecords();
        PrintWriter printWriter = new PrintWriter(System.out);
        for (EscherRecord escherRecord : escherRecords) {
            if (z4) {
                System.out.println(escherRecord.toString());
            } else {
                escherRecord.display(printWriter, 0);
            }
        }
        printWriter.flush();
    }

    public HSSFComment findCellComment(int i10, int i11) {
        HSSFPatriarch drawingPatriarch = getDrawingPatriarch();
        if (drawingPatriarch == null) {
            drawingPatriarch = createDrawingPatriarch();
        }
        return lookForComment(drawingPatriarch, i10, i11);
    }

    public boolean getAlternateExpression() {
        return ((WSBoolRecord) this._sheet.findFirstRecordBySid((short) 129)).getAlternateExpression();
    }

    public boolean getAlternateFormula() {
        return ((WSBoolRecord) this._sheet.findFirstRecordBySid((short) 129)).getAlternateFormula();
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public boolean getAutobreaks() {
        return ((WSBoolRecord) this._sheet.findFirstRecordBySid((short) 129)).getAutobreaks();
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public int[] getColumnBreaks() {
        return this._sheet.getPageSettings().getColumnBreaks();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public short getColumnWidth(short s9) {
        return (short) getColumnWidth(s9 & 65535);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public DataValidationHelper getDataValidationHelper() {
        return new HSSFDataValidationHelper(this);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public int getDefaultColumnWidth() {
        return this._sheet.getDefaultColumnWidth();
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public short getDefaultRowHeight() {
        return this._sheet.getDefaultRowHeight();
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public float getDefaultRowHeightInPoints() {
        return this._sheet.getDefaultRowHeight() / 20.0f;
    }

    public boolean getDialog() {
        return ((WSBoolRecord) this._sheet.findFirstRecordBySid((short) 129)).getDialog();
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public boolean getDisplayGuts() {
        return ((WSBoolRecord) this._sheet.findFirstRecordBySid((short) 129)).getDisplayGuts();
    }

    public EscherAggregate getDrawingEscherAggregate() {
        this._book.findDrawingGroup();
        if (this._book.getDrawingManager() == null || this._sheet.aggregateDrawingRecords(this._book.getDrawingManager(), false) == -1) {
            return null;
        }
        return (EscherAggregate) this._sheet.findFirstRecordBySid(EscherAggregate.sid);
    }

    public HSSFPatriarch getDrawingPatriarch() {
        HSSFPatriarch patriarch = getPatriarch(false);
        this._patriarch = patriarch;
        return patriarch;
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public int getFirstRowNum() {
        return this._firstrow;
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public boolean getFitToPage() {
        return ((WSBoolRecord) this._sheet.findFirstRecordBySid((short) 129)).getFitToPage();
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public boolean getForceFormulaRecalculation() {
        return this._sheet.getUncalced();
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public boolean getHorizontallyCenter() {
        return this._sheet.getPageSettings().getHCenter().getHCenter();
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public int getLastRowNum() {
        return this._lastrow;
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public short getLeftCol() {
        return this._sheet.getLeftCol();
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public double getMargin(short s9) {
        return s9 != 4 ? s9 != 5 ? this._sheet.getPageSettings().getMargin(s9) : this._sheet.getPageSettings().getPrintSetup().getFooterMargin() : this._sheet.getPageSettings().getPrintSetup().getHeaderMargin();
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public CellRangeAddress getMergedRegion(int i10) {
        return this._sheet.getMergedRegionAt(i10);
    }

    public org.apache.poi.hssf.util.Region getMergedRegionAt(int i10) {
        CellRangeAddress mergedRegion = getMergedRegion(i10);
        return new org.apache.poi.hssf.util.Region(mergedRegion.getFirstRow(), (short) mergedRegion.getFirstColumn(), mergedRegion.getLastRow(), (short) mergedRegion.getLastColumn());
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public int getNumMergedRegions() {
        return this._sheet.getNumMergedRegions();
    }

    public boolean getObjectProtect() {
        return getProtectionBlock().isObjectProtected();
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public PaneInformation getPaneInformation() {
        return getSheet().getPaneInformation();
    }

    public short getPassword() {
        return (short) getProtectionBlock().getPasswordHash();
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public int getPhysicalNumberOfRows() {
        return this._rows.size();
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public boolean getProtect() {
        return getProtectionBlock().isSheetProtected();
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public CellRangeAddress getRepeatingColumns() {
        return getRepeatingRowsOrColums(false);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public CellRangeAddress getRepeatingRows() {
        return getRepeatingRowsOrColums(true);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public int[] getRowBreaks() {
        return this._sheet.getPageSettings().getRowBreaks();
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public boolean getRowSumsBelow() {
        return ((WSBoolRecord) this._sheet.findFirstRecordBySid((short) 129)).getRowSumsBelow();
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public boolean getRowSumsRight() {
        return ((WSBoolRecord) this._sheet.findFirstRecordBySid((short) 129)).getRowSumsRight();
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public boolean getScenarioProtect() {
        return getProtectionBlock().isScenarioProtected();
    }

    public InternalSheet getSheet() {
        return this._sheet;
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public String getSheetName() {
        HSSFWorkbook workbook = getWorkbook();
        return workbook.getSheetName(workbook.getSheetIndex(this));
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public short getTopRow() {
        return this._sheet.getTopRow();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public boolean getVerticallyCenter(boolean z4) {
        return getVerticallyCenter();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void groupColumn(short s9, short s10) {
        groupColumn(s9 & 65535, s10 & 65535);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void groupRow(int i10, int i11) {
        this._sheet.groupRowRange(i10, i11, true);
    }

    public void insertChartRecords(List<Record> list) {
        this._sheet.getRecords().addAll(this._sheet.findFirstRecordLocBySid((short) 574), list);
    }

    public boolean isActive() {
        return getSheet().getWindowTwo().isActive();
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public boolean isColumnBroken(int i10) {
        return this._sheet.getPageSettings().isColumnBroken(i10);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public boolean isColumnHidden(short s9) {
        return isColumnHidden(s9 & 65535);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public boolean isDisplayFormulas() {
        return this._sheet.isDisplayFormulas();
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public boolean isDisplayGridlines() {
        return this._sheet.isDisplayGridlines();
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public boolean isDisplayRowColHeadings() {
        return this._sheet.isDisplayRowColHeadings();
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public boolean isDisplayZeros() {
        return this._sheet.getWindowTwo().getDisplayZeros();
    }

    public boolean isGridsPrinted() {
        return this._sheet.isGridsPrinted();
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public boolean isPrintGridlines() {
        return getSheet().getPrintGridlines().getPrintGridlines();
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public boolean isRightToLeft() {
        return this._sheet.getWindowTwo().getArabic();
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public boolean isRowBroken(int i10) {
        return this._sheet.getPageSettings().isRowBroken(i10);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public boolean isSelected() {
        return getSheet().getWindowTwo().getSelected();
    }

    @Override // java.lang.Iterable
    public Iterator<Row> iterator() {
        return rowIterator();
    }

    public void preSerialize() {
        HSSFPatriarch hSSFPatriarch = this._patriarch;
        if (hSSFPatriarch != null) {
            hSSFPatriarch.preSerialize();
        }
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void protectSheet(String str) {
        getProtectionBlock().protectSheet(str, true, true);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public CellRange<HSSFCell> removeArrayFormula(Cell cell) {
        if (cell.getSheet() != this) {
            throw new IllegalArgumentException("Specified cell does not belong to this sheet.");
        }
        CellValueRecordInterface cellValueRecord = ((HSSFCell) cell).getCellValueRecord();
        if (!(cellValueRecord instanceof FormulaRecordAggregate)) {
            throw new IllegalArgumentException(Q.e("Cell ", new CellReference(cell).formatAsString(), " is not part of an array formula."));
        }
        CellRange<HSSFCell> cellRange = getCellRange(((FormulaRecordAggregate) cellValueRecord).removeArrayFormula(cell.getRowIndex(), cell.getColumnIndex()));
        Iterator<C> it = cellRange.iterator();
        while (it.hasNext()) {
            ((HSSFCell) it.next()).setCellType(3);
        }
        return cellRange;
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void removeColumnBreak(int i10) {
        this._sheet.getPageSettings().removeColumnBreak(i10);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void removeMergedRegion(int i10) {
        this._sheet.removeMergedRegion(i10);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void removeRow(Row row) {
        HSSFRow hSSFRow = (HSSFRow) row;
        if (row.getSheet() != this) {
            throw new IllegalArgumentException("Specified row does not belong to this sheet");
        }
        Iterator<Cell> it = row.iterator();
        while (it.hasNext()) {
            HSSFCell hSSFCell = (HSSFCell) it.next();
            if (hSSFCell.isPartOfArrayFormulaGroup()) {
                hSSFCell.notifyArrayFormulaChanging("Row[rownum=" + row.getRowNum() + "] contains cell(s) included in a multi-cell array formula. You cannot change part of an array.");
            }
        }
        if (this._rows.size() > 0) {
            if (this._rows.remove(Integer.valueOf(row.getRowNum())) != row) {
                throw new IllegalArgumentException("Specified row does not belong to this sheet");
            }
            if (hSSFRow.getRowNum() == getLastRowNum()) {
                this._lastrow = findLastRow(this._lastrow);
            }
            if (hSSFRow.getRowNum() == getFirstRowNum()) {
                this._firstrow = findFirstRow(this._firstrow);
            }
            this._sheet.removeRow(hSSFRow.getRowRecord());
        }
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void removeRowBreak(int i10) {
        this._sheet.getPageSettings().removeRowBreak(i10);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public Iterator<Row> rowIterator() {
        return this._rows.values().iterator();
    }

    public void setActive(boolean z4) {
        getSheet().getWindowTwo().setActive(z4);
    }

    public void setAlternativeExpression(boolean z4) {
        ((WSBoolRecord) this._sheet.findFirstRecordBySid((short) 129)).setAlternateExpression(z4);
    }

    public void setAlternativeFormula(boolean z4) {
        ((WSBoolRecord) this._sheet.findFirstRecordBySid((short) 129)).setAlternateFormula(z4);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public CellRange<HSSFCell> setArrayFormula(String str, CellRangeAddress cellRangeAddress) {
        Ptg[] ptgArr = HSSFFormulaParser.parse(str, this._workbook, 2, this._workbook.getSheetIndex(this));
        CellRange<HSSFCell> cellRange = getCellRange(cellRangeAddress);
        Iterator<C> it = cellRange.iterator();
        while (it.hasNext()) {
            ((HSSFCell) it.next()).setCellArrayFormula(cellRangeAddress);
        }
        ((FormulaRecordAggregate) ((HSSFCell) cellRange.getTopLeftCell()).getCellValueRecord()).setArrayFormula(cellRangeAddress, ptgArr);
        return cellRange;
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void setAutobreaks(boolean z4) {
        ((WSBoolRecord) this._sheet.findFirstRecordBySid((short) 129)).setAutobreaks(z4);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void setColumnBreak(int i10) {
        short s9 = (short) i10;
        validateColumn(s9);
        this._sheet.getPageSettings().setColumnBreak(s9, (short) 0, (short) SpreadsheetVersion.EXCEL97.getLastRowIndex());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setColumnGroupCollapsed(short s9, boolean z4) {
        setColumnGroupCollapsed(s9 & 65535, z4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setColumnHidden(short s9, boolean z4) {
        setColumnHidden(s9 & 65535, z4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setColumnWidth(short s9, short s10) {
        setColumnWidth(s9 & 65535, s10 & 65535);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void setDefaultColumnStyle(int i10, CellStyle cellStyle) {
        this._sheet.setDefaultColumnStyle(i10, ((HSSFCellStyle) cellStyle).getIndex());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setDefaultColumnWidth(short s9) {
        setDefaultColumnWidth(s9 & 65535);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void setDefaultRowHeight(short s9) {
        this._sheet.setDefaultRowHeight(s9);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void setDefaultRowHeightInPoints(float f10) {
        this._sheet.setDefaultRowHeight((short) (f10 * 20.0f));
    }

    public void setDialog(boolean z4) {
        ((WSBoolRecord) this._sheet.findFirstRecordBySid((short) 129)).setDialog(z4);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void setDisplayFormulas(boolean z4) {
        this._sheet.setDisplayFormulas(z4);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void setDisplayGridlines(boolean z4) {
        this._sheet.setDisplayGridlines(z4);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void setDisplayGuts(boolean z4) {
        ((WSBoolRecord) this._sheet.findFirstRecordBySid((short) 129)).setDisplayGuts(z4);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void setDisplayRowColHeadings(boolean z4) {
        this._sheet.setDisplayRowColHeadings(z4);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void setDisplayZeros(boolean z4) {
        this._sheet.getWindowTwo().setDisplayZeros(z4);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void setFitToPage(boolean z4) {
        ((WSBoolRecord) this._sheet.findFirstRecordBySid((short) 129)).setFitToPage(z4);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void setForceFormulaRecalculation(boolean z4) {
        this._sheet.setUncalced(z4);
    }

    public void setGridsPrinted(boolean z4) {
        this._sheet.setGridsPrinted(z4);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void setHorizontallyCenter(boolean z4) {
        this._sheet.getPageSettings().getHCenter().setHCenter(z4);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void setMargin(short s9, double d) {
        if (s9 == 4) {
            this._sheet.getPageSettings().getPrintSetup().setHeaderMargin(d);
        } else if (s9 != 5) {
            this._sheet.getPageSettings().setMargin(s9, d);
        } else {
            this._sheet.getPageSettings().getPrintSetup().setFooterMargin(d);
        }
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void setPrintGridlines(boolean z4) {
        getSheet().getPrintGridlines().setPrintGridlines(z4);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void setRepeatingColumns(CellRangeAddress cellRangeAddress) {
        setRepeatingRowsAndColumns(getRepeatingRows(), cellRangeAddress);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void setRepeatingRows(CellRangeAddress cellRangeAddress) {
        setRepeatingRowsAndColumns(cellRangeAddress, getRepeatingColumns());
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void setRightToLeft(boolean z4) {
        this._sheet.getWindowTwo().setArabic(z4);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void setRowBreak(int i10) {
        validateRow(i10);
        this._sheet.getPageSettings().setRowBreak(i10, (short) 0, (short) 255);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void setRowGroupCollapsed(int i10, boolean z4) {
        if (z4) {
            this._sheet.getRowsAggregate().collapseRow(i10);
        } else {
            this._sheet.getRowsAggregate().expandRow(i10);
        }
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void setRowSumsBelow(boolean z4) {
        WSBoolRecord wSBoolRecord = (WSBoolRecord) this._sheet.findFirstRecordBySid((short) 129);
        wSBoolRecord.setRowSumsBelow(z4);
        wSBoolRecord.setAlternateExpression(z4);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void setRowSumsRight(boolean z4) {
        ((WSBoolRecord) this._sheet.findFirstRecordBySid((short) 129)).setRowSumsRight(z4);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void setSelected(boolean z4) {
        getSheet().getWindowTwo().setSelected(z4);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void setVerticallyCenter(boolean z4) {
        this._sheet.getPageSettings().getVCenter().setVCenter(z4);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void setZoom(int i10, int i11) {
        if (i10 < 1 || i10 > 65535) {
            throw new IllegalArgumentException("Numerator must be greater than 1 and less than 65536");
        }
        if (i11 < 1 || i11 > 65535) {
            throw new IllegalArgumentException("Denominator must be greater than 1 and less than 65536");
        }
        SCLRecord sCLRecord = new SCLRecord();
        sCLRecord.setNumerator((short) i10);
        sCLRecord.setDenominator((short) i11);
        getSheet().setSCLRecord(sCLRecord);
    }

    public void shiftMerged(int i10, int i11, int i12, boolean z4) {
        ArrayList arrayList = new ArrayList();
        int i13 = 0;
        while (i13 < getNumMergedRegions()) {
            CellRangeAddress mergedRegion = getMergedRegion(i13);
            boolean z7 = mergedRegion.getFirstRow() >= i10 || mergedRegion.getLastRow() >= i10;
            boolean z10 = mergedRegion.getFirstRow() <= i11 || mergedRegion.getLastRow() <= i11;
            if (z7 && z10 && !SheetUtil.containsCell(mergedRegion, i10 - 1, 0) && !SheetUtil.containsCell(mergedRegion, i11 + 1, 0)) {
                mergedRegion.setFirstRow(mergedRegion.getFirstRow() + i12);
                mergedRegion.setLastRow(mergedRegion.getLastRow() + i12);
                arrayList.add(mergedRegion);
                removeMergedRegion(i13);
                i13--;
            }
            i13++;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            addMergedRegion((CellRangeAddress) it.next());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.apache.poi.ss.usermodel.Sheet
    public void shiftRows(int i10, int i11, int i12) {
        shiftRows(i10, i11, i12, false, false);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void showInPane(short s9, short s10) {
        this._sheet.setTopRow(s9);
        this._sheet.setLeftCol(s10);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void ungroupColumn(short s9, short s10) {
        ungroupColumn(s9 & 65535, s10 & 65535);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void ungroupRow(int i10, int i11) {
        this._sheet.groupRowRange(i10, i11, false);
    }

    public void validateColumn(int i10) {
        int lastColumnIndex = SpreadsheetVersion.EXCEL97.getLastColumnIndex();
        if (i10 > lastColumnIndex) {
            throw new IllegalArgumentException(C0644w3.i("Maximum column number is ", lastColumnIndex));
        }
        if (i10 < 0) {
            throw new IllegalArgumentException("Minimum column number is 0");
        }
    }

    public void validateRow(int i10) {
        int lastRowIndex = SpreadsheetVersion.EXCEL97.getLastRowIndex();
        if (i10 > lastRowIndex) {
            throw new IllegalArgumentException(C0644w3.i("Maximum row number is ", lastRowIndex));
        }
        if (i10 < 0) {
            throw new IllegalArgumentException("Minumum row number is 0");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // org.apache.poi.ss.usermodel.Sheet
    public int addMergedRegion(CellRangeAddress cellRangeAddress) {
        cellRangeAddress.validate(SpreadsheetVersion.EXCEL97);
        validateArrayFormulas(cellRangeAddress);
        return this._sheet.addMergedRegion(cellRangeAddress.getFirstRow(), cellRangeAddress.getFirstColumn(), cellRangeAddress.getLastRow(), cellRangeAddress.getLastColumn());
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
    /* JADX DEBUG: Method merged with bridge method: createDrawingPatriarch()Lorg/apache/poi/ss/usermodel/Drawing; */
    @Override // org.apache.poi.ss.usermodel.Sheet
    public HSSFPatriarch createDrawingPatriarch() {
        HSSFPatriarch patriarch = getPatriarch(true);
        this._patriarch = patriarch;
        return patriarch;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: createRow(I)Lorg/apache/poi/ss/usermodel/Row; */
    @Override // org.apache.poi.ss.usermodel.Sheet
    public HSSFRow createRow(int i10) {
        HSSFRow hSSFRow = new HSSFRow(this._workbook, this, i10);
        hSSFRow.setHeight(getDefaultRowHeight());
        hSSFRow.getRowRecord().setBadFontHeight(false);
        addRow(hSSFRow, true);
        return hSSFRow;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: getCellComment(II)Lorg/apache/poi/ss/usermodel/Comment; */
    @Override // org.apache.poi.ss.usermodel.Sheet
    public HSSFComment getCellComment(int i10, int i11) {
        return findCellComment(i10, i11);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: getColumnStyle(I)Lorg/apache/poi/ss/usermodel/CellStyle; */
    @Override // org.apache.poi.ss.usermodel.Sheet
    public HSSFCellStyle getColumnStyle(int i10) {
        short xFIndexForColAt = this._sheet.getXFIndexForColAt((short) i10);
        if (xFIndexForColAt == 15) {
            return null;
        }
        return new HSSFCellStyle(xFIndexForColAt, this._book.getExFormatAt(xFIndexForColAt), this._book);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // org.apache.poi.ss.usermodel.Sheet
    public int getColumnWidth(int i10) {
        return this._sheet.getColumnWidth(i10);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: getFooter()Lorg/apache/poi/ss/usermodel/Footer; */
    @Override // org.apache.poi.ss.usermodel.Sheet
    public HSSFFooter getFooter() {
        return new HSSFFooter(this._sheet.getPageSettings());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: getHeader()Lorg/apache/poi/ss/usermodel/Header; */
    @Override // org.apache.poi.ss.usermodel.Sheet
    public HSSFHeader getHeader() {
        return new HSSFHeader(this._sheet.getPageSettings());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: getPrintSetup()Lorg/apache/poi/ss/usermodel/PrintSetup; */
    @Override // org.apache.poi.ss.usermodel.Sheet
    public HSSFPrintSetup getPrintSetup() {
        return new HSSFPrintSetup(this._sheet.getPageSettings().getPrintSetup());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: getRow(I)Lorg/apache/poi/ss/usermodel/Row; */
    @Override // org.apache.poi.ss.usermodel.Sheet
    public HSSFRow getRow(int i10) {
        return this._rows.get(Integer.valueOf(i10));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: getSheetConditionalFormatting()Lorg/apache/poi/ss/usermodel/SheetConditionalFormatting; */
    @Override // org.apache.poi.ss.usermodel.Sheet
    public HSSFSheetConditionalFormatting getSheetConditionalFormatting() {
        return new HSSFSheetConditionalFormatting(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // org.apache.poi.ss.usermodel.Sheet
    public boolean getVerticallyCenter() {
        return this._sheet.getPageSettings().getVCenter().getVCenter();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: getWorkbook()Lorg/apache/poi/ss/usermodel/Workbook; */
    @Override // org.apache.poi.ss.usermodel.Sheet
    public HSSFWorkbook getWorkbook() {
        return this._workbook;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // org.apache.poi.ss.usermodel.Sheet
    public void groupColumn(int i10, int i11) {
        this._sheet.groupColumnRange(i10, i11, true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // org.apache.poi.ss.usermodel.Sheet
    public boolean isColumnHidden(int i10) {
        return this._sheet.isColumnHidden(i10);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: setAutoFilter(Lorg/apache/poi/ss/util/CellRangeAddress;)Lorg/apache/poi/ss/usermodel/AutoFilter; */
    @Override // org.apache.poi.ss.usermodel.Sheet
    public HSSFAutoFilter setAutoFilter(CellRangeAddress cellRangeAddress) {
        InternalWorkbook workbook = this._workbook.getWorkbook();
        int sheetIndex = this._workbook.getSheetIndex(this);
        int i10 = sheetIndex + 1;
        NameRecord specificBuiltinRecord = workbook.getSpecificBuiltinRecord((byte) 13, i10);
        if (specificBuiltinRecord == null) {
            specificBuiltinRecord = workbook.createBuiltInName((byte) 13, i10);
        }
        specificBuiltinRecord.setNameDefinition(new Ptg[]{new Area3DPtg(cellRangeAddress.getFirstRow(), cellRangeAddress.getLastRow(), cellRangeAddress.getFirstColumn(), cellRangeAddress.getLastColumn(), false, false, false, false, sheetIndex)});
        AutoFilterInfoRecord autoFilterInfoRecord = new AutoFilterInfoRecord();
        autoFilterInfoRecord.setNumEntries((short) ((cellRangeAddress.getLastColumn() + 1) - cellRangeAddress.getFirstColumn()));
        this._sheet.getRecords().add(this._sheet.findFirstRecordLocBySid((short) 512), autoFilterInfoRecord);
        HSSFPatriarch hSSFPatriarchCreateDrawingPatriarch = createDrawingPatriarch();
        int firstColumn = cellRangeAddress.getFirstColumn();
        while (firstColumn <= cellRangeAddress.getLastColumn()) {
            firstColumn++;
            hSSFPatriarchCreateDrawingPatriarch.createComboBox(new HSSFClientAnchor(0, 0, 0, 0, (short) firstColumn, cellRangeAddress.getFirstRow(), (short) firstColumn, cellRangeAddress.getFirstRow() + 1));
        }
        return new HSSFAutoFilter(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // org.apache.poi.ss.usermodel.Sheet
    public void setColumnGroupCollapsed(int i10, boolean z4) {
        this._sheet.setColumnGroupCollapsed(i10, z4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // org.apache.poi.ss.usermodel.Sheet
    public void setColumnHidden(int i10, boolean z4) {
        this._sheet.setColumnHidden(i10, z4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // org.apache.poi.ss.usermodel.Sheet
    public void setColumnWidth(int i10, int i11) {
        this._sheet.setColumnWidth(i10, i11);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // org.apache.poi.ss.usermodel.Sheet
    public void setDefaultColumnWidth(int i10) {
        this._sheet.setDefaultColumnWidth(i10);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // org.apache.poi.ss.usermodel.Sheet
    public void shiftRows(int i10, int i11, int i12, boolean z4, boolean z7) {
        shiftRows(i10, i11, i12, z4, z7, true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // org.apache.poi.ss.usermodel.Sheet
    public void ungroupColumn(int i10, int i11) {
        this._sheet.groupColumnRange(i10, i11, false);
    }

    public void shiftRows(int i10, int i11, int i12, boolean z4, boolean z7, boolean z10) {
        int i13;
        int i14;
        if (i12 < 0) {
            i13 = i10;
            i14 = 1;
        } else {
            if (i12 <= 0) {
                return;
            }
            i13 = i11;
            i14 = -1;
        }
        if (z10) {
            this._sheet.getNoteRecords();
        }
        shiftMerged(i10, i11, i12, true);
        this._sheet.getPageSettings().shiftRowBreaks(i10, i11, i12);
        while (i13 >= i10 && i13 <= i11 && i13 >= 0 && i13 < 65536) {
            HSSFRow row = getRow(i13);
            if (row != null) {
                notifyRowShifting(row);
            }
            int i15 = i13 + i12;
            HSSFRow row2 = getRow(i15);
            if (row2 == null) {
                row2 = createRow(i15);
            }
            row2.removeAllCells();
            if (row != null) {
                if (z4) {
                    row2.setHeight(row.getHeight());
                }
                if (z7) {
                    row.setHeight((short) 255);
                }
                Iterator<Cell> itCellIterator = row.cellIterator();
                while (itCellIterator.hasNext()) {
                    HSSFCell hSSFCell = (HSSFCell) itCellIterator.next();
                    row.removeCell(hSSFCell);
                    CellValueRecordInterface cellValueRecord = hSSFCell.getCellValueRecord();
                    cellValueRecord.setRow(i15);
                    row2.createCellFromRecord(cellValueRecord);
                    this._sheet.addValueRecord(i15, cellValueRecord);
                    HSSFHyperlink hyperlink = hSSFCell.getHyperlink();
                    if (hyperlink != null) {
                        hyperlink.setFirstRow(hyperlink.getFirstRow() + i12);
                        hyperlink.setLastRow(hyperlink.getLastRow() + i12);
                    }
                }
                row.removeAllCells();
                if (z10) {
                    HSSFPatriarch hSSFPatriarchCreateDrawingPatriarch = createDrawingPatriarch();
                    for (int size = hSSFPatriarchCreateDrawingPatriarch.getChildren().size() - 1; size >= 0; size--) {
                        HSSFShape hSSFShape = hSSFPatriarchCreateDrawingPatriarch.getChildren().get(size);
                        if (hSSFShape instanceof HSSFComment) {
                            HSSFComment hSSFComment = (HSSFComment) hSSFShape;
                            if (hSSFComment.getRow() == i13) {
                                hSSFComment.setRow(i15);
                            }
                        }
                    }
                }
            }
            i13 += i14;
        }
        if (i12 > 0) {
            if (i10 == this._firstrow) {
                int i16 = i10 + i12;
                this._firstrow = Math.max(i16, 0);
                int i17 = i10 + 1;
                while (true) {
                    if (i17 >= i16) {
                        break;
                    }
                    if (getRow(i17) != null) {
                        this._firstrow = i17;
                        break;
                    }
                    i17++;
                }
            }
            int i18 = i11 + i12;
            if (i18 > this._lastrow) {
                this._lastrow = Math.min(i18, SpreadsheetVersion.EXCEL97.getLastRowIndex());
            }
        } else {
            int i19 = i10 + i12;
            if (i19 < this._firstrow) {
                this._firstrow = Math.max(i19, 0);
            }
            if (i11 == this._lastrow) {
                int i20 = i11 + i12;
                this._lastrow = Math.min(i20, SpreadsheetVersion.EXCEL97.getLastRowIndex());
                int i21 = i11 - 1;
                while (true) {
                    if (i21 <= i20) {
                        break;
                    }
                    if (getRow(i21) != null) {
                        this._lastrow = i21;
                        break;
                    }
                    i21++;
                }
            }
        }
        short sCheckExternSheet = this._book.checkExternSheet(this._workbook.getSheetIndex(this));
        FormulaShifter formulaShifterCreateForRowShift = FormulaShifter.createForRowShift(sCheckExternSheet, i10, i11, i12);
        this._sheet.updateFormulasAfterCellShift(formulaShifterCreateForRowShift, sCheckExternSheet);
        int numberOfSheets = this._workbook.getNumberOfSheets();
        for (int i22 = 0; i22 < numberOfSheets; i22++) {
            InternalSheet sheet = this._workbook.getSheetAt(i22).getSheet();
            if (sheet != this._sheet) {
                sheet.updateFormulasAfterCellShift(formulaShifterCreateForRowShift, this._book.checkExternSheet(i22));
            }
        }
        this._workbook.getWorkbook().updateNamesAfterCellShift(formulaShifterCreateForRowShift);
    }

    public HSSFSheet(HSSFWorkbook hSSFWorkbook, InternalSheet internalSheet) {
        this._sheet = internalSheet;
        this._rows = new TreeMap<>();
        this._workbook = hSSFWorkbook;
        this._book = hSSFWorkbook.getWorkbook();
        setPropertiesFromSheet(internalSheet);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void createFreezePane(int i10, int i11) {
        createFreezePane(i10, i11, i10, i11);
    }
}
