package org.apache.poi.ss.usermodel;

import K2.j;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.xiaomi.onetrack.util.ab;
import java.lang.reflect.InvocationTargetException;
import java.math.RoundingMode;
import java.text.DateFormatSymbols;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.FieldPosition;
import java.text.Format;
import java.text.ParsePosition;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.poi.ss.formula.eval.NotImplementedException;
import org.apache.xmlbeans.impl.common.NameUtil;

/* JADX INFO: loaded from: classes7.dex */
public class DataFormatter {
    private static final String invalidDateTimeString;
    private final DateFormatSymbols dateSymbols;
    private final DecimalFormatSymbols decimalSymbols;
    private Format defaultNumFormat;
    private boolean emulateCsv;
    private final Map<String, Format> formats;
    private final Format generalDecimalNumFormat;
    private final Format generalWholeNumFormat;
    private static final Pattern numPattern = Pattern.compile("[0#]+");
    private static final Pattern daysAsText = Pattern.compile("([d]{3,})", 2);
    private static final Pattern amPmPattern = Pattern.compile("((A|P)[M/P]*)", 2);
    private static final Pattern localePatternGroup = Pattern.compile("(\\[\\$[^-\\]]*-[0-9A-Z]+\\])");
    private static final Pattern colorPattern = Pattern.compile("(\\[BLACK\\])|(\\[BLUE\\])|(\\[CYAN\\])|(\\[GREEN\\])|(\\[MAGENTA\\])|(\\[RED\\])|(\\[WHITE\\])|(\\[YELLOW\\])|(\\[COLOR\\s*\\d\\])|(\\[COLOR\\s*[0-5]\\d\\])", 2);

    public static final class ConstantStringFormat extends Format {

        /* JADX INFO: renamed from: df, reason: collision with root package name */
        private static final DecimalFormat f27288df = DataFormatter.createIntegerOnlyFormat("##########");
        private final String str;

        public ConstantStringFormat(String str) {
            this.str = str;
        }

        @Override // java.text.Format
        public StringBuffer format(Object obj, StringBuffer stringBuffer, FieldPosition fieldPosition) {
            stringBuffer.append(this.str);
            return stringBuffer;
        }

        @Override // java.text.Format
        public Object parseObject(String str, ParsePosition parsePosition) {
            return f27288df.parseObject(str, parsePosition);
        }
    }

    static {
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < 255; i10++) {
            sb2.append('#');
        }
        invalidDateTimeString = sb2.toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public DataFormatter() {
        this(false);
    }

    private String cleanFormatForNumber(String str) {
        StringBuffer stringBuffer = new StringBuffer(str);
        int i10 = 0;
        if (this.emulateCsv) {
            for (int i11 = 0; i11 < stringBuffer.length(); i11++) {
                char cCharAt = stringBuffer.charAt(i11);
                if ((cCharAt == '_' || cCharAt == '*' || cCharAt == '?') && (i11 <= 0 || stringBuffer.charAt(i11 - 1) != '\\')) {
                    if (cCharAt == '?') {
                        stringBuffer.setCharAt(i11, ' ');
                    } else if (i11 < stringBuffer.length() - 1) {
                        if (cCharAt == '_') {
                            stringBuffer.setCharAt(i11 + 1, ' ');
                        } else {
                            stringBuffer.deleteCharAt(i11 + 1);
                        }
                        stringBuffer.deleteCharAt(i11);
                    }
                }
            }
        } else {
            for (int i12 = 0; i12 < stringBuffer.length(); i12++) {
                char cCharAt2 = stringBuffer.charAt(i12);
                if ((cCharAt2 == '_' || cCharAt2 == '*') && (i12 <= 0 || stringBuffer.charAt(i12 - 1) != '\\')) {
                    if (i12 < stringBuffer.length() - 1) {
                        stringBuffer.deleteCharAt(i12 + 1);
                    }
                    stringBuffer.deleteCharAt(i12);
                }
            }
        }
        while (i10 < stringBuffer.length()) {
            char cCharAt3 = stringBuffer.charAt(i10);
            if (cCharAt3 == '\\' || cCharAt3 == '\"') {
                stringBuffer.deleteCharAt(i10);
            } else if (cCharAt3 == '+' && i10 > 0 && stringBuffer.charAt(i10 - 1) == 'E') {
                stringBuffer.deleteCharAt(i10);
            } else {
                i10++;
            }
            i10--;
            i10++;
        }
        return stringBuffer.toString();
    }

