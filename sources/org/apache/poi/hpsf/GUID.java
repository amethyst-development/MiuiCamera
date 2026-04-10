package org.apache.poi.hpsf;

import org.apache.poi.util.Internal;
import org.apache.poi.util.LittleEndian;

/* JADX INFO: loaded from: classes7.dex */
@Internal
class GUID {
    static final int SIZE = 16;
    private int _data1;
    private short _data2;
    private short _data3;
    private long _data4;

    public GUID(byte[] bArr, int i10) {
        this._data1 = LittleEndian.getInt(bArr, i10);
        this._data2 = LittleEndian.getShort(bArr, i10 + 4);
        this._data3 = LittleEndian.getShort(bArr, i10 + 6);
        this._data4 = LittleEndian.getLong(bArr, i10 + 8);
    }
}
