package org.apache.poi.util;

import A.C0644w3;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes7.dex */
public class ShortField implements FixedField {
    private final int _offset;
    private short _value;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ShortField(int i10) throws ArrayIndexOutOfBoundsException {
        if (i10 < 0) {
            throw new ArrayIndexOutOfBoundsException(C0644w3.i("Illegal offset: ", i10));
        }
        this._offset = i10;
    }

    public short get() {
        return this._value;
    }

    @Override // org.apache.poi.util.FixedField
    public void readFromBytes(byte[] bArr) throws ArrayIndexOutOfBoundsException {
        this._value = LittleEndian.getShort(bArr, this._offset);
    }

    @Override // org.apache.poi.util.FixedField
    public void readFromStream(InputStream inputStream) throws IOException {
        this._value = LittleEndian.readShort(inputStream);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void set(short s9) {
        this._value = s9;
    }

    @Override // org.apache.poi.util.FixedField
    public String toString() {
        return String.valueOf((int) this._value);
    }

    @Override // org.apache.poi.util.FixedField
    public void writeToBytes(byte[] bArr) throws ArrayIndexOutOfBoundsException {
        LittleEndian.putShort(bArr, this._offset, this._value);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void set(short s9, byte[] bArr) throws ArrayIndexOutOfBoundsException {
        this._value = s9;
        writeToBytes(bArr);
    }

    public ShortField(int i10, short s9) throws ArrayIndexOutOfBoundsException {
        this(i10);
        set(s9);
    }

    public ShortField(int i10, byte[] bArr) throws ArrayIndexOutOfBoundsException {
        this(i10);
        readFromBytes(bArr);
    }

    public ShortField(int i10, short s9, byte[] bArr) throws ArrayIndexOutOfBoundsException {
        this(i10);
        set(s9, bArr);
    }
}
