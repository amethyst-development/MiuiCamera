package org.apache.poi.hssf.record;

import A.X;
import K2.j;
import java.io.ByteArrayInputStream;
import org.apache.poi.ss.formula.ptg.Area3DPtg;
import org.apache.poi.ss.formula.ptg.AreaPtg;
import org.apache.poi.ss.formula.ptg.Ptg;
import org.apache.poi.ss.formula.ptg.Ref3DPtg;
import org.apache.poi.ss.formula.ptg.RefPtg;
import org.apache.poi.util.HexDump;
import org.apache.poi.util.LittleEndianInput;
import org.apache.poi.util.LittleEndianInputStream;
import org.apache.poi.util.LittleEndianOutput;
import org.apache.poi.util.POILogFactory;
import org.apache.poi.util.POILogger;
import org.apache.poi.util.StringUtil;

/* JADX INFO: loaded from: classes7.dex */
public final class EmbeddedObjectRefSubRecord extends SubRecord {
    public static final short sid = 9;
    private int field_1_unknown_int;
    private Ptg field_2_refPtg;
    private byte[] field_2_unknownFormulaData;
    private boolean field_3_unicode_flag;
    private String field_4_ole_classname;
    private Byte field_4_unknownByte;
    private Integer field_5_stream_id;
    private byte[] field_6_unknown;
    private static POILogger logger = POILogFactory.getLogger(EmbeddedObjectRefSubRecord.class);
    private static final byte[] EMPTY_BYTE_ARRAY = new byte[0];

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public EmbeddedObjectRefSubRecord() {
        this.field_2_unknownFormulaData = new byte[]{2, 108, 106, 22, 1};
        this.field_6_unknown = EMPTY_BYTE_ARRAY;
        this.field_4_ole_classname = null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private int getDataSize(int i10) {
        int i11 = i10 + 2;
        if (this.field_5_stream_id != null) {
            i11 = i10 + 6;
        }
        return i11 + this.field_6_unknown.length;
    }

    private int getStreamIDOffset(int i10) {
        int i11 = i10 + 6;
        String str = this.field_4_ole_classname;
        if (str != null) {
            i11 = i10 + 9;
            int length = str.length();
            if (length > 0) {
                int i12 = i10 + 10;
                i11 = this.field_3_unicode_flag ? (length * 2) + i12 : i12 + length;
            }
        }
        return i11 % 2 != 0 ? i11 + 1 : i11;
    }

    private static byte[] readRawData(LittleEndianInput littleEndianInput, int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException(j.g(i10, "Negative size (", ")"));
        }
        if (i10 == 0) {
            return EMPTY_BYTE_ARRAY;
        }
        byte[] bArr = new byte[i10];
        littleEndianInput.readFully(bArr);
        return bArr;
    }

    private static Ptg readRefPtg(byte[] bArr) {
        LittleEndianInputStream littleEndianInputStream = new LittleEndianInputStream(new ByteArrayInputStream(bArr));
        byte b = littleEndianInputStream.readByte();
        if (b == 36) {
            return new RefPtg(littleEndianInputStream);
        }
        if (b == 37) {
            return new AreaPtg(littleEndianInputStream);
        }
        if (b == 58) {
            return new Ref3DPtg(littleEndianInputStream);
        }
        if (b != 59) {
            return null;
        }
        return new Area3DPtg(littleEndianInputStream);
    }

    @Override // org.apache.poi.hssf.record.SubRecord
    public Object clone() {
        return this;
    }

    public String getOLEClassName() {
        return this.field_4_ole_classname;
    }

    public byte[] getObjectData() {
        return this.field_6_unknown;
    }

    public short getSid() {
        return (short) 9;
    }

    public Integer getStreamId() {
        return this.field_5_stream_id;
    }

