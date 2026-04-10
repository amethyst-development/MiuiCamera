package org.apache.poi.hssf.record;

import org.apache.poi.util.ArrayUtil;
import org.apache.poi.util.LittleEndian;
import org.apache.poi.util.LittleEndianOutput;

/* JADX INFO: loaded from: classes7.dex */
public class DConRefRecord extends StandardRecord {
    public static final short sid = 81;
    private byte[] _unused;
    private int charCount;
    private int charType;
    private int firstCol;
    private int firstRow;
    private int lastCol;
    private int lastRow;
    private byte[] path;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public DConRefRecord(byte[] bArr) {
        if (LittleEndian.getShort(bArr, 0) != 81) {
            throw new RecordFormatException("incompatible sid.");
        }
        this.firstRow = LittleEndian.getUShort(bArr, 4);
        this.lastRow = LittleEndian.getUShort(bArr, 6);
        this.firstCol = LittleEndian.getUByte(bArr, 8);
        this.lastCol = LittleEndian.getUByte(bArr, 9);
        int uShort = LittleEndian.getUShort(bArr, 10);
        this.charCount = uShort;
        if (uShort < 2) {
            throw new RecordFormatException("Character count must be >= 2");
        }
        short uByte = LittleEndian.getUByte(bArr, 12);
        this.charType = uByte;
        int i10 = ((uByte & 1) + 1) * this.charCount;
        byte[] byteArray = LittleEndian.getByteArray(bArr, 13, i10);
        this.path = byteArray;
        int i11 = 13 + i10;
        if (byteArray[0] == 2) {
            this._unused = LittleEndian.getByteArray(bArr, i11, this.charType + 1);
        }
    }

    @Override // org.apache.poi.hssf.record.StandardRecord
    public int getDataSize() {
        byte[] bArr = this.path;
        int length = bArr.length + 9;
        return bArr[0] == 2 ? length + this._unused.length : length;
    }

    public int getFirstColumn() {
        return this.firstCol;
    }

    public int getFirstRow() {
        return this.firstRow;
    }

    public int getLastColumn() {
        return this.lastCol;
    }

    public int getLastRow() {
        return this.lastRow;
    }

    public byte[] getPath() {
        byte[] bArr = this.path;
        return ArrayUtil.copyOf(bArr, bArr.length);
    }

    public String getReadablePath() {
        byte[] bArr;
        if (this.path == null) {
            return null;
        }
        int i10 = 1;
        while (true) {
            bArr = this.path;
            if (bArr[i10] >= 32 || i10 >= bArr.length) {
                break;
            }
            i10++;
        }
        return new String(ArrayUtil.copyOfRange(bArr, i10, bArr.length)).replaceAll("\u0003", "/");
    }

    @Override // org.apache.poi.hssf.record.Record
    public short getSid() {
        return (short) 81;
    }

    public boolean isExternalRef() {
        return this.path[0] == 1;
    }

    @Override // org.apache.poi.hssf.record.StandardRecord
    public void serialize(LittleEndianOutput littleEndianOutput) {
        littleEndianOutput.writeShort(this.firstRow);
        littleEndianOutput.writeShort(this.lastRow);
        littleEndianOutput.writeByte(this.firstCol);
        littleEndianOutput.writeByte(this.lastCol);
        littleEndianOutput.writeShort(this.charCount);
        littleEndianOutput.writeByte(this.charType);
        littleEndianOutput.write(this.path);
        if (this.path[0] == 2) {
            littleEndianOutput.write(this._unused);
        }
    }

    @Override // org.apache.poi.hssf.record.Record
    public String toString() {
        return "[DCONREF]\n    .ref\n        .firstrow   = " + this.firstRow + "\n        .lastrow    = " + this.lastRow + "\n        .firstcol   = " + this.firstCol + "\n        .lastcol    = " + this.lastCol + "\n    .cch            = " + this.charCount + "\n    .stFile\n        .h          = " + this.charType + "\n        .rgb        = " + getReadablePath() + "\n[/DCONREF]\n";
    }

    public DConRefRecord(RecordInputStream recordInputStream) {
        if (recordInputStream.getSid() == 81) {
            this.firstRow = recordInputStream.readUShort();
            this.lastRow = recordInputStream.readUShort();
            this.firstCol = recordInputStream.readUByte();
            this.lastCol = recordInputStream.readUByte();
            this.charCount = recordInputStream.readUShort();
            int uByte = recordInputStream.readUByte() & 1;
            this.charType = uByte;
            byte[] bArr = new byte[(uByte + 1) * this.charCount];
            this.path = bArr;
            recordInputStream.readFully(bArr);
            if (this.path[0] == 2) {
                this._unused = recordInputStream.readRemainder();
                return;
            }
            return;
        }
        throw new RecordFormatException("Wrong sid: " + ((int) recordInputStream.getSid()));
    }
}
