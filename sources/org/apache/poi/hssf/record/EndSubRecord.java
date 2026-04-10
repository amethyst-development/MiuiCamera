package org.apache.poi.hssf.record;

import K2.j;
import org.apache.poi.util.LittleEndianInput;
import org.apache.poi.util.LittleEndianOutput;

/* JADX INFO: loaded from: classes7.dex */
public final class EndSubRecord extends SubRecord {
    private static final int ENCODED_SIZE = 0;
    public static final short sid = 0;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public EndSubRecord() {
    }

    @Override // org.apache.poi.hssf.record.SubRecord
    public Object clone() {
        return new EndSubRecord();
    }

    @Override // org.apache.poi.hssf.record.SubRecord
    public int getDataSize() {
        return 0;
    }

    public short getSid() {
        return (short) 0;
    }

    @Override // org.apache.poi.hssf.record.SubRecord
    public boolean isTerminating() {
        return true;
    }

    @Override // org.apache.poi.hssf.record.SubRecord
    public void serialize(LittleEndianOutput littleEndianOutput) {
        littleEndianOutput.writeShort(0);
        littleEndianOutput.writeShort(0);
    }

    public String toString() {
        return "[ftEnd]\n[/ftEnd]\n";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public EndSubRecord(LittleEndianInput littleEndianInput, int i10) {
        if ((i10 & 255) != 0) {
            throw new RecordFormatException(j.g(i10, "Unexpected size (", ")"));
        }
    }
}
