package org.apache.poi.ss.format;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Date;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.logging.Level;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.swing.JLabel;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DateUtil;

/* JADX INFO: loaded from: classes7.dex */
public class CellFormat {
    private static final String INVALID_VALUE_FOR_FORMAT = "###############################################################################################################################################################################################################################################################";
    private final String format;
    private final int formatPartCount;
    private final CellFormatPart negNumFmt;
    private final CellFormatPart posNumFmt;
    private final CellFormatPart textFmt;
    private final CellFormatPart zeroNumFmt;
    private static final Pattern ONE_PART = Pattern.compile(CellFormatPart.FORMAT_PAT.pattern() + "(;|$)", 6);
    private static final CellFormatPart DEFAULT_TEXT_FORMAT = new CellFormatPart("@");
    private static String QUOTE = "\"";
    public static final CellFormat GENERAL_FORMAT = new CellFormat("General") { // from class: org.apache.poi.ss.format.CellFormat.1
        @Override // org.apache.poi.ss.format.CellFormat
        public CellFormatResult apply(Object obj) {
            return new CellFormatResult(true, new CellGeneralFormatter().format(obj), null);
        }
    };
    private static final Map<String, CellFormat> formatCache = new WeakHashMap();

    private CellFormatPart getApplicableFormatPart(Object obj) {
        if (!(obj instanceof Number)) {
            throw new IllegalArgumentException("value must be a Number");
        }
        double dDoubleValue = ((Number) obj).doubleValue();
        int i10 = this.formatPartCount;
        if (i10 == 1) {
            return (!this.posNumFmt.hasCondition() || (this.posNumFmt.hasCondition() && this.posNumFmt.applies(Double.valueOf(dDoubleValue)))) ? this.posNumFmt : new CellFormatPart("General");
        }
        if (i10 != 2) {
            return ((this.posNumFmt.hasCondition() || dDoubleValue <= 0.0d) && !(this.posNumFmt.hasCondition() && this.posNumFmt.applies(Double.valueOf(dDoubleValue)))) ? ((this.negNumFmt.hasCondition() || dDoubleValue >= 0.0d) && !(this.negNumFmt.hasCondition() && this.negNumFmt.applies(Double.valueOf(dDoubleValue)))) ? this.zeroNumFmt : this.negNumFmt : this.posNumFmt;
        }
        if ((!this.posNumFmt.hasCondition() && dDoubleValue >= 0.0d) || (this.posNumFmt.hasCondition() && this.posNumFmt.applies(Double.valueOf(dDoubleValue)))) {
            return this.posNumFmt;
        }
        if (!this.negNumFmt.hasCondition() || (this.negNumFmt.hasCondition() && this.negNumFmt.applies(Double.valueOf(dDoubleValue)))) {
            return this.negNumFmt;
        }
        return new CellFormatPart(QUOTE + INVALID_VALUE_FOR_FORMAT + QUOTE);
    }

    public static CellFormat getInstance(String str) {
        Map<String, CellFormat> map = formatCache;
        CellFormat cellFormat = map.get(str);
        if (cellFormat == null) {
            cellFormat = (str.equals("General") || str.equals("@")) ? GENERAL_FORMAT : new CellFormat(str);
            map.put(str, cellFormat);
        }
        return cellFormat;
    }

    public static int ultimateType(Cell cell) {
        int cellType = cell.getCellType();
        return cellType == 2 ? cell.getCachedFormulaResultType() : cellType;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public CellFormatResult apply(Object obj) {
        if (obj instanceof Number) {
            double dDoubleValue = ((Number) obj).doubleValue();
            return (dDoubleValue >= 0.0d || ((this.formatPartCount != 2 || this.posNumFmt.hasCondition() || this.negNumFmt.hasCondition()) && ((this.formatPartCount != 3 || this.negNumFmt.hasCondition()) && (this.formatPartCount != 4 || this.negNumFmt.hasCondition())))) ? getApplicableFormatPart(Double.valueOf(dDoubleValue)).apply(Double.valueOf(dDoubleValue)) : this.negNumFmt.apply(Double.valueOf(-dDoubleValue));
        }
        if (!(obj instanceof Date)) {
            return this.textFmt.apply(obj);
        }
        double excelDate = DateUtil.getExcelDate((Date) obj);
        Double dValueOf = Double.valueOf(excelDate);
        if (DateUtil.isValidExcelDate(excelDate)) {
            return getApplicableFormatPart(dValueOf).apply(obj);
        }
        throw new IllegalArgumentException("value not a valid Excel date");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CellFormat) {
            return this.format.equals(((CellFormat) obj).format);
        }
        return false;
    }

