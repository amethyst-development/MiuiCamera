package org.apache.poi.hssf.record;

/* JADX INFO: loaded from: classes7.dex */
public final class HeaderRecord extends HeaderFooterBase {
    public static final short sid = 20;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public HeaderRecord(String str) {
        super(str);
    }

    @Override // org.apache.poi.hssf.record.Record
    public Object clone() {
        return new HeaderRecord(getText());
    }

    @Override // org.apache.poi.hssf.record.Record
    public short getSid() {
        return (short) 20;
    }

    @Override // org.apache.poi.hssf.record.Record
    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("[HEADER]\n    .header = ");
        stringBuffer.append(getText());
        stringBuffer.append("\n[/HEADER]\n");
        return stringBuffer.toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public HeaderRecord(RecordInputStream recordInputStream) {
        super(recordInputStream);
    }
}
