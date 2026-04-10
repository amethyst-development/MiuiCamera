package org.apache.poi.hssf.record;

import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.ss.util.CellRangeAddressList;
import org.apache.poi.util.LittleEndianOutput;

/* JADX INFO: loaded from: classes7.dex */
public final class MergeCellsRecord extends StandardRecord {
    public static final short sid = 229;
    private final int _numberOfRegions;
    private CellRangeAddress[] _regions;
    private final int _startIndex;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public MergeCellsRecord(CellRangeAddress[] cellRangeAddressArr, int i10, int i11) {
        this._regions = cellRangeAddressArr;
        this._startIndex = i10;
        this._numberOfRegions = i11;
    }

    @Override // org.apache.poi.hssf.record.Record
    public Object clone() {
        int i10 = this._numberOfRegions;
        CellRangeAddress[] cellRangeAddressArr = new CellRangeAddress[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            cellRangeAddressArr[i11] = this._regions[this._startIndex + i11].copy();
        }
        return new MergeCellsRecord(cellRangeAddressArr, 0, i10);
    }

    public CellRangeAddress getAreaAt(int i10) {
        return this._regions[this._startIndex + i10];
    }

    @Override // org.apache.poi.hssf.record.StandardRecord
    public int getDataSize() {
        return CellRangeAddressList.getEncodedSize(this._numberOfRegions);
    }

    public short getNumAreas() {
        return (short) this._numberOfRegions;
    }

    @Override // org.apache.poi.hssf.record.Record
    public short getSid() {
        return sid;
    }

    @Override // org.apache.poi.hssf.record.StandardRecord
    public void serialize(LittleEndianOutput littleEndianOutput) {
        littleEndianOutput.writeShort(this._numberOfRegions);
        for (int i10 = 0; i10 < this._numberOfRegions; i10++) {
            this._regions[this._startIndex + i10].serialize(littleEndianOutput);
        }
    }

    @Override // org.apache.poi.hssf.record.Record
    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("[MERGEDCELLS]\n     .numregions =");
        stringBuffer.append((int) getNumAreas());
        stringBuffer.append("\n");
        for (int i10 = 0; i10 < this._numberOfRegions; i10++) {
            CellRangeAddress cellRangeAddress = this._regions[this._startIndex + i10];
            stringBuffer.append("     .rowfrom =");
            stringBuffer.append(cellRangeAddress.getFirstRow());
            stringBuffer.append("\n     .rowto   =");
            stringBuffer.append(cellRangeAddress.getLastRow());
            stringBuffer.append("\n     .colfrom =");
            stringBuffer.append(cellRangeAddress.getFirstColumn());
            stringBuffer.append("\n     .colto   =");
            stringBuffer.append(cellRangeAddress.getLastColumn());
            stringBuffer.append("\n");
        }
        stringBuffer.append("[MERGEDCELLS]\n");
        return stringBuffer.toString();
    }

    public MergeCellsRecord(RecordInputStream recordInputStream) {
        int uShort = recordInputStream.readUShort();
        CellRangeAddress[] cellRangeAddressArr = new CellRangeAddress[uShort];
        for (int i10 = 0; i10 < uShort; i10++) {
            cellRangeAddressArr[i10] = new CellRangeAddress(recordInputStream);
        }
        this._numberOfRegions = uShort;
        this._startIndex = 0;
        this._regions = cellRangeAddressArr;
    }
}
