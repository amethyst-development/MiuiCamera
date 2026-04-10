package org.apache.poi.ddf;

import A.C0644w3;
import A.N;
import A.N2;
import androidx.constraintlayout.core.a;
import org.apache.poi.util.HexDump;
import org.apache.poi.util.LittleEndian;
import org.apache.poi.util.RecordFormatException;

/* JADX INFO: loaded from: classes7.dex */
public class EscherSpgrRecord extends EscherRecord {
    public static final String RECORD_DESCRIPTION = "MsofbtSpgr";
    public static final short RECORD_ID = -4087;
    private int field_1_rectX1;
    private int field_2_rectY1;
    private int field_3_rectX2;
    private int field_4_rectY2;

    @Override // org.apache.poi.ddf.EscherRecord
    public int fillFields(byte[] bArr, int i10, EscherRecordFactory escherRecordFactory) {
        int header = readHeader(bArr, i10);
        this.field_1_rectX1 = LittleEndian.getInt(bArr, i10 + 8);
        this.field_2_rectY1 = LittleEndian.getInt(bArr, i10 + 12);
        this.field_3_rectX2 = LittleEndian.getInt(bArr, i10 + 16);
        this.field_4_rectY2 = LittleEndian.getInt(bArr, i10 + 20);
        int i11 = header - 16;
        if (i11 == 0) {
            return header + 8;
        }
        throw new RecordFormatException(C0644w3.i("Expected no remaining bytes but got ", i11));
    }

    @Override // org.apache.poi.ddf.EscherRecord
    public short getRecordId() {
        return RECORD_ID;
    }

    @Override // org.apache.poi.ddf.EscherRecord
    public String getRecordName() {
        return "Spgr";
    }

    @Override // org.apache.poi.ddf.EscherRecord
    public int getRecordSize() {
        return 24;
    }

    public int getRectX1() {
        return this.field_1_rectX1;
    }

    public int getRectX2() {
        return this.field_3_rectX2;
    }

    public int getRectY1() {
        return this.field_2_rectY1;
    }

    public int getRectY2() {
        return this.field_4_rectY2;
    }

    @Override // org.apache.poi.ddf.EscherRecord
    public int serialize(int i10, byte[] bArr, EscherSerializationListener escherSerializationListener) {
        escherSerializationListener.beforeRecordSerialize(i10, getRecordId(), this);
        LittleEndian.putShort(bArr, i10, getOptions());
        LittleEndian.putShort(bArr, i10 + 2, getRecordId());
        LittleEndian.putInt(bArr, i10 + 4, 16);
        LittleEndian.putInt(bArr, i10 + 8, this.field_1_rectX1);
        LittleEndian.putInt(bArr, i10 + 12, this.field_2_rectY1);
        LittleEndian.putInt(bArr, i10 + 16, this.field_3_rectX2);
        LittleEndian.putInt(bArr, i10 + 20, this.field_4_rectY2);
        escherSerializationListener.afterRecordSerialize(getRecordSize() + i10, getRecordId(), getRecordSize() + i10, this);
        return 24;
    }

    public void setRectX1(int i10) {
        this.field_1_rectX1 = i10;
    }

    public void setRectX2(int i10) {
        this.field_3_rectX2 = i10;
    }

    public void setRectY1(int i10) {
        this.field_2_rectY1 = i10;
    }

    public void setRectY2(int i10) {
        this.field_4_rectY2 = i10;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getClass().getName());
        sb2.append(":\n  RecordId: 0x");
        sb2.append(HexDump.toHex(RECORD_ID));
        sb2.append("\n  Version: 0x");
        sb2.append(HexDump.toHex(getVersion()));
        sb2.append("\n  Instance: 0x");
        sb2.append(HexDump.toHex(getInstance()));
        sb2.append("\n  RectX: ");
        sb2.append(this.field_1_rectX1);
        sb2.append("\n  RectY: ");
        sb2.append(this.field_2_rectY1);
        sb2.append("\n  RectWidth: ");
        sb2.append(this.field_3_rectX2);
        sb2.append("\n  RectHeight: ");
        return N.h(sb2, this.field_4_rectY2, '\n');
    }

    @Override // org.apache.poi.ddf.EscherRecord
    public String toXml(String str) {
        StringBuilder sbG = a.g(str);
        sbG.append(formatXmlRecordHeader(getClass().getSimpleName(), HexDump.toHex(getRecordId()), HexDump.toHex(getVersion()), HexDump.toHex(getInstance())));
        sbG.append(str);
        sbG.append("\t<RectX>");
        N2.j(sbG, this.field_1_rectX1, "</RectX>\n", str, "\t<RectY>");
        N2.j(sbG, this.field_2_rectY1, "</RectY>\n", str, "\t<RectWidth>");
        N2.j(sbG, this.field_3_rectX2, "</RectWidth>\n", str, "\t<RectHeight>");
        N2.j(sbG, this.field_4_rectY2, "</RectHeight>\n", str, "</");
        sbG.append(getClass().getSimpleName());
        sbG.append(">\n");
        return sbG.toString();
    }
}
