package org.apache.poi.hssf.record.aggregates;

import A.C0644w3;
import K2.j;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.apache.poi.hssf.model.RecordStream;
import org.apache.poi.hssf.record.CellValueRecordInterface;
import org.apache.poi.hssf.record.DBCellRecord;
import org.apache.poi.hssf.record.DimensionsRecord;
import org.apache.poi.hssf.record.FormulaRecord;
import org.apache.poi.hssf.record.IndexRecord;
import org.apache.poi.hssf.record.MulBlankRecord;
import org.apache.poi.hssf.record.Record;
import org.apache.poi.hssf.record.RowRecord;
import org.apache.poi.hssf.record.UnknownRecord;
import org.apache.poi.hssf.record.aggregates.RecordAggregate;
import org.apache.poi.ss.SpreadsheetVersion;
import org.apache.poi.ss.formula.FormulaShifter;

/* JADX INFO: loaded from: classes7.dex */
public final class RowRecordsAggregate extends RecordAggregate {
    private int _firstrow;
    private int _lastrow;
    private RowRecord[] _rowRecordValues;
    private final Map<Integer, RowRecord> _rowRecords;
    private final SharedValueManager _sharedValueManager;
    private final List<Record> _unknownRecords;
    private final ValueRecordsAggregate _valuesAgg;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public RowRecordsAggregate() {
        this(SharedValueManager.createEmpty());
    }

    private void addUnknownRecord(Record record) {
        this._unknownRecords.add(record);
    }

    public static RowRecord createRow(int i10) {
        return new RowRecord(i10);
    }

    private int getEndRowNumberForBlock(int i10) {
        int size = ((i10 + 1) * 32) - 1;
        if (size >= this._rowRecords.size()) {
            size = this._rowRecords.size() - 1;
        }
        if (this._rowRecordValues == null) {
            this._rowRecordValues = (RowRecord[]) this._rowRecords.values().toArray(new RowRecord[this._rowRecords.size()]);
        }
        try {
            return this._rowRecordValues[size].getRowNumber();
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new RuntimeException(C0644w3.i("Did not find end row for block ", i10));
        }
    }

    private int getRowBlockSize(int i10) {
        return getRowCountForBlock(i10) * 20;
    }

    private int getStartRowNumberForBlock(int i10) {
        int i11 = i10 * 32;
        if (this._rowRecordValues == null) {
            this._rowRecordValues = (RowRecord[]) this._rowRecords.values().toArray(new RowRecord[this._rowRecords.size()]);
        }
        try {
            return this._rowRecordValues[i11].getRowNumber();
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new RuntimeException(C0644w3.i("Did not find start row for block ", i10));
        }
    }

    private int visitRowRecordsForBlock(int i10, RecordAggregate.RecordVisitor recordVisitor) {
        int i11 = i10 * 32;
        int i12 = i11 + 32;
        Iterator<RowRecord> it = this._rowRecords.values().iterator();
        int recordSize = 0;
        int i13 = 0;
        while (i13 < i11) {
            it.next();
            i13++;
        }
        while (it.hasNext()) {
            int i14 = i13 + 1;
            if (i13 >= i12) {
                break;
            }
            RowRecord next = it.next();
            recordSize += next.getRecordSize();
            recordVisitor.visitRecord(next);
            i13 = i14;
        }
        return recordSize;
    }

    private int writeHidden(RowRecord rowRecord, int i10) {
        short outlineLevel = rowRecord.getOutlineLevel();
        while (rowRecord != null && getRow(i10).getOutlineLevel() >= outlineLevel) {
            rowRecord.setZeroHeight(true);
            i10++;
            rowRecord = getRow(i10);
        }
        return i10;
    }

    public void collapseRow(int i10) {
        int iFindStartOfRowOutlineGroup = findStartOfRowOutlineGroup(i10);
        int iWriteHidden = writeHidden(getRow(iFindStartOfRowOutlineGroup), iFindStartOfRowOutlineGroup);
        RowRecord row = getRow(iWriteHidden);
        if (row == null) {
            row = createRow(iWriteHidden);
            insertRow(row);
        }
        row.setColapsed(true);
    }

