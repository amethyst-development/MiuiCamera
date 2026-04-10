package org.apache.poi.hdf.model.hdftypes;

import org.apache.poi.util.LittleEndian;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public final class DocumentProperties implements HDFType {
    public int _epc;
    public boolean _fFacingPages;
    public int _fpc;
    public int _nEdn;
    public int _nFtn;
    public int _rncEdn;
    public int _rncFtn;

    public DocumentProperties(byte[] bArr) {
        byte b = bArr[0];
        this._fFacingPages = (b & 1) > 0;
        this._fpc = (b & 96) >> 5;
        short s9 = LittleEndian.getShort(bArr, 2);
        this._rncFtn = s9 & 3;
        this._nFtn = ((short) (s9 & 65532)) >> 2;
        short s10 = LittleEndian.getShort(bArr, 52);
        this._rncEdn = s10 & 3;
        this._nEdn = ((short) (s10 & 65532)) >> 2;
        this._epc = LittleEndian.getShort(bArr, 54) & 3;
    }
}
