package org.apache.poi.ddf;

import A.C0542c0;
import A.N2;
import androidx.constraintlayout.core.a;
import org.apache.poi.util.HexDump;
import org.apache.poi.util.LittleEndian;

/* JADX INFO: loaded from: classes7.dex */
public class EscherChildAnchorRecord extends EscherRecord {
    public static final String RECORD_DESCRIPTION = "MsofbtChildAnchor";
    public static final short RECORD_ID = -4081;
    private int field_1_dx1;
    private int field_2_dy1;
    private int field_3_dx2;
    private int field_4_dy2;

    @Override // org.apache.poi.ddf.EscherRecord
    public int fillFields(byte[] bArr, int i10, EscherRecordFactory escherRecordFactory) {
        readHeader(bArr, i10);
        this.field_1_dx1 = LittleEndian.getInt(bArr, i10 + 8);
        this.field_2_dy1 = LittleEndian.getInt(bArr, i10 + 12);
        this.field_3_dx2 = LittleEndian.getInt(bArr, i10 + 16);
        this.field_4_dy2 = LittleEndian.getInt(bArr, i10 + 20);
        return 24;
    }

    public int getDx1() {
        return this.field_1_dx1;
    }

    public int getDx2() {
        return this.field_3_dx2;
    }

    public int getDy1() {
        return this.field_2_dy1;
    }

    public int getDy2() {
        return this.field_4_dy2;
    }

    @Override // org.apache.poi.ddf.EscherRecord
    public short getRecordId() {
        return RECORD_ID;
    }

    @Override // org.apache.poi.ddf.EscherRecord
    public String getRecordName() {
        return "ChildAnchor";
    }

    @Override // org.apache.poi.ddf.EscherRecord
    public int getRecordSize() {
        return 24;
    }

    @Override // org.apache.poi.ddf.EscherRecord
    public int serialize(int i10, byte[] bArr, EscherSerializationListener escherSerializationListener) {
        escherSerializationListener.beforeRecordSerialize(i10, getRecordId(), this);
        LittleEndian.putShort(bArr, i10, getOptions());
        LittleEndian.putShort(bArr, i10 + 2, getRecordId());
        LittleEndian.putInt(bArr, i10 + 4, getRecordSize() - 8);
        LittleEndian.putInt(bArr, i10 + 8, this.field_1_dx1);
        LittleEndian.putInt(bArr, i10 + 12, this.field_2_dy1);
        LittleEndian.putInt(bArr, i10 + 16, this.field_3_dx2);
        LittleEndian.putInt(bArr, i10 + 20, this.field_4_dy2);
        int i11 = i10 + 24;
        int i12 = i11 - i10;
        escherSerializationListener.afterRecordSerialize(i11, getRecordId(), i12, this);
        return i12;
    }

    public void setDx1(int i10) {
        this.field_1_dx1 = i10;
    }

    public void setDx2(int i10) {
        this.field_3_dx2 = i10;
    }

    public void setDy1(int i10) {
        this.field_2_dy1 = i10;
    }

    public void setDy2(int i10) {
        this.field_4_dy2 = i10;
    }

    public String toString() {
        String property = System.getProperty("line.separator");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getClass().getName());
        sb2.append(":");
        sb2.append(property);
        sb2.append("  RecordId: 0x");
        sb2.append(HexDump.toHex(RECORD_ID));
        sb2.append(property);
        sb2.append("  Version: 0x");
        sb2.append(HexDump.toHex(getVersion()));
        sb2.append(property);
        sb2.append("  Instance: 0x");
        sb2.append(HexDump.toHex(getInstance()));
        sb2.append(property);
        sb2.append("  X1: ");
        C0542c0.q(sb2, this.field_1_dx1, property, "  Y1: ");
        C0542c0.q(sb2, this.field_2_dy1, property, "  X2: ");
        C0542c0.q(sb2, this.field_3_dx2, property, "  Y2: ");
        return C0542c0.k(sb2, property, this.field_4_dy2);
    }

    @Override // org.apache.poi.ddf.EscherRecord
    public String toXml(String str) {
        StringBuilder sbG = a.g(str);
        sbG.append(formatXmlRecordHeader(getClass().getSimpleName(), HexDump.toHex(getRecordId()), HexDump.toHex(getVersion()), HexDump.toHex(getInstance())));
        sbG.append(str);
        sbG.append("\t<X1>");
        N2.j(sbG, this.field_1_dx1, "</X1>\n", str, "\t<Y1>");
        N2.j(sbG, this.field_2_dy1, "</Y1>\n", str, "\t<X2>");
        N2.j(sbG, this.field_3_dx2, "</X2>\n", str, "\t<Y2>");
        N2.j(sbG, this.field_4_dy2, "</Y2>\n", str, "</");
        sbG.append(getClass().getSimpleName());
        sbG.append(">\n");
        return sbG.toString();
    }
}
