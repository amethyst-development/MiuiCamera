package org.apache.poi.hssf.record;

/* JADX INFO: loaded from: classes7.dex */
public final class FooterRecord extends HeaderFooterBase {
    public static final short sid = 21;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public FooterRecord(String str) {
        super(str);
    }

    @Override // org.apache.poi.hssf.record.Record
    public Object clone() {
        return new FooterRecord(getText());
    }

    @Override // org.apache.poi.hssf.record.Record
    public short getSid() {
        return (short) 21;
    }

    @Override // org.apache.poi.hssf.record.Record
    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("[FOOTER]\n    .footer = ");
        stringBuffer.append(getText());
        stringBuffer.append("\n[/FOOTER]\n");
        return stringBuffer.toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public FooterRecord(RecordInputStream recordInputStream) {
        super(recordInputStream);
    }
}
