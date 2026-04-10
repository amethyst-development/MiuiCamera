package org.apache.poi.hpsf;

import org.apache.poi.util.Internal;
import org.apache.poi.util.LittleEndian;

/* JADX INFO: loaded from: classes7.dex */
@Internal
class Decimal {
    static final int SIZE = 16;
    private short field_1_wReserved;
    private byte field_2_scale;
    private byte field_3_sign;
    private int field_4_hi32;
    private long field_5_lo64;

    public Decimal(byte[] bArr, int i10) {
        this.field_1_wReserved = LittleEndian.getShort(bArr, i10);
        this.field_2_scale = bArr[i10 + 2];
        this.field_3_sign = bArr[i10 + 3];
        this.field_4_hi32 = LittleEndian.getInt(bArr, i10 + 4);
        this.field_5_lo64 = LittleEndian.getLong(bArr, i10 + 8);
    }
}
