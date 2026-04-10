package org.apache.poi.hpsf;

import java.io.IOException;
import java.io.OutputStream;
import org.apache.poi.util.LittleEndian;

/* JADX INFO: loaded from: classes7.dex */
class Filetime {
    static final int SIZE = 8;
    private int _dwHighDateTime;
    private int _dwLowDateTime;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Filetime(byte[] bArr, int i10) {
        this._dwLowDateTime = LittleEndian.getInt(bArr, i10);
        this._dwHighDateTime = LittleEndian.getInt(bArr, i10 + 4);
    }

    public long getHigh() {
        return this._dwHighDateTime;
    }

    public long getLow() {
        return this._dwLowDateTime;
    }

    public byte[] toByteArray() {
        byte[] bArr = new byte[8];
        LittleEndian.putInt(bArr, 0, this._dwLowDateTime);
        LittleEndian.putInt(bArr, 4, this._dwHighDateTime);
        return bArr;
    }

    public int write(OutputStream outputStream) throws IOException {
        LittleEndian.putInt(this._dwLowDateTime, outputStream);
        LittleEndian.putInt(this._dwHighDateTime, outputStream);
        return 8;
    }

    public Filetime(int i10, int i11) {
        this._dwLowDateTime = i10;
        this._dwHighDateTime = i11;
    }
}