    @Override // org.apache.poi.hssf.record.SubRecord
    public void serialize(LittleEndianOutput littleEndianOutput) {
        Ptg ptg = this.field_2_refPtg;
        int length = ptg == null ? this.field_2_unknownFormulaData.length : ptg.getSize();
        int streamIDOffset = getStreamIDOffset(length);
        int dataSize = getDataSize(streamIDOffset);
        littleEndianOutput.writeShort(9);
        littleEndianOutput.writeShort(dataSize);
        littleEndianOutput.writeShort(streamIDOffset);
        littleEndianOutput.writeShort(length);
        littleEndianOutput.writeInt(this.field_1_unknown_int);
        Ptg ptg2 = this.field_2_refPtg;
        if (ptg2 == null) {
            littleEndianOutput.write(this.field_2_unknownFormulaData);
        } else {
            ptg2.write(littleEndianOutput);
        }
        int i10 = length + 12;
        if (this.field_4_ole_classname != null) {
            littleEndianOutput.writeByte(3);
            int length2 = this.field_4_ole_classname.length();
            littleEndianOutput.writeShort(length2);
            int i11 = length + 15;
            if (length2 > 0) {
                littleEndianOutput.writeByte(this.field_3_unicode_flag ? 1 : 0);
                int i12 = length + 16;
                if (this.field_3_unicode_flag) {
                    StringUtil.putUnicodeLE(this.field_4_ole_classname, littleEndianOutput);
                    i10 = (length2 * 2) + i12;
                } else {
                    StringUtil.putCompressedUnicode(this.field_4_ole_classname, littleEndianOutput);
                    i10 = length2 + i12;
                }
            } else {
                i10 = i11;
            }
        }
        int i13 = streamIDOffset - (i10 - 6);
        if (i13 != 0) {
            if (i13 != 1) {
                throw new IllegalStateException(X.g(streamIDOffset, i10, "Bad padding calculation (", ", ", ")"));
            }
            Byte b = this.field_4_unknownByte;
            littleEndianOutput.writeByte(b == null ? 0 : b.intValue());
        }
        Integer num = this.field_5_stream_id;
        if (num != null) {
            littleEndianOutput.writeInt(num.intValue());
        }
        littleEndianOutput.write(this.field_6_unknown);
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("[ftPictFmla]\n    .f2unknown     = ");
        stringBuffer.append(HexDump.intToHex(this.field_1_unknown_int));
        stringBuffer.append("\n");
        if (this.field_2_refPtg == null) {
            stringBuffer.append("    .f3unknown     = ");
            stringBuffer.append(HexDump.toHex(this.field_2_unknownFormulaData));
            stringBuffer.append("\n");
        } else {
            stringBuffer.append("    .formula       = ");
            stringBuffer.append(this.field_2_refPtg.toString());
            stringBuffer.append("\n");
        }
        if (this.field_4_ole_classname != null) {
            stringBuffer.append("    .unicodeFlag   = ");
            stringBuffer.append(this.field_3_unicode_flag);
            stringBuffer.append("\n    .oleClassname  = ");
            stringBuffer.append(this.field_4_ole_classname);
            stringBuffer.append("\n");
        }
        if (this.field_4_unknownByte != null) {
            stringBuffer.append("    .f4unknown   = ");
            stringBuffer.append(HexDump.byteToHex(this.field_4_unknownByte.intValue()));
            stringBuffer.append("\n");
        }
        if (this.field_5_stream_id != null) {
            stringBuffer.append("    .streamId      = ");
            stringBuffer.append(HexDump.intToHex(this.field_5_stream_id.intValue()));
            stringBuffer.append("\n");
        }
        if (this.field_6_unknown.length > 0) {
            stringBuffer.append("    .f7unknown     = ");
            stringBuffer.append(HexDump.toHex(this.field_6_unknown));
            stringBuffer.append("\n");
        }
        stringBuffer.append("[/ftPictFmla]");
        return stringBuffer.toString();
    }

    @Override // org.apache.poi.hssf.record.SubRecord
    public int getDataSize() {
        Ptg ptg = this.field_2_refPtg;
        return getDataSize(getStreamIDOffset(ptg == null ? this.field_2_unknownFormulaData.length : ptg.getSize()));
    }

    /* JADX DEBUG: Multi-variable search result rejected for r6v5, resolved type: boolean */
    /* JADX WARN: Multi-variable type inference failed */
    public EmbeddedObjectRefSubRecord(LittleEndianInput littleEndianInput, int i10) {
        int i11;
        int i12 = (i10 - 2) - littleEndianInput.readShort();
        int uShort = littleEndianInput.readUShort();
        this.field_1_unknown_int = littleEndianInput.readInt();
        byte[] rawData = readRawData(littleEndianInput, uShort);
        int i13 = (i10 - 8) - uShort;
        Ptg refPtg = readRefPtg(rawData);
        this.field_2_refPtg = refPtg;
        if (refPtg == null) {
            this.field_2_unknownFormulaData = rawData;
        } else {
            this.field_2_unknownFormulaData = null;
        }
        int i14 = 0;
        if (i13 >= i12 + 3) {
            if (littleEndianInput.readByte() == 3) {
                int uShort2 = littleEndianInput.readUShort();
                if (uShort2 > 0) {
                    boolean z4 = (littleEndianInput.readByte() & 1) != 0;
                    this.field_3_unicode_flag = z4;
                    if (z4) {
                        this.field_4_ole_classname = StringUtil.readUnicodeLE(littleEndianInput, uShort2);
                        i11 = (uShort2 * 2) + 4;
                    } else {
                        this.field_4_ole_classname = StringUtil.readCompressedUnicode(littleEndianInput, uShort2);
                        i11 = uShort2 + 4;
                    }
                    i14 = i11;
                } else {
                    this.field_4_ole_classname = "";
                    i14 = 3;
                }
            } else {
                throw new RecordFormatException("Expected byte 0x03 here");
            }
        } else {
            this.field_4_ole_classname = null;
        }
        int i15 = i13 - i14;
        if ((i14 + uShort) % 2 != 0) {
            byte b = littleEndianInput.readByte();
            i15--;
            if (this.field_2_refPtg != null && this.field_4_ole_classname == null) {
                this.field_4_unknownByte = Byte.valueOf(b);
            }
        }
        int i16 = i15 - i12;
        if (i16 > 0) {
            logger.log(7, "Discarding " + i16 + " unexpected padding bytes ");
            readRawData(littleEndianInput, i16);
            i15 -= i16;
        }
        if (i12 >= 4) {
            this.field_5_stream_id = Integer.valueOf(littleEndianInput.readInt());
            i15 -= 4;
        } else {
            this.field_5_stream_id = null;
        }
        this.field_6_unknown = readRawData(littleEndianInput, i15);
    }
}
