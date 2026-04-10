package org.apache.poi.ddf;

import A.C0542c0;
import A.N2;
import A.X;
import androidx.constraintlayout.core.a;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.InflaterInputStream;
import org.apache.poi.util.HexDump;
import org.apache.poi.util.LittleEndian;
import org.apache.poi.util.RecordFormatException;

/* JADX INFO: loaded from: classes7.dex */
public class EscherBlipWMFRecord extends EscherBlipRecord {
    private static final int HEADER_SIZE = 8;
    public static final String RECORD_DESCRIPTION = "msofbtBlip";
    private byte field_10_compressionFlag;
    private byte field_11_filter;
    private byte[] field_12_data;
    private byte[] field_1_secondaryUID;
    private int field_2_cacheOfSize;
    private int field_3_boundaryTop;
    private int field_4_boundaryLeft;
    private int field_5_boundaryWidth;
    private int field_6_boundaryHeight;
    private int field_7_width;
    private int field_8_height;
    private int field_9_cacheOfSavedSize;

    public static byte[] compress(byte[] bArr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream(byteArrayOutputStream);
        for (byte b : bArr) {
            try {
                deflaterOutputStream.write(b);
            } catch (IOException e) {
                throw new RecordFormatException(e.toString());
            }
        }
        return byteArrayOutputStream.toByteArray();
    }

    public static byte[] decompress(byte[] bArr, int i10, int i11) {
        byte[] bArr2 = new byte[i11];
        System.arraycopy(bArr, i10 + 50, bArr2, 0, i11);
        InflaterInputStream inflaterInputStream = new InflaterInputStream(new ByteArrayInputStream(bArr2));
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while (true) {
            try {
                int i12 = inflaterInputStream.read();
                if (i12 == -1) {
                    return byteArrayOutputStream.toByteArray();
                }
                byteArrayOutputStream.write(i12);
            } catch (IOException e) {
                throw new RecordFormatException(e.toString());
            }
        }
    }

    @Override // org.apache.poi.ddf.EscherBlipRecord, org.apache.poi.ddf.EscherRecord
    public int fillFields(byte[] bArr, int i10, EscherRecordFactory escherRecordFactory) {
        int header = readHeader(bArr, i10);
        byte[] bArr2 = new byte[16];
        this.field_1_secondaryUID = bArr2;
        System.arraycopy(bArr, i10 + 8, bArr2, 0, 16);
        this.field_2_cacheOfSize = LittleEndian.getInt(bArr, i10 + 24);
        this.field_3_boundaryTop = LittleEndian.getInt(bArr, i10 + 28);
        this.field_4_boundaryLeft = LittleEndian.getInt(bArr, i10 + 32);
        this.field_5_boundaryWidth = LittleEndian.getInt(bArr, i10 + 36);
        this.field_6_boundaryHeight = LittleEndian.getInt(bArr, i10 + 40);
        this.field_7_width = LittleEndian.getInt(bArr, i10 + 44);
        this.field_8_height = LittleEndian.getInt(bArr, i10 + 48);
        this.field_9_cacheOfSavedSize = LittleEndian.getInt(bArr, i10 + 52);
        this.field_10_compressionFlag = bArr[i10 + 56];
        this.field_11_filter = bArr[i10 + 57];
        int i11 = header - 50;
        byte[] bArr3 = new byte[i11];
        this.field_12_data = bArr3;
        System.arraycopy(bArr, i10 + 58, bArr3, 0, i11);
        return header + 8;
    }

    public int getBoundaryHeight() {
        return this.field_6_boundaryHeight;
    }

    public int getBoundaryLeft() {
        return this.field_4_boundaryLeft;
    }

    public int getBoundaryTop() {
        return this.field_3_boundaryTop;
    }

    public int getBoundaryWidth() {
        return this.field_5_boundaryWidth;
    }

    public int getCacheOfSavedSize() {
        return this.field_9_cacheOfSavedSize;
    }

    public int getCacheOfSize() {
        return this.field_2_cacheOfSize;
    }

