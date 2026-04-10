package org.apache.poi.hwpf.sprm;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.apache.poi.hwpf.model.TabDescriptor;
import org.apache.poi.hwpf.model.types.TBDAbstractType;
import org.apache.poi.hwpf.usermodel.BorderCode;
import org.apache.poi.hwpf.usermodel.DateAndTime;
import org.apache.poi.hwpf.usermodel.DropCapSpecifier;
import org.apache.poi.hwpf.usermodel.LineSpacingDescriptor;
import org.apache.poi.hwpf.usermodel.ParagraphProperties;
import org.apache.poi.hwpf.usermodel.ShadingDescriptor;
import org.apache.poi.hwpf.usermodel.ShadingDescriptor80;
import org.apache.poi.util.Internal;
import org.apache.poi.util.LittleEndian;
import org.apache.poi.util.POILogFactory;
import org.apache.poi.util.POILogger;

/* JADX INFO: loaded from: classes7.dex */
@Internal
public final class ParagraphSprmUncompressor extends SprmUncompressor {
    private static final POILogger logger = POILogFactory.getLogger(ParagraphSprmUncompressor.class);

    private static void handleTabs(ParagraphProperties paragraphProperties, SprmOperation sprmOperation) {
        byte[] grpprl = sprmOperation.getGrpprl();
        int grpprlOffset = sprmOperation.getGrpprlOffset();
        int i10 = grpprlOffset + 1;
        byte b = grpprl[grpprlOffset];
        int[] rgdxaTab = paragraphProperties.getRgdxaTab();
        TabDescriptor[] rgtbd = paragraphProperties.getRgtbd();
        HashMap map = new HashMap();
        for (int i11 = 0; i11 < rgdxaTab.length; i11++) {
            map.put(Integer.valueOf(rgdxaTab[i11]), rgtbd[i11]);
        }
        for (int i12 = 0; i12 < b; i12++) {
            map.remove(Integer.valueOf(LittleEndian.getShort(grpprl, i10)));
            i10 += 2;
        }
        int i13 = i10 + 1;
        byte b4 = grpprl[i10];
        int i14 = i13;
        for (int i15 = 0; i15 < b4; i15++) {
            map.put(Integer.valueOf(LittleEndian.getShort(grpprl, i14)), new TabDescriptor(grpprl, (TBDAbstractType.getSize() * b4) + i15 + i13));
            i14 += 2;
        }
        int size = map.size();
        int[] iArr = new int[size];
        TabDescriptor[] tabDescriptorArr = new TabDescriptor[size];
        ArrayList arrayList = new ArrayList(map.keySet());
        Collections.sort(arrayList);
        for (int i16 = 0; i16 < size; i16++) {
            Integer num = (Integer) arrayList.get(i16);
            iArr[i16] = num.intValue();
            if (map.containsKey(num)) {
                tabDescriptorArr[i16] = (TabDescriptor) map.get(num);
            } else {
                tabDescriptorArr[i16] = new TabDescriptor();
            }
        }
        paragraphProperties.setRgdxaTab(iArr);
        paragraphProperties.setRgtbd(tabDescriptorArr);
    }

