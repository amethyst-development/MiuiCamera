package org.apache.poi.util;

import A.C0644w3;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes7.dex */
public class LongField implements FixedField {
    private final int _offset;
    private long _value;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public LongField(int i10) throws ArrayIndexOutOfBoundsException {
        if (i10 < 0) {
            throw new ArrayIndexOutOfBoundsException(C0644w3.i("Illegal offset: ", i10));
        }
        this._offset = i10;
    }

    public long get() {
        return this._value;
    }

    @Override // org.apache.poi.util.FixedField
    public void readFromBytes(byte[] bArr) throws ArrayIndexOutOfBoundsException {
        this._value = LittleEndian.getLong(bArr, this._offset);
    }

    @Override // org.apache.poi.util.FixedField
    public void readFromStream(InputStream inputStream) throws IOException {
        this._value = LittleEndian.readLong(inputStream);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void set(long j10) {
        this._value = j10;
    }

    @Override // org.apache.poi.util.FixedField
    public String toString() {
        return String.valueOf(this._value);
    }

    @Override // org.apache.poi.util.FixedField
    public void writeToBytes(byte[] bArr) throws ArrayIndexOutOfBoundsException {
        LittleEndian.putLong(bArr, this._offset, this._value);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void set(long j10, byte[] bArr) throws ArrayIndexOutOfBoundsException {
        this._value = j10;
        writeToBytes(bArr);
    }

    public LongField(int i10, long j10) throws ArrayIndexOutOfBoundsException {
        this(i10);
        set(j10);
    }

    public LongField(int i10, byte[] bArr) throws ArrayIndexOutOfBoundsException {
        this(i10);
        readFromBytes(bArr);
    }

    public LongField(int i10, long j10, byte[] bArr) throws ArrayIndexOutOfBoundsException {
        this(i10);
        set(j10, bArr);
    }
}
