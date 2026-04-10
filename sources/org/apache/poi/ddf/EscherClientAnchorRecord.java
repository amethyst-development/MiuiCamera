package org.apache.poi.ddf;

import A.C0542c0;
import A.N2;
import A.X;
import androidx.constraintlayout.core.a;
import java.io.ByteArrayOutputStream;
import org.apache.poi.util.HexDump;
import org.apache.poi.util.LittleEndian;

/* JADX INFO: loaded from: classes7.dex */
public class EscherClientAnchorRecord extends EscherRecord {
    public static final String RECORD_DESCRIPTION = "MsofbtClientAnchor";
    public static final short RECORD_ID = -4080;
    private short field_1_flag;
    private short field_2_col1;
    private short field_3_dx1;
    private short field_4_row1;
    private short field_5_dy1;
    private short field_6_col2;
    private short field_7_dx2;
    private short field_8_row2;
    private short field_9_dy2;
    private byte[] remainingData;
    private boolean shortRecord = false;

    @Override // org.apache.poi.ddf.EscherRecord
    public int fillFields(byte[] bArr, int i10, EscherRecordFactory escherRecordFactory) {
        int i11;
        int header = readHeader(bArr, i10);
        int i12 = i10 + 8;
        if (header == 4) {
            i11 = 0;
        } else {
            this.field_1_flag = LittleEndian.getShort(bArr, i12);
            this.field_2_col1 = LittleEndian.getShort(bArr, i10 + 10);
            this.field_3_dx1 = LittleEndian.getShort(bArr, i10 + 12);
            this.field_4_row1 = LittleEndian.getShort(bArr, i10 + 14);
            i11 = 18;
            if (header >= 18) {
                this.field_5_dy1 = LittleEndian.getShort(bArr, i10 + 16);
                this.field_6_col2 = LittleEndian.getShort(bArr, i10 + 18);
                this.field_7_dx2 = LittleEndian.getShort(bArr, i10 + 20);
                this.field_8_row2 = LittleEndian.getShort(bArr, i10 + 22);
                this.field_9_dy2 = LittleEndian.getShort(bArr, i10 + 24);
                this.shortRecord = false;
            } else {
                this.shortRecord = true;
                i11 = 8;
            }
        }
        int i13 = header - i11;
        byte[] bArr2 = new byte[i13];
        this.remainingData = bArr2;
        System.arraycopy(bArr, i12 + i11, bArr2, 0, i13);
        return i11 + 8 + i13;
    }

    public short getCol1() {
        return this.field_2_col1;
    }

    public short getCol2() {
        return this.field_6_col2;
    }

    public short getDx1() {
        return this.field_3_dx1;
    }

    public short getDx2() {
        return this.field_7_dx2;
    }

    public short getDy1() {
        return this.field_5_dy1;
    }

    public short getDy2() {
        return this.field_9_dy2;
    }

    public short getFlag() {
        return this.field_1_flag;
    }

    @Override // org.apache.poi.ddf.EscherRecord
    public short getRecordId() {
        return RECORD_ID;
    }

    @Override // org.apache.poi.ddf.EscherRecord
    public String getRecordName() {
        return "ClientAnchor";
    }

    @Override // org.apache.poi.ddf.EscherRecord
    public int getRecordSize() {
        int i10 = (this.shortRecord ? 8 : 18) + 8;
        byte[] bArr = this.remainingData;
        return i10 + (bArr == null ? 0 : bArr.length);
    }

    public byte[] getRemainingData() {
        return this.remainingData;
    }

    public short getRow1() {
        return this.field_4_row1;
    }

    public short getRow2() {
        return this.field_8_row2;
    }

    @Override // org.apache.poi.ddf.EscherRecord
    public int serialize(int i10, byte[] bArr, EscherSerializationListener escherSerializationListener) {
        escherSerializationListener.beforeRecordSerialize(i10, getRecordId(), this);
        if (this.remainingData == null) {
            this.remainingData = new byte[0];
        }
        LittleEndian.putShort(bArr, i10, getOptions());
        LittleEndian.putShort(bArr, i10 + 2, getRecordId());
        LittleEndian.putInt(bArr, i10 + 4, this.remainingData.length + (this.shortRecord ? 8 : 18));
        int i11 = i10 + 8;
        LittleEndian.putShort(bArr, i11, this.field_1_flag);
        LittleEndian.putShort(bArr, i10 + 10, this.field_2_col1);
        LittleEndian.putShort(bArr, i10 + 12, this.field_3_dx1);
        LittleEndian.putShort(bArr, i10 + 14, this.field_4_row1);
        if (!this.shortRecord) {
            LittleEndian.putShort(bArr, i10 + 16, this.field_5_dy1);
            LittleEndian.putShort(bArr, i10 + 18, this.field_6_col2);
            LittleEndian.putShort(bArr, i10 + 20, this.field_7_dx2);
            LittleEndian.putShort(bArr, i10 + 22, this.field_8_row2);
            LittleEndian.putShort(bArr, i10 + 24, this.field_9_dy2);
        }
        byte[] bArr2 = this.remainingData;
        System.arraycopy(bArr2, 0, bArr, (this.shortRecord ? 16 : 26) + i10, bArr2.length);
        int length = i11 + (this.shortRecord ? 8 : 18) + this.remainingData.length;
        int i12 = length - i10;
        escherSerializationListener.afterRecordSerialize(length, getRecordId(), i12, this);
        return i12;
    }

