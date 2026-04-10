package org.apache.poi.hssf.usermodel;

import java.util.HashSet;
import java.util.Iterator;
import org.apache.poi.hssf.record.ExtendedFormatRecord;
import org.apache.poi.hssf.record.FontRecord;
import org.apache.poi.hssf.record.common.UnicodeString;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;

/* JADX INFO: loaded from: classes7.dex */
public class HSSFOptimiser {
    public static void optimiseCellStyles(HSSFWorkbook hSSFWorkbook) {
        int numExFormats = hSSFWorkbook.getWorkbook().getNumExFormats();
        short[] sArr = new short[numExFormats];
        boolean[] zArr = new boolean[numExFormats];
        boolean[] zArr2 = new boolean[numExFormats];
        for (int i10 = 0; i10 < numExFormats; i10++) {
            zArr[i10] = false;
            sArr[i10] = (short) i10;
            zArr2[i10] = false;
        }
        ExtendedFormatRecord[] extendedFormatRecordArr = new ExtendedFormatRecord[numExFormats];
        for (int i11 = 0; i11 < numExFormats; i11++) {
            extendedFormatRecordArr[i11] = hSSFWorkbook.getWorkbook().getExFormatAt(i11);
        }
        int i12 = 21;
        for (int i13 = 21; i13 < numExFormats; i13++) {
            int i14 = -1;
            for (int i15 = 0; i15 < i13 && i14 == -1; i15++) {
                if (hSSFWorkbook.getWorkbook().getExFormatAt(i15).equals(extendedFormatRecordArr[i13])) {
                    i14 = i15;
                }
            }
            if (i14 != -1) {
                sArr[i13] = (short) i14;
                zArr2[i13] = true;
            }
        }
        for (int i16 = 0; i16 < hSSFWorkbook.getNumberOfSheets(); i16++) {
            Iterator<Row> it = hSSFWorkbook.getSheetAt(i16).iterator();
            while (it.hasNext()) {
                Iterator<Cell> it2 = it.next().iterator();
                while (it2.hasNext()) {
                    zArr[((HSSFCell) it2.next()).getCellValueRecord().getXFIndex()] = true;
                }
            }
        }
        for (int i17 = 21; i17 < numExFormats; i17++) {
            if (!zArr[i17]) {
                zArr2[i17] = true;
                sArr[i17] = 0;
            }
        }
        for (int i18 = 21; i18 < numExFormats; i18++) {
            short s9 = sArr[i18];
            short s10 = s9;
            for (int i19 = 0; i19 < s9; i19++) {
                if (zArr2[i19]) {
                    s10 = (short) (s10 - 1);
                }
            }
            sArr[i18] = s10;
        }
        int i20 = 0;
        while (i12 < numExFormats) {
            if (zArr2[i12 + i20]) {
                hSSFWorkbook.getWorkbook().removeExFormatRecord(i12);
                i12--;
                numExFormats--;
                i20++;
            }
            i12++;
        }
        for (int i21 = 0; i21 < hSSFWorkbook.getNumberOfSheets(); i21++) {
            Iterator<Row> it3 = hSSFWorkbook.getSheetAt(i21).iterator();
            while (it3.hasNext()) {
                for (HSSFCell hSSFCell : it3.next()) {
                    hSSFCell.setCellStyle(hSSFWorkbook.getCellStyleAt(sArr[hSSFCell.getCellValueRecord().getXFIndex()]));
                }
            }
        }
    }

    public static void optimiseFonts(HSSFWorkbook hSSFWorkbook) {
        int numberOfFontRecords = hSSFWorkbook.getWorkbook().getNumberOfFontRecords() + 1;
        short[] sArr = new short[numberOfFontRecords];
        boolean[] zArr = new boolean[numberOfFontRecords];
        for (int i10 = 0; i10 < numberOfFontRecords; i10++) {
            sArr[i10] = (short) i10;
            zArr[i10] = false;
        }
        FontRecord[] fontRecordArr = new FontRecord[numberOfFontRecords];
        for (int i11 = 0; i11 < numberOfFontRecords; i11++) {
            if (i11 != 4) {
                fontRecordArr[i11] = hSSFWorkbook.getWorkbook().getFontRecordAt(i11);
            }
        }
        for (int i12 = 5; i12 < numberOfFontRecords; i12++) {
            int i13 = -1;
            for (int i14 = 0; i14 < i12 && i13 == -1; i14++) {
                if (i14 != 4 && hSSFWorkbook.getWorkbook().getFontRecordAt(i14).sameProperties(fontRecordArr[i12])) {
                    i13 = i14;
                }
            }
            if (i13 != -1) {
                sArr[i12] = (short) i13;
                zArr[i12] = true;
            }
        }
        for (int i15 = 5; i15 < numberOfFontRecords; i15++) {
            short s9 = sArr[i15];
            short s10 = s9;
            for (int i16 = 0; i16 < s9; i16++) {
                if (zArr[i16]) {
                    s10 = (short) (s10 - 1);
                }
            }
            sArr[i15] = s10;
        }
        for (int i17 = 5; i17 < numberOfFontRecords; i17++) {
            if (zArr[i17]) {
                hSSFWorkbook.getWorkbook().removeFontRecord(fontRecordArr[i17]);
            }
        }
        hSSFWorkbook.resetFontCache();
        for (int i18 = 0; i18 < hSSFWorkbook.getWorkbook().getNumExFormats(); i18++) {
            ExtendedFormatRecord exFormatAt = hSSFWorkbook.getWorkbook().getExFormatAt(i18);
            exFormatAt.setFontIndex(sArr[exFormatAt.getFontIndex()]);
        }
        HashSet hashSet = new HashSet();
        for (int i19 = 0; i19 < hSSFWorkbook.getNumberOfSheets(); i19++) {
            Iterator<Row> it = hSSFWorkbook.getSheetAt(i19).iterator();
            while (it.hasNext()) {
                for (Cell cell : it.next()) {
                    if (cell.getCellType() == 1) {
                        UnicodeString rawUnicodeString = ((HSSFRichTextString) cell.getRichStringCellValue()).getRawUnicodeString();
                        if (!hashSet.contains(rawUnicodeString)) {
                            for (short s11 = 5; s11 < numberOfFontRecords; s11 = (short) (s11 + 1)) {
                                short s12 = sArr[s11];
                                if (s11 != s12) {
                                    rawUnicodeString.swapFontUse(s11, s12);
                                }
                            }
                            hashSet.add(rawUnicodeString);
                        }
                    }
                }
            }
        }
    }
}
