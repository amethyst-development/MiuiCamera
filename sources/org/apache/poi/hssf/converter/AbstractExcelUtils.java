package org.apache.poi.hssf.converter;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.util.IOUtils;
import org.apache.xmlbeans.XmlErrorCodes;

/* JADX INFO: loaded from: classes7.dex */
public class AbstractExcelUtils {
    static final String EMPTY = "";
    private static final short EXCEL_COLUMN_WIDTH_FACTOR = 256;
    private static final int UNIT_OFFSET_LENGTH = 7;

    public static String getAlign(short s9) {
        return s9 != 1 ? s9 != 2 ? s9 != 3 ? s9 != 5 ? s9 != 6 ? "" : TtmlNode.CENTER : "justify" : TtmlNode.RIGHT : TtmlNode.CENTER : TtmlNode.LEFT;
    }

    public static String getBorderStyle(short s9) {
        if (s9 == 0) {
            return "none";
        }
        if (s9 != 3) {
            if (s9 != 4) {
                switch (s9) {
                    case 6:
                        return XmlErrorCodes.DOUBLE;
                    case 7:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        break;
                    case 8:
                        break;
                    default:
                        return "solid";
                }
            }
            return "dotted";
        }
        return "dashed";
    }

    public static String getBorderWidth(short s9) {
        return s9 != 5 ? (s9 == 8 || s9 == 10 || s9 == 12) ? "2pt" : "thin" : "thick";
    }

    public static String getColor(HSSFColor hSSFColor) {
        StringBuilder sb2 = new StringBuilder(7);
        sb2.append('#');
        for (short s9 : hSSFColor.getTriplet()) {
            if (s9 < 10) {
                sb2.append('0');
            }
            sb2.append(Integer.toHexString(s9));
        }
        String string = sb2.toString();
        return string.equals("#ffffff") ? "white" : string.equals("#c0c0c0") ? "silver" : string.equals("#808080") ? "gray" : string.equals("#000000") ? "black" : string;
    }

    public static int getColumnWidthInPx(int i10) {
        return Math.round((i10 % 256) / 36.57143f) + ((i10 / 256) * 7);
    }

    public static CellRangeAddress getMergedRange(CellRangeAddress[][] cellRangeAddressArr, int i10, int i11) {
        CellRangeAddress[] cellRangeAddressArr2 = i10 < cellRangeAddressArr.length ? cellRangeAddressArr[i10] : null;
        if (cellRangeAddressArr2 == null || i11 >= cellRangeAddressArr2.length) {
            return null;
        }
        return cellRangeAddressArr2[i11];
    }

    public static boolean isEmpty(String str) {
        return str == null || str.length() == 0;
    }

    public static boolean isNotEmpty(String str) {
        return !isEmpty(str);
    }

    public static HSSFWorkbook loadXls(File file) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            return new HSSFWorkbook(fileInputStream);
        } finally {
            IOUtils.closeQuietly(fileInputStream);
        }
    }
}
