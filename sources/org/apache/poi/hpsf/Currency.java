package org.apache.poi.hpsf;

import org.apache.poi.util.Internal;
import org.apache.poi.util.LittleEndian;

/* JADX INFO: loaded from: classes7.dex */
@Internal
class Currency {
    static final int SIZE = 8;
    private byte[] _value;

    public Currency(byte[] bArr, int i10) {
        this._value = LittleEndian.getByteArray(bArr, i10, 8);
    }
}
