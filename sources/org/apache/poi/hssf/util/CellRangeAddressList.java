package org.apache.poi.hssf.util;

import org.apache.poi.hssf.record.RecordInputStream;

/* JADX INFO: loaded from: classes7.dex */
public class CellRangeAddressList extends org.apache.poi.ss.util.CellRangeAddressList {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public CellRangeAddressList(int i10, int i11, int i12, int i13) {
        super(i10, i11, i12, i13);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public CellRangeAddressList() {
    }

    public CellRangeAddressList(RecordInputStream recordInputStream) {
        int uShort = recordInputStream.readUShort();
        for (int i10 = 0; i10 < uShort; i10++) {
            this._list.add(new CellRangeAddress(recordInputStream));
        }
    }
}