    public static void unCompressPAPOperation(ParagraphProperties paragraphProperties, SprmOperation sprmOperation) {
        int operation = sprmOperation.getOperation();
        if (operation == 93) {
            paragraphProperties.setDxaRight(sprmOperation.getOperand());
        }
        if (operation == 94) {
            paragraphProperties.setDxaLeft(sprmOperation.getOperand());
            return;
        }
        if (operation == 96) {
            paragraphProperties.setDxaLeft1(sprmOperation.getOperand());
            return;
        }
        if (operation == 97) {
            paragraphProperties.setJustificationLogical((byte) sprmOperation.getOperand());
            return;
        }
        if (operation == 103) {
            paragraphProperties.setRsid(sprmOperation.getOperand());
            return;
        }
        switch (operation) {
            case 0:
                paragraphProperties.setIstd(sprmOperation.getOperand());
                break;
            case 1:
            case 21:
                break;
            case 2:
                if (paragraphProperties.getIstd() <= 9 || paragraphProperties.getIstd() >= 1) {
                    byte operand = (byte) sprmOperation.getOperand();
                    paragraphProperties.setIstd(paragraphProperties.getIstd() + operand);
                    paragraphProperties.setLvl((byte) (paragraphProperties.getLvl() + operand));
                    if (((operand >> 7) & 1) != 1) {
                        paragraphProperties.setIstd(Math.min(paragraphProperties.getIstd(), 9));
                    } else {
                        paragraphProperties.setIstd(Math.max(paragraphProperties.getIstd(), 1));
                    }
                }
                break;
            case 3:
                paragraphProperties.setJc((byte) sprmOperation.getOperand());
                break;
            case 4:
                paragraphProperties.setFSideBySide(sprmOperation.getOperand() != 0);
                break;
            case 5:
                paragraphProperties.setFKeep(sprmOperation.getOperand() != 0);
                break;
            case 6:
                paragraphProperties.setFKeepFollow(sprmOperation.getOperand() != 0);
                break;
            case 7:
                paragraphProperties.setFPageBreakBefore(sprmOperation.getOperand() != 0);
                break;
            case 8:
                paragraphProperties.setBrcl((byte) sprmOperation.getOperand());
                break;
            case 9:
                paragraphProperties.setBrcp((byte) sprmOperation.getOperand());
                break;
            case 10:
                paragraphProperties.setIlvl((byte) sprmOperation.getOperand());
                break;
            case 11:
                paragraphProperties.setIlfo(sprmOperation.getOperandShortSigned());
                break;
            case 12:
                paragraphProperties.setFNoLnn(sprmOperation.getOperand() != 0);
                break;
            case 13:
                handleTabs(paragraphProperties, sprmOperation);
                break;
            case 14:
                paragraphProperties.setDxaRight(sprmOperation.getOperand());
                break;
            case 15:
                paragraphProperties.setDxaLeft(sprmOperation.getOperand());
                break;
            case 16:
                paragraphProperties.setDxaLeft(sprmOperation.getOperand() + paragraphProperties.getDxaLeft());
                paragraphProperties.setDxaLeft(Math.max(0, paragraphProperties.getDxaLeft()));
                break;
            case 17:
                paragraphProperties.setDxaLeft1(sprmOperation.getOperand());
                break;
            case 18:
                paragraphProperties.setLspd(new LineSpacingDescriptor(sprmOperation.getGrpprl(), sprmOperation.getGrpprlOffset()));
                break;
            case 19:
                paragraphProperties.setDyaBefore(sprmOperation.getOperand());
                break;
            case 20:
                paragraphProperties.setDyaAfter(sprmOperation.getOperand());
                break;
            case 22:
                paragraphProperties.setFInTable(sprmOperation.getOperand() != 0);
                break;
            case 23:
                paragraphProperties.setFTtp(sprmOperation.getOperand() != 0);
                break;
            case 24:
                paragraphProperties.setDxaAbs(sprmOperation.getOperand());
                break;
            case 25:
                paragraphProperties.setDyaAbs(sprmOperation.getOperand());
                break;
            case 26:
                paragraphProperties.setDxaWidth(sprmOperation.getOperand());
                break;
            case 27:
                byte operand2 = (byte) sprmOperation.getOperand();
                byte b = (byte) ((operand2 & 12) >> 2);
                byte b4 = (byte) (operand2 & 3);
                if (b != 3) {
                    paragraphProperties.setPcVert(b);
                }
                if (b4 != 3) {
                    paragraphProperties.setPcHorz(b4);
                }
                break;
            default:
                switch (operation) {
                    case 34:
                        paragraphProperties.setDxaFromText(sprmOperation.getOperand());
                        break;
                    case 35:
                        paragraphProperties.setWr((byte) sprmOperation.getOperand());
                        break;
                    case 36:
                        paragraphProperties.setBrcTop(new BorderCode(sprmOperation.getGrpprl(), sprmOperation.getGrpprlOffset()));
                        break;
                    case 37:
                        paragraphProperties.setBrcLeft(new BorderCode(sprmOperation.getGrpprl(), sprmOperation.getGrpprlOffset()));
                        break;
                    case 38:
                        paragraphProperties.setBrcBottom(new BorderCode(sprmOperation.getGrpprl(), sprmOperation.getGrpprlOffset()));
                        break;
                    case 39:
                        paragraphProperties.setBrcRight(new BorderCode(sprmOperation.getGrpprl(), sprmOperation.getGrpprlOffset()));
                        break;
                    case 40:
                        paragraphProperties.setBrcBetween(new BorderCode(sprmOperation.getGrpprl(), sprmOperation.getGrpprlOffset()));
                        break;
                    case 41:
                        paragraphProperties.setBrcBar(new BorderCode(sprmOperation.getGrpprl(), sprmOperation.getGrpprlOffset()));
                        break;
                    case 42:
                        paragraphProperties.setFNoAutoHyph(sprmOperation.getOperand() != 0);
                        break;
                    case 43:
                        paragraphProperties.setDyaHeight(sprmOperation.getOperand());
                        break;
                    case 44:
                        paragraphProperties.setDcs(new DropCapSpecifier((short) sprmOperation.getOperand()));
                        break;
                    case 45:
                        paragraphProperties.setShd(new ShadingDescriptor80((short) sprmOperation.getOperand()).toShadingDescriptor());
                        break;
                    case 46:
                        paragraphProperties.setDyaFromText(sprmOperation.getOperand());
                        break;
                    case 47:
                        paragraphProperties.setDxaFromText(sprmOperation.getOperand());
                        break;
                    case 48:
                        paragraphProperties.setFLocked(sprmOperation.getOperand() != 0);
                        break;
                    case 49:
                        paragraphProperties.setFWidowControl(sprmOperation.getOperand() != 0);
                        break;
                    default:
                        switch (operation) {
                            case 51:
                                paragraphProperties.setFKinsoku(sprmOperation.getOperand() != 0);
                                break;
                            case 52:
                                paragraphProperties.setFWordWrap(sprmOperation.getOperand() != 0);
                                break;
                            case 53:
                                paragraphProperties.setFOverflowPunct(sprmOperation.getOperand() != 0);
                                break;
                            case 54:
                                paragraphProperties.setFTopLinePunct(sprmOperation.getOperand() != 0);
                                break;
                            case 55:
                                paragraphProperties.setFAutoSpaceDE(sprmOperation.getOperand() != 0);
                                break;
                            case 56:
                                paragraphProperties.setFAutoSpaceDN(sprmOperation.getOperand() != 0);
                                break;
                            case 57:
                                paragraphProperties.setWAlignFont(sprmOperation.getOperand());
                                break;
                            case 58:
                                paragraphProperties.setFontAlign((short) sprmOperation.getOperand());
                                break;
                            case 59:
                                break;
                            default:
                                switch (operation) {
                                    case 62:
                                        int size = sprmOperation.size() - 3;
                                        byte[] bArr = new byte[size];
                                        System.arraycopy(bArr, 0, sprmOperation.getGrpprl(), sprmOperation.getGrpprlOffset(), size);
                                        paragraphProperties.setAnld(bArr);
                                        break;
                                    case 63:
                                        byte[] grpprl = sprmOperation.getGrpprl();
                                        int grpprlOffset = sprmOperation.getGrpprlOffset();
                                        paragraphProperties.setFPropRMark(grpprl[grpprlOffset] != 0);
                                        paragraphProperties.setIbstPropRMark(LittleEndian.getShort(grpprl, grpprlOffset + 1));
                                        paragraphProperties.setDttmPropRMark(new DateAndTime(grpprl, grpprlOffset + 3));
                                        break;
                                    case 64:
                                        paragraphProperties.setLvl((byte) sprmOperation.getOperand());
                                        break;
                                    case 65:
                                        paragraphProperties.setFBiDi(sprmOperation.getOperand() != 0);
                                        break;
                                    default:
                                        switch (operation) {
                                            case 67:
                                                paragraphProperties.setFNumRMIns(sprmOperation.getOperand() != 0);
                                                break;
                                            case 68:
                                                break;
                                            case 69:
                                                if (sprmOperation.getSizeCode() == 6) {
                                                    int size2 = sprmOperation.size() - 3;
                                                    byte[] bArr2 = new byte[size2];
                                                    System.arraycopy(bArr2, 0, sprmOperation.getGrpprl(), sprmOperation.getGrpprlOffset(), size2);
                                                    paragraphProperties.setNumrm(bArr2);
                                                }
                                                break;
                                            default:
                                                switch (operation) {
                                                    case 71:
                                                        paragraphProperties.setFUsePgsuSettings(sprmOperation.getOperand() != 0);
                                                        break;
                                                    case 72:
                                                        paragraphProperties.setFAdjustRight(sprmOperation.getOperand() != 0);
                                                        break;
                                                    case 73:
                                                        paragraphProperties.setItap(sprmOperation.getOperand());
                                                        break;
                                                    case 74:
                                                        paragraphProperties.setItap((byte) (sprmOperation.getOperand() + paragraphProperties.getItap()));
                                                        break;
                                                    case 75:
                                                        paragraphProperties.setFInnerTableCell(sprmOperation.getOperand() != 0);
                                                        break;
                                                    case 76:
                                                        paragraphProperties.setFTtpEmbedded(sprmOperation.getOperand() != 0);
                                                        break;
                                                    case 77:
                                                        paragraphProperties.setShading(new ShadingDescriptor(sprmOperation.getGrpprl(), 3));
                                                        break;
                                                    default:
                                                        logger.log(1, "Unknown PAP sprm ignored: " + sprmOperation);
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
                break;
        }
    }

    public static ParagraphProperties uncompressPAP(ParagraphProperties paragraphProperties, byte[] bArr, int i10) {
        try {
            ParagraphProperties paragraphProperties2 = (ParagraphProperties) paragraphProperties.clone();
            SprmIterator sprmIterator = new SprmIterator(bArr, i10);
            while (sprmIterator.hasNext()) {
                SprmOperation next = sprmIterator.next();
                if (next.getType() == 1) {
                    try {
                        unCompressPAPOperation(paragraphProperties2, next);
                    } catch (Exception e) {
                        logger.log(7, (Object) ("Unable to apply SPRM operation '" + next.getOperation() + "': "), (Throwable) e);
                    }
                }
            }
            return paragraphProperties2;
        } catch (CloneNotSupportedException unused) {
            throw new RuntimeException("There is no way this exception should happen!!");
        }
    }
}
