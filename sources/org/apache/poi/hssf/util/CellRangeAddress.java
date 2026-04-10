package org.apache.poi.hssf.util;

import org.apache.poi.hssf.record.RecordInputStream;

/* JADX INFO: loaded from: classes7.dex */
public class CellRangeAddress extends org.apache.poi.ss.util.CellRangeAddress {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public CellRangeAddress(int i10, int i11, int i12, int i13) {
        super(i10, i11, i12, i13);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public CellRangeAddress(RecordInputStream recordInputStream) {
        super(recordInputStream);
    }
}
