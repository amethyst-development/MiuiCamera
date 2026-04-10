package org.apache.poi.hpsf;

import org.apache.poi.util.Internal;
import org.apache.poi.util.LittleEndian;

/* JADX INFO: loaded from: classes7.dex */
@Internal
class Blob {
    private byte[] _value;

    public Blob(byte[] bArr, int i10) {
        int i11 = LittleEndian.getInt(bArr, i10);
        if (i11 == 0) {
            this._value = new byte[0];
        } else {
            this._value = LittleEndian.getByteArray(bArr, i10 + 4, i11);
        }
    }

    public int getSize() {
        return this._value.length + 4;
    }
}
