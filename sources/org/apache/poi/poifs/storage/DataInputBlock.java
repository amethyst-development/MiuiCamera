package org.apache.poi.poifs.storage;

/* JADX INFO: loaded from: classes7.dex */
public final class DataInputBlock {
    private final byte[] _buf;
    private int _maxIndex;
    private int _readIndex;

    public DataInputBlock(byte[] bArr, int i10) {
        this._buf = bArr;
        this._readIndex = i10;
        this._maxIndex = bArr.length;
    }

    private void readSpanning(DataInputBlock dataInputBlock, int i10, byte[] bArr) {
        System.arraycopy(dataInputBlock._buf, dataInputBlock._readIndex, bArr, 0, i10);
        int length = bArr.length - i10;
        System.arraycopy(this._buf, 0, bArr, i10, length);
        this._readIndex = length;
    }

    public int available() {
        return this._maxIndex - this._readIndex;
    }

    public void readFully(byte[] bArr, int i10, int i11) {
        System.arraycopy(this._buf, this._readIndex, bArr, i10, i11);
        this._readIndex += i11;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public int readIntLE() {
        int i10 = this._readIndex;
        byte[] bArr = this._buf;
        int i11 = bArr[i10] & 255;
        int i12 = bArr[i10 + 1] & 255;
        int i13 = bArr[i10 + 2] & 255;
        int i14 = bArr[i10 + 3] & 255;
        this._readIndex = i10 + 4;
        return (i14 << 24) + (i13 << 16) + (i12 << 8) + i11;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public long readLongLE() {
        int i10 = this._readIndex;
        byte[] bArr = this._buf;
        int i11 = bArr[i10] & 255;
        int i12 = bArr[i10 + 1] & 255;
        int i13 = bArr[i10 + 2] & 255;
        int i14 = bArr[i10 + 3] & 255;
        int i15 = bArr[i10 + 4] & 255;
        int i16 = bArr[i10 + 5] & 255;
        int i17 = bArr[i10 + 6] & 255;
        int i18 = bArr[i10 + 7] & 255;
        this._readIndex = i10 + 8;
        return (((long) i18) << 56) + (((long) i17) << 48) + (((long) i16) << 40) + (((long) i15) << 32) + (((long) i14) << 24) + ((long) (i13 << 16)) + ((long) (i12 << 8)) + ((long) i11);
    }

    public int readUByte() {
        byte[] bArr = this._buf;
        int i10 = this._readIndex;
        this._readIndex = i10 + 1;
        return bArr[i10] & 255;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public int readUShortLE() {
        int i10 = this._readIndex;
        byte[] bArr = this._buf;
        int i11 = bArr[i10] & 255;
        int i12 = bArr[i10 + 1] & 255;
        this._readIndex = i10 + 2;
        return (i12 << 8) + i11;
    }

    public int readUShortLE(DataInputBlock dataInputBlock) {
        int i10 = dataInputBlock._buf[r4.length - 1] & 255;
        byte[] bArr = this._buf;
        int i11 = this._readIndex;
        this._readIndex = i11 + 1;
        return ((bArr[i11] & 255) << 8) + i10;
    }

    public int readIntLE(DataInputBlock dataInputBlock, int i10) {
        byte[] bArr = new byte[4];
        readSpanning(dataInputBlock, i10, bArr);
        int i11 = bArr[0] & 255;
        int i12 = bArr[1] & 255;
        return ((bArr[3] & 255) << 24) + ((bArr[2] & 255) << 16) + (i12 << 8) + i11;
    }

    public long readLongLE(DataInputBlock dataInputBlock, int i10) {
        byte[] bArr = new byte[8];
        readSpanning(dataInputBlock, i10, bArr);
        int i11 = bArr[0] & 255;
        int i12 = bArr[1] & 255;
        int i13 = bArr[2] & 255;
        int i14 = bArr[3] & 255;
        int i15 = bArr[4] & 255;
        int i16 = bArr[5] & 255;
        return (((long) (bArr[7] & 255)) << 56) + (((long) (bArr[6] & 255)) << 48) + (((long) i16) << 40) + (((long) i15) << 32) + (((long) i14) << 24) + ((long) (i13 << 16)) + ((long) (i12 << 8)) + ((long) i11);
    }
}
