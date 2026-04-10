package org.apache.poi.hdf.model.hdftypes;

import androidx.core.internal.view.SupportMenu;
import org.apache.poi.ddf.EscherProperties;
import org.apache.poi.hdf.model.hdftypes.definitions.TCAbstractType;
import org.apache.poi.util.LittleEndian;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public final class StyleSheet implements HDFType {
    private static final int CHP_TYPE = 2;
    private static final int NIL_STYLE = 4095;
    private static final int PAP_TYPE = 1;
    private static final int SEP_TYPE = 4;
    private static final int TAP_TYPE = 5;
    StyleDescription _nilStyle = new StyleDescription();
    StyleDescription[] _styleDescriptions;

    public StyleSheet(byte[] bArr) {
        int i10 = 0;
        short s9 = LittleEndian.getShort(bArr, 0);
        int i11 = LittleEndian.getShort(bArr, 2);
        short s10 = LittleEndian.getShort(bArr, 4);
        LittleEndian.getInt(bArr, 14);
        LittleEndian.getInt(bArr, 18);
        LittleEndian.getInt(bArr, 22);
        this._styleDescriptions = new StyleDescription[i11];
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            int i14 = s9 + 2 + i12;
            int i15 = LittleEndian.getShort(bArr, i14);
            if (i15 > 0) {
                byte[] bArr2 = new byte[i15];
                System.arraycopy(bArr, i14 + 2, bArr2, 0, i15);
                this._styleDescriptions[i13] = new StyleDescription(bArr2, s10, true);
            }
            i12 += i15 + 2;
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
        CharacterProperties chp = styleDescription.getCHP();
        byte[] chpx = styleDescription.getCHPX();
        int baseStyle = styleDescription.getBaseStyle();
        if (chp != null || chpx == null) {
            return;
        }
        CharacterProperties chp2 = this._nilStyle.getCHP();
        if (baseStyle != 4095 && (chp2 = this._styleDescriptions[baseStyle].getCHP()) == null) {
            createChp(baseStyle);
            chp2 = this._styleDescriptions[baseStyle].getCHP();
        }
        styleDescription.setCHP((CharacterProperties) uncompressProperty(chpx, chp2, this));
    }

    private void createPap(int i10) {
        StyleDescription styleDescription = this._styleDescriptions[i10];
        ParagraphProperties pap = styleDescription.getPAP();
        byte[] papx = styleDescription.getPAPX();
        int baseStyle = styleDescription.getBaseStyle();
        if (pap != null || papx == null) {
            return;
        }
        ParagraphProperties pap2 = this._nilStyle.getPAP();
        if (baseStyle != 4095 && (pap2 = this._styleDescriptions[baseStyle].getPAP()) == null) {
            createPap(baseStyle);
            pap2 = this._styleDescriptions[baseStyle].getPAP();
        }
        styleDescription.setPAP((ParagraphProperties) uncompressProperty(papx, pap2, this));
    }

    public static void doCHPOperation(CharacterProperties characterProperties, CharacterProperties characterProperties2, int i10, int i11, byte[] bArr, byte[] bArr2, int i12, StyleSheet styleSheet) {
        if (i10 == 0) {
            characterProperties2.setFRMarkDel(getFlag(i11));
        }
        if (i10 == 1) {
            characterProperties2.setFRMark(getFlag(i11));
            return;
        }
        if (i10 == 3) {
            characterProperties2.setFcPic(i11);
            characterProperties2.setFSpec(true);
            return;
        }
        if (i10 == 4) {
            characterProperties2.setIbstRMark((short) i11);
            return;
        }
        if (i10 == 5) {
            characterProperties2.setDttmRMark(new short[]{LittleEndian.getShort(bArr2, i12 - 4), LittleEndian.getShort(bArr2, i12 - 2)});
            return;
        }
        if (i10 == 6) {
            characterProperties2.setFData(getFlag(i11));
            return;
        }
        if (i10 == 12) {
            characterProperties2.setIcoHighlight((byte) i11);
            characterProperties2.setFHighlight(getFlag(i11));
            return;
        }
        if (i10 == 14) {
            characterProperties2.setFcObj(i11);
            return;
        }
        if (i10 == 48) {
            characterProperties2.setIstd(i11);
            return;
        }
        if (i10 == 50) {
            characterProperties2.setFBold(false);
            characterProperties2.setFItalic(false);
            characterProperties2.setFOutline(false);
            characterProperties2.setFStrike(false);
            characterProperties2.setFShadow(false);
            characterProperties2.setFSmallCaps(false);
            characterProperties2.setFCaps(false);
            characterProperties2.setFVanish(false);
            characterProperties2.setKul((byte) 0);
            characterProperties2.setIco((byte) 0);
            return;
        }
        if (i10 == 51) {
            try {
                return;
            } catch (CloneNotSupportedException unused) {
                return;
            }
        }
        switch (i10) {
            case 8:
                characterProperties2.setFChsDiff(getFlag((short) ((i11 & 16711680) >>> 8)));
                characterProperties2.setChse((short) (65535 & i11));
                break;
            case 9:
                characterProperties2.setFSpec(true);
                characterProperties2.setFtcSym(LittleEndian.getShort(bArr, 0));
                characterProperties2.setXchSym(LittleEndian.getShort(bArr, 2));
                break;
            case 10:
                characterProperties2.setFOle2(getFlag(i11));
                break;
            default:
                switch (i10) {
                    case 53:
                        characterProperties2.setFBold(getCHPFlag((byte) i11, characterProperties.isFBold()));
                        break;
                    case 54:
                        characterProperties2.setFItalic(getCHPFlag((byte) i11, characterProperties.isFItalic()));
                        break;
                    case 55:
                        characterProperties2.setFStrike(getCHPFlag((byte) i11, characterProperties.isFStrike()));
                        break;
                    case 56:
                        characterProperties2.setFOutline(getCHPFlag((byte) i11, characterProperties.isFOutline()));
                        break;
                    case 57:
                        characterProperties2.setFShadow(getCHPFlag((byte) i11, characterProperties.isFShadow()));
                        break;
                    case 58:
                        characterProperties2.setFSmallCaps(getCHPFlag((byte) i11, characterProperties.isFSmallCaps()));
                        break;
                    case 59:
                        characterProperties2.setFCaps(getCHPFlag((byte) i11, characterProperties.isFCaps()));
                        break;
                    case 60:
                        characterProperties2.setFVanish(getCHPFlag((byte) i11, characterProperties.isFVanish()));
                        break;
                    case 61:
                        characterProperties2.setFtcAscii((short) i11);
                        break;
                    case 62:
                        characterProperties2.setKul((byte) i11);
                        break;
                    case 63:
                        int i13 = i11 & 255;
                        if (i13 != 0) {
                            characterProperties2.setHps(i13);
                        }
                        byte b = (byte) ((((byte) (65024 & i11)) >>> 4) >> 1);
                        if (b != 0) {
                            characterProperties2.setHps(Math.max((b * 2) + characterProperties2.getHps(), 2));
                        }
                        byte b4 = (byte) ((i11 & 16711680) >>> 8);
                        if (b4 != 128) {
                            characterProperties2.setHpsPos(b4);
                        }
                        boolean z4 = (i11 & 256) > 0;
                        if (z4 && b4 != 128 && b4 != 0 && characterProperties.getHpsPos() == 0) {
                            characterProperties2.setHps(Math.max(characterProperties2.getHps() - 2, 2));
                        }
                        if (z4 && b4 == 0 && characterProperties.getHpsPos() != 0) {
                            characterProperties2.setHps(Math.max(characterProperties2.getHps() + 2, 2));
                            break;
                        }
                        break;
                    case 64:
                        characterProperties2.setDxaSpace(i11);
                        break;
                    case 65:
                        characterProperties2.setLidDefault((short) i11);
                        break;
                    case 66:
                        characterProperties2.setIco((byte) i11);
                        break;
                    case 67:
                        characterProperties2.setHps(i11);
                        break;
                    case 68:
                        characterProperties2.setHps(Math.max((((byte) i11) * 2) + characterProperties2.getHps(), 2));
                        break;
                    case 69:
                        characterProperties2.setHpsPos((short) i11);
                        break;
                    case 70:
                        if (i11 == 0) {
                            if (characterProperties.getHpsPos() != 0) {
                                characterProperties2.setHps(Math.max(characterProperties2.getHps() + 2, 2));
                            }
                        } else if (characterProperties.getHpsPos() == 0) {
                            characterProperties2.setHps(Math.max(characterProperties2.getHps() - 2, 2));
                        }
                        break;
                    case 71:
                        CharacterProperties characterProperties3 = new CharacterProperties();
                        characterProperties3.setFtcAscii(4);
                        CharacterProperties characterProperties4 = (CharacterProperties) uncompressProperty(bArr, characterProperties3, styleSheet);
                        CharacterProperties chp = styleSheet.getStyleDescription(characterProperties.getBaseIstd()).getCHP();
                        if (characterProperties4.isFBold() == characterProperties2.isFBold()) {
                            characterProperties2.setFBold(chp.isFBold());
                        }
                        if (characterProperties4.isFItalic() == characterProperties2.isFItalic()) {
                            characterProperties2.setFItalic(chp.isFItalic());
                        }
                        if (characterProperties4.isFSmallCaps() == characterProperties2.isFSmallCaps()) {
                            characterProperties2.setFSmallCaps(chp.isFSmallCaps());
                        }
                        if (characterProperties4.isFVanish() == characterProperties2.isFVanish()) {
                            characterProperties2.setFVanish(chp.isFVanish());
                        }
                        if (characterProperties4.isFStrike() == characterProperties2.isFStrike()) {
                            characterProperties2.setFStrike(chp.isFStrike());
                        }
                        if (characterProperties4.isFCaps() == characterProperties2.isFCaps()) {
                            characterProperties2.setFCaps(chp.isFCaps());
                        }
                        if (characterProperties4.getFtcAscii() == characterProperties2.getFtcAscii()) {
                            characterProperties2.setFtcAscii(chp.getFtcAscii());
                        }
                        if (characterProperties4.getFtcFE() == characterProperties2.getFtcFE()) {
                            characterProperties2.setFtcFE(chp.getFtcFE());
                        }
                        if (characterProperties4.getFtcOther() == characterProperties2.getFtcOther()) {
                            characterProperties2.setFtcOther(chp.getFtcOther());
                        }
                        if (characterProperties4.getHps() == characterProperties2.getHps()) {
                            characterProperties2.setHps(chp.getHps());
                        }
                        if (characterProperties4.getHpsPos() == characterProperties2.getHpsPos()) {
                            characterProperties2.setHpsPos(chp.getHpsPos());
                        }
                        if (characterProperties4.getKul() == characterProperties2.getKul()) {
                            characterProperties2.setKul(chp.getKul());
                        }
                        if (characterProperties4.getDxaSpace() == characterProperties2.getDxaSpace()) {
                            characterProperties2.setDxaSpace(chp.getDxaSpace());
                        }
                        if (characterProperties4.getIco() == characterProperties2.getIco()) {
                            characterProperties2.setIco(chp.getIco());
                        }
                        if (characterProperties4.getLidDefault() == characterProperties2.getLidDefault()) {
                            characterProperties2.setLidDefault(chp.getLidDefault());
                        }
                        if (characterProperties4.getLidFE() == characterProperties2.getLidFE()) {
                            characterProperties2.setLidFE(chp.getLidFE());
                        }
                        break;
                    case 72:
                        characterProperties2.setIss((byte) i11);
                        break;
                    case 73:
                        characterProperties2.setHps(LittleEndian.getShort(bArr, 0));
                        break;
                    case 74:
                        characterProperties2.setHps(Math.max(characterProperties2.getHps() + LittleEndian.getShort(bArr, 0), 8));
                        break;
                    case 75:
                        characterProperties2.setHpsKern(i11);
                        break;
                    case 76:
                        doCHPOperation(characterProperties, characterProperties2, 71, i11, bArr, bArr2, i12, styleSheet);
                        break;
                    case 77:
                        characterProperties2.setHps(characterProperties2.getHps() + ((int) ((i11 / 100.0f) * characterProperties2.getHps())));
                        break;
                    case 78:
                        characterProperties2.setYsr((byte) i11);
                        break;
                    case 79:
                        characterProperties2.setFtcAscii((short) i11);
                        break;
                    case 80:
                        characterProperties2.setFtcFE((short) i11);
                        break;
                    case 81:
                        characterProperties2.setFtcOther((short) i11);
                        break;
                    default:
                        switch (i10) {
                            case 83:
                                characterProperties2.setFDStrike(getFlag(i11));
                                break;
                            case 84:
                                characterProperties2.setFImprint(getFlag(i11));
                                break;
                            case 85:
                                characterProperties2.setFSpec(getFlag(i11));
                                break;
                            case 86:
                                characterProperties2.setFObj(getFlag(i11));
                                break;
                            case 87:
                                characterProperties2.setFPropMark(bArr[0]);
                                characterProperties2.setIbstPropRMark(LittleEndian.getShort(bArr, 1));
                                characterProperties2.setDttmPropRMark(LittleEndian.getInt(bArr, 3));
                                break;
                            case 88:
                                characterProperties2.setFEmboss(getFlag(i11));
                                break;
                            case 89:
                                characterProperties2.setSfxtText((byte) i11);
                                break;
                            default:
                                switch (i10) {
                                    case 98:
                                        byte[] bArr3 = new byte[32];
                                        characterProperties2.setFDispFldRMark(bArr[0]);
                                        characterProperties2.setIbstDispFldRMark(LittleEndian.getShort(bArr, 1));
                                        characterProperties2.setDttmDispFldRMark(LittleEndian.getInt(bArr, 3));
                                        System.arraycopy(bArr, 7, bArr3, 0, 32);
                                        characterProperties2.setXstDispFldRMark(bArr3);
                                        break;
                                    case 99:
                                        characterProperties2.setIbstRMarkDel((short) i11);
                                        break;
                                    case 100:
                                        characterProperties2.setDttmRMarkDel(new short[]{LittleEndian.getShort(bArr2, i12 - 4), LittleEndian.getShort(bArr2, i12 - 2)});
                                        break;
                                    case 101:
                                        characterProperties2.setBrc(new short[]{LittleEndian.getShort(bArr2, i12 - 4), LittleEndian.getShort(bArr2, i12 - 2)});
                                        break;
                                    case 102:
                                        characterProperties2.setShd((short) i11);
                                        break;
                                    default:
                                        switch (i10) {
                                            case 109:
                                                characterProperties2.setLidDefault((short) i11);
                                                break;
                                            case 110:
                                                characterProperties2.setLidFE((short) i11);
                                                break;
                                            case 111:
                                                characterProperties2.setIdctHint((byte) i11);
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

    public static void doPAPOperation(ParagraphProperties paragraphProperties, int i10, int i11, byte[] bArr, byte[] bArr2, int i12, int i13) {
        if (i10 == 0) {
            paragraphProperties.setIstd(i11);
        }
        if (i10 == 62) {
            paragraphProperties.setAnld(bArr);
            return;
        }
        if (i10 == 69) {
            if (i13 == 6) {
                paragraphProperties.setNumrm(bArr);
                return;
            }
            return;
        }
        if (i10 == 71) {
            paragraphProperties.setFUsePgsuSettings((byte) i11);
            return;
        }
        if (i10 == 72) {
            paragraphProperties.setFAdjustRight((byte) i11);
            return;
        }
        switch (i10) {
            case 2:
                if (paragraphProperties.getIstd() <= 9 || paragraphProperties.getIstd() >= 1) {
                    paragraphProperties.setIstd(paragraphProperties.getIstd() + i11);
                    if (i11 <= 0) {
                        paragraphProperties.setIstd(Math.min(paragraphProperties.getIstd(), 1));
                    } else {
                        paragraphProperties.setIstd(Math.max(paragraphProperties.getIstd(), 9));
                    }
                }
                break;
            case 3:
                paragraphProperties.setJc((byte) i11);
                break;
            case 4:
                paragraphProperties.setFSideBySide((byte) i11);
                break;
            case 5:
                paragraphProperties.setFKeep((byte) i11);
                break;
            case 6:
                paragraphProperties.setFKeepFollow((byte) i11);
                break;
            case 7:
                paragraphProperties.setFPageBreakBefore((byte) i11);
                break;
            case 8:
                paragraphProperties.setBrcl((byte) i11);
                break;
            case 9:
                paragraphProperties.setBrcp((byte) i11);
                break;
            case 10:
                paragraphProperties.setIlvl((byte) i11);
                break;
            case 11:
                paragraphProperties.setIlfo(i11);
                break;
            case 12:
                paragraphProperties.setFNoLnn((byte) i11);
                break;
            default:
                switch (i10) {
                    case 14:
                        paragraphProperties.setDxaRight(i11);
                        break;
                    case 15:
                        paragraphProperties.setDxaLeft(i11);
                        break;
                    case 16:
                        paragraphProperties.setDxaLeft(paragraphProperties.getDxaLeft() + i11);
                        paragraphProperties.setDxaLeft(Math.max(0, paragraphProperties.getDxaLeft()));
                        break;
                    case 17:
                        paragraphProperties.setDxaLeft1(i11);
                        break;
                    case 18:
                        short[] lspd = paragraphProperties.getLspd();
                        lspd[0] = LittleEndian.getShort(bArr2, i12 - 4);
                        lspd[1] = LittleEndian.getShort(bArr2, i12 - 2);
                        break;
                    case 19:
                        paragraphProperties.setDyaBefore(i11);
                        break;
                    case 20:
                        paragraphProperties.setDyaAfter(i11);
                        break;
                    default:
                        switch (i10) {
                            case 22:
                                paragraphProperties.setFInTable((byte) i11);
                                break;
                            case 23:
                                paragraphProperties.setFTtp((byte) i11);
                                break;
                            case 24:
                                paragraphProperties.setDxaAbs(i11);
                                break;
                            case 25:
                                paragraphProperties.setDyaAbs(i11);
                                break;
                            case 26:
                                paragraphProperties.setDxaWidth(i11);
                                break;
                            default:
                                switch (i10) {
                                    case 34:
                                        paragraphProperties.setDxaFromText(i11);
                                        break;
                                    case 35:
                                        paragraphProperties.setWr((byte) i11);
                                        break;
                                    case 36:
                                        short[] brcTop = paragraphProperties.getBrcTop();
                                        brcTop[0] = LittleEndian.getShort(bArr2, i12 - 4);
                                        brcTop[1] = LittleEndian.getShort(bArr2, i12 - 2);
                                        break;
                                    case 37:
                                        short[] brcLeft = paragraphProperties.getBrcLeft();
                                        brcLeft[0] = LittleEndian.getShort(bArr2, i12 - 4);
                                        brcLeft[1] = LittleEndian.getShort(bArr2, i12 - 2);
                                        break;
                                    case 38:
                                        short[] brcBottom = paragraphProperties.getBrcBottom();
                                        brcBottom[0] = LittleEndian.getShort(bArr2, i12 - 4);
                                        brcBottom[1] = LittleEndian.getShort(bArr2, i12 - 2);
                                        break;
                                    case 39:
                                        short[] brcRight = paragraphProperties.getBrcRight();
                                        brcRight[0] = LittleEndian.getShort(bArr2, i12 - 4);
                                        brcRight[1] = LittleEndian.getShort(bArr2, i12 - 2);
                                        break;
                                    case 40:
                                        short[] brcBetween = paragraphProperties.getBrcBetween();
                                        brcBetween[0] = LittleEndian.getShort(bArr2, i12 - 4);
                                        brcBetween[1] = LittleEndian.getShort(bArr2, i12 - 2);
                                        break;
                                    case 41:
                                        short[] brcBar = paragraphProperties.getBrcBar();
                                        brcBar[0] = LittleEndian.getShort(bArr2, i12 - 4);
                                        brcBar[1] = LittleEndian.getShort(bArr2, i12 - 2);
                                        break;
                                    case 42:
                                        paragraphProperties.setFNoAutoHyph((byte) i11);
                                        break;
                                    case 43:
                                        paragraphProperties.setDyaHeight(i11);
                                        break;
                                    case 44:
                                        paragraphProperties.setDcs((short) i11);
                                        break;
                                    case 45:
                                        paragraphProperties.setShd((short) i11);
                                        break;
                                    case 46:
                                        paragraphProperties.setDyaFromText(i11);
                                        break;
                                    case 47:
                                        paragraphProperties.setDxaFromText(i11);
                                        break;
                                    case 48:
                                        paragraphProperties.setFLocked((byte) i11);
                                        break;
                                    case 49:
                                        paragraphProperties.setFWidowControl((byte) i11);
                                        break;
                                    default:
                                        switch (i10) {
                                            case 51:
                                                paragraphProperties.setFKinsoku((byte) i11);
                                                break;
                                            case 52:
                                                paragraphProperties.setFWordWrap((byte) i11);
                                                break;
                                            case 53:
                                                paragraphProperties.setFOverflowPunct((byte) i11);
                                                break;
                                            case 54:
                                                paragraphProperties.setFTopLinePunct((byte) i11);
                                                break;
                                            case 55:
                                                paragraphProperties.setFAutoSpaceDE((byte) i11);
                                                break;
                                            case 56:
                                                paragraphProperties.setFAutoSpaceDN((byte) i11);
                                                break;
                                            case 57:
                                                paragraphProperties.setWAlignFont(i11);
                                                break;
                                            case 58:
                                                paragraphProperties.setFontAlign((short) i11);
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

    public static void doSEPOperation(SectionProperties sectionProperties, int i10, int i11, byte[] bArr) {
        switch (i10) {
            case 0:
                sectionProperties.setCnsPgn((byte) i11);
                break;
            case 1:
                sectionProperties.setIHeadingPgn((byte) i11);
                break;
            case 2:
                sectionProperties.setOlstAnm(bArr);
                break;
            case 5:
                sectionProperties.setFEvenlySpaced(getFlag(i11));
                break;
            case 6:
                sectionProperties.setFUnlocked(getFlag(i11));
                break;
            case 7:
                sectionProperties.setDmBinFirst((short) i11);
                break;
            case 8:
                sectionProperties.setDmBinOther((short) i11);
                break;
            case 9:
                sectionProperties.setBkc((byte) i11);
                break;
            case 10:
                sectionProperties.setFTitlePage(getFlag(i11));
                break;
            case 11:
                sectionProperties.setCcolM1((short) i11);
                break;
            case 12:
                sectionProperties.setDxaColumns(i11);
                break;
            case 13:
                sectionProperties.setFAutoPgn(getFlag(i11));
                break;
            case 14:
                sectionProperties.setNfcPgn((byte) i11);
                break;
            case 15:
                sectionProperties.setDyaPgn((short) i11);
                break;
            case 16:
                sectionProperties.setDxaPgn((short) i11);
                break;
            case 17:
                sectionProperties.setFPgnRestart(getFlag(i11));
                break;
            case 18:
                sectionProperties.setFEndNote(getFlag(i11));
                break;
            case 19:
                sectionProperties.setLnc((byte) i11);
                break;
            case 20:
                sectionProperties.setGrpfIhdt((byte) i11);
                break;
            case 21:
                sectionProperties.setNLnnMod((short) i11);
                break;
            case 22:
                sectionProperties.setDxaLnn(i11);
                break;
            case 23:
                sectionProperties.setDyaHdrTop(i11);
                break;
            case 24:
                sectionProperties.setDyaHdrBottom(i11);
                break;
            case 25:
                sectionProperties.setFLBetween(getFlag(i11));
                break;
            case 26:
                sectionProperties.setVjc((byte) i11);
                break;
            case 27:
                sectionProperties.setLnnMin((short) i11);
                break;
            case 28:
                sectionProperties.setPgnStart((short) i11);
                break;
            case 29:
                sectionProperties.setDmOrientPage((byte) i11);
                break;
            case 31:
                sectionProperties.setXaPage(i11);
                break;
            case 32:
                sectionProperties.setYaPage(i11);
                break;
            case 33:
                sectionProperties.setDxaLeft(i11);
                break;
            case 34:
                sectionProperties.setDxaRight(i11);
                break;
            case 35:
                sectionProperties.setDyaTop(i11);
                break;
            case 36:
                sectionProperties.setDyaBottom(i11);
                break;
            case 37:
                sectionProperties.setDzaGutter(i11);
                break;
            case 38:
                sectionProperties.setDmPaperReq((short) i11);
                break;
            case 39:
                sectionProperties.setFPropMark(getFlag(bArr[0]));
                break;
            case 43:
                short[] brcTop = sectionProperties.getBrcTop();
                brcTop[0] = (short) (i11 & 65535);
                brcTop[1] = (short) ((i11 & SupportMenu.CATEGORY_MASK) >> 16);
                break;
            case 44:
                short[] brcLeft = sectionProperties.getBrcLeft();
                brcLeft[0] = (short) (i11 & 65535);
                brcLeft[1] = (short) ((i11 & SupportMenu.CATEGORY_MASK) >> 16);
                break;
            case 45:
                short[] brcBottom = sectionProperties.getBrcBottom();
                brcBottom[0] = (short) (i11 & 65535);
                brcBottom[1] = (short) ((i11 & SupportMenu.CATEGORY_MASK) >> 16);
                break;
            case 46:
                short[] brcRight = sectionProperties.getBrcRight();
                brcRight[0] = (short) (i11 & 65535);
                brcRight[1] = (short) ((i11 & SupportMenu.CATEGORY_MASK) >> 16);
                break;
            case 47:
                sectionProperties.setPgbProp(i11);
                break;
            case 48:
                sectionProperties.setDxtCharSpace(i11);
                break;
            case 49:
                sectionProperties.setDyaLinePitch(i11);
                break;
            case 51:
                sectionProperties.setWTextFlow((short) i11);
                break;
        }
    }

    public static void doTAPOperation(TableProperties tableProperties, int i10, int i11, byte[] bArr) {
        if (i10 == 0) {
            tableProperties.setJc((short) i11);
            return;
        }
        int i12 = 0;
        if (i10 == 1) {
            short[] rgdxaCenter = tableProperties.getRgdxaCenter();
            short itcMac = tableProperties.getItcMac();
            int dxaGapHalf = i11 - (tableProperties.getDxaGapHalf() + rgdxaCenter[0]);
            while (i12 < itcMac) {
                rgdxaCenter[i12] = (short) (rgdxaCenter[i12] + dxaGapHalf);
                i12++;
            }
            return;
        }
        if (i10 == 2) {
            short[] rgdxaCenter2 = tableProperties.getRgdxaCenter();
            if (rgdxaCenter2 != null) {
                rgdxaCenter2[0] = (short) (rgdxaCenter2[0] + (tableProperties.getDxaGapHalf() - i11));
            }
            tableProperties.setDxaGapHalf(i11);
            return;
        }
        if (i10 == 3) {
            tableProperties.setFCantSplit(getFlag(i11));
            return;
        }
        if (i10 == 4) {
            tableProperties.setFTableHeader(getFlag(i11));
            return;
        }
        if (i10 == 5) {
            short[] brcTop = tableProperties.getBrcTop();
            short[] brcLeft = tableProperties.getBrcLeft();
            short[] brcBottom = tableProperties.getBrcBottom();
            short[] brcRight = tableProperties.getBrcRight();
            short[] brcVertical = tableProperties.getBrcVertical();
            short[] brcHorizontal = tableProperties.getBrcHorizontal();
            brcTop[0] = LittleEndian.getShort(bArr, 0);
            brcTop[1] = LittleEndian.getShort(bArr, 2);
            brcLeft[0] = LittleEndian.getShort(bArr, 4);
            brcLeft[1] = LittleEndian.getShort(bArr, 6);
            brcBottom[0] = LittleEndian.getShort(bArr, 8);
            brcBottom[1] = LittleEndian.getShort(bArr, 10);
            brcRight[0] = LittleEndian.getShort(bArr, 12);
            brcRight[1] = LittleEndian.getShort(bArr, 14);
            brcHorizontal[0] = LittleEndian.getShort(bArr, 16);
            brcHorizontal[1] = LittleEndian.getShort(bArr, 18);
            brcVertical[0] = LittleEndian.getShort(bArr, 20);
            brcVertical[1] = LittleEndian.getShort(bArr, 22);
            return;
        }
        if (i10 == 7) {
            tableProperties.setDyaRowHeight(i11);
            return;
        }
        if (i10 == 8) {
            int i13 = bArr[0];
            short[] sArr = new short[i13 + 1];
            TableCellDescriptor[] tableCellDescriptorArr = new TableCellDescriptor[i13];
            short s9 = (short) i13;
            tableProperties.setItcMac(s9);
            tableProperties.setRgdxaCenter(sArr);
            tableProperties.setRgtc(tableCellDescriptorArr);
            while (i12 < s9) {
                sArr[i12] = LittleEndian.getShort(bArr, (i12 * 2) + 1);
                tableCellDescriptorArr[i12] = TableCellDescriptor.convertBytesToTC(bArr, (i12 * 20) + ((s9 + 1) * 2) + 1);
                i12++;
            }
            sArr[s9] = LittleEndian.getShort(bArr, (s9 * 2) + 1);
            return;
        }
        if (i10 == 32) {
            TCAbstractType[] rgtc = tableProperties.getRgtc();
            for (int i14 = bArr[0]; i14 < bArr[1]; i14++) {
                char c6 = bArr[2];
                if ((c6 & '\b') > 0) {
                    short[] brcRight2 = rgtc[i14].getBrcRight();
                    brcRight2[0] = LittleEndian.getShort(bArr, 6);
                    brcRight2[1] = LittleEndian.getShort(bArr, 8);
                } else if ((c6 & 4) > 0) {
                    short[] brcBottom2 = rgtc[i14].getBrcBottom();
                    brcBottom2[0] = LittleEndian.getShort(bArr, 6);
                    brcBottom2[1] = LittleEndian.getShort(bArr, 8);
                } else if ((c6 & 2) > 0) {
                    short[] brcLeft2 = rgtc[i14].getBrcLeft();
                    brcLeft2[0] = LittleEndian.getShort(bArr, 6);
                    brcLeft2[1] = LittleEndian.getShort(bArr, 8);
                } else if ((c6 & 1) > 0) {
                    short[] brcTop2 = rgtc[i14].getBrcTop();
                    brcTop2[0] = LittleEndian.getShort(bArr, 6);
                    brcTop2[1] = LittleEndian.getShort(bArr, 8);
                }
            }
            return;
        }
        if (i10 != 33) {
            return;
        }
        int i15 = ((-16777216) & i11) >> 24;
        int i16 = (16711680 & i11) >> 16;
        int i17 = i11 & 65535;
        short itcMac2 = tableProperties.getItcMac();
        int i18 = itcMac2 + i16;
        short[] sArr2 = new short[i18 + 1];
        TableCellDescriptor[] tableCellDescriptorArr2 = new TableCellDescriptor[i18];
        if (i15 >= itcMac2) {
            System.arraycopy(tableProperties.getRgdxaCenter(), 0, sArr2, 0, itcMac2 + 1);
            System.arraycopy(tableProperties.getRgtc(), 0, tableCellDescriptorArr2, 0, itcMac2);
            i15 = itcMac2;
        } else {
            int i19 = i15 + 1;
            System.arraycopy(tableProperties.getRgdxaCenter(), 0, sArr2, 0, i19);
            int i20 = i15 + i16;
            int i21 = itcMac2 - i15;
            System.arraycopy(tableProperties.getRgdxaCenter(), i19, sArr2, i20, i21);
            System.arraycopy(tableProperties.getRgtc(), 0, tableCellDescriptorArr2, 0, i15);
            System.arraycopy(tableProperties.getRgtc(), i15, tableCellDescriptorArr2, i20, i21);
        }
        int i22 = i15;
        while (true) {
            int i23 = i15 + i16;
            if (i22 >= i23) {
                sArr2[i23] = (short) (sArr2[i23 - 1] + i17);
                return;
            } else {
                tableCellDescriptorArr2[i22] = new TableCellDescriptor();
                sArr2[i22] = (short) (sArr2[i22 - 1] + i17);
                i22++;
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
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0101  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object uncompressProperty(byte[] bArr, Object obj, StyleSheet styleSheet, boolean z4) {
        Object objClone;
        Object obj2;
        byte b;
        int i10;
        int i11;
        int i12;
        short s9;
        int unsignedByte;
        int i13;
        byte[] bArr2;
        byte b4;
        byte b10;
        Object objClone2;
        int i14 = 3;
        byte b11 = 1;
        if (obj instanceof ParagraphProperties) {
            try {
                objClone = ((ParagraphProperties) obj).clone();
            } catch (Exception unused) {
                objClone = null;
            }
            if (z4) {
                ((ParagraphProperties) objClone).setIstd(LittleEndian.getShort(bArr, 0));
                obj2 = objClone;
                b = 1;
                i10 = 2;
            } else {
                obj2 = objClone;
                b = 1;
                i10 = 0;
            }
        } else {
            if (obj instanceof CharacterProperties) {
                try {
                    objClone2 = ((CharacterProperties) obj).clone();
                    try {
                        ((CharacterProperties) objClone2).setBaseIstd(((CharacterProperties) obj).getIstd());
                    } catch (Exception unused2) {
                    }
                } catch (Exception unused3) {
                    objClone2 = null;
                }
                obj2 = objClone2;
                b = 2;
            } else if (obj instanceof SectionProperties) {
                obj2 = obj;
                b = 4;
            } else {
                if (!(obj instanceof TableProperties)) {
                    return null;
                }
                obj2 = obj;
                b = 5;
                i10 = 2;
            }
            i10 = 0;
        }
        while (i10 < bArr.length) {
            short s10 = LittleEndian.getShort(bArr, i10);
            int i15 = i10 + 2;
            byte b12 = (byte) ((57344 & s10) >> 13);
            switch (b12) {
                case 0:
                case 1:
                    i11 = bArr[i15];
                    i12 = b11;
                    bArr2 = null;
                    int i16 = i15 + i12;
                    short s11 = (short) (s10 & EscherProperties.LINESTYLE__NOLINEDRAWDASH);
                    byte b13 = (byte) ((s10 & 7168) >> 10);
                    if (b != b11) {
                        b4 = b;
                        b10 = b11;
                        if (b13 == b10) {
                            doPAPOperation((ParagraphProperties) obj2, s11, i11, bArr2, bArr, i16, b12);
                        }
                    } else if (b != 2) {
                        if (b == 4) {
                            doSEPOperation((SectionProperties) obj2, s11, i11, bArr2);
                        } else if (b == 5 && b13 == 5) {
                            doTAPOperation((TableProperties) obj2, s11, i11, bArr2);
                        }
                        b4 = b;
                        b10 = b11;
                    } else {
                        b4 = b;
                        b10 = b11;
                        doCHPOperation((CharacterProperties) obj, (CharacterProperties) obj2, s11, i11, bArr2, bArr, i16, styleSheet);
                    }
                    b11 = b10;
                    i10 = i16;
                    b = b4;
                    i14 = 3;
                    break;
                case 2:
                    s9 = LittleEndian.getShort(bArr, i15);
                    i11 = s9;
                    i12 = 2;
                    bArr2 = null;
                    int i162 = i15 + i12;
                    short s112 = (short) (s10 & EscherProperties.LINESTYLE__NOLINEDRAWDASH);
                    byte b132 = (byte) ((s10 & 7168) >> 10);
                    if (b != b11) {
                    }
                    b11 = b10;
                    i10 = i162;
                    b = b4;
                    i14 = 3;
                    break;
                case 3:
                    i11 = LittleEndian.getInt(bArr, i15);
                    i12 = 4;
                    bArr2 = null;
                    int i1622 = i15 + i12;
                    short s1122 = (short) (s10 & EscherProperties.LINESTYLE__NOLINEDRAWDASH);
                    byte b1322 = (byte) ((s10 & 7168) >> 10);
                    if (b != b11) {
                    }
                    b11 = b10;
                    i10 = i1622;
                    b = b4;
                    i14 = 3;
                    break;
                case 4:
                case 5:
                    s9 = LittleEndian.getShort(bArr, i15);
                    i11 = s9;
                    i12 = 2;
                    bArr2 = null;
                    int i16222 = i15 + i12;
                    short s11222 = (short) (s10 & EscherProperties.LINESTYLE__NOLINEDRAWDASH);
                    byte b13222 = (byte) ((s10 & 7168) >> 10);
                    if (b != b11) {
                    }
                    b11 = b10;
                    i10 = i16222;
                    b = b4;
                    i14 = 3;
                    break;
                case 6:
                    if (s10 != -10744) {
                        unsignedByte = LittleEndian.getUnsignedByte(bArr, i15);
                        i13 = i10 + i14;
                    } else {
                        unsignedByte = LittleEndian.getShort(bArr, i15) - b11;
                        i13 = i10 + 4;
                    }
                    byte[] bArr3 = new byte[unsignedByte];
                    System.arraycopy(bArr, i13, bArr3, 0, unsignedByte);
                    bArr2 = bArr3;
                    i11 = 0;
                    int i17 = unsignedByte;
                    i15 = i13;
                    i12 = i17;
                    int i162222 = i15 + i12;
                    short s112222 = (short) (s10 & EscherProperties.LINESTYLE__NOLINEDRAWDASH);
                    byte b132222 = (byte) ((s10 & 7168) >> 10);
                    if (b != b11) {
                    }
                    b11 = b10;
                    i10 = i162222;
                    b = b4;
                    i14 = 3;
                    break;
                case 7:
                    byte b14 = bArr[i15];
                    byte b15 = bArr[i10 + 3];
                    byte b16 = bArr[i10 + 4];
                    byte[] bArr4 = new byte[4];
                    bArr4[0] = b14;
                    bArr4[b11] = b15;
                    bArr4[2] = b16;
                    bArr4[i14] = 0;
                    i11 = LittleEndian.getInt(bArr4, 0);
                    i12 = i14;
                    bArr2 = null;
                    int i1622222 = i15 + i12;
                    short s1122222 = (short) (s10 & EscherProperties.LINESTYLE__NOLINEDRAWDASH);
                    byte b1322222 = (byte) ((s10 & 7168) >> 10);
                    if (b != b11) {
                    }
                    b11 = b10;
                    i10 = i1622222;
                    b = b4;
                    i14 = 3;
                    break;
                default:
                    throw new RuntimeException("unrecognized pap opcode");
            }
        }
        return obj2;
    }
}