    public DimensionsRecord createDimensions() {
        DimensionsRecord dimensionsRecord = new DimensionsRecord();
        dimensionsRecord.setFirstRow(this._firstrow);
        dimensionsRecord.setLastRow(this._lastrow);
        dimensionsRecord.setFirstCol((short) this._valuesAgg.getFirstCellNum());
        dimensionsRecord.setLastCol((short) this._valuesAgg.getLastCellNum());
        return dimensionsRecord;
    }

    public FormulaRecordAggregate createFormula(int i10, int i11) {
        FormulaRecord formulaRecord = new FormulaRecord();
        formulaRecord.setRow(i10);
        formulaRecord.setColumn((short) i11);
        return new FormulaRecordAggregate(formulaRecord, null, this._sharedValueManager);
    }

    public IndexRecord createIndexRecord(int i10, int i11) {
        IndexRecord indexRecord = new IndexRecord();
        indexRecord.setFirstRow(this._firstrow);
        indexRecord.setLastRowAdd1(this._lastrow + 1);
        int rowBlockCount = getRowBlockCount();
        int recordSizeForBlockCount = IndexRecord.getRecordSizeForBlockCount(rowBlockCount) + i10 + i11;
        for (int i12 = 0; i12 < rowBlockCount; i12++) {
            int rowCellBlockSize = this._valuesAgg.getRowCellBlockSize(getStartRowNumberForBlock(i12), getEndRowNumberForBlock(i12)) + recordSizeForBlockCount + getRowBlockSize(i12);
            indexRecord.addDbcell(rowCellBlockSize);
            recordSizeForBlockCount = (getRowCountForBlock(i12) * 2) + 8 + rowCellBlockSize;
        }
        return indexRecord;
    }

    public void expandRow(int i10) {
        if (i10 != -1 && isRowGroupCollapsed(i10)) {
            int iFindStartOfRowOutlineGroup = findStartOfRowOutlineGroup(i10);
            RowRecord row = getRow(iFindStartOfRowOutlineGroup);
            int iFindEndOfRowOutlineGroup = findEndOfRowOutlineGroup(i10);
            if (!isRowGroupHiddenByParent(i10)) {
                while (iFindStartOfRowOutlineGroup <= iFindEndOfRowOutlineGroup) {
                    RowRecord row2 = getRow(iFindStartOfRowOutlineGroup);
                    if (row.getOutlineLevel() == row2.getOutlineLevel() || !isRowGroupCollapsed(iFindStartOfRowOutlineGroup)) {
                        row2.setZeroHeight(false);
                    }
                    iFindStartOfRowOutlineGroup++;
                }
            }
            getRow(iFindEndOfRowOutlineGroup + 1).setColapsed(false);
        }
    }

    public int findEndOfRowOutlineGroup(int i10) {
        short outlineLevel = getRow(i10).getOutlineLevel();
        while (i10 < getLastRowNum() && getRow(i10) != null && getRow(i10).getOutlineLevel() >= outlineLevel) {
            i10++;
        }
        return i10 - 1;
    }

    public int findStartOfRowOutlineGroup(int i10) {
        short outlineLevel = getRow(i10).getOutlineLevel();
        while (getRow(i10) != null && getRow(i10).getOutlineLevel() >= outlineLevel) {
            i10--;
        }
        return i10 + 1;
    }

    public Iterator<CellValueRecordInterface> getCellValueIterator() {
        return this._valuesAgg.iterator();
    }

    public int getFirstRowNum() {
        return this._firstrow;
    }

    public Iterator<RowRecord> getIterator() {
        return this._rowRecords.values().iterator();
    }

    public int getLastRowNum() {
        return this._lastrow;
    }

