package org.apache.poi.ddf;

import A.X;
import androidx.constraintlayout.core.a;
import java.awt.Dimension;
import java.awt.Rectangle;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.zip.InflaterInputStream;
import org.apache.poi.util.HexDump;
import org.apache.poi.util.LittleEndian;
import org.apache.poi.util.POILogFactory;
import org.apache.poi.util.POILogger;

/* JADX INFO: loaded from: classes7.dex */
public final class EscherMetafileBlip extends EscherBlipRecord {
    private static final int HEADER_SIZE = 8;
    public static final short RECORD_ID_EMF = -4070;
    public static final short RECORD_ID_PICT = -4068;
    public static final short RECORD_ID_WMF = -4069;
    public static final short SIGNATURE_EMF = 15680;
    public static final short SIGNATURE_PICT = 21536;
    public static final short SIGNATURE_WMF = 8544;
    private static final POILogger log = POILogFactory.getLogger(EscherMetafileBlip.class);
    private byte[] field_1_UID;
    private byte[] field_2_UID;
    private int field_2_cb;
    private int field_3_rcBounds_x1;
    private int field_3_rcBounds_x2;
    private int field_3_rcBounds_y1;
    private int field_3_rcBounds_y2;
    private int field_4_ptSize_h;
    private int field_4_ptSize_w;
    private int field_5_cbSave;
    private byte field_6_fCompression;
    private byte field_7_fFilter;
    private byte[] raw_pictureData;
    private byte[] remainingData;

    private static byte[] inflatePictureData(byte[] bArr) {
        try {
            InflaterInputStream inflaterInputStream = new InflaterInputStream(new ByteArrayInputStream(bArr));
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr2 = new byte[4096];
            while (true) {
                int i10 = inflaterInputStream.read(bArr2);
                if (i10 <= 0) {
                    return byteArrayOutputStream.toByteArray();
                }
                byteArrayOutputStream.write(bArr2, 0, i10);
            }
        } catch (IOException e) {
            log.log(5, (Object) "Possibly corrupt compression or non-compressed data", (Throwable) e);
            return bArr;
        }
    }

    @Override // org.apache.poi.ddf.EscherBlipRecord, org.apache.poi.ddf.EscherRecord
    public int fillFields(byte[] bArr, int i10, EscherRecordFactory escherRecordFactory) {
        int header = readHeader(bArr, i10);
        byte[] bArr2 = new byte[16];
        this.field_1_UID = bArr2;
        System.arraycopy(bArr, i10 + 8, bArr2, 0, 16);
        int i11 = i10 + 24;
        if ((getOptions() ^ getSignature()) == 16) {
            byte[] bArr3 = new byte[16];
            this.field_2_UID = bArr3;
            System.arraycopy(bArr, i11, bArr3, 0, 16);
            i11 = i10 + 40;
        }
        this.field_2_cb = LittleEndian.getInt(bArr, i11);
        this.field_3_rcBounds_x1 = LittleEndian.getInt(bArr, i11 + 4);
        this.field_3_rcBounds_y1 = LittleEndian.getInt(bArr, i11 + 8);
        this.field_3_rcBounds_x2 = LittleEndian.getInt(bArr, i11 + 12);
        this.field_3_rcBounds_y2 = LittleEndian.getInt(bArr, i11 + 16);
        this.field_4_ptSize_w = LittleEndian.getInt(bArr, i11 + 20);
        this.field_4_ptSize_h = LittleEndian.getInt(bArr, i11 + 24);
        int i12 = LittleEndian.getInt(bArr, i11 + 28);
        this.field_5_cbSave = i12;
        this.field_6_fCompression = bArr[i11 + 32];
        this.field_7_fFilter = bArr[i11 + 33];
        int i13 = i11 + 34;
        byte[] bArr4 = new byte[i12];
        this.raw_pictureData = bArr4;
        System.arraycopy(bArr, i13, bArr4, 0, i12);
        int i14 = i13 + this.field_5_cbSave;
        if (this.field_6_fCompression == 0) {
            this.field_pictureData = inflatePictureData(this.raw_pictureData);
        } else {
            this.field_pictureData = this.raw_pictureData;
        }
        int i15 = (header - i14) + i10 + 8;
        if (i15 > 0) {
            byte[] bArr5 = new byte[i15];
            this.remainingData = bArr5;
            System.arraycopy(bArr, i14, bArr5, 0, i15);
        }
        return header + 8;
    }

