package org.apache.poi.hwpf.sprm;

import K2.j;
import org.apache.poi.hwpf.usermodel.BorderCode;
import org.apache.poi.hwpf.usermodel.TableCellDescriptor;
import org.apache.poi.hwpf.usermodel.TableProperties;
import org.apache.poi.util.Internal;
import org.apache.poi.util.LittleEndian;
import org.apache.poi.util.POILogFactory;
import org.apache.poi.util.POILogger;

/* JADX INFO: loaded from: classes7.dex */
@Internal
public final class TableSprmUncompressor extends SprmUncompressor {
    private static final POILogger logger = POILogFactory.getLogger(TableSprmUncompressor.class);

    public static void unCompressTAPOperation(TableProperties tableProperties, SprmOperation sprmOperation) {
        int iC;
        int operation = sprmOperation.getOperation();
        if (operation == 0) {
            tableProperties.setJc((short) sprmOperation.getOperand());
            return;
        }
        int i10 = 0;
        if (operation == 1) {
            short[] rgdxaCenter = tableProperties.getRgdxaCenter();
            short itcMac = tableProperties.getItcMac();
            int operand = sprmOperation.getOperand() - (tableProperties.getDxaGapHalf() + rgdxaCenter[0]);
            while (i10 < itcMac) {
                rgdxaCenter[i10] = (short) (rgdxaCenter[i10] + operand);
                i10++;
            }
            return;
        }
        if (operation == 2) {
            short[] rgdxaCenter2 = tableProperties.getRgdxaCenter();
            if (rgdxaCenter2 != null) {
                rgdxaCenter2[0] = (short) (rgdxaCenter2[0] + (tableProperties.getDxaGapHalf() - sprmOperation.getOperand()));
            }
            tableProperties.setDxaGapHalf(sprmOperation.getOperand());
            return;
        }
        if (operation == 3) {
            tableProperties.setFCantSplit(SprmUncompressor.getFlag(sprmOperation.getOperand()));
            return;
        }
        if (operation == 4) {
            tableProperties.setFTableHeader(SprmUncompressor.getFlag(sprmOperation.getOperand()));
            return;
        }
        if (operation == 5) {
            byte[] grpprl = sprmOperation.getGrpprl();
            int grpprlOffset = sprmOperation.getGrpprlOffset();
            tableProperties.setBrcTop(new BorderCode(grpprl, grpprlOffset));
            tableProperties.setBrcLeft(new BorderCode(grpprl, grpprlOffset + 4));
            tableProperties.setBrcBottom(new BorderCode(grpprl, grpprlOffset + 8));
            tableProperties.setBrcRight(new BorderCode(grpprl, grpprlOffset + 12));
            tableProperties.setBrcHorizontal(new BorderCode(grpprl, grpprlOffset + 16));
            tableProperties.setBrcVertical(new BorderCode(grpprl, grpprlOffset + 20));
            return;
        }
        if (operation == 7) {
            tableProperties.setDyaRowHeight(sprmOperation.getOperand());
            return;
        }
        if (operation == 8) {
            byte[] grpprl2 = sprmOperation.getGrpprl();
            int grpprlOffset2 = sprmOperation.getGrpprlOffset();
            int i11 = grpprl2[grpprlOffset2];
            int i12 = i11 + 1;
            short[] sArr = new short[i12];
            TableCellDescriptor[] tableCellDescriptorArr = new TableCellDescriptor[i11];
            tableProperties.setItcMac(i11);
            tableProperties.setRgdxaCenter(sArr);
            tableProperties.setRgtc(tableCellDescriptorArr);
            for (int i13 = 0; i13 < i11; i13++) {
                sArr[i13] = LittleEndian.getShort(grpprl2, (i13 * 2) + 1 + grpprlOffset2);
            }
            int i14 = (i12 * 2) + 1;
            boolean z4 = grpprlOffset2 + i14 < (sprmOperation.size() + grpprlOffset2) + (-6);
            while (i10 < i11) {
                if (!z4 || (iC = j.c(i10, 20, i14, grpprlOffset2)) >= grpprl2.length) {
                    tableCellDescriptorArr[i10] = new TableCellDescriptor();
                } else {
                    tableCellDescriptorArr[i10] = TableCellDescriptor.convertBytesToTC(grpprl2, iC);
                }
                i10++;
            }
            sArr[i11] = LittleEndian.getShort(grpprl2, (i11 * 2) + 1 + grpprlOffset2);
            return;
        }
        if (operation != 33) {
            if (operation != 52) {
                return;
            }
            byte b = sprmOperation.getGrpprl()[sprmOperation.getGrpprlOffset() + 1];
            byte b4 = sprmOperation.getGrpprl()[sprmOperation.getGrpprlOffset() + 2];
            byte b10 = sprmOperation.getGrpprl()[sprmOperation.getGrpprlOffset() + 3];
            short s9 = LittleEndian.getShort(sprmOperation.getGrpprl(), sprmOperation.getGrpprlOffset() + 4);
            for (int i15 = sprmOperation.getGrpprl()[sprmOperation.getGrpprlOffset()]; i15 < b; i15++) {
                TableCellDescriptor tableCellDescriptor = tableProperties.getRgtc()[i15];
                if ((b4 & 1) != 0) {
                    tableCellDescriptor.setFtsCellPaddingTop(b10);
                    tableCellDescriptor.setWCellPaddingTop(s9);
                }
                if ((b4 & 2) != 0) {
                    tableCellDescriptor.setFtsCellPaddingLeft(b10);
                    tableCellDescriptor.setWCellPaddingLeft(s9);
                }
                if ((b4 & 4) != 0) {
                    tableCellDescriptor.setFtsCellPaddingBottom(b10);
                    tableCellDescriptor.setWCellPaddingBottom(s9);
                }
                if ((b4 & 8) != 0) {
                    tableCellDescriptor.setFtsCellPaddingRight(b10);
                    tableCellDescriptor.setWCellPaddingRight(s9);
                }
            }
            return;
        }
        int operand2 = sprmOperation.getOperand();
        int i16 = ((-16777216) & operand2) >> 24;
        int i17 = (16711680 & operand2) >> 16;
        int i18 = operand2 & 65535;
        short itcMac2 = tableProperties.getItcMac();
        int i19 = itcMac2 + i17;
        short[] sArr2 = new short[i19 + 1];
        TableCellDescriptor[] tableCellDescriptorArr2 = new TableCellDescriptor[i19];
        if (i16 >= itcMac2) {
            System.arraycopy(tableProperties.getRgdxaCenter(), 0, sArr2, 0, itcMac2 + 1);
            System.arraycopy(tableProperties.getRgtc(), 0, tableCellDescriptorArr2, 0, itcMac2);
            i16 = itcMac2;
        } else {
            int i20 = i16 + 1;
            System.arraycopy(tableProperties.getRgdxaCenter(), 0, sArr2, 0, i20);
            int i21 = i16 + i17;
            int i22 = itcMac2 - i16;
            System.arraycopy(tableProperties.getRgdxaCenter(), i20, sArr2, i21, i22);
            System.arraycopy(tableProperties.getRgtc(), 0, tableCellDescriptorArr2, 0, i16);
            System.arraycopy(tableProperties.getRgtc(), i16, tableCellDescriptorArr2, i21, i22);
        }
        int i23 = i16;
        while (true) {
            int i24 = i16 + i17;
            if (i23 >= i24) {
                sArr2[i24] = (short) (sArr2[i24 - 1] + i18);
                return;
            } else {
                tableCellDescriptorArr2[i23] = new TableCellDescriptor();
                sArr2[i23] = (short) (sArr2[i23 - 1] + i18);
                i23++;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public static TableProperties uncompressTAP(byte[] bArr, int i10) {
        TableProperties tableProperties = new TableProperties();
        SprmIterator sprmIterator = new SprmIterator(bArr, i10);
        while (sprmIterator.hasNext()) {
            SprmOperation next = sprmIterator.next();
            if (next.getType() == 5) {
                try {
                    unCompressTAPOperation(tableProperties, next);
                } catch (ArrayIndexOutOfBoundsException e) {
                    logger.log(7, (Object) "Unable to apply ", (Object) next, (Object) ": ", (Object) e, (Throwable) e);
                }
            }
        }
        return tableProperties;
    }

    public static TableProperties uncompressTAP(SprmBuffer sprmBuffer) {
        TableProperties tableProperties;
        if (sprmBuffer.findSprm((short) -10744) != null) {
            tableProperties = new TableProperties(r0.getGrpprl()[r0.getGrpprlOffset()]);
        } else {
            logger.log(5, "Some table rows didn't specify number of columns in SPRMs");
            tableProperties = new TableProperties((short) 1);
        }
        SprmIterator it = sprmBuffer.iterator();
        while (it.hasNext()) {
            SprmOperation next = it.next();
            if (next.getType() == 5) {
                try {
                    unCompressTAPOperation(tableProperties, next);
                } catch (ArrayIndexOutOfBoundsException e) {
                    logger.log(7, (Object) "Unable to apply ", (Object) next, (Object) ": ", (Object) e, (Throwable) e);
                }
            }
        }
        return tableProperties;
    }
}