    public void setCol1(short s9) {
        this.field_2_col1 = s9;
    }

    public void setCol2(short s9) {
        this.shortRecord = false;
        this.field_6_col2 = s9;
    }

    public void setDx1(short s9) {
        this.field_3_dx1 = s9;
    }

    public void setDx2(short s9) {
        this.shortRecord = false;
        this.field_7_dx2 = s9;
    }

    public void setDy1(short s9) {
        this.shortRecord = false;
        this.field_5_dy1 = s9;
    }

    public void setDy2(short s9) {
        this.shortRecord = false;
        this.field_9_dy2 = s9;
    }

    public void setFlag(short s9) {
        this.field_1_flag = s9;
    }

    public void setRemainingData(byte[] bArr) {
        this.remainingData = bArr;
    }

    public void setRow1(short s9) {
        this.field_4_row1 = s9;
    }

    public void setRow2(short s9) {
        this.shortRecord = false;
        this.field_8_row2 = s9;
    }

    public String toString() {
        String string;
        String property = System.getProperty("line.separator");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            HexDump.dump(this.remainingData, 0L, byteArrayOutputStream, 0);
            string = byteArrayOutputStream.toString();
        } catch (Exception unused) {
            string = "error\n";
        }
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
        sb2.append("  Flag: ");
        C0542c0.q(sb2, this.field_1_flag, property, "  Col1: ");
        C0542c0.q(sb2, this.field_2_col1, property, "  DX1: ");
        C0542c0.q(sb2, this.field_3_dx1, property, "  Row1: ");
        C0542c0.q(sb2, this.field_4_row1, property, "  DY1: ");
        C0542c0.q(sb2, this.field_5_dy1, property, "  Col2: ");
        C0542c0.q(sb2, this.field_6_col2, property, "  DX2: ");
        C0542c0.q(sb2, this.field_7_dx2, property, "  Row2: ");
        C0542c0.q(sb2, this.field_8_row2, property, "  DY2: ");
        N2.j(sb2, this.field_9_dy2, property, "  Extra Data:", property);
        sb2.append(string);
        return sb2.toString();
    }

    @Override // org.apache.poi.ddf.EscherRecord
    public String toXml(String str) {
        String string;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            HexDump.dump(this.remainingData, 0L, byteArrayOutputStream, 0);
            string = byteArrayOutputStream.toString();
        } catch (Exception unused) {
            string = "error\n";
        }
        if (string.contains("No Data")) {
            string = "No Data";
        }
        StringBuilder sbG = a.g(str);
        sbG.append(formatXmlRecordHeader(getClass().getSimpleName(), HexDump.toHex(getRecordId()), HexDump.toHex(getVersion()), HexDump.toHex(getInstance())));
        sbG.append(str);
        sbG.append("\t<Flag>");
        N2.j(sbG, this.field_1_flag, "</Flag>\n", str, "\t<Col1>");
        N2.j(sbG, this.field_2_col1, "</Col1>\n", str, "\t<DX1>");
        N2.j(sbG, this.field_3_dx1, "</DX1>\n", str, "\t<Row1>");
        N2.j(sbG, this.field_4_row1, "</Row1>\n", str, "\t<DY1>");
        N2.j(sbG, this.field_5_dy1, "</DY1>\n", str, "\t<Col2>");
        N2.j(sbG, this.field_6_col2, "</Col2>\n", str, "\t<DX2>");
        N2.j(sbG, this.field_7_dx2, "</DX2>\n", str, "\t<Row2>");
        N2.j(sbG, this.field_8_row2, "</Row2>\n", str, "\t<DY2>");
        N2.j(sbG, this.field_9_dy2, "</DY2>\n", str, "\t<ExtraData>");
        X.o(sbG, string, "</ExtraData>\n", str, "</");
        sbG.append(getClass().getSimpleName());
        sbG.append(">\n");
        return sbG.toString();
    }
}