    public Rectangle getBounds() {
        int i10 = this.field_3_rcBounds_x1;
        int i11 = this.field_3_rcBounds_y1;
        return new Rectangle(i10, i11, this.field_3_rcBounds_x2 - i10, this.field_3_rcBounds_y2 - i11);
    }

    public int getCompressedSize() {
        return this.field_5_cbSave;
    }

    public byte[] getPrimaryUID() {
        return this.field_2_UID;
    }

    @Override // org.apache.poi.ddf.EscherBlipRecord, org.apache.poi.ddf.EscherRecord
    public int getRecordSize() {
        int length = this.raw_pictureData.length + 58;
        byte[] bArr = this.remainingData;
        if (bArr != null) {
            length += bArr.length;
        }
        return (getOptions() ^ getSignature()) == 16 ? length + this.field_2_UID.length : length;
    }

    public byte[] getRemainingData() {
        return this.remainingData;
    }

    public short getSignature() {
        switch (getRecordId()) {
            case -4070:
                return (short) 15680;
            case -4069:
                return (short) 8544;
            case -4068:
                return (short) 21536;
            default:
                log.log(5, "Unknown metafile: " + ((int) getRecordId()));
                return (short) 0;
        }
    }

    public Dimension getSizeEMU() {
        return new Dimension(this.field_4_ptSize_w, this.field_4_ptSize_h);
    }

    public byte[] getUID() {
        return this.field_1_UID;
    }

    public int getUncompressedSize() {
        return this.field_2_cb;
    }

    public boolean isCompressed() {
        return this.field_6_fCompression == 0;
    }

    @Override // org.apache.poi.ddf.EscherBlipRecord, org.apache.poi.ddf.EscherRecord
    public int serialize(int i10, byte[] bArr, EscherSerializationListener escherSerializationListener) {
        escherSerializationListener.beforeRecordSerialize(i10, getRecordId(), this);
        LittleEndian.putShort(bArr, i10, getOptions());
        LittleEndian.putShort(bArr, i10 + 2, getRecordId());
        LittleEndian.putInt(bArr, i10 + 4, getRecordSize() - 8);
        int i11 = i10 + 8;
        byte[] bArr2 = this.field_1_UID;
        System.arraycopy(bArr2, 0, bArr, i11, bArr2.length);
        int length = i11 + this.field_1_UID.length;
        if ((getOptions() ^ getSignature()) == 16) {
            byte[] bArr3 = this.field_2_UID;
            System.arraycopy(bArr3, 0, bArr, length, bArr3.length);
            length += this.field_2_UID.length;
        }
        LittleEndian.putInt(bArr, length, this.field_2_cb);
        LittleEndian.putInt(bArr, length + 4, this.field_3_rcBounds_x1);
        LittleEndian.putInt(bArr, length + 8, this.field_3_rcBounds_y1);
        LittleEndian.putInt(bArr, length + 12, this.field_3_rcBounds_x2);
        LittleEndian.putInt(bArr, length + 16, this.field_3_rcBounds_y2);
        LittleEndian.putInt(bArr, length + 20, this.field_4_ptSize_w);
        LittleEndian.putInt(bArr, length + 24, this.field_4_ptSize_h);
        LittleEndian.putInt(bArr, length + 28, this.field_5_cbSave);
        bArr[length + 32] = this.field_6_fCompression;
        bArr[length + 33] = this.field_7_fFilter;
        int i12 = length + 34;
        byte[] bArr4 = this.raw_pictureData;
        System.arraycopy(bArr4, 0, bArr, i12, bArr4.length);
        int length2 = i12 + this.raw_pictureData.length;
        byte[] bArr5 = this.remainingData;
        if (bArr5 != null) {
            System.arraycopy(bArr5, 0, bArr, length2, bArr5.length);
            int length3 = this.remainingData.length;
        }
        escherSerializationListener.afterRecordSerialize(getRecordSize() + i10, getRecordId(), getRecordSize(), this);
        return getRecordSize();
    }

    public void setBounds(Rectangle rectangle) {
        this.field_3_rcBounds_x1 = rectangle.x;
        this.field_3_rcBounds_y1 = rectangle.y;
        this.field_3_rcBounds_x2 = rectangle.x + rectangle.width;
        this.field_3_rcBounds_y2 = rectangle.y + rectangle.height;
    }

    public void setCompressed(boolean z4) {
        this.field_6_fCompression = z4 ? (byte) 0 : (byte) -2;
    }

    public void setCompressedSize(int i10) {
        this.field_5_cbSave = i10;
    }

