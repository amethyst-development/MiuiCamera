package org.apache.poi.hdf.extractor;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public final class StyleDescription {
    private static int CHARACTER_STYLE = 2;
    private static int PARAGRAPH_STYLE = 1;
    int _baseStyleIndex;
    CHP _chp;
    byte[] _chpx;
    int _numUPX;
    PAP _pap;
    byte[] _papx;
    int _styleTypeCode;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public StyleDescription() {
        this._pap = new PAP();
        this._chp = new CHP();
    }

    public int getBaseStyle() {
        return this._baseStyleIndex;
    }

    public CHP getCHP() {
        return this._chp;
    }

    public byte[] getCHPX() {
        return this._chpx;
    }

    public PAP getPAP() {
        return this._pap;
    }

    public byte[] getPAPX() {
        return this._papx;
    }

    public void setCHP(CHP chp) {
        this._chp = chp;
    }

    public void setPAP(PAP pap) {
        this._pap = pap;
    }

    public StyleDescription(byte[] bArr, int i10, boolean z4) {
        short sConvertBytesToShort;
        int i11;
        short sConvertBytesToShort2 = Utils.convertBytesToShort(bArr, 2);
        this._styleTypeCode = sConvertBytesToShort2 & 15;
        this._baseStyleIndex = (sConvertBytesToShort2 & 65520) >> 4;
        this._numUPX = Utils.convertBytesToShort(bArr, 4) & 15;
        if (z4) {
            sConvertBytesToShort = Utils.convertBytesToShort(bArr, i10);
            i11 = 2;
        } else {
            sConvertBytesToShort = bArr[i10];
            i11 = 1;
        }
        int i12 = ((sConvertBytesToShort + 1) * i11) + i11 + i10;
        int i13 = 0;
        for (int i14 = 0; i14 < this._numUPX; i14++) {
            int i15 = i12 + i13;
            int iConvertBytesToShort = Utils.convertBytesToShort(bArr, i15);
            int i16 = this._styleTypeCode;
            if (i16 == PARAGRAPH_STYLE) {
                if (i14 == 0) {
                    byte[] bArr2 = new byte[iConvertBytesToShort];
                    this._papx = bArr2;
                    System.arraycopy(bArr, i15 + 2, bArr2, 0, iConvertBytesToShort);
                } else if (i14 == 1) {
                    byte[] bArr3 = new byte[iConvertBytesToShort];
                    this._chpx = bArr3;
                    System.arraycopy(bArr, i15 + 2, bArr3, 0, iConvertBytesToShort);
                }
            } else if (i16 == CHARACTER_STYLE && i14 == 0) {
                byte[] bArr4 = new byte[iConvertBytesToShort];
                this._chpx = bArr4;
                System.arraycopy(bArr, i15 + 2, bArr4, 0, iConvertBytesToShort);
            }
            if (iConvertBytesToShort % 2 == 1) {
                iConvertBytesToShort++;
            }
            i13 += iConvertBytesToShort + 2;
        }
    }
}
