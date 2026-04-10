package org.apache.poi.hssf.usermodel;

import A.C0542c0;
import A.X;
import K2.j;
import androidx.concurrent.futures.a;
import java.util.Iterator;
import java.util.NoSuchElementException;
import org.apache.poi.hssf.record.CellValueRecordInterface;
import org.apache.poi.hssf.record.RowRecord;
import org.apache.poi.ss.SpreadsheetVersion;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.Row;

/* JADX INFO: loaded from: classes7.dex */
public final class HSSFRow implements Row {
    public static final int INITIAL_CAPACITY = 5;
    private HSSFWorkbook book;
    private HSSFCell[] cells;
    private RowRecord row;
    private int rowNum;
    private HSSFSheet sheet;

    public class CellIterator implements Iterator<Cell> {
        int thisId = -1;
        int nextId = -1;

        public CellIterator() {
            findNext();
        }

        private void findNext() {
            int i10 = this.nextId;
            do {
                i10++;
                if (i10 >= HSSFRow.this.cells.length) {
                    break;
                }
            } while (HSSFRow.this.cells[i10] == null);
            this.nextId = i10;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.nextId < HSSFRow.this.cells.length;
        }

        @Override // java.util.Iterator
        public void remove() {
            if (this.thisId == -1) {
                throw new IllegalStateException("remove() called before next()");
            }
            HSSFRow.this.cells[this.thisId] = null;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        /* JADX DEBUG: Method merged with bridge method: next()Ljava/lang/Object; */
        @Override // java.util.Iterator
        public Cell next() {
            if (!hasNext()) {
                throw new NoSuchElementException("At last element");
            }
            HSSFCell[] hSSFCellArr = HSSFRow.this.cells;
            int i10 = this.nextId;
            HSSFCell hSSFCell = hSSFCellArr[i10];
            this.thisId = i10;
            findNext();
            return hSSFCell;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public HSSFRow(HSSFWorkbook hSSFWorkbook, HSSFSheet hSSFSheet, int i10) {
        this(hSSFWorkbook, hSSFSheet, new RowRecord(i10));
    }

    private void addCell(HSSFCell hSSFCell) {
        int columnIndex = hSSFCell.getColumnIndex();
        HSSFCell[] hSSFCellArr = this.cells;
        if (columnIndex >= hSSFCellArr.length) {
            int iD = a.d(hSSFCellArr.length, 3, 2, 1);
            if (iD < columnIndex + 1) {
                iD = columnIndex + 5;
            }
            HSSFCell[] hSSFCellArr2 = new HSSFCell[iD];
            this.cells = hSSFCellArr2;
            System.arraycopy(hSSFCellArr, 0, hSSFCellArr2, 0, hSSFCellArr.length);
        }
        this.cells[columnIndex] = hSSFCell;
        if (this.row.isEmpty() || columnIndex < this.row.getFirstCol()) {
            this.row.setFirstCol((short) columnIndex);
        }
        if (this.row.isEmpty() || columnIndex >= this.row.getLastCol()) {
            this.row.setLastCol((short) (columnIndex + 1));
        }
    }

    private int calculateNewFirstCell(int i10) {
        int i11 = i10 + 1;
        HSSFCell hSSFCellRetrieveCell = retrieveCell(i11);
        while (hSSFCellRetrieveCell == null) {
            if (i11 <= this.cells.length) {
                return 0;
            }
            i11++;
            hSSFCellRetrieveCell = retrieveCell(i11);
        }
        return i11;
    }

    private int calculateNewLastCellPlusOne(int i10) {
        int i11 = i10 - 1;
        HSSFCell hSSFCellRetrieveCell = retrieveCell(i11);
        while (hSSFCellRetrieveCell == null) {
            if (i11 < 0) {
                return 0;
            }
            i11--;
            hSSFCellRetrieveCell = retrieveCell(i11);
        }
        return i11 + 1;
    }

    private HSSFCell retrieveCell(int i10) {
        if (i10 < 0) {
            return null;
        }
        HSSFCell[] hSSFCellArr = this.cells;
        if (i10 >= hSSFCellArr.length) {
            return null;
        }
        return hSSFCellArr[i10];
    }

    @Override // org.apache.poi.ss.usermodel.Row
    public Iterator<Cell> cellIterator() {
        return new CellIterator();
    }

    public int compareTo(Object obj) {
        HSSFRow hSSFRow = (HSSFRow) obj;
        if (getRowNum() == hSSFRow.getRowNum()) {
            return 0;
        }
        return (getRowNum() >= hSSFRow.getRowNum() && getRowNum() > hSSFRow.getRowNum()) ? 1 : -1;
    }

    public HSSFCell createCellFromRecord(CellValueRecordInterface cellValueRecordInterface) {
        HSSFCell hSSFCell = new HSSFCell(this.book, this.sheet, cellValueRecordInterface);
        addCell(hSSFCell);
        short column = cellValueRecordInterface.getColumn();
        if (this.row.isEmpty()) {
            this.row.setFirstCol(column);
            this.row.setLastCol(column + 1);
        } else if (column < this.row.getFirstCol()) {
            this.row.setFirstCol(column);
        } else if (column > this.row.getLastCol()) {
            this.row.setLastCol(column + 1);
        }
        return hSSFCell;
    }

    public boolean equals(Object obj) {
        return (obj instanceof HSSFRow) && getRowNum() == ((HSSFRow) obj).getRowNum();
    }

    @Override // org.apache.poi.ss.usermodel.Row
    public short getFirstCellNum() {
        if (this.row.isEmpty()) {
            return (short) -1;
        }
        return (short) this.row.getFirstCol();
    }

    @Override // org.apache.poi.ss.usermodel.Row
    public short getHeight() {
        short height = this.row.getHeight();
        return (Short.MIN_VALUE & height) != 0 ? this.sheet.getSheet().getDefaultRowHeight() : (short) (height & Font.COLOR_NORMAL);
    }

    @Override // org.apache.poi.ss.usermodel.Row
    public float getHeightInPoints() {
        return getHeight() / 20.0f;
    }

    @Override // org.apache.poi.ss.usermodel.Row
    public short getLastCellNum() {
        if (this.row.isEmpty()) {
            return (short) -1;
        }
        return (short) this.row.getLastCol();
    }

    public int getOutlineLevel() {
        return this.row.getOutlineLevel();
    }

    @Override // org.apache.poi.ss.usermodel.Row
    public int getPhysicalNumberOfCells() {
        int i10 = 0;
        int i11 = 0;
        while (true) {
            HSSFCell[] hSSFCellArr = this.cells;
            if (i10 >= hSSFCellArr.length) {
                return i11;
            }
            if (hSSFCellArr[i10] != null) {
                i11++;
            }
            i10++;
        }
    }

    @Override // org.apache.poi.ss.usermodel.Row
    public int getRowNum() {
        return this.rowNum;
    }

    public RowRecord getRowRecord() {
        return this.row;
    }

    @Override // org.apache.poi.ss.usermodel.Row
    public boolean getZeroHeight() {
        return this.row.getZeroHeight();
    }

    @Override // org.apache.poi.ss.usermodel.Row
    public boolean isFormatted() {
        return this.row.getFormatted();
    }

    /* JADX DEBUG: Return type fixed from 'java.util.Iterator' to match base method */
    @Override // java.lang.Iterable
    public Iterator<Cell> iterator() {
        return cellIterator();
    }

    public void moveCell(HSSFCell hSSFCell, short s9) {
        HSSFCell[] hSSFCellArr = this.cells;
        if (hSSFCellArr.length > s9 && hSSFCellArr[s9] != null) {
            throw new IllegalArgumentException(j.g(s9, "Asked to move cell to column ", " but there's already a cell there"));
        }
        if (!hSSFCellArr[hSSFCell.getColumnIndex()].equals(hSSFCell)) {
            throw new IllegalArgumentException("Asked to move a cell, but it didn't belong to our row");
        }
        removeCell(hSSFCell, false);
        hSSFCell.updateCellNum(s9);
        addCell(hSSFCell);
    }

    public void removeAllCells() {
        int i10 = 0;
        while (true) {
            HSSFCell[] hSSFCellArr = this.cells;
            if (i10 >= hSSFCellArr.length) {
                this.cells = new HSSFCell[5];
                return;
            }
            HSSFCell hSSFCell = hSSFCellArr[i10];
            if (hSSFCell != null) {
                removeCell(hSSFCell, true);
            }
            i10++;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.apache.poi.ss.usermodel.Row
    public void removeCell(Cell cell) {
        if (cell == null) {
            throw new IllegalArgumentException("cell must not be null");
        }
        removeCell((HSSFCell) cell, true);
    }

    @Override // org.apache.poi.ss.usermodel.Row
    public void setHeight(short s9) {
        if (s9 == -1) {
            this.row.setHeight((short) -32513);
            this.row.setBadFontHeight(false);
        } else {
            this.row.setBadFontHeight(true);
            this.row.setHeight(s9);
        }
    }

    @Override // org.apache.poi.ss.usermodel.Row
    public void setHeightInPoints(float f10) {
        if (f10 == -1.0f) {
            this.row.setHeight((short) -32513);
        } else {
            this.row.setBadFontHeight(true);
            this.row.setHeight((short) (f10 * 20.0f));
        }
    }

    @Override // org.apache.poi.ss.usermodel.Row
    public void setRowNum(int i10) {
        int lastRowIndex = SpreadsheetVersion.EXCEL97.getLastRowIndex();
        if (i10 < 0 || i10 > lastRowIndex) {
            throw new IllegalArgumentException(X.g(i10, lastRowIndex, "Invalid row number (", ") outside allowable range (0..", ")"));
        }
        this.rowNum = i10;
        RowRecord rowRecord = this.row;
        if (rowRecord != null) {
            rowRecord.setRowNumber(i10);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setRowStyle(HSSFCellStyle hSSFCellStyle) {
        this.row.setFormatted(true);
        this.row.setXFIndex(hSSFCellStyle.getIndex());
    }

    @Override // org.apache.poi.ss.usermodel.Row
    public void setZeroHeight(boolean z4) {
        this.row.setZeroHeight(z4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public HSSFRow(HSSFWorkbook hSSFWorkbook, HSSFSheet hSSFSheet, RowRecord rowRecord) {
        this.book = hSSFWorkbook;
        this.sheet = hSSFSheet;
        this.row = rowRecord;
        setRowNum(rowRecord.getRowNumber());
        this.cells = new HSSFCell[rowRecord.getLastCol() + 5];
        rowRecord.setEmpty();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: getRowStyle()Lorg/apache/poi/ss/usermodel/CellStyle; */
    @Override // org.apache.poi.ss.usermodel.Row
    public HSSFCellStyle getRowStyle() {
        if (!isFormatted()) {
            return null;
        }
        short xFIndex = this.row.getXFIndex();
        return new HSSFCellStyle(xFIndex, this.book.getWorkbook().getExFormatAt(xFIndex), this.book);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: getSheet()Lorg/apache/poi/ss/usermodel/Sheet; */
    @Override // org.apache.poi.ss.usermodel.Row
    public HSSFSheet getSheet() {
        return this.sheet;
    }

    private void removeCell(HSSFCell hSSFCell, boolean z4) {
        int columnIndex = hSSFCell.getColumnIndex();
        if (columnIndex >= 0) {
            HSSFCell[] hSSFCellArr = this.cells;
            if (columnIndex < hSSFCellArr.length && hSSFCell == hSSFCellArr[columnIndex]) {
                if (hSSFCell.isPartOfArrayFormulaGroup()) {
                    hSSFCell.notifyArrayFormulaChanging();
                }
                this.cells[columnIndex] = null;
                if (z4) {
                    this.sheet.getSheet().removeValueRecord(getRowNum(), hSSFCell.getCellValueRecord());
                }
                if (hSSFCell.getColumnIndex() + 1 == this.row.getLastCol()) {
                    RowRecord rowRecord = this.row;
                    rowRecord.setLastCol(calculateNewLastCellPlusOne(rowRecord.getLastCol()));
                }
                if (hSSFCell.getColumnIndex() == this.row.getFirstCol()) {
                    RowRecord rowRecord2 = this.row;
                    rowRecord2.setFirstCol(calculateNewFirstCell(rowRecord2.getFirstCol()));
                    return;
                }
                return;
            }
            throw new RuntimeException("Specified cell is not from this row");
        }
        throw new RuntimeException("Negative cell indexes not allowed");
    }

    public HSSFCell createCell(short s9) {
        return createCell((int) s9);
    }

    public HSSFCell getCell(short s9) {
        return getCell(s9 & 65535);
    }

    @Override // org.apache.poi.ss.usermodel.Row
    public void setRowStyle(CellStyle cellStyle) {
        setRowStyle((HSSFCellStyle) cellStyle);
    }

    public HSSFCell createCell(short s9, int i10) {
        return createCell((int) s9, i10);
    }

    /* JADX DEBUG: Method merged with bridge method: getCell(I)Lorg/apache/poi/ss/usermodel/Cell; */
    @Override // org.apache.poi.ss.usermodel.Row
    public HSSFCell getCell(int i10) {
        return getCell(i10, this.book.getMissingCellPolicy());
    }

    /* JADX DEBUG: Method merged with bridge method: createCell(I)Lorg/apache/poi/ss/usermodel/Cell; */
    @Override // org.apache.poi.ss.usermodel.Row
    public HSSFCell createCell(int i10) {
        return createCell(i10, 3);
    }

    /* JADX DEBUG: Method merged with bridge method: getCell(ILorg/apache/poi/ss/usermodel/Row$MissingCellPolicy;)Lorg/apache/poi/ss/usermodel/Cell; */
    @Override // org.apache.poi.ss.usermodel.Row
    public HSSFCell getCell(int i10, Row.MissingCellPolicy missingCellPolicy) {
        HSSFCell hSSFCellRetrieveCell = retrieveCell(i10);
        if (missingCellPolicy == Row.RETURN_NULL_AND_BLANK) {
            return hSSFCellRetrieveCell;
        }
        if (missingCellPolicy == Row.RETURN_BLANK_AS_NULL) {
            if (hSSFCellRetrieveCell != null && hSSFCellRetrieveCell.getCellType() == 3) {
                return null;
            }
            return hSSFCellRetrieveCell;
        }
        if (missingCellPolicy == Row.CREATE_NULL_AS_BLANK) {
            return hSSFCellRetrieveCell == null ? createCell(i10, 3) : hSSFCellRetrieveCell;
        }
        StringBuilder sb2 = new StringBuilder("Illegal policy ");
        sb2.append(missingCellPolicy);
        sb2.append(" (");
        throw new IllegalArgumentException(C0542c0.k(sb2, ")", missingCellPolicy.f27292id));
    }

    /* JADX DEBUG: Method merged with bridge method: createCell(II)Lorg/apache/poi/ss/usermodel/Cell; */
    @Override // org.apache.poi.ss.usermodel.Row
    public HSSFCell createCell(int i10, int i11) {
        short s9 = (short) i10;
        if (i10 > 32767) {
            s9 = (short) (65535 - i10);
        }
        HSSFCell hSSFCell = new HSSFCell(this.book, this.sheet, getRowNum(), s9, i11);
        addCell(hSSFCell);
        this.sheet.getSheet().addValueRecord(getRowNum(), hSSFCell.getCellValueRecord());
        return hSSFCell;
    }
}