    public void setPrimaryUID(byte[] bArr) {
        this.field_2_UID = bArr;
    }

    public void setSizeEMU(Dimension dimension) {
        this.field_4_ptSize_w = dimension.width;
        this.field_4_ptSize_h = dimension.height;
    }

    public void setUID(byte[] bArr) {
        this.field_1_UID = bArr;
    }

    public void setUncompressedSize(int i10) {
        this.field_2_cb = i10;
    }

    @Override // org.apache.poi.ddf.EscherBlipRecord
    public String toString() {
        String str;
        String str2;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(EscherMetafileBlip.class.getName());
        sb2.append(":\n  RecordId: 0x");
        sb2.append(HexDump.toHex(getRecordId()));
        sb2.append("\n  Version: 0x");
        sb2.append(HexDump.toHex(getVersion()));
        sb2.append("\n  Instance: 0x");
        sb2.append(HexDump.toHex(getInstance()));
        sb2.append("\n  UID: 0x");
        sb2.append(HexDump.toHex(this.field_1_UID));
        sb2.append('\n');
        if (this.field_2_UID == null) {
            str = "";
        } else {
            str = "  UID2: 0x" + HexDump.toHex(this.field_2_UID) + '\n';
        }
        sb2.append(str);
        sb2.append("  Uncompressed Size: ");
        sb2.append(HexDump.toHex(this.field_2_cb));
        sb2.append("\n  Bounds: ");
        sb2.append(getBounds());
        sb2.append("\n  Size in EMU: ");
        sb2.append(getSizeEMU());
        sb2.append("\n  Compressed Size: ");
        sb2.append(HexDump.toHex(this.field_5_cbSave));
        sb2.append("\n  Compression: ");
        sb2.append(HexDump.toHex(this.field_6_fCompression));
        sb2.append("\n  Filter: ");
        sb2.append(HexDump.toHex(this.field_7_fFilter));
        sb2.append("\n  Extra Data:\n");
        if (this.remainingData == null) {
            str2 = null;
        } else {
            str2 = "\n Remaining Data: " + HexDump.toHex(this.remainingData, 32);
        }
        sb2.append(str2);
        return sb2.toString();
    }

    @Override // org.apache.poi.ddf.EscherBlipRecord, org.apache.poi.ddf.EscherRecord
    public String toXml(String str) {
        String str2;
        StringBuilder sbG = a.g(str);
        sbG.append(formatXmlRecordHeader("EscherMetafileBlip", HexDump.toHex(getRecordId()), HexDump.toHex(getVersion()), HexDump.toHex(getInstance())));
        sbG.append(str);
        sbG.append("\t<UID>0x");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(HexDump.toHex(this.field_1_UID));
        sb2.append('\n');
        if (this.field_2_UID == null) {
            str2 = "";
        } else {
            str2 = "  UID2: 0x" + HexDump.toHex(this.field_2_UID) + '\n';
        }
        sb2.append(str2);
        sbG.append(sb2.toString());
        sbG.append("</UID>\n");
        sbG.append(str);
        sbG.append("\t<UncompressedSize>0x");
        sbG.append(HexDump.toHex(this.field_2_cb));
        sbG.append("</UncompressedSize>\n");
        sbG.append(str);
        sbG.append("\t<Bounds>");
        sbG.append(getBounds());
        sbG.append("</Bounds>\n");
        sbG.append(str);
        sbG.append("\t<SizeInEMU>");
        sbG.append(getSizeEMU());
        X.n(sbG, "</SizeInEMU>\n", str, "\t<CompressedSize>0x");
        sbG.append(HexDump.toHex(this.field_5_cbSave));
        sbG.append("</CompressedSize>\n");
        sbG.append(str);
        sbG.append("\t<Compression>0x");
        sbG.append(HexDump.toHex(this.field_6_fCompression));
        sbG.append("</Compression>\n");
        sbG.append(str);
        sbG.append("\t<Filter>0x");
        sbG.append(HexDump.toHex(this.field_7_fFilter));
        sbG.append("</Filter>\n");
        sbG.append(str);
        sbG.append("\t<ExtraData></ExtraData>\n");
        sbG.append(str);
        sbG.append("\t<RemainingData>0x");
        sbG.append(HexDump.toHex(this.remainingData, 32));
        sbG.append("</RemainingData>\n");
        sbG.append(str);
        sbG.append("</EscherMetafileBlip>\n");
        return sbG.toString();
    }
}
