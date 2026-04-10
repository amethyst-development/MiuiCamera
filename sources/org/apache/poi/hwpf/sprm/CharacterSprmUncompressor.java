package org.apache.poi.hwpf.sprm;

import org.apache.poi.hwpf.model.Colorref;
import org.apache.poi.hwpf.model.Hyphenation;
import org.apache.poi.hwpf.model.StyleSheet;
import org.apache.poi.hwpf.usermodel.BorderCode;
import org.apache.poi.hwpf.usermodel.CharacterProperties;
import org.apache.poi.hwpf.usermodel.DateAndTime;
import org.apache.poi.hwpf.usermodel.ShadingDescriptor80;
import org.apache.poi.util.Internal;
import org.apache.poi.util.LittleEndian;
import org.apache.poi.util.POILogFactory;
import org.apache.poi.util.POILogger;

/* JADX INFO: loaded from: classes7.dex */
@Internal
public final class CharacterSprmUncompressor extends SprmUncompressor {
    private static final POILogger logger = POILogFactory.getLogger(CharacterSprmUncompressor.class);

    private static void applySprms(CharacterProperties characterProperties, byte[] bArr, int i10, boolean z4, CharacterProperties characterProperties2) {
        SprmIterator sprmIterator = new SprmIterator(bArr, i10);
        while (sprmIterator.hasNext()) {
            SprmOperation next = sprmIterator.next();
            if (next.getType() == 2) {
                unCompressCHPOperation(characterProperties, characterProperties2, next);
            } else if (z4) {
                logger.log(5, "Non-CHP SPRM returned by SprmIterator: " + next);
            }
        }
    }

    private static boolean getCHPFlag(byte b, boolean z4) {
        if (b == 0) {
            return false;
        }
        if (b == 1) {
            return true;
        }
        int i10 = b & 129;
        if (i10 == 128) {
            return z4;
        }
        if (i10 == 129) {
            return !z4;
        }
        return false;
    }

    private static Integer getIstd(byte[] bArr, int i10) {
        Integer numValueOf = null;
        try {
            SprmIterator sprmIterator = new SprmIterator(bArr, i10);
            while (sprmIterator.hasNext()) {
                SprmOperation next = sprmIterator.next();
                if (next.getType() == 2 && next.getOperation() == 48) {
                    numValueOf = Integer.valueOf(next.getOperand());
                }
            }
        } catch (Exception e) {
            logger.log(7, (Object) "Unable to extract istd from direct CHP SPRM: ", (Object) e, (Throwable) e);
        }
        return numValueOf;
    }

