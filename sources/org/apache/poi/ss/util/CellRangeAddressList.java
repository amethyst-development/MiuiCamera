package org.apache.poi.ss.util;

import Mf.f;
import java.util.ArrayList;
import java.util.List;
import org.apache.poi.hssf.record.RecordInputStream;
import org.apache.poi.util.LittleEndianByteArrayOutputStream;
import org.apache.poi.util.LittleEndianOutput;

/* JADX INFO: loaded from: classes7.dex */
public class CellRangeAddressList {
    protected final List _list;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public CellRangeAddressList() {
        this._list = new ArrayList();
    }

    public static int getEncodedSize(int i10) {
        return CellRangeAddress.getEncodedSize(i10) + 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void addCellRangeAddress(int i10, int i11, int i12, int i13) {
        addCellRangeAddress(new CellRangeAddress(i10, i12, i11, i13));
    }

    public CellRangeAddressList copy() {
        CellRangeAddressList cellRangeAddressList = new CellRangeAddressList();
        int size = this._list.size();
        for (int i10 = 0; i10 < size; i10++) {
            cellRangeAddressList.addCellRangeAddress(((CellRangeAddress) this._list.get(i10)).copy());
        }
        return cellRangeAddressList;
    }

    public int countRanges() {
        return this._list.size();
    }

    public CellRangeAddress getCellRangeAddress(int i10) {
        return (CellRangeAddress) this._list.get(i10);
    }

    public CellRangeAddress[] getCellRangeAddresses() {
        CellRangeAddress[] cellRangeAddressArr = new CellRangeAddress[this._list.size()];
        this._list.toArray(cellRangeAddressArr);
        return cellRangeAddressArr;
    }

    public int getSize() {
        return getEncodedSize(this._list.size());
    }

    public CellRangeAddress remove(int i10) {
        if (this._list.isEmpty()) {
            throw new RuntimeException("List is empty");
        }
        if (i10 >= 0 && i10 < this._list.size()) {
            return (CellRangeAddress) this._list.remove(i10);
        }
        StringBuilder sbG = f.g(i10, "Range index (", ") is outside allowable range (0..");
        sbG.append(this._list.size() - 1);
        sbG.append(")");
        throw new RuntimeException(sbG.toString());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public int serialize(int i10, byte[] bArr) {
        int size = getSize();
        serialize(new LittleEndianByteArrayOutputStream(bArr, i10, size));
        return size;
    }

    public CellRangeAddressList(int i10, int i11, int i12, int i13) {
        this();
        addCellRangeAddress(i10, i12, i11, i13);
    }

    public void addCellRangeAddress(CellRangeAddress cellRangeAddress) {
        this._list.add(cellRangeAddress);
    }

    public void serialize(LittleEndianOutput littleEndianOutput) {
        int size = this._list.size();
        littleEndianOutput.writeShort(size);
        for (int i10 = 0; i10 < size; i10++) {
            ((CellRangeAddress) this._list.get(i10)).serialize(littleEndianOutput);
        }
    }

    public CellRangeAddressList(RecordInputStream recordInputStream) {
        this();
        int uShort = recordInputStream.readUShort();
        for (int i10 = 0; i10 < uShort; i10++) {
            this._list.add(new CellRangeAddress(recordInputStream));
        }
    }
}