    public int getPhysicalNumberOfRows() {
        return this._rowRecords.size();
    }

    public RowRecord getRow(int i10) {
        int lastRowIndex = SpreadsheetVersion.EXCEL97.getLastRowIndex();
        if (i10 < 0 || i10 > lastRowIndex) {
            throw new IllegalArgumentException(C0644w3.i("The row number must be between 0 and ", lastRowIndex));
        }
        return this._rowRecords.get(Integer.valueOf(i10));
    }

    public int getRowBlockCount() {
        int size = this._rowRecords.size() / 32;
        return this._rowRecords.size() % 32 != 0 ? size + 1 : size;
    }

    public int getRowCountForBlock(int i10) {
        int i11 = i10 * 32;
        int size = i11 + 31;
        if (size >= this._rowRecords.size()) {
            size = this._rowRecords.size() - 1;
        }
        return (size - i11) + 1;
    }

    public CellValueRecordInterface[] getValueRecords() {
        return this._valuesAgg.getValueRecords();
    }

    public void insertCell(CellValueRecordInterface cellValueRecordInterface) {
        this._valuesAgg.insertCell(cellValueRecordInterface);
    }

    public void insertRow(RowRecord rowRecord) {
        this._rowRecords.put(Integer.valueOf(rowRecord.getRowNumber()), rowRecord);
        this._rowRecordValues = null;
        int rowNumber = rowRecord.getRowNumber();
        int i10 = this._firstrow;
        if (rowNumber < i10 || i10 == -1) {
            this._firstrow = rowRecord.getRowNumber();
        }
        int rowNumber2 = rowRecord.getRowNumber();
        int i11 = this._lastrow;
        if (rowNumber2 > i11 || i11 == -1) {
            this._lastrow = rowRecord.getRowNumber();
        }
    }

    public boolean isRowGroupCollapsed(int i10) {
        int iFindEndOfRowOutlineGroup = findEndOfRowOutlineGroup(i10) + 1;
        if (getRow(iFindEndOfRowOutlineGroup) == null) {
            return false;
        }
        return getRow(iFindEndOfRowOutlineGroup).getColapsed();
    }

    public boolean isRowGroupHiddenByParent(int i10) {
        short outlineLevel;
        boolean zeroHeight;
        boolean zeroHeight2;
        int iFindEndOfRowOutlineGroup = findEndOfRowOutlineGroup(i10) + 1;
        short outlineLevel2 = 0;
        if (getRow(iFindEndOfRowOutlineGroup) == null) {
            zeroHeight = false;
            outlineLevel = 0;
        } else {
            outlineLevel = getRow(iFindEndOfRowOutlineGroup).getOutlineLevel();
            zeroHeight = getRow(iFindEndOfRowOutlineGroup).getZeroHeight();
        }
        int iFindStartOfRowOutlineGroup = findStartOfRowOutlineGroup(i10) - 1;
        if (iFindStartOfRowOutlineGroup < 0 || getRow(iFindStartOfRowOutlineGroup) == null) {
            zeroHeight2 = false;
        } else {
            outlineLevel2 = getRow(iFindStartOfRowOutlineGroup).getOutlineLevel();
            zeroHeight2 = getRow(iFindStartOfRowOutlineGroup).getZeroHeight();
        }
        return outlineLevel > outlineLevel2 ? zeroHeight : zeroHeight2;
    }

    public void removeCell(CellValueRecordInterface cellValueRecordInterface) {
        if (cellValueRecordInterface instanceof FormulaRecordAggregate) {
            ((FormulaRecordAggregate) cellValueRecordInterface).notifyFormulaChanging();
        }
        this._valuesAgg.removeCell(cellValueRecordInterface);
    }

