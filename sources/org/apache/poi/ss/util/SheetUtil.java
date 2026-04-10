package org.apache.poi.ss.util;

import androidx.appcompat.widget.a;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import java.awt.font.FontRenderContext;
import java.awt.font.TextAttribute;
import java.awt.font.TextLayout;
import java.awt.geom.AffineTransform;
import java.text.AttributedString;
import java.util.Iterator;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.CellValue;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.FormulaEvaluator;
import org.apache.poi.ss.usermodel.RichTextString;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;

/* JADX INFO: loaded from: classes7.dex */
public class SheetUtil {
    private static final char defaultChar = '0';
    private static final double fontHeightMultiple = 2.0d;
    private static final FormulaEvaluator dummyEvaluator = new FormulaEvaluator() { // from class: org.apache.poi.ss.util.SheetUtil.1
        @Override // org.apache.poi.ss.usermodel.FormulaEvaluator
        public void clearAllCachedResultValues() {
        }

        @Override // org.apache.poi.ss.usermodel.FormulaEvaluator
        public CellValue evaluate(Cell cell) {
            return null;
        }

        @Override // org.apache.poi.ss.usermodel.FormulaEvaluator
        public void evaluateAll() {
        }

        @Override // org.apache.poi.ss.usermodel.FormulaEvaluator
        public int evaluateFormulaCell(Cell cell) {
            return cell.getCachedFormulaResultType();
        }

        @Override // org.apache.poi.ss.usermodel.FormulaEvaluator
        public Cell evaluateInCell(Cell cell) {
            return null;
        }

        @Override // org.apache.poi.ss.usermodel.FormulaEvaluator
        public void notifyDeleteCell(Cell cell) {
        }

        @Override // org.apache.poi.ss.usermodel.FormulaEvaluator
        public void notifySetFormula(Cell cell) {
        }

        @Override // org.apache.poi.ss.usermodel.FormulaEvaluator
        public void notifyUpdateCell(Cell cell) {
        }

        @Override // org.apache.poi.ss.usermodel.FormulaEvaluator
        public void setDebugEvaluationOutputForNextEval(boolean z4) {
        }
    };
    private static final FontRenderContext fontRenderContext = new FontRenderContext((AffineTransform) null, true, true);

    public static boolean containsCell(CellRangeAddress cellRangeAddress, int i10, int i11) {
        return cellRangeAddress.getFirstRow() <= i10 && cellRangeAddress.getLastRow() >= i10 && cellRangeAddress.getFirstColumn() <= i11 && cellRangeAddress.getLastColumn() >= i11;
    }

    private static void copyAttributes(Font font, AttributedString attributedString, int i10, int i11) {
        attributedString.addAttribute(TextAttribute.FAMILY, font.getFontName(), i10, i11);
        attributedString.addAttribute(TextAttribute.SIZE, Float.valueOf(font.getFontHeightInPoints()));
        if (font.getBoldweight() == 700) {
            attributedString.addAttribute(TextAttribute.WEIGHT, TextAttribute.WEIGHT_BOLD, i10, i11);
        }
        if (font.getItalic()) {
            attributedString.addAttribute(TextAttribute.POSTURE, TextAttribute.POSTURE_OBLIQUE, i10, i11);
        }
        if (font.getUnderline() == 1) {
            attributedString.addAttribute(TextAttribute.UNDERLINE, TextAttribute.UNDERLINE_ON, i10, i11);
        }
    }

