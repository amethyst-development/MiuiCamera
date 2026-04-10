package org.apache.poi.hssf.converter;

import A.X;
import java.util.Arrays;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.ss.util.CellRangeAddress;

/* JADX INFO: loaded from: classes7.dex */
public class ExcelToHtmlUtils extends AbstractExcelUtils {
    public static void appendAlign(StringBuilder sb2, short s9) {
        String align = AbstractExcelUtils.getAlign(s9);
        if (AbstractExcelUtils.isEmpty(align)) {
            return;
        }
        X.n(sb2, "text-align:", align, ";");
    }

    public static CellRangeAddress[][] buildMergedRangesMap(HSSFSheet hSSFSheet) {
        CellRangeAddress[][] cellRangeAddressArr = new CellRangeAddress[1][];
        for (int i10 = 0; i10 < hSSFSheet.getNumMergedRegions(); i10++) {
            CellRangeAddress mergedRegion = hSSFSheet.getMergedRegion(i10);
            int lastRow = mergedRegion.getLastRow() + 1;
            if (cellRangeAddressArr.length < lastRow) {
                CellRangeAddress[][] cellRangeAddressArr2 = new CellRangeAddress[lastRow][];
                System.arraycopy(cellRangeAddressArr, 0, cellRangeAddressArr2, 0, cellRangeAddressArr.length);
                cellRangeAddressArr = cellRangeAddressArr2;
            }
            for (int firstRow = mergedRegion.getFirstRow(); firstRow <= mergedRegion.getLastRow(); firstRow++) {
                int lastColumn = mergedRegion.getLastColumn() + 1;
                CellRangeAddress[] cellRangeAddressArr3 = cellRangeAddressArr[firstRow];
                if (cellRangeAddressArr3 == null) {
                    cellRangeAddressArr3 = new CellRangeAddress[lastColumn];
                    cellRangeAddressArr[firstRow] = cellRangeAddressArr3;
                } else {
                    int length = cellRangeAddressArr3.length;
                    if (length < lastColumn) {
                        CellRangeAddress[] cellRangeAddressArr4 = new CellRangeAddress[lastColumn];
                        System.arraycopy(cellRangeAddressArr3, 0, cellRangeAddressArr4, 0, length);
                        cellRangeAddressArr[firstRow] = cellRangeAddressArr4;
                        cellRangeAddressArr3 = cellRangeAddressArr4;
                    }
                }
                Arrays.fill(cellRangeAddressArr3, mergedRegion.getFirstColumn(), mergedRegion.getLastColumn() + 1, mergedRegion);
            }
        }
        return cellRangeAddressArr;
    }
}
