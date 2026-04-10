package org.apache.poi.ddf;

import A.W;
import A.X;
import androidx.constraintlayout.core.a;
import org.apache.poi.util.HexDump;
import org.apache.poi.util.LittleEndian;

/* JADX INFO: loaded from: classes7.dex */
public class EscherBlipRecord extends EscherRecord {
    private static final int HEADER_SIZE = 8;
    public static final String RECORD_DESCRIPTION = "msofbtBlip";
    public static final short RECORD_ID_END = -3817;
    public static final short RECORD_ID_START = -4072;
    protected byte[] field_pictureData;

    @Override // org.apache.poi.ddf.EscherRecord
    public int fillFields(byte[] bArr, int i10, EscherRecordFactory escherRecordFactory) {
        int header = readHeader(bArr, i10);
        byte[] bArr2 = new byte[header];
        this.field_pictureData = bArr2;
        System.arraycopy(bArr, i10 + 8, bArr2, 0, header);
        return header + 8;
    }

    public byte[] getPicturedata() {
        return this.field_pictureData;
    }

    @Override // org.apache.poi.ddf.EscherRecord
    public String getRecordName() {
        return "Blip";
    }

    @Override // org.apache.poi.ddf.EscherRecord
    public int getRecordSize() {
        return this.field_pictureData.length + 8;
    }

    @Override // org.apache.poi.ddf.EscherRecord
    public int serialize(int i10, byte[] bArr, EscherSerializationListener escherSerializationListener) {
        escherSerializationListener.beforeRecordSerialize(i10, getRecordId(), this);
        LittleEndian.putShort(bArr, i10, getOptions());
        LittleEndian.putShort(bArr, i10 + 2, getRecordId());
        byte[] bArr2 = this.field_pictureData;
        int i11 = i10 + 4;
        System.arraycopy(bArr2, 0, bArr, i11, bArr2.length);
        escherSerializationListener.afterRecordSerialize(i11 + this.field_pictureData.length, getRecordId(), this.field_pictureData.length + 4, this);
        return this.field_pictureData.length + 4;
    }

    public void setPictureData(byte[] bArr) {
        this.field_pictureData = bArr;
    }

    public String toString() {
        String hex = HexDump.toHex(this.field_pictureData, 32);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getClass().getName());
        sb2.append(":\n  RecordId: 0x");
        sb2.append(HexDump.toHex(getRecordId()));
        sb2.append("\n  Version: 0x");
        sb2.append(HexDump.toHex(getVersion()));
        sb2.append("\n  Instance: 0x");
        sb2.append(HexDump.toHex(getInstance()));
        return W.h(sb2, "\n  Extra Data:\n", hex);
    }

    @Override // org.apache.poi.ddf.EscherRecord
    public String toXml(String str) {
        String hex = HexDump.toHex(this.field_pictureData, 32);
        StringBuilder sbG = a.g(str);
        sbG.append(formatXmlRecordHeader(getClass().getSimpleName(), HexDump.toHex(getRecordId()), HexDump.toHex(getVersion()), HexDump.toHex(getInstance())));
        X.o(sbG, str, "\t<ExtraData>", hex, "</ExtraData>\n");
        sbG.append(str);
        sbG.append("</");
        sbG.append(getClass().getSimpleName());
        sbG.append(">\n");
        return sbG.toString();
    }
}