    public static double getCellWidth(Cell cell, int i10, DataFormatter dataFormatter, boolean z4) {
        Cell cell2;
        String strValueOf;
        Cell cell3;
        Sheet sheet = cell.getSheet();
        Workbook workbook = sheet.getWorkbook();
        Row row = cell.getRow();
        int columnIndex = cell.getColumnIndex();
        int i11 = 0;
        Cell cell4 = cell;
        int lastColumn = 1;
        for (int i12 = 0; i12 < sheet.getNumMergedRegions(); i12++) {
            CellRangeAddress mergedRegion = sheet.getMergedRegion(i12);
            if (containsCell(mergedRegion, row.getRowNum(), columnIndex)) {
                if (!z4) {
                    return -1.0d;
                }
                cell4 = row.getCell(mergedRegion.getFirstColumn());
                lastColumn = (mergedRegion.getLastColumn() + 1) - mergedRegion.getFirstColumn();
            }
        }
        CellStyle cellStyle = cell4.getCellStyle();
        int cellType = cell4.getCellType();
        if (cellType == 2) {
            cellType = cell4.getCachedFormulaResultType();
        }
        Font fontAt = workbook.getFontAt(cellStyle.getFontIndex());
        double d = 360.0d;
        double d10 = fontHeightMultiple;
        if (cellType != 1) {
            Cell cell5 = cell4;
            if (cellType == 0) {
                try {
                    cell2 = cell5;
                    try {
                        strValueOf = dataFormatter.formatCellValue(cell2, dummyEvaluator);
                    } catch (Exception unused) {
                        strValueOf = String.valueOf(cell2.getNumericCellValue());
                    }
                } catch (Exception unused2) {
                    cell2 = cell5;
                }
            } else {
                cell2 = cell5;
                strValueOf = cellType == 4 ? String.valueOf(cell2.getBooleanCellValue()).toUpperCase() : null;
            }
            if (strValueOf == null) {
                return -1.0d;
            }
            String strConcat = strValueOf.concat(SessionDescription.SUPPORTED_SDP_VERSION);
            AttributedString attributedString = new AttributedString(strConcat);
            copyAttributes(fontAt, attributedString, 0, strConcat.length());
            TextLayout textLayout = new TextLayout(attributedString.getIterator(), fontRenderContext);
            if (cellStyle.getRotation() == 0) {
                return Math.max(-1.0d, ((textLayout.getBounds().getWidth() / ((double) lastColumn)) / ((double) i10)) + ((double) cell2.getCellStyle().getIndention()));
            }
            AffineTransform affineTransform = new AffineTransform();
            affineTransform.concatenate(AffineTransform.getRotateInstance(((((double) cellStyle.getRotation()) * fontHeightMultiple) * 3.141592653589793d) / 360.0d));
            affineTransform.concatenate(AffineTransform.getScaleInstance(1.0d, fontHeightMultiple));
            return Math.max(-1.0d, ((textLayout.getOutline(affineTransform).getBounds().getWidth() / ((double) lastColumn)) / ((double) i10)) + ((double) cell2.getCellStyle().getIndention()));
        }
        RichTextString richStringCellValue = cell4.getRichStringCellValue();
        String[] strArrSplit = richStringCellValue.getString().split("\\n");
        int i13 = 0;
        double dMax = -1.0d;
        while (i13 < strArrSplit.length) {
            String strH = a.h(new StringBuilder(), strArrSplit[i13], defaultChar);
            AttributedString attributedString2 = new AttributedString(strH);
            copyAttributes(fontAt, attributedString2, i11, strH.length());
            richStringCellValue.numFormattingRuns();
            TextLayout textLayout2 = new TextLayout(attributedString2.getIterator(), fontRenderContext);
            if (cellStyle.getRotation() != 0) {
                AffineTransform affineTransform2 = new AffineTransform();
                affineTransform2.concatenate(AffineTransform.getRotateInstance(((((double) cellStyle.getRotation()) * d10) * 3.141592653589793d) / d));
                affineTransform2.concatenate(AffineTransform.getScaleInstance(1.0d, d10));
                cell3 = cell4;
                dMax = Math.max(dMax, ((textLayout2.getOutline(affineTransform2).getBounds().getWidth() / ((double) lastColumn)) / ((double) i10)) + ((double) cell4.getCellStyle().getIndention()));
            } else {
                cell3 = cell4;
                dMax = Math.max(dMax, ((textLayout2.getBounds().getWidth() / ((double) lastColumn)) / ((double) i10)) + ((double) cell3.getCellStyle().getIndention()));
            }
            i13++;
            i11 = 0;
            d10 = fontHeightMultiple;
            d = 360.0d;
            cell4 = cell3;
        }
        return dMax;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static double getColumnWidth(Sheet sheet, int i10, boolean z4) {
        Workbook workbook = sheet.getWorkbook();
        DataFormatter dataFormatter = new DataFormatter();
        Font fontAt = workbook.getFontAt((short) 0);
        AttributedString attributedString = new AttributedString(String.valueOf(defaultChar));
        copyAttributes(fontAt, attributedString, 0, 1);
        int advance = (int) new TextLayout(attributedString.getIterator(), fontRenderContext).getAdvance();
        Iterator<Row> it = sheet.iterator();
        double dMax = -1.0d;
        while (it.hasNext()) {
            Cell cell = it.next().getCell(i10);
            if (cell != null) {
                dMax = Math.max(dMax, getCellWidth(cell, advance, dataFormatter, z4));
            }
        }
        return dMax;
    }

    public static double getColumnWidth(Sheet sheet, int i10, boolean z4, int i11, int i12) {
        Cell cell;
        Workbook workbook = sheet.getWorkbook();
        DataFormatter dataFormatter = new DataFormatter();
        Font fontAt = workbook.getFontAt((short) 0);
        AttributedString attributedString = new AttributedString(String.valueOf(defaultChar));
        copyAttributes(fontAt, attributedString, 0, 1);
        int advance = (int) new TextLayout(attributedString.getIterator(), fontRenderContext).getAdvance();
        double dMax = -1.0d;
        while (i11 <= i12) {
            Row row = sheet.getRow(i11);
            if (row != null && (cell = row.getCell(i10)) != null) {
                dMax = Math.max(dMax, getCellWidth(cell, advance, dataFormatter, z4));
            }
            i11++;
        }
        return dMax;
    }
}