    public byte getCompressionFlag() {
        return this.field_10_compressionFlag;
    }

    public byte[] getData() {
        return this.field_12_data;
    }

    public byte getFilter() {
        return this.field_11_filter;
    }

    public int getHeight() {
        return this.field_8_height;
    }

    @Override // org.apache.poi.ddf.EscherBlipRecord, org.apache.poi.ddf.EscherRecord
    public String getRecordName() {
        return "Blip";
    }

    @Override // org.apache.poi.ddf.EscherBlipRecord, org.apache.poi.ddf.EscherRecord
    public int getRecordSize() {
        return this.field_12_data.length + 58;
    }

    public byte[] getSecondaryUID() {
        return this.field_1_secondaryUID;
    }

    public int getWidth() {
        return this.field_7_width;
    }

    @Override // org.apache.poi.ddf.EscherBlipRecord, org.apache.poi.ddf.EscherRecord
    public int serialize(int i10, byte[] bArr, EscherSerializationListener escherSerializationListener) {
        escherSerializationListener.beforeRecordSerialize(i10, getRecordId(), this);
        LittleEndian.putShort(bArr, i10, getOptions());
        LittleEndian.putShort(bArr, i10 + 2, getRecordId());
        LittleEndian.putInt(bArr, i10 + 4, this.field_12_data.length + 36);
        System.arraycopy(this.field_1_secondaryUID, 0, bArr, i10 + 8, 16);
        LittleEndian.putInt(bArr, i10 + 24, this.field_2_cacheOfSize);
        LittleEndian.putInt(bArr, i10 + 28, this.field_3_boundaryTop);
        LittleEndian.putInt(bArr, i10 + 32, this.field_4_boundaryLeft);
        LittleEndian.putInt(bArr, i10 + 36, this.field_5_boundaryWidth);
        LittleEndian.putInt(bArr, i10 + 40, this.field_6_boundaryHeight);
        LittleEndian.putInt(bArr, i10 + 44, this.field_7_width);
        LittleEndian.putInt(bArr, i10 + 48, this.field_8_height);
        LittleEndian.putInt(bArr, i10 + 52, this.field_9_cacheOfSavedSize);
        bArr[i10 + 56] = this.field_10_compressionFlag;
        int i11 = i10 + 58;
        bArr[i10 + 57] = this.field_11_filter;
        byte[] bArr2 = this.field_12_data;
        System.arraycopy(bArr2, 0, bArr, i11, bArr2.length);
        int length = i11 + this.field_12_data.length;
        int i12 = length - i10;
        escherSerializationListener.afterRecordSerialize(length, getRecordId(), i12, this);
        return i12;
    }

    public void setBoundaryHeight(int i10) {
        this.field_6_boundaryHeight = i10;
    }

    public void setBoundaryLeft(int i10) {
        this.field_4_boundaryLeft = i10;
    }

    public void setBoundaryTop(int i10) {
        this.field_3_boundaryTop = i10;
    }

    public void setBoundaryWidth(int i10) {
        this.field_5_boundaryWidth = i10;
    }

    public void setCacheOfSavedSize(int i10) {
        this.field_9_cacheOfSavedSize = i10;
    }

    public void setCacheOfSize(int i10) {
        this.field_2_cacheOfSize = i10;
    }

    public void setCompressionFlag(byte b) {
        this.field_10_compressionFlag = b;
    }

    public void setData(byte[] bArr) {
        this.field_12_data = bArr;
    }

    public void setFilter(byte b) {
        this.field_11_filter = b;
    }

    public void setHeight(int i10) {
        this.field_8_height = i10;
    }

    public void setSecondaryUID(byte[] bArr) {
        this.field_1_secondaryUID = bArr;
    }

    public void setWidth(int i10) {
        this.field_7_width = i10;
    }

