package org.apache.poi.ss.usermodel;

import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
public interface Row extends Iterable<Cell> {
    public static final MissingCellPolicy CREATE_NULL_AS_BLANK;
    public static final MissingCellPolicy RETURN_BLANK_AS_NULL;
    public static final MissingCellPolicy RETURN_NULL_AND_BLANK;

    public static final class MissingCellPolicy {
        private static int NEXT_ID = 1;

        /* JADX INFO: renamed from: id, reason: collision with root package name */
        public final int f27292id;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        private MissingCellPolicy() {
            int i10 = NEXT_ID;
            NEXT_ID = i10 + 1;
            this.f27292id = i10;
        }
    }

    static {
        RETURN_NULL_AND_BLANK = new MissingCellPolicy();
        RETURN_BLANK_AS_NULL = new MissingCellPolicy();
        CREATE_NULL_AS_BLANK = new MissingCellPolicy();
    }

    Iterator<Cell> cellIterator();

    Cell createCell(int i10);

    Cell createCell(int i10, int i11);

    Cell getCell(int i10);

    Cell getCell(int i10, MissingCellPolicy missingCellPolicy);

    short getFirstCellNum();

    short getHeight();

    float getHeightInPoints();

    short getLastCellNum();

    int getPhysicalNumberOfCells();

    int getRowNum();

    CellStyle getRowStyle();

    Sheet getSheet();

    boolean getZeroHeight();

    boolean isFormatted();

    void removeCell(Cell cell);

    void setHeight(short s9);

    void setHeightInPoints(float f10);

    void setRowNum(int i10);

    void setRowStyle(CellStyle cellStyle);

    void setZeroHeight(boolean z4);
}
