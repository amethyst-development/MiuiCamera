package org.apache.poi.xssf.streaming;

import A.C0542c0;
import Mf.f;
import java.util.Iterator;
import java.util.NoSuchElementException;
import org.apache.poi.ss.SpreadsheetVersion;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;

/* JADX INFO: loaded from: classes7.dex */
public class SXSSFRow implements Row {
    SXSSFCell[] _cells;
    SXSSFSheet _sheet;
    int _maxColumn = -1;
    short _style = -1;
    short _height = -1;
    boolean _zHeight = false;
    int _outlineLevel = 0;

    public class CellIterator implements Iterator<Cell> {
        int pos = 0;

        public CellIterator() {
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.pos <= SXSSFRow.this._maxColumn;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        /* JADX DEBUG: Method merged with bridge method: next()Ljava/lang/Object; */
        @Override // java.util.Iterator
        public Cell next() throws NoSuchElementException {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            SXSSFCell[] sXSSFCellArr = SXSSFRow.this._cells;
            int i10 = this.pos;
            this.pos = i10 + 1;
            return sXSSFCellArr[i10];
        }
    }

    public class FilledCellIterator implements Iterator<Cell> {
        int pos;

        public FilledCellIterator() {
            this.pos = 0;
            for (int i10 = 0; i10 <= SXSSFRow.this._maxColumn; i10++) {
                if (SXSSFRow.this._cells[i10] != null) {
                    this.pos = i10;
                    return;
                }
            }
        }

