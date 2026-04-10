package org.apache.poi.hdf.model.hdftypes;

import K2.j;
import java.util.Hashtable;
import org.apache.poi.hdf.extractor.Utils;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public final class ListTables implements HDFType {
    Hashtable _lists = new Hashtable();
    LFO[] _pllfo;

    public ListTables(byte[] bArr, byte[] bArr2) {
        initLST(bArr);
        initLFO(bArr2);
    }

    private int createLVL(byte[] bArr, int i10, LVL lvl) {
        lvl._iStartAt = Utils.convertBytesToInt(bArr, i10);
        lvl._nfc = bArr[i10 + 4];
        char c6 = bArr[i10 + 5];
        lvl._jc = (byte) (c6 & 3);
        lvl._fLegal = StyleSheet.getFlag(c6 & 4);
        lvl._fNoRestart = StyleSheet.getFlag(c6 & '\b');
        lvl._fPrev = StyleSheet.getFlag(c6 & 16);
        lvl._fPrevSpace = StyleSheet.getFlag(c6 & ' ');
        lvl._fWord6 = StyleSheet.getFlag(c6 & '@');
        System.arraycopy(bArr, i10 + 6, lvl._rgbxchNums, 0, 9);
        int i11 = i10 + 16;
        lvl._ixchFollow = bArr[i10 + 15];
        if (lvl._fWord6) {
            lvl._dxaSpace = Utils.convertBytesToInt(bArr, i11);
            lvl._dxaIndent = Utils.convertBytesToInt(bArr, i10 + 20);
        }
        int i12 = bArr[i10 + 24];
        int i13 = i10 + 26;
        int i14 = bArr[i10 + 25];
        byte[] bArr2 = new byte[i12];
        lvl._chpx = bArr2;
        lvl._papx = new byte[i14];
        System.arraycopy(bArr, i13, bArr2, 0, i12);
        System.arraycopy(bArr, i13 + i12, lvl._papx, 0, i14);
        int i15 = i14 + i12 + 2 + i13;
        int iConvertBytesToShort = Utils.convertBytesToShort(bArr, i15);
        int i16 = i15 + 2;
        lvl._xst = new char[iConvertBytesToShort];
        for (int i17 = 0; i17 < iConvertBytesToShort; i17++) {
            lvl._xst[i17] = (char) Utils.convertBytesToShort(bArr, (i17 * 2) + i16);
        }
        return ((iConvertBytesToShort * 2) + i16) - i10;
    }

    private void initLFO(byte[] bArr) {
        int iConvertBytesToInt = Utils.convertBytesToInt(bArr, 0);
        this._pllfo = new LFO[iConvertBytesToInt];
        for (int i10 = 0; i10 < iConvertBytesToInt; i10++) {
            LFO lfo = new LFO();
            int i11 = i10 * 16;
            lfo._lsid = Utils.convertBytesToInt(bArr, i11 + 4);
            int i12 = bArr[i11 + 16];
            lfo._clfolvl = i12;
            lfo._levels = new LFOLVL[i12];
            this._pllfo[i10] = lfo;
        }
        int i13 = (iConvertBytesToInt * 16) + 4;
        int i14 = 0;
        int iCreateLVL = 0;
        for (int i15 = 0; i15 < iConvertBytesToInt; i15++) {
            if (this._pllfo[i15]._clfolvl == 0) {
                i14++;
            } else {
                for (int i16 = 0; i16 < this._pllfo[i15]._clfolvl; i16++) {
                    int iC = j.c(i14, 8, i13, iCreateLVL);
                    LFOLVL lfolvl = new LFOLVL();
                    lfolvl._iStartAt = Utils.convertBytesToInt(bArr, iC);
                    int iConvertBytesToInt2 = Utils.convertBytesToInt(bArr, iC + 4);
                    lfolvl._ilvl = iConvertBytesToInt2;
                    lfolvl._fStartAt = StyleSheet.getFlag(iConvertBytesToInt2 & 16);
                    boolean flag = StyleSheet.getFlag(lfolvl._ilvl & 32);
                    lfolvl._fFormatting = flag;
                    lfolvl._ilvl &= 15;
                    i14++;
                    if (flag) {
                        int iC2 = j.c(i14, 8, i13, iCreateLVL);
                        LVL lvl = new LVL();
                        lfolvl._override = lvl;
                        iCreateLVL += createLVL(bArr, iC2, lvl);
                    }
                    this._pllfo[i15]._levels[i16] = lfolvl;
                }
            }
        }
    }

    private void initLST(byte[] bArr) {
        short sConvertBytesToShort = Utils.convertBytesToShort(bArr, 0);
        int iCreateLVL = 0;
        for (int i10 = 0; i10 < sConvertBytesToShort; i10++) {
            LST lst = new LST();
            int i11 = i10 * 28;
            lst._lsid = Utils.convertBytesToInt(bArr, i11 + 2);
            lst._tplc = Utils.convertBytesToInt(bArr, i11 + 6);
            System.arraycopy(bArr, i11 + 10, lst._rgistd, 0, 18);
            lst._fSimpleList = StyleSheet.getFlag(bArr[i11 + 28] & 1);
            this._lists.put(Integer.valueOf(lst._lsid), lst);
            if (lst._fSimpleList) {
                lst._levels = new LVL[1];
            } else {
                lst._levels = new LVL[9];
            }
            int i12 = 0;
            while (true) {
                LVL[] lvlArr = lst._levels;
                if (i12 < lvlArr.length) {
                    int iC = j.c(sConvertBytesToShort, 28, 2, iCreateLVL);
                    lvlArr[i12] = new LVL();
                    iCreateLVL += createLVL(bArr, iC, lst._levels[i12]);
                    i12++;
                }
            }
        }
    }

    public LVL getLevel(int i10, int i11) {
        LFO lfo = this._pllfo[i10 - 1];
        for (int i12 = 0; i12 < lfo._clfolvl; i12++) {
            LFOLVL lfolvl = lfo._levels[i12];
            if (lfolvl._ilvl == i11) {
                if (lfolvl._fFormatting) {
                    LST lst = (LST) this._lists.get(Integer.valueOf(lfo._lsid));
                    LVL lvl = lfolvl._override;
                    lvl._istd = Utils.convertBytesToShort(lst._rgistd, i11 * 2);
                    return lvl;
                }
                if (lfolvl._fStartAt) {
                    LST lst2 = (LST) this._lists.get(Integer.valueOf(lfo._lsid));
                    LVL lvl2 = (LVL) lst2._levels[i11].clone();
                    lvl2._istd = Utils.convertBytesToShort(lst2._rgistd, i11 * 2);
                    lvl2._iStartAt = lfolvl._iStartAt;
                    return lvl2;
                }
            }
        }
        LST lst3 = (LST) this._lists.get(Integer.valueOf(lfo._lsid));
        LVL lvl3 = lst3._levels[i11];
        lvl3._istd = Utils.convertBytesToShort(lst3._rgistd, i11 * 2);
        return lvl3;
    }
}
