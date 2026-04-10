package org.apache.poi.xssf.usermodel.helpers;

import java.util.Arrays;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.xssf.util.CTColComparator;
import org.apache.poi.xssf.util.NumericRanges;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTCol;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTCols;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTWorksheet;

/* JADX INFO: loaded from: classes7.dex */
public class ColumnHelper {
    private CTCols newCols;
    private CTWorksheet worksheet;

    public ColumnHelper(CTWorksheet cTWorksheet) {
        this.worksheet = cTWorksheet;
        cleanColumns();
    }

    private boolean columnExists1Based(CTCols cTCols, long j10) {
        for (int i10 = 0; i10 < cTCols.sizeOfColArray(); i10++) {
            if (cTCols.getColArray(i10).getMin() == j10) {
                return true;
            }
        }
        return false;
    }

    private CTCol insertCol(CTCols cTCols, long j10, long j11, CTCol[] cTColArr) {
        if (columnExists(cTCols, j10, j11)) {
            return null;
        }
        CTCol cTColInsertNewCol = cTCols.insertNewCol(0);
        cTColInsertNewCol.setMin(j10);
        cTColInsertNewCol.setMax(j11);
        for (CTCol cTCol : cTColArr) {
            setColumnAttributes(cTCol, cTColInsertNewCol);
        }
        return cTColInsertNewCol;
    }

    public static void sortColumns(CTCols cTCols) {
        CTCol[] colArray = cTCols.getColArray();
        Arrays.sort(colArray, new CTColComparator());
        cTCols.setColArray(colArray);
    }

    public CTCols addCleanColIntoCols(CTCols cTCols, CTCol cTCol) {
        int i10;
        int i11 = 2;
        int i12 = 0;
        boolean z4 = false;
        while (i12 < cTCols.sizeOfColArray()) {
            CTCol colArray = cTCols.getColArray(i12);
            long min = colArray.getMin();
            long max = colArray.getMax();
            long[] jArr = new long[i11];
            jArr[0] = min;
            jArr[1] = max;
            long min2 = cTCol.getMin();
            long max2 = cTCol.getMax();
            long[] jArr2 = new long[i11];
            jArr2[0] = min2;
            jArr2[1] = max2;
            long[] overlappingRange = NumericRanges.getOverlappingRange(jArr, jArr2);
            int overlappingType = NumericRanges.getOverlappingType(jArr, jArr2);
            if (overlappingType == NumericRanges.OVERLAPS_1_MINOR) {
                colArray.setMax(overlappingRange[0] - 1);
                long j10 = overlappingRange[0];
                long j11 = overlappingRange[1];
                CTCol[] cTColArr = new CTCol[i11];
                cTColArr[0] = colArray;
                cTColArr[1] = cTCol;
                insertCol(cTCols, j10, j11, cTColArr);
                insertCol(cTCols, overlappingRange[1] + 1, cTCol.getMax(), new CTCol[]{cTCol});
                i12 += i11;
                i10 = overlappingType;
            } else if (overlappingType == NumericRanges.OVERLAPS_2_MINOR) {
                colArray.setMin(overlappingRange[1] + 1);
                long j12 = overlappingRange[0];
                long j13 = overlappingRange[1];
                CTCol[] cTColArr2 = new CTCol[i11];
                cTColArr2[0] = colArray;
                cTColArr2[1] = cTCol;
                insertCol(cTCols, j12, j13, cTColArr2);
                insertCol(cTCols, cTCol.getMin(), overlappingRange[0] - 1, new CTCol[]{cTCol});
                i12 += i11;
                i10 = overlappingType;
            } else if (overlappingType == NumericRanges.OVERLAPS_2_WRAPS) {
                setColumnAttributes(cTCol, colArray);
                if (cTCol.getMin() != colArray.getMin()) {
                    i10 = overlappingType;
                    insertCol(cTCols, cTCol.getMin(), colArray.getMin() - 1, new CTCol[]{cTCol});
                    i12++;
                } else {
                    i10 = overlappingType;
                }
                if (cTCol.getMax() != colArray.getMax()) {
                    insertCol(cTCols, colArray.getMax() + 1, cTCol.getMax(), new CTCol[]{cTCol});
                    i12++;
                }
            } else {
                i10 = overlappingType;
                if (i10 == NumericRanges.OVERLAPS_1_WRAPS) {
                    if (cTCol.getMin() != colArray.getMin()) {
                        insertCol(cTCols, colArray.getMin(), cTCol.getMin() - 1, new CTCol[]{colArray});
                        i12++;
                    }
                    if (cTCol.getMax() != colArray.getMax()) {
                        insertCol(cTCols, cTCol.getMax() + 1, colArray.getMax(), new CTCol[]{colArray});
                        i12++;
                    }
                    colArray.setMin(overlappingRange[0]);
                    colArray.setMax(overlappingRange[1]);
                    setColumnAttributes(cTCol, colArray);
                }
            }
            if (i10 != NumericRanges.NO_OVERLAPS) {
                z4 = true;
            }
            i12++;
            i11 = 2;
        }
        if (!z4) {
            cloneCol(cTCols, cTCol);
        }
        sortColumns(cTCols);
        return cTCols;
    }

