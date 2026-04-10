package org.apache.poi.ddf;

import K2.j;
import androidx.constraintlayout.core.a;
import org.apache.poi.util.HexDump;
import org.apache.poi.util.LittleEndian;
import org.apache.poi.util.RecordFormatException;

/* JADX INFO: loaded from: classes7.dex */
public class EscherSplitMenuColorsRecord extends EscherRecord {
    public static final String RECORD_DESCRIPTION = "MsofbtSplitMenuColors";
    public static final short RECORD_ID = -3810;
    private int field_1_color1;
    private int field_2_color2;
    private int field_3_color3;
    private int field_4_color4;

    @Override // org.apache.poi.ddf.EscherRecord
    public int fillFields(byte[] bArr, int i10, EscherRecordFactory escherRecordFactory) {
        int header = readHeader(bArr, i10);
        this.field_1_color1 = LittleEndian.getInt(bArr, i10 + 8);
        this.field_2_color2 = LittleEndian.getInt(bArr, i10 + 12);
        this.field_3_color3 = LittleEndian.getInt(bArr, i10 + 16);
        this.field_4_color4 = LittleEndian.getInt(bArr, i10 + 20);
        int i11 = header - 16;
        if (i11 == 0) {
            return header + 8;
        }
        throw new RecordFormatException(j.g(i11, "Expecting no remaining data but got ", " byte(s)."));
    }

    public int getColor1() {
        return this.field_1_color1;
    }

    public int getColor2() {
        return this.field_2_color2;
    }

    public int getColor3() {
        return this.field_3_color3;
    }

    public int getColor4() {
        return this.field_4_color4;
    }

    @Override // org.apache.poi.ddf.EscherRecord
    public short getRecordId() {
        return RECORD_ID;
    }

    @Override // org.apache.poi.ddf.EscherRecord
    public String getRecordName() {
        return "SplitMenuColors";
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
        LittleEndian.putInt(bArr, i10 + 8, this.field_1_color1);
        LittleEndian.putInt(bArr, i10 + 12, this.field_2_color2);
        LittleEndian.putInt(bArr, i10 + 16, this.field_3_color3);
        LittleEndian.putInt(bArr, i10 + 20, this.field_4_color4);
        int i11 = i10 + 24;
        escherSerializationListener.afterRecordSerialize(i11, getRecordId(), i11 - i10, this);
        return getRecordSize();
    }

    public void setColor1(int i10) {
        this.field_1_color1 = i10;
    }

    public void setColor2(int i10) {
        this.field_2_color2 = i10;
    }

    public void setColor3(int i10) {
        this.field_3_color3 = i10;
    }

    public void setColor4(int i10) {
        this.field_4_color4 = i10;
    }

    public String toString() {
        return getClass().getName() + ":\n  RecordId: 0x" + HexDump.toHex(RECORD_ID) + "\n  Version: 0x" + HexDump.toHex(getVersion()) + "\n  Instance: 0x" + HexDump.toHex(getInstance()) + "\n  Color1: 0x" + HexDump.toHex(this.field_1_color1) + "\n  Color2: 0x" + HexDump.toHex(this.field_2_color2) + "\n  Color3: 0x" + HexDump.toHex(this.field_3_color3) + "\n  Color4: 0x" + HexDump.toHex(this.field_4_color4) + "\n";
    }

    @Override // org.apache.poi.ddf.EscherRecord
    public String toXml(String str) {
        StringBuilder sbG = a.g(str);
        sbG.append(formatXmlRecordHeader(getClass().getSimpleName(), HexDump.toHex(getRecordId()), HexDump.toHex(getVersion()), HexDump.toHex(getInstance())));
        sbG.append(str);
        sbG.append("\t<Color1>0x");
        sbG.append(HexDump.toHex(this.field_1_color1));
        sbG.append("</Color1>\n");
        sbG.append(str);
        sbG.append("\t<Color2>0x");
        sbG.append(HexDump.toHex(this.field_2_color2));
        sbG.append("</Color2>\n");
        sbG.append(str);
        sbG.append("\t<Color3>0x");
        sbG.append(HexDump.toHex(this.field_3_color3));
        sbG.append("</Color3>\n");
        sbG.append(str);
        sbG.append("\t<Color4>0x");
        sbG.append(HexDump.toHex(this.field_4_color4));
        sbG.append("</Color4>\n");
        sbG.append(str);
        sbG.append("</");
        sbG.append(getClass().getSimpleName());
        sbG.append(">\n");
        return sbG.toString();
    }
}