    public void removeRow(RowRecord rowRecord) {
        int rowNumber = rowRecord.getRowNumber();
        this._valuesAgg.removeAllCellsValuesForRow(rowNumber);
        Integer numValueOf = Integer.valueOf(rowNumber);
        RowRecord rowRecordRemove = this._rowRecords.remove(numValueOf);
        if (rowRecordRemove == null) {
            throw new RuntimeException(j.g(rowNumber, "Invalid row index (", ")"));
        }
        if (rowRecord == rowRecordRemove) {
            this._rowRecordValues = null;
        } else {
            this._rowRecords.put(numValueOf, rowRecordRemove);
            throw new RuntimeException("Attempt to remove row that does not belong to this sheet");
        }
    }

    public void updateFormulasAfterRowShift(FormulaShifter formulaShifter, int i10) {
        this._valuesAgg.updateFormulasAfterRowShift(formulaShifter, i10);
    }

    @Override // org.apache.poi.hssf.record.aggregates.RecordAggregate
    public void visitContainedRecords(RecordAggregate.RecordVisitor recordVisitor) {
        RecordAggregate.PositionTrackingVisitor positionTrackingVisitor = new RecordAggregate.PositionTrackingVisitor(recordVisitor, 0);
        int rowBlockCount = getRowBlockCount();
        for (int i10 = 0; i10 < rowBlockCount; i10++) {
            int iVisitRowRecordsForBlock = visitRowRecordsForBlock(i10, recordVisitor);
            int endRowNumberForBlock = getEndRowNumberForBlock(i10);
            DBCellRecord.Builder builder = new DBCellRecord.Builder();
            int i11 = iVisitRowRecordsForBlock - 20;
            for (int startRowNumberForBlock = getStartRowNumberForBlock(i10); startRowNumberForBlock <= endRowNumberForBlock; startRowNumberForBlock++) {
                if (this._valuesAgg.rowHasCells(startRowNumberForBlock)) {
                    positionTrackingVisitor.setPosition(0);
                    this._valuesAgg.visitCellsForRow(startRowNumberForBlock, positionTrackingVisitor);
                    int position = positionTrackingVisitor.getPosition();
                    iVisitRowRecordsForBlock += position;
                    builder.addCellOffset(i11);
                    i11 = position;
                }
            }
            recordVisitor.visitRecord(builder.build(iVisitRowRecordsForBlock));
        }
        for (int i12 = 0; i12 < this._unknownRecords.size(); i12++) {
            recordVisitor.visitRecord(this._unknownRecords.get(i12));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    private RowRecordsAggregate(SharedValueManager sharedValueManager) {
        this._firstrow = -1;
        this._lastrow = -1;
        this._rowRecordValues = null;
        if (sharedValueManager == null) {
            throw new IllegalArgumentException("SharedValueManager must be provided.");
        }
        this._rowRecords = new TreeMap();
        this._valuesAgg = new ValueRecordsAggregate();
        this._unknownRecords = new ArrayList();
        this._sharedValueManager = sharedValueManager;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v1, resolved type: org.apache.poi.hssf.record.Record */
    /* JADX WARN: Multi-variable type inference failed */
    public RowRecordsAggregate(RecordStream recordStream, SharedValueManager sharedValueManager) {
        this(sharedValueManager);
        while (recordStream.hasNext()) {
            Record next = recordStream.getNext();
            short sid = next.getSid();
            if (sid == 81) {
                addUnknownRecord(next);
            } else if (sid == 215) {
                continue;
            } else if (sid != 520) {
                if (next instanceof UnknownRecord) {
                    addUnknownRecord(next);
                    while (recordStream.peekNextSid() == 60) {
                        addUnknownRecord(recordStream.getNext());
                    }
                } else if (next instanceof MulBlankRecord) {
                    this._valuesAgg.addMultipleBlanks((MulBlankRecord) next);
                } else if (next instanceof CellValueRecordInterface) {
                    this._valuesAgg.construct((CellValueRecordInterface) next, recordStream, sharedValueManager);
                } else {
                    throw new RuntimeException("Unexpected record type (" + next.getClass().getName() + ")");
                }
            } else {
                insertRow((RowRecord) next);
            }
        }
    }
}
