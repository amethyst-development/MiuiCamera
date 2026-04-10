package org.apache.poi.hdf.extractor;

import org.apache.poi.ddf.EscherProperties;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public final class TC {
    boolean _fBackward;
    boolean _fFirstMerged;
    boolean _fMerged;
    boolean _fRotateFont;
    boolean _fVertMerge;
    boolean _fVertRestart;
    boolean _fVertical;
    short _vertAlign;
    short[] _brcTop = new short[2];
    short[] _brcLeft = new short[2];
    short[] _brcBottom = new short[2];
    short[] _brcRight = new short[2];

    public static TC convertBytesToTC(byte[] bArr, int i10) {
        TC tc2 = new TC();
        short sConvertBytesToShort = Utils.convertBytesToShort(bArr, i10);
        tc2._fFirstMerged = (sConvertBytesToShort & 1) > 0;
        tc2._fMerged = (sConvertBytesToShort & 2) > 0;
        tc2._fVertical = (sConvertBytesToShort & 4) > 0;
        tc2._fBackward = (sConvertBytesToShort & 8) > 0;
        tc2._fRotateFont = (sConvertBytesToShort & 16) > 0;
        tc2._fVertMerge = (sConvertBytesToShort & 32) > 0;
        tc2._fVertRestart = (sConvertBytesToShort & 64) > 0;
        tc2._vertAlign = (short) ((sConvertBytesToShort & EscherProperties.FILL__FILLTYPE) >> 7);
        tc2._brcTop[0] = Utils.convertBytesToShort(bArr, i10 + 4);
        tc2._brcTop[1] = Utils.convertBytesToShort(bArr, i10 + 6);
        tc2._brcLeft[0] = Utils.convertBytesToShort(bArr, i10 + 8);
        tc2._brcLeft[1] = Utils.convertBytesToShort(bArr, i10 + 10);
        tc2._brcBottom[0] = Utils.convertBytesToShort(bArr, i10 + 12);
        tc2._brcBottom[1] = Utils.convertBytesToShort(bArr, i10 + 14);
        tc2._brcRight[0] = Utils.convertBytesToShort(bArr, i10 + 16);
        tc2._brcRight[1] = Utils.convertBytesToShort(bArr, i10 + 18);
        return tc2;
    }
}