        public void advanceToNext() {
            this.pos++;
            while (true) {
                int i10 = this.pos;
                SXSSFRow sXSSFRow = SXSSFRow.this;
                if (i10 > sXSSFRow._maxColumn || sXSSFRow._cells[i10] != null) {
                    return;
                } else {
                    this.pos = i10 + 1;
                }
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.pos <= SXSSFRow.this._maxColumn;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        /* JADX DEBUG: Method merged with bridge method: next()Ljava/lang/Object; */
        @Override // java.util.Iterator
        public Cell next() throws NoSuchElementException {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            SXSSFCell sXSSFCell = SXSSFRow.this._cells[this.pos];
            advanceToNext();
            return sXSSFCell;
        }
    }

    public SXSSFRow(SXSSFSheet sXSSFSheet, int i10) {
        this._sheet = sXSSFSheet;
        this._cells = new SXSSFCell[i10];
    }

    private static void checkBounds(int i10) {
        SpreadsheetVersion spreadsheetVersion = SpreadsheetVersion.EXCEL2007;
        int lastColumnIndex = spreadsheetVersion.getLastColumnIndex();
        if (i10 < 0 || i10 > lastColumnIndex) {
            StringBuilder sbG = f.g(i10, "Invalid column index (", ").  Allowable column range for ");
            sbG.append(spreadsheetVersion.name());
            sbG.append(" is (0..");
            sbG.append(lastColumnIndex);
            sbG.append(") or ('A'..'");
            sbG.append(spreadsheetVersion.getLastColumnName());
            sbG.append("')");
            throw new IllegalArgumentException(sbG.toString());
        }
    }

    public Iterator<Cell> allCellsIterator() {
        return new CellIterator();
    }

    @Override // org.apache.poi.ss.usermodel.Row
    public Iterator<Cell> cellIterator() {
        return iterator();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.apache.poi.ss.usermodel.Row
    public Cell createCell(int i10) {
        return createCell(i10, 3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.apache.poi.ss.usermodel.Row
    public Cell getCell(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("Cell index must be >= 0");
        }
        SXSSFCell sXSSFCell = i10 > this._maxColumn ? null : this._cells[i10];
        Row.MissingCellPolicy missingCellPolicy = this._sheet.getWorkbook().getMissingCellPolicy();
        if (missingCellPolicy == Row.RETURN_NULL_AND_BLANK) {
            return sXSSFCell;
        }
        if (missingCellPolicy == Row.RETURN_BLANK_AS_NULL) {
            if (sXSSFCell != null && sXSSFCell.getCellType() == 3) {
                return null;
            }
            return sXSSFCell;
        }
        if (missingCellPolicy == Row.CREATE_NULL_AS_BLANK) {
            return sXSSFCell == null ? createCell((short) i10, 3) : sXSSFCell;
        }
        StringBuilder sb2 = new StringBuilder("Illegal policy ");
        sb2.append(missingCellPolicy);
        sb2.append(" (");
        throw new IllegalArgumentException(C0542c0.k(sb2, ")", missingCellPolicy.f27292id));
    }

    public int getCellIndex(Cell cell) {
        for (int i10 = 0; i10 <= this._maxColumn; i10++) {
            if (this._cells[i10] == cell) {
                return i10;
            }
        }
        return -1;
    }

    @Override // org.apache.poi.ss.usermodel.Row
    public short getFirstCellNum() {
        for (int i10 = 0; i10 <= this._maxColumn; i10++) {
            if (this._cells[i10] != null) {
                return (short) i10;
            }
        }
        return (short) -1;
    }

    @Override // org.apache.poi.ss.usermodel.Row
    public short getHeight() {
        return (short) (this._height == -1 ? getSheet().getDefaultRowHeightInPoints() * 20.0f : r0);
    }

    @Override // org.apache.poi.ss.usermodel.Row
    public float getHeightInPoints() {
        short s9 = this._height;
        return (float) (s9 == -1 ? getSheet().getDefaultRowHeightInPoints() : ((double) s9) / 20.0d);
    }

    @Override // org.apache.poi.ss.usermodel.Row
    public short getLastCellNum() {
        int i10 = this._maxColumn;
        if (i10 == -1) {
            return (short) -1;
        }
        return (short) (i10 + 1);
    }

    public int getOutlineLevel() {
        return this._outlineLevel;
    }

    @Override // org.apache.poi.ss.usermodel.Row
    public int getPhysicalNumberOfCells() {
        int i10 = 0;
        for (int i11 = 0; i11 <= this._maxColumn; i11++) {
            if (this._cells[i11] != null) {
                i10++;
            }
        }
        return i10;
    }

    @Override // org.apache.poi.ss.usermodel.Row
    public int getRowNum() {
        return this._sheet.getRowNum(this);
    }

    @Override // org.apache.poi.ss.usermodel.Row
    public CellStyle getRowStyle() {
        if (isFormatted()) {
            return getSheet().getWorkbook().getCellStyleAt(this._style);
        }
        return null;
    }

    @Override // org.apache.poi.ss.usermodel.Row
    public Sheet getSheet() {
        return this._sheet;
    }

    @Override // org.apache.poi.ss.usermodel.Row
    public boolean getZeroHeight() {
        return this._zHeight;
    }

    public boolean hasCustomHeight() {
        return this._height != -1;
    }

    @Override // org.apache.poi.ss.usermodel.Row
    public boolean isFormatted() {
        return this._style > -1;
    }

    @Override // java.lang.Iterable
    public Iterator<Cell> iterator() {
        return new FilledCellIterator();
    }

    @Override // org.apache.poi.ss.usermodel.Row
    public void removeCell(Cell cell) {
        int cellIndex = getCellIndex(cell);
        if (cellIndex < 0) {
            return;
        }
        this._cells[cellIndex] = null;
        while (true) {
            int i10 = this._maxColumn;
            if (i10 < 0 || this._cells[i10] != null) {
                return;
            } else {
                this._maxColumn = i10 - 1;
            }
        }
    }

    @Override // org.apache.poi.ss.usermodel.Row
    public void setHeight(short s9) {
        this._height = s9;
    }

    @Override // org.apache.poi.ss.usermodel.Row
    public void setHeightInPoints(float f10) {
        if (f10 == -1.0f) {
            this._height = (short) -1;
        } else {
            this._height = (short) (f10 * 20.0f);
        }
    }

    public void setOutlineLevel(int i10) {
        this._outlineLevel = i10;
    }

    @Override // org.apache.poi.ss.usermodel.Row
    public void setRowNum(int i10) {
        this._sheet.changeRowNum(this, i10);
    }

    @Override // org.apache.poi.ss.usermodel.Row
    public void setRowStyle(CellStyle cellStyle) {
        if (cellStyle == null) {
            this._style = (short) -1;
        } else {
            this._style = cellStyle.getIndex();
        }
    }

    @Override // org.apache.poi.ss.usermodel.Row
    public void setZeroHeight(boolean z4) {
        this._zHeight = z4;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // org.apache.poi.ss.usermodel.Row
    public Cell createCell(int i10, int i11) {
        checkBounds(i10);
        SXSSFCell[] sXSSFCellArr = this._cells;
        if (i10 >= sXSSFCellArr.length) {
            SXSSFCell[] sXSSFCellArr2 = new SXSSFCell[Math.max(i10 + 1, sXSSFCellArr.length * 2)];
            SXSSFCell[] sXSSFCellArr3 = this._cells;
            System.arraycopy(sXSSFCellArr3, 0, sXSSFCellArr2, 0, sXSSFCellArr3.length);
            this._cells = sXSSFCellArr2;
        }
        this._cells[i10] = new SXSSFCell(this, i11);
        if (i10 > this._maxColumn) {
            this._maxColumn = i10;
        }
        return this._cells[i10];
    }

    @Override // org.apache.poi.ss.usermodel.Row
    public Cell getCell(int i10, Row.MissingCellPolicy missingCellPolicy) {
        Cell cell = getCell(i10);
        if (missingCellPolicy == Row.RETURN_NULL_AND_BLANK) {
            return cell;
        }
        if (missingCellPolicy == Row.RETURN_BLANK_AS_NULL) {
            if (cell != null && cell.getCellType() == 3) {
                return null;
            }
            return cell;
        }
        if (missingCellPolicy == Row.CREATE_NULL_AS_BLANK) {
            return cell == null ? createCell(i10, 3) : cell;
        }
        StringBuilder sb2 = new StringBuilder("Illegal policy ");
        sb2.append(missingCellPolicy);
        sb2.append(" (");
        throw new IllegalArgumentException(C0542c0.k(sb2, ")", missingCellPolicy.f27292id));
    }
}