    public static void unCompressCHPOperation(CharacterProperties characterProperties, CharacterProperties characterProperties2, SprmOperation sprmOperation) {
        switch (sprmOperation.getOperation()) {
            case 0:
                characterProperties2.setFRMarkDel(SprmUncompressor.getFlag(sprmOperation.getOperand()));
                break;
            case 1:
                characterProperties2.setFRMark(SprmUncompressor.getFlag(sprmOperation.getOperand()));
                break;
            case 2:
                characterProperties2.setFFldVanish(SprmUncompressor.getFlag(sprmOperation.getOperand()));
                break;
            case 3:
                characterProperties2.setFcPic(sprmOperation.getOperand());
                characterProperties2.setFSpec(true);
                break;
            case 4:
                characterProperties2.setIbstRMark((short) sprmOperation.getOperand());
                break;
            case 5:
                characterProperties2.setDttmRMark(new DateAndTime(sprmOperation.getGrpprl(), sprmOperation.getGrpprlOffset()));
                break;
            case 6:
                characterProperties2.setFData(SprmUncompressor.getFlag(sprmOperation.getOperand()));
                break;
            case 7:
            case 11:
            case 13:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 47:
            case 49:
            case 52:
            case 71:
            case 76:
            case 82:
            case 90:
            case 91:
            case 92:
            case 93:
            case 94:
            case 95:
            case 96:
            case 97:
            case 103:
            case 104:
            case 105:
            case 106:
            case 107:
            case 108:
            case 113:
            case 114:
            case 115:
            case 116:
                break;
            case 8:
                int operand = sprmOperation.getOperand();
                characterProperties2.setFChsDiff(SprmUncompressor.getFlag((short) (operand & 255)));
                characterProperties2.setChse((short) (operand & 16776960));
                break;
            case 9:
                characterProperties2.setFSpec(true);
                characterProperties2.setFtcSym(LittleEndian.getShort(sprmOperation.getGrpprl(), sprmOperation.getGrpprlOffset()));
                characterProperties2.setXchSym(LittleEndian.getShort(sprmOperation.getGrpprl(), sprmOperation.getGrpprlOffset() + 2));
                break;
            case 10:
                characterProperties2.setFOle2(SprmUncompressor.getFlag(sprmOperation.getOperand()));
                break;
            case 12:
                characterProperties2.setIcoHighlight((byte) sprmOperation.getOperand());
                characterProperties2.setFHighlight(SprmUncompressor.getFlag(sprmOperation.getOperand()));
                break;
            case 14:
                characterProperties2.setFcObj(sprmOperation.getOperand());
                break;
            case 48:
                characterProperties2.setIstd(sprmOperation.getOperand());
                break;
            case 50:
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
                break;
            case 51:
                characterProperties.clone().setFSpec(characterProperties2.isFSpec());
                break;
            case 53:
                characterProperties2.setFBold(getCHPFlag((byte) sprmOperation.getOperand(), characterProperties.isFBold()));
                break;
            case 54:
                characterProperties2.setFItalic(getCHPFlag((byte) sprmOperation.getOperand(), characterProperties.isFItalic()));
                break;
            case 55:
                characterProperties2.setFStrike(getCHPFlag((byte) sprmOperation.getOperand(), characterProperties.isFStrike()));
                break;
            case 56:
                characterProperties2.setFOutline(getCHPFlag((byte) sprmOperation.getOperand(), characterProperties.isFOutline()));
                break;
            case 57:
                characterProperties2.setFShadow(getCHPFlag((byte) sprmOperation.getOperand(), characterProperties.isFShadow()));
                break;
            case 58:
                characterProperties2.setFSmallCaps(getCHPFlag((byte) sprmOperation.getOperand(), characterProperties.isFSmallCaps()));
                break;
            case 59:
                characterProperties2.setFCaps(getCHPFlag((byte) sprmOperation.getOperand(), characterProperties.isFCaps()));
                break;
            case 60:
                characterProperties2.setFVanish(getCHPFlag((byte) sprmOperation.getOperand(), characterProperties.isFVanish()));
                break;
            case 61:
                characterProperties2.setFtcAscii((short) sprmOperation.getOperand());
                break;
            case 62:
                characterProperties2.setKul((byte) sprmOperation.getOperand());
                break;
            case 63:
                int operand2 = sprmOperation.getOperand();
                int i10 = operand2 & 255;
                if (i10 != 0) {
                    characterProperties2.setHps(i10);
                }
                byte b = (byte) (((byte) ((65280 & operand2) >>> 8)) >>> 1);
                if (b != 0) {
                    characterProperties2.setHps(Math.max((b * 2) + characterProperties2.getHps(), 2));
                }
                byte b4 = (byte) ((16711680 & operand2) >>> 16);
                if (b4 != 128) {
                    characterProperties2.setHpsPos(b4);
                }
                boolean z4 = (operand2 & 256) > 0;
                if (z4 && b4 != 128 && b4 != 0 && characterProperties.getHpsPos() == 0) {
                    characterProperties2.setHps(Math.max(characterProperties2.getHps() - 2, 2));
                }
                if (z4 && b4 == 0 && characterProperties.getHpsPos() != 0) {
                    characterProperties2.setHps(Math.max(characterProperties2.getHps() + 2, 2));
                    break;
                }
                break;
            case 64:
                characterProperties2.setDxaSpace(sprmOperation.getOperand());
                break;
            case 65:
                characterProperties2.setLidDefault((short) sprmOperation.getOperand());
                break;
            case 66:
                characterProperties2.setIco((byte) sprmOperation.getOperand());
                break;
            case 67:
                characterProperties2.setHps(sprmOperation.getOperand());
                break;
            case 68:
                characterProperties2.setHps(Math.max((((byte) sprmOperation.getOperand()) * 2) + characterProperties2.getHps(), 2));
                break;
            case 69:
                characterProperties2.setHpsPos((short) sprmOperation.getOperand());
                break;
            case 70:
                if (sprmOperation.getOperand() == 0) {
                    if (characterProperties.getHpsPos() != 0) {
                        characterProperties2.setHps(Math.max(characterProperties2.getHps() + 2, 2));
                    }
                } else if (characterProperties.getHpsPos() == 0) {
                    characterProperties2.setHps(Math.max(characterProperties2.getHps() - 2, 2));
                }
                break;
            case 72:
                characterProperties2.setIss((byte) sprmOperation.getOperand());
                break;
            case 73:
                characterProperties2.setHps(LittleEndian.getShort(sprmOperation.getGrpprl(), sprmOperation.getGrpprlOffset()));
                break;
            case 74:
                characterProperties2.setHps(Math.max(characterProperties2.getHps() + LittleEndian.getShort(sprmOperation.getGrpprl(), sprmOperation.getGrpprlOffset()), 8));
                break;
            case 75:
                characterProperties2.setHpsKern(sprmOperation.getOperand());
                break;
            case 77:
                characterProperties2.setHps(characterProperties2.getHps() + ((int) ((sprmOperation.getOperand() / 100.0f) * characterProperties2.getHps())));
                break;
            case 78:
                characterProperties2.setHresi(new Hyphenation((short) sprmOperation.getOperand()));
                break;
            case 79:
                characterProperties2.setFtcAscii((short) sprmOperation.getOperand());
                break;
            case 80:
                characterProperties2.setFtcFE((short) sprmOperation.getOperand());
                break;
            case 81:
                characterProperties2.setFtcOther((short) sprmOperation.getOperand());
                break;
            case 83:
                characterProperties2.setFDStrike(SprmUncompressor.getFlag(sprmOperation.getOperand()));
                break;
            case 84:
                characterProperties2.setFImprint(SprmUncompressor.getFlag(sprmOperation.getOperand()));
                break;
            case 85:
                characterProperties2.setFSpec(SprmUncompressor.getFlag(sprmOperation.getOperand()));
                break;
            case 86:
                characterProperties2.setFObj(SprmUncompressor.getFlag(sprmOperation.getOperand()));
                break;
            case 87:
                byte[] grpprl = sprmOperation.getGrpprl();
                int grpprlOffset = sprmOperation.getGrpprlOffset();
                characterProperties2.setFPropRMark(grpprl[grpprlOffset] != 0);
                characterProperties2.setIbstPropRMark(LittleEndian.getShort(grpprl, grpprlOffset + 1));
                characterProperties2.setDttmPropRMark(new DateAndTime(grpprl, grpprlOffset + 3));
                break;
            case 88:
                characterProperties2.setFEmboss(SprmUncompressor.getFlag(sprmOperation.getOperand()));
                break;
            case 89:
                characterProperties2.setSfxtText((byte) sprmOperation.getOperand());
                break;
            case 98:
                byte[] bArr = new byte[32];
                byte[] grpprl2 = sprmOperation.getGrpprl();
                int grpprlOffset2 = sprmOperation.getGrpprlOffset();
                characterProperties2.setFDispFldRMark(grpprl2[grpprlOffset2] != 0);
                characterProperties2.setIbstDispFldRMark(LittleEndian.getShort(grpprl2, grpprlOffset2 + 1));
                characterProperties2.setDttmDispFldRMark(new DateAndTime(grpprl2, grpprlOffset2 + 3));
                System.arraycopy(grpprl2, grpprlOffset2 + 7, bArr, 0, 32);
                characterProperties2.setXstDispFldRMark(bArr);
                break;
            case 99:
                characterProperties2.setIbstRMarkDel((short) sprmOperation.getOperand());
                break;
            case 100:
                characterProperties2.setDttmRMarkDel(new DateAndTime(sprmOperation.getGrpprl(), sprmOperation.getGrpprlOffset()));
                break;
            case 101:
                characterProperties2.setBrc(new BorderCode(sprmOperation.getGrpprl(), sprmOperation.getGrpprlOffset()));
                break;
            case 102:
                characterProperties2.setShd(new ShadingDescriptor80(sprmOperation.getGrpprl(), sprmOperation.getGrpprlOffset()).toShadingDescriptor());
                break;
            case 109:
                characterProperties2.setLidDefault((short) sprmOperation.getOperand());
                break;
            case 110:
                characterProperties2.setLidFE((short) sprmOperation.getOperand());
                break;
            case 111:
                characterProperties2.setIdctHint((byte) sprmOperation.getOperand());
                break;
            case 112:
                characterProperties2.setCv(new Colorref(sprmOperation.getOperand()));
                break;
            case 117:
                characterProperties2.setFNoProof(getCHPFlag((byte) sprmOperation.getOperand(), characterProperties.isFNoProof()));
                break;
            default:
                logger.log(1, "Unknown CHP sprm ignored: " + sprmOperation);
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public static CharacterProperties uncompressCHP(CharacterProperties characterProperties, byte[] bArr, int i10) {
        CharacterProperties characterPropertiesClone = characterProperties.clone();
        applySprms(characterProperties, bArr, i10, true, characterPropertiesClone);
        return characterPropertiesClone;
    }

    public static CharacterProperties uncompressCHP(StyleSheet styleSheet, CharacterProperties characterProperties, byte[] bArr, int i10) {
        CharacterProperties characterPropertiesClone;
        if (characterProperties == null) {
            characterProperties = new CharacterProperties();
            characterPropertiesClone = new CharacterProperties();
        } else {
            characterPropertiesClone = characterProperties.clone();
        }
        Integer istd = getIstd(bArr, i10);
        if (istd != null) {
            try {
                applySprms(characterProperties, styleSheet.getCHPX(istd.intValue()), 0, false, characterPropertiesClone);
            } catch (Exception e) {
                logger.log(7, (Object) "Unable to apply all style ", (Object) istd, (Object) " CHP SPRMs to CHP: ", (Object) e, (Throwable) e);
            }
        }
        CharacterProperties characterPropertiesClone2 = characterPropertiesClone.clone();
        try {
            applySprms(characterPropertiesClone, bArr, i10, true, characterPropertiesClone2);
        } catch (Exception e2) {
            logger.log(7, (Object) "Unable to process all direct CHP SPRMs: ", (Object) e2, (Throwable) e2);
        }
        return characterPropertiesClone2;
    }
}
