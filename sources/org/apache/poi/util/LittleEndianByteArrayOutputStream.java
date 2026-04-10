package org.apache.poi.util;

import A.C0542c0;
import Mf.f;

/* JADX INFO: loaded from: classes7.dex */
public final class LittleEndianByteArrayOutputStream implements LittleEndianOutput, DelayableLittleEndianOutput {
    private final byte[] _buf;
    private final int _endIndex;
    private int _writeIndex;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public LittleEndianByteArrayOutputStream(byte[] bArr, int i10, int i11) {
        if (i10 < 0 || i10 > bArr.length) {
            throw new IllegalArgumentException(C0542c0.k(f.g(i10, "Specified startOffset (", ") is out of allowable range (0.."), ")", bArr.length));
        }
        this._buf = bArr;
        this._writeIndex = i10;
        int i12 = i11 + i10;
        this._endIndex = i12;
        if (i12 < i10 || i12 > bArr.length) {
            StringBuilder sbG = f.g(i12, "calculated end index (", ") is out of allowable range (");
            sbG.append(this._writeIndex);
            sbG.append("..");
            throw new IllegalArgumentException(C0542c0.k(sbG, ")", bArr.length));
        }
    }

    private void checkPosition(int i10) {
        if (i10 > this._endIndex - this._writeIndex) {
            throw new RuntimeException("Buffer overrun");
        }
    }

    @Override // org.apache.poi.util.DelayableLittleEndianOutput
    public LittleEndianOutput createDelayedOutput(int i10) {
        checkPosition(i10);
        LittleEndianByteArrayOutputStream littleEndianByteArrayOutputStream = new LittleEndianByteArrayOutputStream(this._buf, this._writeIndex, i10);
        this._writeIndex += i10;
        return littleEndianByteArrayOutputStream;
    }

    public int getWriteIndex() {
        return this._writeIndex;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.apache.poi.util.LittleEndianOutput
    public void write(byte[] bArr) {
        int length = bArr.length;
        checkPosition(length);
        System.arraycopy(bArr, 0, this._buf, this._writeIndex, length);
        this._writeIndex += length;
    }

    @Override // org.apache.poi.util.LittleEndianOutput
    public void writeByte(int i10) {
        checkPosition(1);
        byte[] bArr = this._buf;
        int i11 = this._writeIndex;
        this._writeIndex = i11 + 1;
        bArr[i11] = (byte) i10;
    }

    @Override // org.apache.poi.util.LittleEndianOutput
    public void writeDouble(double d) {
        writeLong(Double.doubleToLongBits(d));
    }

    @Override // org.apache.poi.util.LittleEndianOutput
    public void writeInt(int i10) {
        checkPosition(4);
        int i11 = this._writeIndex;
        byte[] bArr = this._buf;
        bArr[i11] = (byte) (i10 & 255);
        bArr[i11 + 1] = (byte) ((i10 >>> 8) & 255);
        bArr[i11 + 2] = (byte) ((i10 >>> 16) & 255);
        bArr[i11 + 3] = (byte) ((i10 >>> 24) & 255);
        this._writeIndex = i11 + 4;
    }

    @Override // org.apache.poi.util.LittleEndianOutput
    public void writeLong(long j10) {
        writeInt((int) j10);
        writeInt((int) (j10 >> 32));
    }

    @Override // org.apache.poi.util.LittleEndianOutput
    public void writeShort(int i10) {
        checkPosition(2);
        int i11 = this._writeIndex;
        byte[] bArr = this._buf;
        bArr[i11] = (byte) (i10 & 255);
        bArr[i11 + 1] = (byte) ((i10 >>> 8) & 255);
        this._writeIndex = i11 + 2;
    }

    @Override // org.apache.poi.util.LittleEndianOutput
    public void write(byte[] bArr, int i10, int i11) {
        checkPosition(i11);
        System.arraycopy(bArr, i10, this._buf, this._writeIndex, i11);
        this._writeIndex += i11;
    }

    public LittleEndianByteArrayOutputStream(byte[] bArr, int i10) {
        this(bArr, i10, bArr.length - i10);
    }
}