    public int hashCode() {
        return this.format.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    private CellFormat(String str) {
        this.format = str;
        Matcher matcher = ONE_PART.matcher(str);
        ArrayList arrayList = new ArrayList();
        while (matcher.find()) {
            try {
                String strGroup = matcher.group();
                arrayList.add(new CellFormatPart(strGroup.endsWith(";") ? strGroup.substring(0, strGroup.length() - 1) : strGroup));
            } catch (RuntimeException e) {
                CellFormatter.logger.log(Level.WARNING, "Invalid format: " + CellFormatter.quote(matcher.group()), (Throwable) e);
                arrayList.add(null);
            }
        }
        int size = arrayList.size();
        this.formatPartCount = size;
        if (size == 1) {
            this.posNumFmt = (CellFormatPart) arrayList.get(0);
            this.negNumFmt = null;
            this.zeroNumFmt = null;
            this.textFmt = DEFAULT_TEXT_FORMAT;
            return;
        }
        if (size == 2) {
            this.posNumFmt = (CellFormatPart) arrayList.get(0);
            this.negNumFmt = (CellFormatPart) arrayList.get(1);
            this.zeroNumFmt = null;
            this.textFmt = DEFAULT_TEXT_FORMAT;
            return;
        }
        if (size != 3) {
            this.posNumFmt = (CellFormatPart) arrayList.get(0);
            this.negNumFmt = (CellFormatPart) arrayList.get(1);
            this.zeroNumFmt = (CellFormatPart) arrayList.get(2);
            this.textFmt = (CellFormatPart) arrayList.get(3);
            return;
        }
        this.posNumFmt = (CellFormatPart) arrayList.get(0);
        this.negNumFmt = (CellFormatPart) arrayList.get(1);
        this.zeroNumFmt = (CellFormatPart) arrayList.get(2);
        this.textFmt = DEFAULT_TEXT_FORMAT;
    }

    private CellFormatResult apply(Date date, double d) {
        return getApplicableFormatPart(Double.valueOf(d)).apply(date);
    }

    public CellFormatResult apply(Cell cell) {
        int iUltimateType = ultimateType(cell);
        if (iUltimateType != 0) {
            if (iUltimateType == 1) {
                return apply(cell.getStringCellValue());
            }
            if (iUltimateType == 3) {
                return apply("");
            }
            if (iUltimateType != 4) {
                return apply("?");
            }
            return apply(Boolean.valueOf(cell.getBooleanCellValue()));
        }
        double numericCellValue = cell.getNumericCellValue();
        Double dValueOf = Double.valueOf(numericCellValue);
        if (getApplicableFormatPart(dValueOf).getCellFormatType() == CellFormatType.DATE) {
            if (DateUtil.isValidExcelDate(numericCellValue)) {
                return apply(cell.getDateCellValue(), numericCellValue);
            }
            return apply(INVALID_VALUE_FOR_FORMAT);
        }
        return apply(dValueOf);
    }

    public CellFormatResult apply(JLabel jLabel, Object obj) {
        CellFormatResult cellFormatResultApply = apply(obj);
        jLabel.setText(cellFormatResultApply.text);
        Color color = cellFormatResultApply.textColor;
        if (color != null) {
            jLabel.setForeground(color);
        }
        return cellFormatResultApply;
    }

    private CellFormatResult apply(JLabel jLabel, Date date, double d) {
        CellFormatResult cellFormatResultApply = apply(date, d);
        jLabel.setText(cellFormatResultApply.text);
        Color color = cellFormatResultApply.textColor;
        if (color != null) {
            jLabel.setForeground(color);
        }
        return cellFormatResultApply;
    }

    public CellFormatResult apply(JLabel jLabel, Cell cell) {
        int iUltimateType = ultimateType(cell);
        if (iUltimateType != 0) {
            if (iUltimateType == 1) {
                return apply(jLabel, cell.getStringCellValue());
            }
            if (iUltimateType == 3) {
                return apply(jLabel, "");
            }
            if (iUltimateType != 4) {
                return apply(jLabel, "?");
            }
            return apply(jLabel, Boolean.valueOf(cell.getBooleanCellValue()));
        }
        double numericCellValue = cell.getNumericCellValue();
        Double dValueOf = Double.valueOf(numericCellValue);
        if (getApplicableFormatPart(dValueOf).getCellFormatType() == CellFormatType.DATE) {
            if (DateUtil.isValidExcelDate(numericCellValue)) {
                return apply(jLabel, cell.getDateCellValue(), numericCellValue);
            }
            return apply(jLabel, INVALID_VALUE_FOR_FORMAT);
        }
        return apply(jLabel, dValueOf);
    }
}
