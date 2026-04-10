package org.apache.poi.hdf.model.hdftypes;

import org.apache.poi.util.LittleEndian;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public final class PAPFormattedDiskPage extends FormattedDiskPage {
    public PAPFormattedDiskPage(byte[] bArr) {
        super(bArr);
    }

    @Override // org.apache.poi.hdf.model.hdftypes.FormattedDiskPage
    public byte[] getGrpprl(int i10) {
        int unsignedByte;
        int unsignedByte2 = LittleEndian.getUnsignedByte(this._fkp, (i10 * 13) + ((this._crun + 1) * 4)) * 2;
        int unsignedByte3 = LittleEndian.getUnsignedByte(this._fkp, unsignedByte2) * 2;
        if (unsignedByte3 == 0) {
            unsignedByte2++;
            unsignedByte = LittleEndian.getUnsignedByte(this._fkp, unsignedByte2) * 2;
        } else {
            unsignedByte = unsignedByte3 - 1;
        }
        byte[] bArr = new byte[unsignedByte];
        System.arraycopy(this._fkp, unsignedByte2 + 1, bArr, 0, unsignedByte);
        return bArr;
    }
}
