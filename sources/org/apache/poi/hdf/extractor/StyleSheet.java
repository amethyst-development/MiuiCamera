package org.apache.poi.hdf.extractor;

import androidx.core.internal.view.SupportMenu;
import org.apache.poi.ddf.EscherProperties;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public final class StyleSheet {
    private static final int CHP_TYPE = 2;
    private static final int NIL_STYLE = 4095;
    private static final int PAP_TYPE = 1;
    private static final int SEP_TYPE = 4;
    private static final int TAP_TYPE = 5;
    StyleDescription _nilStyle = new StyleDescription();
    StyleDescription[] _styleDescriptions;

    public StyleSheet(byte[] bArr) {
        int i10 = 0;
        short sConvertBytesToShort = Utils.convertBytesToShort(bArr, 0);
        int iConvertBytesToShort = Utils.convertBytesToShort(bArr, 2);
        short sConvertBytesToShort2 = Utils.convertBytesToShort(bArr, 4);
        Utils.convertBytesToInt(bArr, 14);
        Utils.convertBytesToInt(bArr, 18);
        Utils.convertBytesToInt(bArr, 22);
        this._styleDescriptions = new StyleDescription[iConvertBytesToShort];
        int i11 = 0;
        for (int i12 = 0; i12 < iConvertBytesToShort; i12++) {
            int i13 = sConvertBytesToShort + 2 + i11;
            int iConvertBytesToShort2 = Utils.convertBytesToShort(bArr, i13);
            if (iConvertBytesToShort2 > 0) {
                byte[] bArr2 = new byte[iConvertBytesToShort2];
                System.arraycopy(bArr, i13 + 2, bArr2, 0, iConvertBytesToShort2);
                this._styleDescriptions[i12] = new StyleDescription(bArr2, sConvertBytesToShort2, true);
            }
            i11 += iConvertBytesToShort2 + 2;
        }
        while (true) {
            StyleDescription[] styleDescriptionArr = this._styleDescriptions;
            if (i10 >= styleDescriptionArr.length) {
                return;
            }
            if (styleDescriptionArr[i10] != null) {
                createPap(i10);
                createChp(i10);
            }
            i10++;
        }
    }

    private void createChp(int i10) {
        StyleDescription styleDescription = this._styleDescriptions[i10];
        CHP chp = styleDescription.getCHP();
        byte[] chpx = styleDescription.getCHPX();
        int baseStyle = styleDescription.getBaseStyle();
        if (chp != null || chpx == null) {
            return;
        }
        CHP chp2 = this._nilStyle.getCHP();
        if (baseStyle != 4095 && (chp2 = this._styleDescriptions[baseStyle].getCHP()) == null) {
            createChp(baseStyle);
            chp2 = this._styleDescriptions[baseStyle].getCHP();
        }
        styleDescription.setCHP((CHP) uncompressProperty(chpx, chp2, this));
    }

    private void createPap(int i10) {
        StyleDescription styleDescription = this._styleDescriptions[i10];
        PAP pap = styleDescription.getPAP();
        byte[] papx = styleDescription.getPAPX();
        int baseStyle = styleDescription.getBaseStyle();
        if (pap != null || papx == null) {
            return;
        }
        PAP pap2 = this._nilStyle.getPAP();
        if (baseStyle != 4095 && (pap2 = this._styleDescriptions[baseStyle].getPAP()) == null) {
            createPap(baseStyle);
            pap2 = this._styleDescriptions[baseStyle].getPAP();
        }
        styleDescription.setPAP((PAP) uncompressProperty(papx, pap2, this));
    }

    public static void doCHPOperation(CHP chp, CHP chp2, int i10, int i11, byte[] bArr, byte[] bArr2, int i12, StyleSheet styleSheet) {
        if (i10 == 0) {
            chp2._fRMarkDel = getFlag(i11);
        }
        if (i10 == 1) {
            chp2._fRMark = getFlag(i11);
            return;
        }
        if (i10 == 3) {
            chp2._fcPic = i11;
            chp2._fSpec = true;
            return;
        }
        if (i10 == 4) {
            chp2._ibstRMark = (short) i11;
            return;
        }
        if (i10 == 5) {
            chp2._dttmRMark[0] = Utils.convertBytesToShort(bArr2, i12 - 4);
            chp2._dttmRMark[1] = Utils.convertBytesToShort(bArr2, i12 - 2);
            return;
        }
        if (i10 == 6) {
            chp2._fData = getFlag(i11);
            return;
        }
        if (i10 == 12) {
            chp2._icoHighlight = (byte) i11;
            chp2._highlighted = getFlag(i11);
            return;
        }
        if (i10 == 14) {
            chp2._fcObj = i11;
            return;
        }
        if (i10 == 48) {
            chp2._istd = i11;
            return;
        }
        if (i10 == 50) {
            chp2._bold = false;
            chp2._italic = false;
            chp2._fOutline = false;
            chp2._fStrike = false;
            chp2._fShadow = false;
            chp2._fSmallCaps = false;
            chp2._fCaps = false;
            chp2._fVanish = false;
            chp2._kul = (byte) 0;
            chp2._ico = (byte) 0;
            return;
        }
        if (i10 == 51) {
            chp2.copy(chp);
            return;
        }
        switch (i10) {
            case 8:
                chp2._fChsDiff = getFlag((short) ((i11 & 16711680) >>> 8));
                chp2._chse = (short) (65535 & i11);
                break;
            case 9:
                chp2._fSpec = true;
                chp2._ftcSym = Utils.convertBytesToShort(bArr, 0);
                chp2._xchSym = Utils.convertBytesToShort(bArr, 2);
                break;
            case 10:
                chp2._fOle2 = getFlag(i11);
                break;
            default:
                switch (i10) {
                    case 53:
                        chp2._bold = getCHPFlag((byte) i11, chp._bold);
                        break;
                    case 54:
                        chp2._italic = getCHPFlag((byte) i11, chp._italic);
                        break;
                    case 55:
                        chp2._fStrike = getCHPFlag((byte) i11, chp._fStrike);
                        break;
                    case 56:
                        chp2._fOutline = getCHPFlag((byte) i11, chp._fOutline);
                        break;
                    case 57:
                        chp2._fShadow = getCHPFlag((byte) i11, chp._fShadow);
                        break;
                    case 58:
                        chp2._fSmallCaps = getCHPFlag((byte) i11, chp._fSmallCaps);
                        break;
                    case 59:
                        chp2._fCaps = getCHPFlag((byte) i11, chp._fCaps);
                        break;
                    case 60:
                        chp2._fVanish = getCHPFlag((byte) i11, chp._fVanish);
                        break;
                    case 61:
                        chp2._ftc = (short) i11;
                        break;
                    case 62:
                        chp2._kul = (byte) i11;
                        break;
                    case 63:
                        int i13 = i11 & 255;
                        if (i13 != 0) {
                            chp2._hps = i13;
                        }
                        byte b = (byte) ((((byte) (65024 & i11)) >>> 4) >> 1);
                        if (b != 0) {
                            chp2._hps = Math.max((b * 2) + chp2._hps, 2);
                        }
                        byte b4 = (byte) ((i11 & 16711680) >>> 8);
                        if (b4 != 128) {
                            chp2._hpsPos = b4;
                        }
                        boolean z4 = (i11 & 256) > 0;
                        if (z4 && b4 != 128 && b4 != 0 && chp._hpsPos == 0) {
                            chp2._hps = Math.max(chp2._hps - 2, 2);
                        }
                        if (z4 && b4 == 0 && chp._hpsPos != 0) {
                            chp2._hps = Math.max(chp2._hps + 2, 2);
                            break;
                        }
                        break;
                    case 64:
                        chp2._dxaSpace = i11;
                        break;
                    case 65:
                        chp2._lidDefault = (short) i11;
                        break;
                    case 66:
                        chp2._ico = (byte) i11;
                        break;
                    case 67:
                        chp2._hps = i11;
                        break;
                    case 68:
                        chp2._hps = Math.max((((byte) i11) * 2) + chp2._hps, 2);
                        break;
                    case 69:
                        chp2._hpsPos = (short) i11;
                        break;
                    case 70:
                        if (i11 == 0) {
                            if (chp._hpsPos != 0) {
                                chp2._hps = Math.max(chp2._hps + 2, 2);
                            }
                        } else if (chp._hpsPos == 0) {
                            chp2._hps = Math.max(chp2._hps - 2, 2);
                        }
                        break;
                    case 71:
                        CHP chp3 = new CHP();
                        chp3._ftc = (short) 4;
                        CHP chp4 = (CHP) uncompressProperty(bArr, chp3, styleSheet);
                        CHP chp5 = styleSheet.getStyleDescription(chp._baseIstd).getCHP();
                        if (chp4._bold == chp2._bold) {
                            chp2._bold = chp5._bold;
                        }
                        if (chp4._italic == chp2._italic) {
                            chp2._italic = chp5._italic;
                        }
                        if (chp4._fSmallCaps == chp2._fSmallCaps) {
                            chp2._fSmallCaps = chp5._fSmallCaps;
                        }
                        if (chp4._fVanish == chp2._fVanish) {
                            chp2._fVanish = chp5._fVanish;
                        }
                        if (chp4._fStrike == chp2._fStrike) {
                            chp2._fStrike = chp5._fStrike;
                        }
                        if (chp4._fCaps == chp2._fCaps) {
                            chp2._fCaps = chp5._fCaps;
                        }
                        if (chp4._ftcAscii == chp2._ftcAscii) {
                            chp2._ftcAscii = chp5._ftcAscii;
                        }
                        if (chp4._ftcFE == chp2._ftcFE) {
                            chp2._ftcFE = chp5._ftcFE;
                        }
                        if (chp4._ftcOther == chp2._ftcOther) {
                            chp2._ftcOther = chp5._ftcOther;
                        }
                        if (chp4._hps == chp2._hps) {
                            chp2._hps = chp5._hps;
                        }
                        if (chp4._hpsPos == chp2._hpsPos) {
                            chp2._hpsPos = chp5._hpsPos;
                        }
                        if (chp4._kul == chp2._kul) {
                            chp2._kul = chp5._kul;
                        }
                        if (chp4._dxaSpace == chp2._dxaSpace) {
                            chp2._dxaSpace = chp5._dxaSpace;
                        }
                        if (chp4._ico == chp2._ico) {
                            chp2._ico = chp5._ico;
                        }
                        if (chp4._lidDefault == chp2._lidDefault) {
                            chp2._lidDefault = chp5._lidDefault;
                        }
                        if (chp4._lidFE == chp2._lidFE) {
                            chp2._lidFE = chp5._lidFE;
                        }
                        break;
                    case 72:
                        chp2._iss = (byte) i11;
                        break;
                    case 73:
                        chp2._hps = Utils.convertBytesToShort(bArr, 0);
                        break;
                    case 74:
                        chp2._hps = Math.max(chp2._hps + Utils.convertBytesToShort(bArr, 0), 8);
                        break;
                    case 75:
                        chp2._hpsKern = i11;
                        break;
                    case 76:
                        doCHPOperation(chp, chp2, 71, i11, bArr, bArr2, i12, styleSheet);
                        break;
                    case 77:
                        int i14 = chp2._hps;
                        chp2._hps = i14 + ((int) ((i11 / 100.0f) * i14));
                        break;
                    case 78:
                        chp2._ysr = (byte) i11;
                        break;
                    case 79:
                        chp2._ftcAscii = (short) i11;
                        break;
                    case 80:
                        chp2._ftcFE = (short) i11;
                        break;
                    case 81:
                        chp2._ftcOther = (short) i11;
                        break;
                    default:
                        switch (i10) {
                            case 83:
                                chp2._fDStrike = getFlag(i11);
                                break;
                            case 84:
                                chp2._fImprint = getFlag(i11);
                                break;
                            case 85:
                                chp2._fSpec = getFlag(i11);
                                break;
                            case 86:
                                chp2._fObj = getFlag(i11);
                                break;
                            case 87:
                                chp2._fPropMark = getFlag(bArr[0]);
                                chp2._ibstPropRMark = Utils.convertBytesToShort(bArr, 1);
                                chp2._dttmPropRMark = Utils.convertBytesToInt(bArr, 3);
                                break;
                            case 88:
                                chp2._fEmboss = getFlag(i11);
                                break;
                            case 89:
                                chp2._sfxtText = (byte) i11;
                                break;
                            default:
                                switch (i10) {
                                    case 98:
                                        chp2._fDispFldRMark = getFlag(bArr[0]);
                                        chp2._ibstDispFldRMark = Utils.convertBytesToShort(bArr, 1);
                                        chp2._dttmDispFldRMark = Utils.convertBytesToInt(bArr, 3);
                                        System.arraycopy(bArr, 7, chp2._xstDispFldRMark, 0, 32);
                                        break;
                                    case 99:
                                        chp2._ibstRMarkDel = (short) i11;
                                        break;
                                    case 100:
                                        chp2._dttmRMarkDel[0] = Utils.convertBytesToShort(bArr2, i12 - 4);
                                        chp2._dttmRMarkDel[1] = Utils.convertBytesToShort(bArr2, i12 - 2);
                                        break;
                                    case 101:
                                        chp2._brc[0] = Utils.convertBytesToShort(bArr2, i12 - 4);
                                        chp2._brc[1] = Utils.convertBytesToShort(bArr2, i12 - 2);
                                        break;
                                    case 102:
                                        chp2._shd = (short) i11;
                                        break;
                                    default:
                                        switch (i10) {
                                            case 109:
                                                chp2._lidDefault = (short) i11;
                                                break;
                                            case 110:
                                                chp2._lidFE = (short) i11;
                                                break;
                                            case 111:
                                                chp2._idctHint = (byte) i11;
                                                break;
                                        }
                                        break;
                                }
                                break;
                        }
                        break;
                }
                break;
        }
    }

    public static void doPAPOperation(PAP pap, int i10, int i11, byte[] bArr, byte[] bArr2, int i12, int i13) {
        switch (i10) {
            case 0:
                pap._istd = i11;
                break;
            case 2:
                int i14 = pap._istd;
                if (i14 <= 9 || i14 >= 1) {
                    int i15 = i14 + i11;
                    pap._istd = i15;
                    if (i11 <= 0) {
                        pap._istd = Math.min(i15, 1);
                    } else {
                        pap._istd = Math.max(i15, 9);
                    }
                }
                break;
            case 3:
                pap._jc = (byte) i11;
                break;
            case 4:
                pap._fSideBySide = (byte) i11;
                break;
            case 5:
                pap._fKeep = (byte) i11;
                break;
            case 6:
                pap._fKeepFollow = (byte) i11;
                break;
            case 7:
                pap._fPageBreakBefore = (byte) i11;
                break;
            case 8:
                pap._brcl = (byte) i11;
                break;
            case 9:
                pap._brcp = (byte) i11;
                break;
            case 10:
                pap._ilvl = (byte) i11;
                break;
            case 11:
                pap._ilfo = i11;
                break;
            case 12:
                pap._fNoLnn = (byte) i11;
                break;
            case 14:
                pap._dxaRight = i11;
                break;
            case 15:
                pap._dxaLeft = i11;
                break;
            case 16:
                int i16 = pap._dxaLeft + i11;
                pap._dxaLeft = i16;
                pap._dxaLeft = Math.max(0, i16);
                break;
            case 17:
                pap._dxaLeft1 = i11;
                break;
            case 18:
                pap._lspd[0] = Utils.convertBytesToShort(bArr2, i12 - 4);
                pap._lspd[1] = Utils.convertBytesToShort(bArr2, i12 - 2);
                break;
            case 19:
                pap._dyaBefore = i11;
                break;
            case 20:
                pap._dyaAfter = i11;
                break;
            case 22:
                pap._fInTable = (byte) i11;
                break;
            case 23:
                pap._fTtp = (byte) i11;
                break;
            case 24:
                pap._dxaAbs = i11;
                break;
            case 25:
                pap._dyaAbs = i11;
                break;
            case 26:
                pap._dxaWidth = i11;
                break;
            case 28:
                pap._brcTop1 = (short) i11;
                break;
            case 29:
                pap._brcLeft1 = (short) i11;
                break;
            case 30:
                pap._brcBottom1 = (short) i11;
                break;
            case 31:
                pap._brcRight1 = (short) i11;
                break;
            case 32:
                pap._brcBetween1 = (short) i11;
                break;
            case 33:
                pap._brcBar1 = (byte) i11;
                break;
            case 34:
                pap._dxaFromText = i11;
                break;
            case 35:
                pap._wr = (byte) i11;
                break;
            case 36:
                pap._brcTop[0] = Utils.convertBytesToShort(bArr2, i12 - 4);
                pap._brcTop[1] = Utils.convertBytesToShort(bArr2, i12 - 2);
                break;
            case 37:
                pap._brcLeft[0] = Utils.convertBytesToShort(bArr2, i12 - 4);
                pap._brcLeft[1] = Utils.convertBytesToShort(bArr2, i12 - 2);
                break;
            case 38:
                pap._brcBottom[0] = Utils.convertBytesToShort(bArr2, i12 - 4);
                pap._brcBottom[1] = Utils.convertBytesToShort(bArr2, i12 - 2);
                break;
            case 39:
                pap._brcRight[0] = Utils.convertBytesToShort(bArr2, i12 - 4);
                pap._brcRight[1] = Utils.convertBytesToShort(bArr2, i12 - 2);
                break;
            case 40:
                pap._brcBetween[0] = Utils.convertBytesToShort(bArr2, i12 - 4);
                pap._brcBetween[1] = Utils.convertBytesToShort(bArr2, i12 - 2);
                break;
            case 41:
                pap._brcBar[0] = Utils.convertBytesToShort(bArr2, i12 - 4);
                pap._brcBar[1] = Utils.convertBytesToShort(bArr2, i12 - 2);
                break;
            case 42:
                pap._fNoAutoHyph = (byte) i11;
                break;
            case 43:
                pap._dyaHeight = i11;
                break;
            case 44:
                pap._dcs = i11;
                break;
            case 45:
                pap._shd = i11;
                break;
            case 46:
                pap._dyaFromText = i11;
                break;
            case 47:
                pap._dxaFromText = i11;
                break;
            case 48:
                pap._fLocked = (byte) i11;
                break;
            case 49:
                pap._fWindowControl = (byte) i11;
                break;
            case 51:
                pap._fKinsoku = (byte) i11;
                break;
            case 52:
                pap._fWordWrap = (byte) i11;
                break;
            case 53:
                pap._fOverflowPunct = (byte) i11;
                break;
            case 54:
                pap._fTopLinePunct = (byte) i11;
                break;
            case 55:
                pap._fAutoSpaceDE = (byte) i11;
                break;
            case 56:
                pap._fAutoSpaceDN = (byte) i11;
                break;
            case 57:
                pap._wAlignFont = i11;
                break;
            case 58:
                pap._fontAlign = (short) i11;
                break;
            case 62:
                pap._anld = bArr;
                break;
            case 69:
                if (i13 == 6) {
                    pap._numrm = bArr;
                }
                break;
            case 71:
                pap._fUsePgsuSettings = (byte) i11;
                break;
            case 72:
                pap._fAdjustRight = (byte) i11;
                break;
        }
    }

    public static void doSEPOperation(SEP sep, int i10, int i11, byte[] bArr) {
        switch (i10) {
            case 0:
                sep._cnsPgn = (byte) i11;
                break;
            case 1:
                sep._iHeadingPgn = (byte) i11;
                break;
            case 2:
                sep._olstAnn = bArr;
                break;
            case 5:
                sep._fEvenlySpaced = getFlag(i11);
                break;
            case 6:
                sep._fUnlocked = getFlag(i11);
                break;
            case 7:
                sep._dmBinFirst = (short) i11;
                break;
            case 8:
                sep._dmBinOther = (short) i11;
                break;
            case 9:
                sep._bkc = (byte) i11;
                break;
            case 10:
                sep._fTitlePage = getFlag(i11);
                break;
            case 11:
                sep._ccolM1 = (short) i11;
                break;
            case 12:
                sep._dxaColumns = i11;
                break;
            case 13:
                sep._fAutoPgn = getFlag(i11);
                break;
            case 14:
                sep._nfcPgn = (byte) i11;
                break;
            case 15:
                sep._dyaPgn = (short) i11;
                break;
            case 16:
                sep._dxaPgn = (short) i11;
                break;
            case 17:
                sep._fPgnRestart = getFlag(i11);
                break;
            case 18:
                sep._fEndNote = getFlag(i11);
                break;
            case 19:
                sep._lnc = (byte) i11;
                break;
            case 20:
                sep._grpfIhdt = (byte) i11;
                break;
            case 21:
                sep._nLnnMod = (short) i11;
                break;
            case 22:
                sep._dxaLnn = i11;
                break;
            case 23:
                sep._dyaHdrTop = i11;
                break;
            case 24:
                sep._dyaHdrBottom = i11;
                break;
            case 25:
                sep._fLBetween = getFlag(i11);
                break;
            case 26:
                sep._vjc = (byte) i11;
                break;
            case 27:
                sep._lnnMin = (short) i11;
                break;
            case 28:
                sep._pgnStart = (short) i11;
                break;
            case 29:
                sep._dmOrientPage = (byte) i11;
                break;
            case 31:
                sep._xaPage = i11;
                break;
            case 32:
                sep._yaPage = i11;
                break;
            case 33:
                sep._dxaLeft = i11;
                break;
            case 34:
                sep._dxaRight = i11;
                break;
            case 35:
                sep._dyaTop = i11;
                break;
            case 36:
                sep._dyaBottom = i11;
                break;
            case 37:
                sep._dzaGutter = i11;
                break;
            case 38:
                sep._dmPaperReq = (short) i11;
                break;
            case 39:
                sep._fPropMark = getFlag(bArr[0]);
                break;
            case 43:
                short[] sArr = sep._brcTop;
                sArr[0] = (short) (i11 & 65535);
                sArr[1] = (short) ((i11 & SupportMenu.CATEGORY_MASK) >> 16);
                break;
            case 44:
                short[] sArr2 = sep._brcLeft;
                sArr2[0] = (short) (i11 & 65535);
                sArr2[1] = (short) ((i11 & SupportMenu.CATEGORY_MASK) >> 16);
                break;
            case 45:
                short[] sArr3 = sep._brcBottom;
                sArr3[0] = (short) (i11 & 65535);
                sArr3[1] = (short) ((i11 & SupportMenu.CATEGORY_MASK) >> 16);
                break;
            case 46:
                short[] sArr4 = sep._brcRight;
                sArr4[0] = (short) (i11 & 65535);
                sArr4[1] = (short) ((i11 & SupportMenu.CATEGORY_MASK) >> 16);
                break;
            case 47:
                sep._pgbProp = (short) i11;
                break;
            case 48:
                sep._dxtCharSpace = i11;
                break;
            case 49:
                sep._dyaLinePitch = i11;
                break;
            case 51:
                sep._wTextFlow = (short) i11;
                break;
        }
    }

    public static void doTAPOperation(TAP tap, int i10, int i11, byte[] bArr) {
        if (i10 == 0) {
            tap._jc = (short) i11;
            return;
        }
        if (i10 == 1) {
            int i12 = i11 - (tap._rgdxaCenter[0] + tap._dxaGapHalf);
            for (int i13 = 0; i13 < tap._itcMac; i13++) {
                short[] sArr = tap._rgdxaCenter;
                sArr[i13] = (short) (sArr[i13] + i12);
            }
            return;
        }
        if (i10 == 2) {
            short[] sArr2 = tap._rgdxaCenter;
            if (sArr2 != null) {
                sArr2[0] = (short) (sArr2[0] + (tap._dxaGapHalf - i11));
            }
            tap._dxaGapHalf = i11;
            return;
        }
        if (i10 == 3) {
            tap._fCantSplit = getFlag(i11);
            return;
        }
        if (i10 == 4) {
            tap._fTableHeader = getFlag(i11);
            return;
        }
        if (i10 == 5) {
            tap._brcTop[0] = Utils.convertBytesToShort(bArr, 0);
            tap._brcTop[1] = Utils.convertBytesToShort(bArr, 2);
            tap._brcLeft[0] = Utils.convertBytesToShort(bArr, 4);
            tap._brcLeft[1] = Utils.convertBytesToShort(bArr, 6);
            tap._brcBottom[0] = Utils.convertBytesToShort(bArr, 8);
            tap._brcBottom[1] = Utils.convertBytesToShort(bArr, 10);
            tap._brcRight[0] = Utils.convertBytesToShort(bArr, 12);
            tap._brcRight[1] = Utils.convertBytesToShort(bArr, 14);
            tap._brcHorizontal[0] = Utils.convertBytesToShort(bArr, 16);
            tap._brcHorizontal[1] = Utils.convertBytesToShort(bArr, 18);
            tap._brcVertical[0] = Utils.convertBytesToShort(bArr, 20);
            tap._brcVertical[1] = Utils.convertBytesToShort(bArr, 22);
            return;
        }
        if (i10 == 7) {
            tap._dyaRowHeight = i11;
            return;
        }
        if (i10 == 8) {
            int i14 = bArr[0];
            tap._itcMac = (short) i14;
            tap._rgdxaCenter = new short[i14 + 1];
            tap._rgtc = new TC[i14];
            int i15 = 0;
            while (true) {
                short s9 = tap._itcMac;
                if (i15 >= s9) {
                    tap._rgdxaCenter[s9] = Utils.convertBytesToShort(bArr, (s9 * 2) + 1);
                    return;
                }
                tap._rgdxaCenter[i15] = Utils.convertBytesToShort(bArr, (i15 * 2) + 1);
                tap._rgtc[i15] = TC.convertBytesToTC(bArr, (i15 * 20) + ((bArr[0] + 1) * 2) + 1);
                i15++;
            }
        } else {
            if (i10 == 32) {
                for (int i16 = bArr[0]; i16 < bArr[1]; i16++) {
                    char c6 = bArr[2];
                    if ((c6 & '\b') > 0) {
                        tap._rgtc[i16]._brcRight[0] = Utils.convertBytesToShort(bArr, 6);
                        tap._rgtc[i16]._brcRight[1] = Utils.convertBytesToShort(bArr, 8);
                    } else if ((c6 & 4) > 0) {
                        tap._rgtc[i16]._brcBottom[0] = Utils.convertBytesToShort(bArr, 6);
                        tap._rgtc[i16]._brcBottom[1] = Utils.convertBytesToShort(bArr, 8);
                    } else if ((c6 & 2) > 0) {
                        tap._rgtc[i16]._brcLeft[0] = Utils.convertBytesToShort(bArr, 6);
                        tap._rgtc[i16]._brcLeft[1] = Utils.convertBytesToShort(bArr, 8);
                    } else if ((c6 & 1) > 0) {
                        tap._rgtc[i16]._brcTop[0] = Utils.convertBytesToShort(bArr, 6);
                        tap._rgtc[i16]._brcTop[1] = Utils.convertBytesToShort(bArr, 8);
                    }
                }
                return;
            }
            if (i10 != 33) {
                return;
            }
            int i17 = ((-16777216) & i11) >> 24;
            int i18 = (16711680 & i11) >> 16;
            int i19 = i11 & 65535;
            short s10 = tap._itcMac;
            short[] sArr3 = new short[s10 + i18 + 1];
            TC[] tcArr = new TC[s10 + i18];
            if (i17 >= s10) {
                System.arraycopy(tap._rgdxaCenter, 0, sArr3, 0, s10 + 1);
                System.arraycopy(tap._rgtc, 0, tcArr, 0, tap._itcMac);
                i17 = s10;
            } else {
                int i20 = i17 + 1;
                System.arraycopy(tap._rgdxaCenter, 0, sArr3, 0, i20);
                int i21 = i17 + i18;
                System.arraycopy(tap._rgdxaCenter, i20, sArr3, i21, tap._itcMac - i17);
                System.arraycopy(tap._rgtc, 0, tcArr, 0, i17);
                System.arraycopy(tap._rgtc, i17, tcArr, i21, tap._itcMac - i17);
            }
            int i22 = i17;
            while (true) {
                int i23 = i17 + i18;
                if (i22 >= i23) {
                    sArr3[i23] = (short) (sArr3[i23 - 1] + i19);
                    return;
                } else {
                    tcArr[i22] = new TC();
                    sArr3[i22] = (short) (sArr3[i22 - 1] + i19);
                    i22++;
                }
            }
        }
    }

    private static boolean getCHPFlag(byte b, boolean z4) {
        return b != -128 ? b != -127 ? b == 1 : !z4 : z4;
    }

    public static boolean getFlag(int i10) {
        return i10 != 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static Object uncompressProperty(byte[] bArr, Object obj, StyleSheet styleSheet) {
        return uncompressProperty(bArr, obj, styleSheet, true);
    }

    public StyleDescription getStyleDescription(int i10) {
        return this._styleDescriptions[i10];
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00fb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object uncompressProperty(byte[] bArr, Object obj, StyleSheet styleSheet, boolean z4) {
        Object objClone;
        Object obj2;
        int i10;
        char c6;
        int iConvertBytesToInt;
        byte[] bArr2;
        int i11;
        short sConvertBytesToShort;
        int iConvertBytesToShort;
        int i12;
        char c10;
        Object objClone2;
        if (obj instanceof PAP) {
            try {
                objClone = ((PAP) obj).clone();
            } catch (Exception unused) {
                objClone = null;
            }
            if (z4) {
                ((PAP) objClone)._istd = Utils.convertBytesToShort(bArr, 0);
                obj2 = objClone;
                i10 = 2;
            } else {
                obj2 = objClone;
                i10 = 0;
            }
            c6 = 1;
        } else {
            if (obj instanceof CHP) {
                try {
                    objClone2 = ((CHP) obj).clone();
                    try {
                        ((CHP) objClone2)._baseIstd = ((CHP) obj)._istd;
                    } catch (Exception unused2) {
                    }
                } catch (Exception unused3) {
                    objClone2 = null;
                }
                obj2 = objClone2;
                c6 = 2;
            } else if (obj instanceof SEP) {
                obj2 = obj;
                c6 = 4;
            } else {
                if (!(obj instanceof TAP)) {
                    return null;
                }
                obj2 = obj;
                c6 = 5;
                i10 = 2;
            }
            i10 = 0;
        }
        while (i10 < bArr.length) {
            short sConvertBytesToShort2 = Utils.convertBytesToShort(bArr, i10);
            int i13 = i10 + 2;
            byte b = (byte) ((57344 & sConvertBytesToShort2) >> 13);
            switch (b) {
                case 0:
                case 1:
                    iConvertBytesToInt = bArr[i13];
                    bArr2 = null;
                    i11 = 1;
                    int i14 = i13 + i11;
                    short s9 = (short) (sConvertBytesToShort2 & EscherProperties.LINESTYLE__NOLINEDRAWDASH);
                    byte b4 = (byte) ((sConvertBytesToShort2 & 7168) >> 10);
                    if (c6 != 1) {
                        c10 = c6;
                        if (b4 == 1) {
                            doPAPOperation((PAP) obj2, s9, iConvertBytesToInt, bArr2, bArr, i14, b);
                        }
                    } else if (c6 != 2) {
                        if (c6 == 4) {
                            doSEPOperation((SEP) obj2, s9, iConvertBytesToInt, bArr2);
                        } else if (c6 == 5 && b4 == 5) {
                            doTAPOperation((TAP) obj2, s9, iConvertBytesToInt, bArr2);
                        }
                        c10 = c6;
                    } else {
                        c10 = c6;
                        doCHPOperation((CHP) obj, (CHP) obj2, s9, iConvertBytesToInt, bArr2, bArr, i14, styleSheet);
                    }
                    i10 = i14;
                    c6 = c10;
                    break;
                case 2:
                    sConvertBytesToShort = Utils.convertBytesToShort(bArr, i13);
                    iConvertBytesToInt = sConvertBytesToShort;
                    i11 = 2;
                    bArr2 = null;
                    int i142 = i13 + i11;
                    short s92 = (short) (sConvertBytesToShort2 & EscherProperties.LINESTYLE__NOLINEDRAWDASH);
                    byte b42 = (byte) ((sConvertBytesToShort2 & 7168) >> 10);
                    if (c6 != 1) {
                    }
                    i10 = i142;
                    c6 = c10;
                    break;
                case 3:
                    iConvertBytesToInt = Utils.convertBytesToInt(bArr, i13);
                    i11 = 4;
                    bArr2 = null;
                    int i1422 = i13 + i11;
                    short s922 = (short) (sConvertBytesToShort2 & EscherProperties.LINESTYLE__NOLINEDRAWDASH);
                    byte b422 = (byte) ((sConvertBytesToShort2 & 7168) >> 10);
                    if (c6 != 1) {
                    }
                    i10 = i1422;
                    c6 = c10;
                    break;
                case 4:
                case 5:
                    sConvertBytesToShort = Utils.convertBytesToShort(bArr, i13);
                    iConvertBytesToInt = sConvertBytesToShort;
                    i11 = 2;
                    bArr2 = null;
                    int i14222 = i13 + i11;
                    short s9222 = (short) (sConvertBytesToShort2 & EscherProperties.LINESTYLE__NOLINEDRAWDASH);
                    byte b4222 = (byte) ((sConvertBytesToShort2 & 7168) >> 10);
                    if (c6 != 1) {
                    }
                    i10 = i14222;
                    c6 = c10;
                    break;
                case 6:
                    if (sConvertBytesToShort2 != -10744) {
                        iConvertBytesToShort = Utils.convertUnsignedByteToInt(bArr[i13]);
                        i12 = i10 + 3;
                    } else {
                        iConvertBytesToShort = Utils.convertBytesToShort(bArr, i13) - 1;
                        i12 = i10 + 4;
                    }
                    int i15 = iConvertBytesToShort;
                    i13 = i12;
                    byte[] bArr3 = new byte[i15];
                    System.arraycopy(bArr, i13, bArr3, 0, i15);
                    bArr2 = bArr3;
                    i11 = i15;
                    iConvertBytesToInt = 0;
                    int i142222 = i13 + i11;
                    short s92222 = (short) (sConvertBytesToShort2 & EscherProperties.LINESTYLE__NOLINEDRAWDASH);
                    byte b42222 = (byte) ((sConvertBytesToShort2 & 7168) >> 10);
                    if (c6 != 1) {
                    }
                    i10 = i142222;
                    c6 = c10;
                    break;
                case 7:
                    bArr2 = null;
                    iConvertBytesToInt = Utils.convertBytesToInt((byte) 0, bArr[i10 + 4], bArr[i10 + 3], bArr[i13]);
                    i11 = 3;
                    int i1422222 = i13 + i11;
                    short s922222 = (short) (sConvertBytesToShort2 & EscherProperties.LINESTYLE__NOLINEDRAWDASH);
                    byte b422222 = (byte) ((sConvertBytesToShort2 & 7168) >> 10);
                    if (c6 != 1) {
                    }
                    i10 = i1422222;
                    c6 = c10;
                    break;
                default:
                    throw new RuntimeException("unrecognized pap opcode");
            }
        }
        return obj2;
    }
}