    @Override // org.apache.poi.ddf.EscherBlipRecord
    public String toString() {
        String string;
        String property = System.getProperty("line.separator");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            HexDump.dump(this.field_12_data, 0L, byteArrayOutputStream, 0);
            string = byteArrayOutputStream.toString();
        } catch (Exception e) {
            string = e.toString();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getClass().getName());
        sb2.append(":");
        sb2.append(property);
        sb2.append("  RecordId: 0x");
        sb2.append(HexDump.toHex(getRecordId()));
        sb2.append(property);
        sb2.append("  Version: 0x");
        sb2.append(HexDump.toHex(getVersion()));
        sb2.append(property);
        sb2.append("  Instance: 0x");
        sb2.append(HexDump.toHex(getInstance()));
        sb2.append(property);
        sb2.append("  Secondary UID: ");
        sb2.append(HexDump.toHex(this.field_1_secondaryUID));
        sb2.append(property);
        sb2.append("  CacheOfSize: ");
        C0542c0.q(sb2, this.field_2_cacheOfSize, property, "  BoundaryTop: ");
        C0542c0.q(sb2, this.field_3_boundaryTop, property, "  BoundaryLeft: ");
        C0542c0.q(sb2, this.field_4_boundaryLeft, property, "  BoundaryWidth: ");
        C0542c0.q(sb2, this.field_5_boundaryWidth, property, "  BoundaryHeight: ");
        C0542c0.q(sb2, this.field_6_boundaryHeight, property, "  X: ");
        C0542c0.q(sb2, this.field_7_width, property, "  Y: ");
        C0542c0.q(sb2, this.field_8_height, property, "  CacheOfSavedSize: ");
        C0542c0.q(sb2, this.field_9_cacheOfSavedSize, property, "  CompressionFlag: ");
        C0542c0.q(sb2, this.field_10_compressionFlag, property, "  Filter: ");
        N2.j(sb2, this.field_11_filter, property, "  Data:", property);
        sb2.append(string);
        return sb2.toString();
    }

    @Override // org.apache.poi.ddf.EscherBlipRecord, org.apache.poi.ddf.EscherRecord
    public String toXml(String str) {
        String string;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            HexDump.dump(this.field_12_data, 0L, byteArrayOutputStream, 0);
            string = byteArrayOutputStream.toString();
        } catch (Exception e) {
            string = e.toString();
        }
        StringBuilder sbG = a.g(str);
        sbG.append(formatXmlRecordHeader(getClass().getSimpleName(), HexDump.toHex(getRecordId()), HexDump.toHex(getVersion()), HexDump.toHex(getInstance())));
        sbG.append(str);
        sbG.append("\t<SecondaryUID>0x");
        sbG.append(HexDump.toHex(this.field_1_secondaryUID));
        sbG.append("</SecondaryUID>\n");
        sbG.append(str);
        sbG.append("\t<CacheOfSize>");
        N2.j(sbG, this.field_2_cacheOfSize, "</CacheOfSize>\n", str, "\t<BoundaryTop>");
        N2.j(sbG, this.field_3_boundaryTop, "</BoundaryTop>\n", str, "\t<BoundaryLeft>");
        N2.j(sbG, this.field_4_boundaryLeft, "</BoundaryLeft>\n", str, "\t<BoundaryWidth>");
        N2.j(sbG, this.field_5_boundaryWidth, "</BoundaryWidth>\n", str, "\t<BoundaryHeight>");
        N2.j(sbG, this.field_6_boundaryHeight, "</BoundaryHeight>\n", str, "\t<X>");
        N2.j(sbG, this.field_7_width, "</X>\n", str, "\t<Y>");
        N2.j(sbG, this.field_8_height, "</Y>\n", str, "\t<CacheOfSavedSize>");
        N2.j(sbG, this.field_9_cacheOfSavedSize, "</CacheOfSavedSize>\n", str, "\t<CompressionFlag>");
        N2.j(sbG, this.field_10_compressionFlag, "</CompressionFlag>\n", str, "\t<Filter>");
        N2.j(sbG, this.field_11_filter, "</Filter>\n", str, "\t<Data>");
        X.o(sbG, string, "</Data>\n", str, "</");
        sbG.append(getClass().getSimpleName());
        sbG.append(">\n");
        return sbG.toString();
    }
}