    private Format createDateFormat(String str, double d) {
        String strReplaceAll = str.replaceAll("\\\\-", "-").replaceAll("\\\\,", ab.b).replaceAll("\\\\\\.", ".").replaceAll("\\\\ ", " ").replaceAll("\\\\/", "/").replaceAll(";@", "").replaceAll("\"/\"", "/");
        Matcher matcher = amPmPattern.matcher(strReplaceAll);
        boolean z4 = false;
        boolean z7 = false;
        while (matcher.find()) {
            strReplaceAll = matcher.replaceAll("@");
            matcher = amPmPattern.matcher(strReplaceAll);
            z7 = true;
        }
        String strReplaceAll2 = strReplaceAll.replaceAll("@", "a");
        Matcher matcher2 = daysAsText.matcher(strReplaceAll2);
        if (matcher2.find()) {
            strReplaceAll2 = matcher2.replaceAll(matcher2.group(0).toUpperCase().replaceAll("D", ExifInterface.LONGITUDE_EAST));
        }
        StringBuffer stringBuffer = new StringBuffer();
        char[] charArray = strReplaceAll2.toCharArray();
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        boolean z10 = false;
        boolean z11 = true;
        while (i10 < charArray.length) {
            char c6 = charArray[i10];
            if (c6 == '[' && !z10) {
                stringBuffer.append(c6);
                z11 = z4;
                z10 = true;
            } else if (c6 == ']' && z10) {
                stringBuffer.append(c6);
                z10 = z4;
            } else if (z10) {
                if (c6 == 'h' || c6 == 'H') {
                    stringBuffer.append('H');
                } else if (c6 == 'm' || c6 == 'M') {
                    stringBuffer.append('m');
                } else if (c6 == 's' || c6 == 'S') {
                    stringBuffer.append('s');
                } else {
                    stringBuffer.append(c6);
                }
            } else if (c6 == 'h' || c6 == 'H') {
                if (z7) {
                    stringBuffer.append('h');
                } else {
                    stringBuffer.append('H');
                }
                z11 = false;
            } else if (c6 != 'm' && c6 != 'M') {
                if (c6 == 's' || c6 == 'S') {
                    stringBuffer.append('s');
                    for (int i11 = 0; i11 < arrayList.size(); i11++) {
                        int iIntValue = ((Integer) arrayList.get(i11)).intValue();
                        if (stringBuffer.charAt(iIntValue) == 'M') {
                            stringBuffer.replace(iIntValue, iIntValue + 1, "m");
                        }
                    }
                    arrayList.clear();
                } else if (Character.isLetter(c6)) {
                    arrayList.clear();
                    if (c6 == 'y' || c6 == 'Y') {
                        stringBuffer.append('y');
                    } else if (c6 == 'd' || c6 == 'D') {
                        stringBuffer.append('d');
                    } else {
                        stringBuffer.append(c6);
                    }
                } else {
                    stringBuffer.append(c6);
                }
                z11 = true;
            } else if (z11) {
                stringBuffer.append('M');
                arrayList.add(Integer.valueOf(stringBuffer.length() - 1));
            } else {
                stringBuffer.append('m');
            }
            i10++;
            z4 = false;
        }
        try {
            return new ExcelStyleDateFormatter(stringBuffer.toString(), this.dateSymbols);
        } catch (IllegalArgumentException unused) {
            return getDefaultFormat(d);
        }
    }

    public static DecimalFormat createIntegerOnlyFormat(String str) {
        DecimalFormat decimalFormat = new DecimalFormat(str);
        decimalFormat.setParseIntegerOnly(true);
        return decimalFormat;
    }

