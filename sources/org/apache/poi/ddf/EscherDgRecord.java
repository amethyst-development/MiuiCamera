package org.apache.poi.ddf;

import A.N;
import A.N2;
import androidx.constraintlayout.core.a;
import org.apache.poi.util.HexDump;
import org.apache.poi.util.LittleEndian;

/* JADX INFO: loaded from: classes7.dex */
public class EscherDgRecord extends EscherRecord {
    public static final String RECORD_DESCRIPTION = "MsofbtDg";
    public static final short RECORD_ID = -4088;
    private int field_1_numShapes;
    private int field_2_lastMSOSPID;

    @Override // org.apache.poi.ddf.EscherRecord
    public int fillFields(byte[] bArr, int i10, EscherRecordFactory escherRecordFactory) {
        readHeader(bArr, i10);
        this.field_1_numShapes = LittleEndian.getInt(bArr, i10 + 8);
        this.field_2_lastMSOSPID = LittleEndian.getInt(bArr, i10 + 12);
        return getRecordSize();
    }

    public short getDrawingGroupId() {
        return (short) (getOptions() >> 4);
    }

    public int getLastMSOSPID() {
        return this.field_2_lastMSOSPID;
    }

    public int getNumShapes() {
        return this.field_1_numShapes;
    }

    @Override // org.apache.poi.ddf.EscherRecord
    public short getRecordId() {
        return RECORD_ID;
    }

    @Override // org.apache.poi.ddf.EscherRecord
    public String getRecordName() {
        return "Dg";
    }

    @Override // org.apache.poi.ddf.EscherRecord
    public int getRecordSize() {
        return 16;
    }

    public void incrementShapeCount() {
        this.field_1_numShapes++;
    }

    @Override // org.apache.poi.ddf.EscherRecord
    public int serialize(int i10, byte[] bArr, EscherSerializationListener escherSerializationListener) {
        escherSerializationListener.beforeRecordSerialize(i10, getRecordId(), this);
        LittleEndian.putShort(bArr, i10, getOptions());
        LittleEndian.putShort(bArr, i10 + 2, getRecordId());
        LittleEndian.putInt(bArr, i10 + 4, 8);
        LittleEndian.putInt(bArr, i10 + 8, this.field_1_numShapes);
        LittleEndian.putInt(bArr, i10 + 12, this.field_2_lastMSOSPID);
        escherSerializationListener.afterRecordSerialize(i10 + 16, getRecordId(), getRecordSize(), this);
        return getRecordSize();
    }

    public void setLastMSOSPID(int i10) {
        this.field_2_lastMSOSPID = i10;
    }

    public void setNumShapes(int i10) {
        this.field_1_numShapes = i10;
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
        sb2.append("\n  NumShapes: ");
        sb2.append(this.field_1_numShapes);
        sb2.append("\n  LastMSOSPID: ");
        return N.h(sb2, this.field_2_lastMSOSPID, '\n');
    }

    @Override // org.apache.poi.ddf.EscherRecord
    public String toXml(String str) {
        StringBuilder sbG = a.g(str);
        sbG.append(formatXmlRecordHeader(getClass().getSimpleName(), HexDump.toHex(getRecordId()), HexDump.toHex(getVersion()), HexDump.toHex(getInstance())));
        sbG.append(str);
        sbG.append("\t<NumShapes>");
        N2.j(sbG, this.field_1_numShapes, "</NumShapes>\n", str, "\t<LastMSOSPID>");
        N2.j(sbG, this.field_2_lastMSOSPID, "</LastMSOSPID>\n", str, "</");
        sbG.append(getClass().getSimpleName());
        sbG.append(">\n");
        return sbG.toString();
    }
}
