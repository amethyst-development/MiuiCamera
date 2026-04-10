package org.apache.poi.hssf.util;

import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.util.RegionUtil;

/* JADX INFO: loaded from: classes7.dex */
public final class HSSFRegionUtil {
    private HSSFRegionUtil() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void setBorderBottom(short s9, Region region, HSSFSheet hSSFSheet, HSSFWorkbook hSSFWorkbook) {
        setBorderBottom(s9, toCRA(region), hSSFSheet, hSSFWorkbook);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void setBorderLeft(short s9, Region region, HSSFSheet hSSFSheet, HSSFWorkbook hSSFWorkbook) {
        setBorderLeft(s9, toCRA(region), hSSFSheet, hSSFWorkbook);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void setBorderRight(short s9, Region region, HSSFSheet hSSFSheet, HSSFWorkbook hSSFWorkbook) {
        setBorderRight(s9, toCRA(region), hSSFSheet, hSSFWorkbook);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void setBorderTop(short s9, Region region, HSSFSheet hSSFSheet, HSSFWorkbook hSSFWorkbook) {
        setBorderTop(s9, toCRA(region), hSSFSheet, hSSFWorkbook);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void setBottomBorderColor(short s9, Region region, HSSFSheet hSSFSheet, HSSFWorkbook hSSFWorkbook) {
        setBottomBorderColor(s9, toCRA(region), hSSFSheet, hSSFWorkbook);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void setLeftBorderColor(short s9, Region region, HSSFSheet hSSFSheet, HSSFWorkbook hSSFWorkbook) {
        setLeftBorderColor(s9, toCRA(region), hSSFSheet, hSSFWorkbook);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void setRightBorderColor(short s9, Region region, HSSFSheet hSSFSheet, HSSFWorkbook hSSFWorkbook) {
        setRightBorderColor(s9, toCRA(region), hSSFSheet, hSSFWorkbook);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void setTopBorderColor(short s9, Region region, HSSFSheet hSSFSheet, HSSFWorkbook hSSFWorkbook) {
        setTopBorderColor(s9, toCRA(region), hSSFSheet, hSSFWorkbook);
    }

    private static org.apache.poi.ss.util.CellRangeAddress toCRA(org.apache.poi.ss.util.Region region) {
        return org.apache.poi.ss.util.Region.convertToCellRangeAddress(region);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static void setBorderBottom(int i10, org.apache.poi.ss.util.CellRangeAddress cellRangeAddress, HSSFSheet hSSFSheet, HSSFWorkbook hSSFWorkbook) {
        RegionUtil.setBorderBottom(i10, cellRangeAddress, hSSFSheet, hSSFWorkbook);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static void setBorderLeft(int i10, org.apache.poi.ss.util.CellRangeAddress cellRangeAddress, HSSFSheet hSSFSheet, HSSFWorkbook hSSFWorkbook) {
        RegionUtil.setBorderLeft(i10, cellRangeAddress, hSSFSheet, hSSFWorkbook);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static void setBorderRight(int i10, org.apache.poi.ss.util.CellRangeAddress cellRangeAddress, HSSFSheet hSSFSheet, HSSFWorkbook hSSFWorkbook) {
        RegionUtil.setBorderRight(i10, cellRangeAddress, hSSFSheet, hSSFWorkbook);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static void setBorderTop(int i10, org.apache.poi.ss.util.CellRangeAddress cellRangeAddress, HSSFSheet hSSFSheet, HSSFWorkbook hSSFWorkbook) {
        RegionUtil.setBorderTop(i10, cellRangeAddress, hSSFSheet, hSSFWorkbook);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static void setBottomBorderColor(int i10, org.apache.poi.ss.util.CellRangeAddress cellRangeAddress, HSSFSheet hSSFSheet, HSSFWorkbook hSSFWorkbook) {
        RegionUtil.setBottomBorderColor(i10, cellRangeAddress, hSSFSheet, hSSFWorkbook);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static void setLeftBorderColor(int i10, org.apache.poi.ss.util.CellRangeAddress cellRangeAddress, HSSFSheet hSSFSheet, HSSFWorkbook hSSFWorkbook) {
        RegionUtil.setLeftBorderColor(i10, cellRangeAddress, hSSFSheet, hSSFWorkbook);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static void setRightBorderColor(int i10, org.apache.poi.ss.util.CellRangeAddress cellRangeAddress, HSSFSheet hSSFSheet, HSSFWorkbook hSSFWorkbook) {
        RegionUtil.setRightBorderColor(i10, cellRangeAddress, hSSFSheet, hSSFWorkbook);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static void setTopBorderColor(int i10, org.apache.poi.ss.util.CellRangeAddress cellRangeAddress, HSSFSheet hSSFSheet, HSSFWorkbook hSSFWorkbook) {
        RegionUtil.setTopBorderColor(i10, cellRangeAddress, hSSFSheet, hSSFWorkbook);
    }
}