    private Format createNumberFormat(String str, double d) {
        try {
            DecimalFormat decimalFormat = new DecimalFormat(cleanFormatForNumber(str), this.decimalSymbols);
            setExcelStyleRoundingMode(decimalFormat);
            return decimalFormat;
        } catch (IllegalArgumentException unused) {
            return getDefaultFormat(d);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private Format getFormat(Cell cell) {
        if (cell.getCellStyle() == null) {
            return null;
        }
        short dataFormat = cell.getCellStyle().getDataFormat();
        String dataFormatString = cell.getCellStyle().getDataFormatString();
        if (dataFormatString == null || dataFormatString.trim().length() == 0) {
            return null;
        }
        return getFormat(cell.getNumericCellValue(), dataFormat, dataFormatString);
    }

    private String getFormattedDateString(Cell cell) {
        Format format = getFormat(cell);
        if (format instanceof ExcelStyleDateFormatter) {
            ((ExcelStyleDateFormatter) format).setDateToBeFormatted(cell.getNumericCellValue());
        }
        return performDateFormatting(cell.getDateCellValue(), format);
    }

    private String getFormattedNumberString(Cell cell) {
        Format format = getFormat(cell);
        double numericCellValue = cell.getNumericCellValue();
        return format == null ? String.valueOf(numericCellValue) : format.format(new Double(numericCellValue));
    }

    private int indexOfFraction(String str) {
        int iIndexOf = str.indexOf("#/#");
        int iIndexOf2 = str.indexOf("?/?");
        return iIndexOf == -1 ? iIndexOf2 : iIndexOf2 == -1 ? iIndexOf : Math.min(iIndexOf, iIndexOf2);
    }

    private static boolean isWholeNumber(double d) {
        return d == Math.floor(d);
    }

    private int lastIndexOfFraction(String str) {
        int iLastIndexOf = str.lastIndexOf("#/#");
        int iLastIndexOf2 = str.lastIndexOf("?/?");
        return iLastIndexOf == -1 ? iLastIndexOf2 : iLastIndexOf2 == -1 ? iLastIndexOf : Math.max(iLastIndexOf, iLastIndexOf2);
    }

    private String performDateFormatting(Date date, Format format) {
        return format != null ? format.format(date) : date.toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void setExcelStyleRoundingMode(DecimalFormat decimalFormat) {
        setExcelStyleRoundingMode(decimalFormat, RoundingMode.HALF_UP);
    }

    public void addFormat(String str, Format format) {
        this.formats.put(str, format);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Format createFormat(Cell cell) {
        return createFormat(cell.getNumericCellValue(), cell.getCellStyle().getDataFormat(), cell.getCellStyle().getDataFormatString());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public String formatCellValue(Cell cell) {
        return formatCellValue(cell, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public String formatRawCellContents(double d, int i10, String str) {
        return formatRawCellContents(d, i10, str, false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Format getDefaultFormat(Cell cell) {
        return getDefaultFormat(cell.getNumericCellValue());
    }

    public void setDefaultNumberFormat(Format format) {
        for (Map.Entry<String, Format> entry : this.formats.entrySet()) {
            if (entry.getValue() == this.generalDecimalNumFormat || entry.getValue() == this.generalWholeNumFormat) {
                entry.setValue(format);
            }
        }
        this.defaultNumFormat = format;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public DataFormatter(boolean z4) {
        this(Locale.getDefault());
        this.emulateCsv = z4;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    private Format getDefaultFormat(double d) {
        Format format = this.defaultNumFormat;
        return format != null ? format : isWholeNumber(d) ? this.generalWholeNumFormat : this.generalDecimalNumFormat;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static void setExcelStyleRoundingMode(DecimalFormat decimalFormat, RoundingMode roundingMode) {
        try {
            decimalFormat.getClass().getMethod("setRoundingMode", RoundingMode.class).invoke(decimalFormat, roundingMode);
        } catch (IllegalAccessException e) {
            throw new RuntimeException("Unable to set rounding mode", e);
        } catch (NoSuchMethodException | SecurityException unused) {
        } catch (InvocationTargetException e2) {
            throw new RuntimeException("Unable to set rounding mode", e2);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public String formatCellValue(Cell cell, FormulaEvaluator formulaEvaluator) {
        if (cell == null) {
            return "";
        }
        int cellType = cell.getCellType();
        if (cellType == 2) {
            if (formulaEvaluator == null) {
                return cell.getCellFormula();
            }
            cellType = formulaEvaluator.evaluateFormulaCell(cell);
        }
        if (cellType == 0) {
            return DateUtil.isCellDateFormatted(cell) ? getFormattedDateString(cell) : getFormattedNumberString(cell);
        }
        if (cellType == 1) {
            return cell.getRichStringCellValue().getString();
        }
        if (cellType == 3) {
            return "";
        }
        if (cellType == 4) {
            return String.valueOf(cell.getBooleanCellValue());
        }
        throw new RuntimeException(j.g(cellType, "Unexpected celltype (", ")"));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public String formatRawCellContents(double d, int i10, String str, boolean z4) {
        if (DateUtil.isADateFormat(i10, str)) {
            if (DateUtil.isValidExcelDate(d)) {
                Format format = getFormat(d, i10, str);
                if (format instanceof ExcelStyleDateFormatter) {
                    ((ExcelStyleDateFormatter) format).setDateToBeFormatted(d);
                }
                return performDateFormatting(DateUtil.getJavaDate(d, z4), format);
            }
            if (this.emulateCsv) {
                return invalidDateTimeString;
            }
        }
        Format format2 = getFormat(d, i10, str);
        if (format2 == null) {
            return String.valueOf(d);
        }
        String str2 = format2.format(new Double(d));
        return (!str2.contains(ExifInterface.LONGITUDE_EAST) || str2.contains("E-")) ? str2 : str2.replaceFirst(ExifInterface.LONGITUDE_EAST, "E+");
    }

    public DataFormatter(Locale locale, boolean z4) {
        this(locale);
        this.emulateCsv = z4;
    }

    private Format createFormat(double d, int i10, String str) {
        int i11;
        String strGroup;
        int iIndexOf;
        Matcher matcher = colorPattern.matcher(str);
        String str2 = str;
        while (true) {
            if (!matcher.find() || (iIndexOf = str2.indexOf((strGroup = matcher.group()))) == -1) {
                break;
            }
            String str3 = str2.substring(0, iIndexOf) + str2.substring(strGroup.length() + iIndexOf);
            if (str3.equals(str2)) {
                break;
            }
            matcher = colorPattern.matcher(str3);
            str2 = str3;
        }
        Matcher matcher2 = localePatternGroup.matcher(str2);
        String str4 = str2;
        while (matcher2.find()) {
            String strGroup2 = matcher2.group();
            String strSubstring = strGroup2.substring(strGroup2.indexOf(36) + 1, strGroup2.indexOf(45));
            if (strSubstring.indexOf(36) > -1) {
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append(strSubstring.substring(0, strSubstring.indexOf(36)));
                stringBuffer.append('\\');
                stringBuffer.append(strSubstring.substring(strSubstring.indexOf(36), strSubstring.length()));
                strSubstring = stringBuffer.toString();
            }
            String strReplaceAll = matcher2.replaceAll(strSubstring);
            matcher2 = localePatternGroup.matcher(strReplaceAll);
            str4 = strReplaceAll;
        }
        if (str4 != null && str4.trim().length() != 0) {
            if (!"General".equalsIgnoreCase(str4) && !"@".equals(str4)) {
                if (DateUtil.isADateFormat(i10, str4) && DateUtil.isValidExcelDate(d)) {
                    return createDateFormat(str4, d);
                }
                if (str4.indexOf("#/#") >= 0 || str4.indexOf("?/?") >= 0) {
                    String strReplaceAll2 = str4.replaceAll("\\\\ ", " ").replaceAll("\\\\.", "").replaceAll("\"[^\"]*\"", " ");
                    for (String str5 : strReplaceAll2.split(";")) {
                        int iIndexOfFraction = indexOfFraction(str5);
                        if (iIndexOfFraction != -1 && iIndexOfFraction == lastIndexOfFraction(str5)) {
                        }
                    }
                    return new FractionFormat(strReplaceAll2);
                }
                if (numPattern.matcher(str4).find()) {
                    return createNumberFormat(str4, d);
                }
                if (this.emulateCsv) {
                    return new ConstantStringFormat(cleanFormatForNumber(str4));
                }
                return null;
            }
            if (isWholeNumber(d)) {
                return this.generalWholeNumFormat;
            }
            return this.generalDecimalNumFormat;
        }
        return getDefaultFormat(d);
    }

    public static final class ZipPlusFourFormat extends Format {
        public static final Format instance = new ZipPlusFourFormat();

        /* JADX INFO: renamed from: df, reason: collision with root package name */
        private static final DecimalFormat f27291df = DataFormatter.createIntegerOnlyFormat("000000000");

        private ZipPlusFourFormat() {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static String format(Number number) {
            String str = f27291df.format(number);
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(str.substring(0, 5));
            stringBuffer.append(NameUtil.HYPHEN);
            stringBuffer.append(str.substring(5, 9));
            return stringBuffer.toString();
        }

        @Override // java.text.Format
        public Object parseObject(String str, ParsePosition parsePosition) {
            return f27291df.parseObject(str, parsePosition);
        }

        @Override // java.text.Format
        public StringBuffer format(Object obj, StringBuffer stringBuffer, FieldPosition fieldPosition) {
            stringBuffer.append(format((Number) obj));
            return stringBuffer;
        }
    }

    public static final class SSNFormat extends Format {
        public static final Format instance = new SSNFormat();

        /* JADX INFO: renamed from: df, reason: collision with root package name */
        private static final DecimalFormat f27290df = DataFormatter.createIntegerOnlyFormat("000000000");

        private SSNFormat() {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static String format(Number number) {
            String str = f27290df.format(number);
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(str.substring(0, 3));
            stringBuffer.append(NameUtil.HYPHEN);
            stringBuffer.append(str.substring(3, 5));
            stringBuffer.append(NameUtil.HYPHEN);
            stringBuffer.append(str.substring(5, 9));
            return stringBuffer.toString();
        }

        @Override // java.text.Format
        public Object parseObject(String str, ParsePosition parsePosition) {
            return f27290df.parseObject(str, parsePosition);
        }

        @Override // java.text.Format
        public StringBuffer format(Object obj, StringBuffer stringBuffer, FieldPosition fieldPosition) {
            stringBuffer.append(format((Number) obj));
            return stringBuffer;
        }
    }

    public DataFormatter(Locale locale) {
        this.emulateCsv = false;
        this.dateSymbols = new DateFormatSymbols(locale);
        DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(locale);
        this.decimalSymbols = decimalFormatSymbols;
        this.generalWholeNumFormat = new DecimalFormat("#", decimalFormatSymbols);
        this.generalDecimalNumFormat = new DecimalFormat("#.##########", decimalFormatSymbols);
        this.formats = new HashMap();
        Format format = ZipPlusFourFormat.instance;
        addFormat("00000\\-0000", format);
        addFormat("00000-0000", format);
        Format format2 = PhoneFormat.instance;
        addFormat("[<=9999999]###\\-####;\\(###\\)\\ ###\\-####", format2);
        addFormat("[<=9999999]###-####;(###) ###-####", format2);
        addFormat("###\\-####;\\(###\\)\\ ###\\-####", format2);
        addFormat("###-####;(###) ###-####", format2);
        Format format3 = SSNFormat.instance;
        addFormat("000\\-00\\-0000", format3);
        addFormat("000-00-0000", format3);
    }

    private Format getFormat(double d, int i10, String str) {
        int iIndexOf = str.indexOf(59);
        int iLastIndexOf = str.lastIndexOf(59);
        if (iIndexOf != -1 && iIndexOf != iLastIndexOf) {
            int iIndexOf2 = str.indexOf(59, iIndexOf + 1);
            if (iIndexOf2 == iLastIndexOf) {
                if (d == 0.0d) {
                    str = str.substring(iLastIndexOf + 1);
                } else {
                    str = str.substring(0, iLastIndexOf);
                }
            } else if (d == 0.0d) {
                str = str.substring(iIndexOf2 + 1, iLastIndexOf);
            } else {
                str = str.substring(0, iIndexOf2);
            }
        }
        if (this.emulateCsv && d == 0.0d && str.contains("#") && !str.contains(SessionDescription.SUPPORTED_SDP_VERSION)) {
            str = str.replaceAll("#", "");
        }
        Format format = this.formats.get(str);
        if (format != null) {
            return format;
        }
        if (!"General".equalsIgnoreCase(str) && !"@".equals(str)) {
            Format formatCreateFormat = createFormat(d, i10, str);
            this.formats.put(str, formatCreateFormat);
            return formatCreateFormat;
        }
        if (isWholeNumber(d)) {
            return this.generalWholeNumFormat;
        }
        return this.generalDecimalNumFormat;
    }

    public static final class PhoneFormat extends Format {
        public static final Format instance = new PhoneFormat();

        /* JADX INFO: renamed from: df, reason: collision with root package name */
        private static final DecimalFormat f27289df = DataFormatter.createIntegerOnlyFormat("##########");

        private PhoneFormat() {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static String format(Number number) {
            String str = f27289df.format(number);
            StringBuffer stringBuffer = new StringBuffer();
            int length = str.length();
            if (length <= 4) {
                return str;
            }
            int i10 = length - 4;
            String strSubstring = str.substring(i10, length);
            int i11 = length - 7;
            String strSubstring2 = str.substring(Math.max(0, i11), i10);
            String strSubstring3 = str.substring(Math.max(0, length - 10), Math.max(0, i11));
            if (strSubstring3 != null && strSubstring3.trim().length() > 0) {
                stringBuffer.append('(');
                stringBuffer.append(strSubstring3);
                stringBuffer.append(") ");
            }
            if (strSubstring2 != null && strSubstring2.trim().length() > 0) {
                stringBuffer.append(strSubstring2);
                stringBuffer.append(NameUtil.HYPHEN);
            }
            stringBuffer.append(strSubstring);
            return stringBuffer.toString();
        }

        @Override // java.text.Format
        public Object parseObject(String str, ParsePosition parsePosition) {
            return f27289df.parseObject(str, parsePosition);
        }

        @Override // java.text.Format
        public StringBuffer format(Object obj, StringBuffer stringBuffer, FieldPosition fieldPosition) {
            stringBuffer.append(format((Number) obj));
            return stringBuffer;
        }
    }

    public static final class FractionFormat extends Format {
        private final String str;

        public FractionFormat(String str) {
            this.str = str;
        }

        private int countHashes(String str) {
            int i10 = 0;
            for (int length = str.length() - 1; length >= 0; length--) {
                if (str.charAt(length) == '#') {
                    i10++;
                }
            }
            return i10;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public String format(Number number) {
            double dDoubleValue = number.doubleValue();
            String[] strArrSplit = this.str.split(";");
            int i10 = dDoubleValue > 0.0d ? 0 : dDoubleValue < 0.0d ? 1 : 2;
            String str = i10 < strArrSplit.length ? strArrSplit[i10] : strArrSplit[0];
            double dFloor = Math.floor(Math.abs(dDoubleValue));
            double dAbs = Math.abs(dDoubleValue) - dFloor;
            if (dFloor + dAbs == 0.0d) {
                return SessionDescription.SUPPORTED_SDP_VERSION;
            }
            if (dDoubleValue < 0.0d) {
                dFloor *= -1.0d;
            }
            String[] strArrSplit2 = str.replaceAll("  *", " ").split(" ");
            String[] strArrSplit3 = strArrSplit2.length == 2 ? strArrSplit2[1].split("/") : str.split("/");
            for (int i11 = 0; i11 < strArrSplit3.length; i11++) {
                strArrSplit3[i11] = strArrSplit3[i11].replace('?', '#');
            }
            if (strArrSplit3.length != 2) {
                throw new IllegalArgumentException("Fraction must have 2 parts, found " + strArrSplit3.length + " for fraction format " + this.str);
            }
            double dMin = Math.min(countHashes(strArrSplit3[1]), 4);
            double d = 10.0d;
            double dPow = Math.pow(10.0d, dMin) - 1.0d;
            double d10 = dFloor;
            int iPow = (int) (Math.pow(10.0d, dMin) - 1.0d);
            double d11 = dPow;
            double dAbs2 = 1.0d;
            double d12 = 0.0d;
            while (iPow > 0) {
                int iPow2 = (int) (Math.pow(d, dMin) - 1.0d);
                while (iPow2 > 0) {
                    double d13 = iPow2;
                    double d14 = dMin;
                    double d15 = iPow;
                    double d16 = (d13 / d15) - dAbs;
                    if (dAbs2 >= Math.abs(d16)) {
                        d11 = d15;
                        dAbs2 = Math.abs(d16);
                        d12 = d13;
                    }
                    iPow2--;
                    dMin = d14;
                }
                iPow--;
                d = 10.0d;
            }
            DecimalFormat decimalFormat = new DecimalFormat(strArrSplit3[0]);
            DecimalFormat decimalFormat2 = new DecimalFormat(strArrSplit3[1]);
            if (strArrSplit2.length != 2) {
                double d17 = d11;
                return decimalFormat.format((d17 * d10) + d12) + "/" + decimalFormat2.format(d17);
            }
            return new DecimalFormat(strArrSplit2[0]).format(d10) + " " + decimalFormat.format(d12) + "/" + decimalFormat2.format(d11);
        }

        @Override // java.text.Format
        public Object parseObject(String str, ParsePosition parsePosition) {
            throw new NotImplementedException("Reverse parsing not supported");
        }

        @Override // java.text.Format
        public StringBuffer format(Object obj, StringBuffer stringBuffer, FieldPosition fieldPosition) {
            stringBuffer.append(format((Number) obj));
            return stringBuffer;
        }
    }
}
