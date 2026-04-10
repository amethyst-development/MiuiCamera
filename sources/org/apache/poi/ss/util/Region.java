package org.apache.poi.ss.util;

/* JADX INFO: loaded from: classes7.dex */
public class Region implements Comparable<Region> {
    private short _colFrom;
    private short _colTo;
    private int _rowFrom;
    private int _rowTo;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Region() {
    }

    public static Region[] convertCellRangesToRegions(CellRangeAddress[] cellRangeAddressArr) {
        int length = cellRangeAddressArr.length;
        if (length < 1) {
            return new Region[0];
        }
        Region[] regionArr = new Region[length];
        for (int i10 = 0; i10 != length; i10++) {
            regionArr[i10] = convertToRegion(cellRangeAddressArr[i10]);
        }
        return regionArr;
    }

    public static CellRangeAddress[] convertRegionsToCellRanges(Region[] regionArr) {
        int length = regionArr.length;
        if (length < 1) {
            return new CellRangeAddress[0];
        }
        CellRangeAddress[] cellRangeAddressArr = new CellRangeAddress[length];
        for (int i10 = 0; i10 != length; i10++) {
            cellRangeAddressArr[i10] = convertToCellRangeAddress(regionArr[i10]);
        }
        return cellRangeAddressArr;
    }

    public static CellRangeAddress convertToCellRangeAddress(Region region) {
        return new CellRangeAddress(region.getRowFrom(), region.getRowTo(), region.getColumnFrom(), region.getColumnTo());
    }

    private static Region convertToRegion(CellRangeAddress cellRangeAddress) {
        return new Region(cellRangeAddress.getFirstRow(), (short) cellRangeAddress.getFirstColumn(), cellRangeAddress.getLastRow(), (short) cellRangeAddress.getLastColumn());
    }

    public boolean contains(int i10, short s9) {
        return this._rowFrom <= i10 && this._rowTo >= i10 && this._colFrom <= s9 && this._colTo >= s9;
    }

    public boolean equals(Region region) {
        return compareTo(region) == 0;
    }

    public int getArea() {
        return ((this._colTo - this._colFrom) + 1) * ((this._rowTo - this._rowFrom) + 1);
    }

    public short getColumnFrom() {
        return this._colFrom;
    }

    public short getColumnTo() {
        return this._colTo;
    }

    public String getRegionRef() {
        return new CellReference(this._rowFrom, this._colFrom).formatAsString() + ":" + new CellReference(this._rowTo, this._colTo).formatAsString();
    }

    public int getRowFrom() {
        return this._rowFrom;
    }

    public int getRowTo() {
        return this._rowTo;
    }

    public void setColumnFrom(short s9) {
        this._colFrom = s9;
    }

    public void setColumnTo(short s9) {
        this._colTo = s9;
    }

    public void setRowFrom(int i10) {
        this._rowFrom = i10;
    }

    public void setRowTo(int i10) {
        this._rowTo = i10;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public Region(int i10, short s9, int i11, short s10) {
        this._rowFrom = i10;
        this._rowTo = i11;
        this._colFrom = s9;
        this._colTo = s10;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: compareTo(Ljava/lang/Object;)I */
    @Override // java.lang.Comparable
    public int compareTo(Region region) {
        if (getRowFrom() == region.getRowFrom() && getColumnFrom() == region.getColumnFrom() && getRowTo() == region.getRowTo() && getColumnTo() == region.getColumnTo()) {
            return 0;
        }
        return (getRowFrom() < region.getRowFrom() || getColumnFrom() < region.getColumnFrom() || getRowTo() < region.getRowTo() || getColumnTo() < region.getColumnTo()) ? 1 : -1;
    }

    public Region(String str) {
        CellReference cellReference = new CellReference(str.substring(0, str.indexOf(":")));
        CellReference cellReference2 = new CellReference(str.substring(str.indexOf(":") + 1));
        this._rowFrom = cellReference.getRow();
        this._colFrom = cellReference.getCol();
        this._rowTo = cellReference2.getRow();
        this._colTo = cellReference2.getCol();
    }
}