    public void cleanColumns() {
        this.newCols = CTCols.Factory.newInstance();
        CTCols[] colsArray = this.worksheet.getColsArray();
        int i10 = 0;
        while (i10 < colsArray.length) {
            for (CTCol cTCol : colsArray[i10].getColArray()) {
                this.newCols = addCleanColIntoCols(this.newCols, cTCol);
            }
            i10++;
        }
        for (int i11 = i10 - 1; i11 >= 0; i11--) {
            this.worksheet.removeCols(i11);
        }
        this.worksheet.addNewCols();
        this.worksheet.setColsArray(0, this.newCols);
    }

    public CTCol cloneCol(CTCols cTCols, CTCol cTCol) {
        CTCol cTColAddNewCol = cTCols.addNewCol();
        cTColAddNewCol.setMin(cTCol.getMin());
        cTColAddNewCol.setMax(cTCol.getMax());
        setColumnAttributes(cTCol, cTColAddNewCol);
        return cTColAddNewCol;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public boolean columnExists(CTCols cTCols, long j10) {
        return columnExists1Based(cTCols, j10 + 1);
    }

    public int getColDefaultStyle(long j10) {
        if (getColumn(j10, false) != null) {
            return (int) getColumn(j10, false).getStyle();
        }
        return -1;
    }

    public CTCol getColumn(long j10, boolean z4) {
        return getColumn1Based(j10 + 1, z4);
    }

    public CTCol getColumn1Based(long j10, boolean z4) {
        CTCols colsArray = this.worksheet.getColsArray(0);
        for (int i10 = 0; i10 < colsArray.sizeOfColArray(); i10++) {
            CTCol colArray = colsArray.getColArray(i10);
            if (colArray.getMin() <= j10 && colArray.getMax() >= j10) {
                if (z4) {
                    if (colArray.getMin() < j10) {
                        insertCol(colsArray, colArray.getMin(), j10 - 1, new CTCol[]{colArray});
                    }
                    if (colArray.getMax() > j10) {
                        insertCol(colsArray, j10 + 1, colArray.getMax(), new CTCol[]{colArray});
                    }
                    colArray.setMin(j10);
                    colArray.setMax(j10);
                }
                return colArray;
            }
        }
        return null;
    }

    public int getIndexOfColumn(CTCols cTCols, CTCol cTCol) {
        for (int i10 = 0; i10 < cTCols.sizeOfColArray(); i10++) {
            if (cTCols.getColArray(i10).getMin() == cTCol.getMin() && cTCols.getColArray(i10).getMax() == cTCol.getMax()) {
                return i10;
            }
        }
        return -1;
    }

    public CTCol getOrCreateColumn1Based(long j10, boolean z4) {
        CTCol column1Based = getColumn1Based(j10, z4);
        if (column1Based != null) {
            return column1Based;
        }
        CTCol cTColAddNewCol = this.worksheet.getColsArray(0).addNewCol();
        cTColAddNewCol.setMin(j10);
        cTColAddNewCol.setMax(j10);
        return cTColAddNewCol;
    }

    public void setColBestFit(long j10, boolean z4) {
        getOrCreateColumn1Based(j10 + 1, false).setBestFit(z4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setColDefaultStyle(long j10, CellStyle cellStyle) {
        setColDefaultStyle(j10, cellStyle.getIndex());
    }

    public void setColHidden(long j10, boolean z4) {
        getOrCreateColumn1Based(j10 + 1, true).setHidden(z4);
    }

    public void setColWidth(long j10, double d) {
        getOrCreateColumn1Based(j10 + 1, true).setWidth(d);
    }

    public void setColumnAttributes(CTCol cTCol, CTCol cTCol2) {
        if (cTCol.isSetBestFit()) {
            cTCol2.setBestFit(cTCol.getBestFit());
        }
        if (cTCol.isSetCustomWidth()) {
            cTCol2.setCustomWidth(cTCol.getCustomWidth());
        }
        if (cTCol.isSetHidden()) {
            cTCol2.setHidden(cTCol.getHidden());
        }
        if (cTCol.isSetStyle()) {
            cTCol2.setStyle(cTCol.getStyle());
        }
        if (cTCol.isSetWidth()) {
            cTCol2.setWidth(cTCol.getWidth());
        }
        if (cTCol.isSetCollapsed()) {
            cTCol2.setCollapsed(cTCol.getCollapsed());
        }
        if (cTCol.isSetPhonetic()) {
            cTCol2.setPhonetic(cTCol.getPhonetic());
        }
        if (cTCol.isSetOutlineLevel()) {
            cTCol2.setOutlineLevel(cTCol.getOutlineLevel());
        }
        cTCol2.setCollapsed(cTCol.isSetCollapsed());
    }

    public void setCustomWidth(long j10, boolean z4) {
        getOrCreateColumn1Based(j10 + 1, true).setCustomWidth(z4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    private boolean columnExists(CTCols cTCols, long j10, long j11) {
        for (int i10 = 0; i10 < cTCols.sizeOfColArray(); i10++) {
            if (cTCols.getColArray(i10).getMin() == j10 && cTCols.getColArray(i10).getMax() == j11) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void setColDefaultStyle(long j10, int i10) {
        getOrCreateColumn1Based(j10 + 1, true).setStyle(i10);
    }
}
