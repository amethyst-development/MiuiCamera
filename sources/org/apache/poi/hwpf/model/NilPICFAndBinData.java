package org.apache.poi.hwpf.model;

import A.C0594m2;
import org.apache.poi.util.ArrayUtil;
import org.apache.poi.util.LittleEndian;
import org.apache.poi.util.POILogFactory;
import org.apache.poi.util.POILogger;

/* JADX INFO: loaded from: classes7.dex */
public class NilPICFAndBinData {
    private static final POILogger log = POILogFactory.getLogger(NilPICFAndBinData.class);
    private byte[] _binData;

    public NilPICFAndBinData(byte[] bArr, int i10) {
        fillFields(bArr, i10);
    }

    public void fillFields(byte[] bArr, int i10) {
        int i11 = LittleEndian.getInt(bArr, i10);
        int uShort = LittleEndian.getUShort(bArr, i10 + 4);
        if (uShort != 68) {
            log.log(5, "NilPICFAndBinData at offset ", Integer.valueOf(i10), C0594m2.h(new StringBuilder(" cbHeader 0x"), " != 0x44", uShort));
        }
        int i12 = i10 + uShort;
        this._binData = ArrayUtil.copyOfRange(bArr, i12, (i11 - uShort) + i12);
    }

    public byte[] getBinData() {
        return this._binData;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public byte[] serialize() {
        byte[] bArr = this._binData;
        byte[] bArr2 = new byte[bArr.length + 68];
        LittleEndian.putInt(bArr2, 0, bArr.length + 68);
        byte[] bArr3 = this._binData;
        System.arraycopy(bArr3, 0, bArr2, 68, bArr3.length);
        return bArr2;
    }

    public int serialize(byte[] bArr, int i10) {
        LittleEndian.putInt(bArr, i10, this._binData.length + 68);
        byte[] bArr2 = this._binData;
        System.arraycopy(bArr2, 0, bArr, i10 + 68, bArr2.length);
        return this._binData.length + 68;
    }
}
