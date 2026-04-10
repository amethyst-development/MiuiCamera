package org.apache.poi.ss.util.cellwalk;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.util.CellRangeAddress;

/* JADX INFO: loaded from: classes7.dex */
public class CellWalk {
    private CellRangeAddress range;
    private Sheet sheet;
    private boolean traverseEmptyCells = false;

    public class SimpleCellWalkContext implements CellWalkContext {
        public int colNumber;
        public long ordinalNumber;
        public int rowNumber;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        private SimpleCellWalkContext() {
            this.ordinalNumber = 0L;
            this.rowNumber = 0;
            this.colNumber = 0;
        }

        @Override // org.apache.poi.ss.util.cellwalk.CellWalkContext
        public int getColumnNumber() {
            return this.colNumber;
        }

        @Override // org.apache.poi.ss.util.cellwalk.CellWalkContext
        public long getOrdinalNumber() {
            return this.ordinalNumber;
        }

        @Override // org.apache.poi.ss.util.cellwalk.CellWalkContext
        public int getRowNumber() {
            return this.rowNumber;
        }
    }

    public CellWalk(Sheet sheet, CellRangeAddress cellRangeAddress) {
        this.sheet = sheet;
        this.range = cellRangeAddress;
    }

    private boolean isEmpty(Cell cell) {
        return cell.getCellType() == 3;
    }

    public boolean isTraverseEmptyCells() {
        return this.traverseEmptyCells;
    }

    public void setTraverseEmptyCells(boolean z4) {
        this.traverseEmptyCells = z4;
    }

    public void traverse(CellHandler cellHandler) {
        int firstRow = this.range.getFirstRow();
        int lastRow = this.range.getLastRow();
        int firstColumn = this.range.getFirstColumn();
        int lastColumn = this.range.getLastColumn();
        int i10 = (lastColumn - firstColumn) + 1;
        SimpleCellWalkContext simpleCellWalkContext = new SimpleCellWalkContext();
        simpleCellWalkContext.rowNumber = firstRow;
        while (true) {
            int i11 = simpleCellWalkContext.rowNumber;
            if (i11 > lastRow) {
                return;
            }
            Row row = this.sheet.getRow(i11);
            if (row != null) {
                simpleCellWalkContext.colNumber = firstColumn;
                while (true) {
                    int i12 = simpleCellWalkContext.colNumber;
                    if (i12 <= lastColumn) {
                        Cell cell = row.getCell(i12);
                        if (cell != null && (!isEmpty(cell) || this.traverseEmptyCells)) {
                            simpleCellWalkContext.ordinalNumber = (simpleCellWalkContext.colNumber - firstColumn) + 1 + ((simpleCellWalkContext.rowNumber - firstRow) * i10);
                            cellHandler.onCell(cell, simpleCellWalkContext);
                        }
                        simpleCellWalkContext.colNumber++;
                    }
                }
            }
            simpleCellWalkContext.rowNumber++;
        }
    }
}
